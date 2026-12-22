/**
 */
package fr.n7.petriNet.util;

import fr.n7.petriNet.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see fr.n7.petriNet.PetriNetPackage
 * @generated
 */
public class PetriNetAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static PetriNetPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PetriNetAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = PetriNetPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject) object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PetriNetSwitch<Adapter> modelSwitch = new PetriNetSwitch<Adapter>() {
		@Override
		public Adapter caseReseau(Reseau object) {
			return createReseauAdapter();
		}

		@Override
		public Adapter caseArcs(Arcs object) {
			return createArcsAdapter();
		}

		@Override
		public Adapter caseTransitions(Transitions object) {
			return createTransitionsAdapter();
		}

		@Override
		public Adapter casePlaces(Places object) {
			return createPlacesAdapter();
		}

		@Override
		public Adapter caseCellule(Cellule object) {
			return createCelluleAdapter();
		}

		@Override
		public Adapter defaultCase(EObject object) {
			return createEObjectAdapter();
		}
	};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject) target);
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.petriNet.Reseau <em>Reseau</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.petriNet.Reseau
	 * @generated
	 */
	public Adapter createReseauAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.petriNet.Arcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.petriNet.Arcs
	 * @generated
	 */
	public Adapter createArcsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.petriNet.Transitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.petriNet.Transitions
	 * @generated
	 */
	public Adapter createTransitionsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.petriNet.Places <em>Places</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.petriNet.Places
	 * @generated
	 */
	public Adapter createPlacesAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.petriNet.Cellule <em>Cellule</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.petriNet.Cellule
	 * @generated
	 */
	public Adapter createCelluleAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //PetriNetAdapterFactory
