/**
 */
package fr.n7.petriNet;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transitions</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.petriNet.Transitions#getArcs <em>Arcs</em>}</li>
 *   <li>{@link fr.n7.petriNet.Transitions#getNom <em>Nom</em>}</li>
 * </ul>
 *
 * @see fr.n7.petriNet.PetriNetPackage#getTransitions()
 * @model
 * @generated
 */
public interface Transitions extends Cellule {
	/**
	 * Returns the value of the '<em><b>Arcs</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.petriNet.Arcs}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Arcs</em>' containment reference list.
	 * @see fr.n7.petriNet.PetriNetPackage#getTransitions_Arcs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Arcs> getArcs();

	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.petriNet.PetriNetPackage#getTransitions_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.petriNet.Transitions#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

} // Transitions
