package com.researchhub.service;

import org.springframework.stereotype.Service; import org.springframework.web.client.RestClient;
import java.util.*;

@Service public class AcademicSearchService {
 private final RestClient client=RestClient.builder().build();
 public List<Map<String,String>> search(String query){List<Map<String,String>> out=new ArrayList<>(); if(query==null||query.isBlank()) return out;
  try { Map<?,?> data=client.get().uri("https://www.ebi.ac.uk/europepmc/webservices/rest/search?format=json&pageSize=8&query={q}",query).retrieve().body(Map.class);
   Object raw=data==null?null:data.get("resultList"); if(raw instanceof Map<?,?> list && list.get("result") instanceof List<?> rows) for(Object row:rows){if(row instanceof Map<?,?> r){String title=Objects.toString(r.get("title"),"Untitled paper");String authors=Objects.toString(r.get("authorString"),"Authors unavailable");String year=Objects.toString(r.get("pubYear"),"");String id=Objects.toString(r.get("id"),"");Map<String,String> item=new LinkedHashMap<>();item.put("title",title);item.put("authors",authors);item.put("year",year);item.put("source","Europe PMC");item.put("url","https://europepmc.org/article/MED/"+id);out.add(item);}} }
  catch(Exception ignored){ /* External source may be unavailable; local search remains usable. */ }
  try {Map<?,?> data=client.get().uri("https://api.openalex.org/works?search={q}&per-page=8",query).retrieve().body(Map.class);Object raw=data==null?null:data.get("results");if(raw instanceof List<?> rows)for(Object row:rows){if(row instanceof Map<?,?> r){Map<String,String> item=new LinkedHashMap<>();item.put("title",Objects.toString(r.get("display_name"),"Untitled paper"));item.put("authors","OpenAlex record");item.put("year",Objects.toString(r.get("publication_year"),""));item.put("source","OpenAlex");item.put("url",Objects.toString(r.get("doi"),Objects.toString(r.get("id"),"https://openalex.org")));out.add(item);}}}
  catch(Exception ignored){ }
  return out;
 }
}
