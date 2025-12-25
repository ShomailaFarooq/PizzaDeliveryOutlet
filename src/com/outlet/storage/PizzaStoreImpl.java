package com.outlet.storage;
import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;
import com.outlet.interfaces.PizzaStore;

public class PizzaStoreImpl implements PizzaStore {
	private static Pizza[] pizarr;
	private static int cnt;
	static {
		     pizarr=new Pizza[10];
		     pizarr[0]=new Pizza("pizzahut", 100,"cheese","crust","tomato",35,200,null);
		     pizarr[1]=new Pizza("lapino", 90,"pan","crust","chicken",30,300, null);
		     pizarr[2]=new Pizza("dominos", 80,"jalapeno","crust","topping",25,400, null);
		     
		     cnt=3;
	       }
	
	
	//adding new pizza
	public void addNewPizza(Pizza pizza) throws PizzaAlreadyExistsException {
		for(Pizza piz:pizarr) {	
			if(!(piz.equals(pizza))) {
				pizarr[cnt]=pizza;
				cnt++;
			}
			throw new PizzaAlreadyExistsException("Pizza Already Exists!");
			}
		System.out.println("Added in Array");
		}
	
	//get pizza names by size
	@Override
	public Pizza[] getPizzaNamesBySize(int size)throws NoPizzaFoundException {
		System.out.println("in Array");
		Pizza[] temparr=new Pizza[cnt];
		int j=0;
	for(int i=0;i<cnt;i++) {
		if(pizarr[i].getSizeInCms()==size){
			temparr[j]=pizarr[i];
			j++;
		}
	}
	
	return temparr;
	}

	//get pizza by name
	@Override
	public Pizza getPizzaByName(String pizzaname) throws NoPizzaFoundException {
		System.out.println("in Array");
	   /*Optional<Pizza>optional=Stream.of(pizarr).filter(piz->{return piz.getPizzaName()==pizzaname;}).findFirst();
		if(optional.isPresent()) {
			return optional.get();
		}*/
		//compare by name
		for(Pizza piz:pizarr) {
			if((piz.getPizzaName()).equals(pizzaname)) {
				return piz;
			}
		}
		throw new NoPizzaFoundException("No Pizza Found!");
	} 
	
}

