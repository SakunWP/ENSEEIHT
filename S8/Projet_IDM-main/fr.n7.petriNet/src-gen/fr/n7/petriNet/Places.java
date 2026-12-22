/**
 */
package fr.n7.petriNet;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Places</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.petriNet.Places#getToken <em>Token</em>}</li>
 *   <li>{@link fr.n7.petriNet.Places#getArcs <em>Arcs</em>}</li>
 *   <li>{@link fr.n7.petriNet.Places#getNom <em>Nom</em>}</li>
 * </ul>
 *
 * @see fr.n7.petriNet.PetriNetPackage#getPlaces()
 * @model
 * @generated
 */
public interface Places extends Cellule {
	/**
	 * Returns the value of the '<em><b>Token</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.Integer}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Token</em>' attribute list.
	 * @see fr.n7.petriNet.PetriNetPackage#getPlaces_Token()
	 * @model
	 * @generated
	 */
	EList<Integer> getToken();

	/**
	 * Returns the value of the '<em><b>Arcs</b></em>' reference list.
	 * The list contents are of type {@link fr.n7.petriNet.Arcs}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Arcs</em>' reference list.
	 * @see fr.n7.petriNet.PetriNetPackage#getPlaces_Arcs()
	 * @model
	 * @generated
	 */
	EList<Arcs> getArcs();

	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.petriNet.PetriNetPackage#getPlaces_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.petriNet.Places#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

} // Places
