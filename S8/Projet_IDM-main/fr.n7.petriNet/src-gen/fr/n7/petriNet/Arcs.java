/**
 */
package fr.n7.petriNet;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Arcs</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.petriNet.Arcs#getPoids <em>Poids</em>}</li>
 *   <li>{@link fr.n7.petriNet.Arcs#getPlaces <em>Places</em>}</li>
 *   <li>{@link fr.n7.petriNet.Arcs#isSens <em>Sens</em>}</li>
 *   <li>{@link fr.n7.petriNet.Arcs#getTransitions <em>Transitions</em>}</li>
 * </ul>
 *
 * @see fr.n7.petriNet.PetriNetPackage#getArcs()
 * @model
 * @generated
 */
public interface Arcs extends EObject {
	/**
	 * Returns the value of the '<em><b>Poids</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.Integer}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Poids</em>' attribute list.
	 * @see fr.n7.petriNet.PetriNetPackage#getArcs_Poids()
	 * @model
	 * @generated
	 */
	EList<Integer> getPoids();

	/**
	 * Returns the value of the '<em><b>Places</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Places</em>' reference.
	 * @see #setPlaces(Places)
	 * @see fr.n7.petriNet.PetriNetPackage#getArcs_Places()
	 * @model required="true"
	 * @generated
	 */
	Places getPlaces();

	/**
	 * Sets the value of the '{@link fr.n7.petriNet.Arcs#getPlaces <em>Places</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Places</em>' reference.
	 * @see #getPlaces()
	 * @generated
	 */
	void setPlaces(Places value);

	/**
	 * Returns the value of the '<em><b>Sens</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sens</em>' attribute.
	 * @see #setSens(boolean)
	 * @see fr.n7.petriNet.PetriNetPackage#getArcs_Sens()
	 * @model required="true"
	 * @generated
	 */
	boolean isSens();

	/**
	 * Sets the value of the '{@link fr.n7.petriNet.Arcs#isSens <em>Sens</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sens</em>' attribute.
	 * @see #isSens()
	 * @generated
	 */
	void setSens(boolean value);

	/**
	 * Returns the value of the '<em><b>Transitions</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transitions</em>' reference.
	 * @see #setTransitions(Transitions)
	 * @see fr.n7.petriNet.PetriNetPackage#getArcs_Transitions()
	 * @model required="true"
	 * @generated
	 */
	Transitions getTransitions();

	/**
	 * Sets the value of the '{@link fr.n7.petriNet.Arcs#getTransitions <em>Transitions</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transitions</em>' reference.
	 * @see #getTransitions()
	 * @generated
	 */
	void setTransitions(Transitions value);

} // Arcs
