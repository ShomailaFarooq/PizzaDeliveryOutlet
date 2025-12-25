package com.outlet.storage;

import com.outlet.interfaces.PizzaListStore;
import com.outlet.interfaces.PizzaMapStore;
import com.outlet.interfaces.PizzaSortedStore;
import com.outlet.interfaces.PizzaStore;

public class PizzaStoreFactory {
	
public static Object getPizzaStore(int code) {
		
		
		if(code == 1) {
			return (PizzaStore) new PizzaStoreImpl();
		}
		else if(code==2) {
			return (PizzaListStore) new PizzaListStoreImpl();
		}
		else if(code==3) {
			return (PizzaSortedStore) new PizzaSortedStoreImpl();
		}
		else{
			return (PizzaMapStore) new PizzaMapStoreImpl();
		}
		
	}
}


