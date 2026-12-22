/**
 */
package fr.n7.petriNet;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reseau</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.petriNet.Reseau#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.petriNet.Reseau#getCellule <em>Cellule</em>}</li>
 * </ul>
 *
 * @see fr.n7.petriNet.PetriNetPackage#getReseau()
 * @model
 * @generated
 */
public interface Reseau extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.petriNet.PetriNetPackage#getReseau_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.petriNet.Reseau#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Cellule</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.petriNet.Cellule}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cellule</em>' containment reference list.
	 * @see fr.n7.petriNet.PetriNetPackage#getReseau_Cellule()
	 * @model containment="true"
	 * @generated
	 */
	EList<Cellule> getCellule();

} // Reseau
