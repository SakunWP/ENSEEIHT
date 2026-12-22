/**
 */
package fr.n7.petriNet;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Cellule</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.petriNet.Cellule#getRéseau <em>Réseau</em>}</li>
 * </ul>
 *
 * @see fr.n7.petriNet.PetriNetPackage#getCellule()
 * @model abstract="true"
 * @generated
 */
public interface Cellule extends EObject {
	/**
	 * Returns the value of the '<em><b>Réseau</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Réseau</em>' reference.
	 * @see #setRéseau(Reseau)
	 * @see fr.n7.petriNet.PetriNetPackage#getCellule_Réseau()
	 * @model required="true"
	 * @generated
	 */
	Reseau getRéseau();

	/**
	 * Sets the value of the '{@link fr.n7.petriNet.Cellule#getRéseau <em>Réseau</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Réseau</em>' reference.
	 * @see #getRéseau()
	 * @generated
	 */
	void setRéseau(Reseau value);

} // Cellule
