package com.oops.abstrction;

abstract class FoodOrder {
	
	abstract void calculateBill();
	abstract void prepareOrder();
//	The type FoodOrder cannot be a superinterface of PizzaOrder; a superinterface must be an interface
	
//	The type FoodOrder.PizzaOrder must implement the inherited abstract method FoodOrder.prepareOrder()
}
class PizzaOrder extends FoodOrder
{
	
//	Default methods are allowed only in interfaces.
	@Override
	 void calculateBill() {
		
	}

	@Override
	void prepareOrder() {
		
	}
	
}
class BurgerOrder  extends FoodOrder
{

	@Override
	void calculateBill() {
		
	}

	@Override
	void prepareOrder() {
		
	}
	
}
class BiryaniOrder  extends FoodOrder
{

	@Override
	void calculateBill() {
		
	}

	@Override
	void prepareOrder() {
		
	}
	
}
class Driver12{
	

	

	public static void main(String[] args) {
		FoodOrder f =new PizzaOrder();
		f.calculateBill();
		

	}

}
