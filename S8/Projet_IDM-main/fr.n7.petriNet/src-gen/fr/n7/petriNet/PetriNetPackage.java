/**
 */
package fr.n7.petriNet;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see fr.n7.petriNet.PetriNetFactory
 * @model kind="package"
 * @generated
 */
public interface PetriNetPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "petriNet";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/petriNet";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "petriNet";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	PetriNetPackage eINSTANCE = fr.n7.petriNet.impl.PetriNetPackageImpl.init();

	/**
	 * The meta object id for the '{@link fr.n7.petriNet.impl.ReseauImpl <em>Reseau</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.petriNet.impl.ReseauImpl
	 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getReseau()
	 * @generated
	 */
	int RESEAU = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESEAU__NOM = 0;

	/**
	 * The feature id for the '<em><b>Cellule</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESEAU__CELLULE = 1;

	/**
	 * The number of structural features of the '<em>Reseau</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESEAU_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Reseau</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESEAU_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.petriNet.impl.ArcsImpl <em>Arcs</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.petriNet.impl.ArcsImpl
	 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getArcs()
	 * @generated
	 */
	int ARCS = 1;

	/**
	 * The feature id for the '<em><b>Poids</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__POIDS = 0;

	/**
	 * The feature id for the '<em><b>Places</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__PLACES = 1;

	/**
	 * The feature id for the '<em><b>Sens</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__SENS = 2;

	/**
	 * The feature id for the '<em><b>Transitions</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS__TRANSITIONS = 3;

	/**
	 * The number of structural features of the '<em>Arcs</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Arcs</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARCS_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.petriNet.impl.CelluleImpl <em>Cellule</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.petriNet.impl.CelluleImpl
	 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getCellule()
	 * @generated
	 */
	int CELLULE = 4;

	/**
	 * The feature id for the '<em><b>Réseau</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CELLULE__RÉSEAU = 0;

	/**
	 * The number of structural features of the '<em>Cellule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CELLULE_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Cellule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CELLULE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.petriNet.impl.TransitionsImpl <em>Transitions</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.petriNet.impl.TransitionsImpl
	 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getTransitions()
	 * @generated
	 */
	int TRANSITIONS = 2;

	/**
	 * The feature id for the '<em><b>Réseau</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS__RÉSEAU = CELLULE__RÉSEAU;

	/**
	 * The feature id for the '<em><b>Arcs</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS__ARCS = CELLULE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS__NOM = CELLULE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Transitions</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS_FEATURE_COUNT = CELLULE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Transitions</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITIONS_OPERATION_COUNT = CELLULE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.petriNet.impl.PlacesImpl <em>Places</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.petriNet.impl.PlacesImpl
	 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getPlaces()
	 * @generated
	 */
	int PLACES = 3;

	/**
	 * The feature id for the '<em><b>Réseau</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__RÉSEAU = CELLULE__RÉSEAU;

	/**
	 * The feature id for the '<em><b>Token</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__TOKEN = CELLULE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Arcs</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__ARCS = CELLULE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES__NOM = CELLULE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Places</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES_FEATURE_COUNT = CELLULE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Places</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLACES_OPERATION_COUNT = CELLULE_OPERATION_COUNT + 0;

	/**
	 * Returns the meta object for class '{@link fr.n7.petriNet.Reseau <em>Reseau</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Reseau</em>'.
	 * @see fr.n7.petriNet.Reseau
	 * @generated
	 */
	EClass getReseau();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.petriNet.Reseau#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.petriNet.Reseau#getNom()
	 * @see #getReseau()
	 * @generated
	 */
	EAttribute getReseau_Nom();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.petriNet.Reseau#getCellule <em>Cellule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Cellule</em>'.
	 * @see fr.n7.petriNet.Reseau#getCellule()
	 * @see #getReseau()
	 * @generated
	 */
	EReference getReseau_Cellule();

	/**
	 * Returns the meta object for class '{@link fr.n7.petriNet.Arcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Arcs</em>'.
	 * @see fr.n7.petriNet.Arcs
	 * @generated
	 */
	EClass getArcs();

	/**
	 * Returns the meta object for the attribute list '{@link fr.n7.petriNet.Arcs#getPoids <em>Poids</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Poids</em>'.
	 * @see fr.n7.petriNet.Arcs#getPoids()
	 * @see #getArcs()
	 * @generated
	 */
	EAttribute getArcs_Poids();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.petriNet.Arcs#getPlaces <em>Places</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Places</em>'.
	 * @see fr.n7.petriNet.Arcs#getPlaces()
	 * @see #getArcs()
	 * @generated
	 */
	EReference getArcs_Places();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.petriNet.Arcs#isSens <em>Sens</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Sens</em>'.
	 * @see fr.n7.petriNet.Arcs#isSens()
	 * @see #getArcs()
	 * @generated
	 */
	EAttribute getArcs_Sens();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.petriNet.Arcs#getTransitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Transitions</em>'.
	 * @see fr.n7.petriNet.Arcs#getTransitions()
	 * @see #getArcs()
	 * @generated
	 */
	EReference getArcs_Transitions();

	/**
	 * Returns the meta object for class '{@link fr.n7.petriNet.Transitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transitions</em>'.
	 * @see fr.n7.petriNet.Transitions
	 * @generated
	 */
	EClass getTransitions();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.petriNet.Transitions#getArcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Arcs</em>'.
	 * @see fr.n7.petriNet.Transitions#getArcs()
	 * @see #getTransitions()
	 * @generated
	 */
	EReference getTransitions_Arcs();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.petriNet.Transitions#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.petriNet.Transitions#getNom()
	 * @see #getTransitions()
	 * @generated
	 */
	EAttribute getTransitions_Nom();

	/**
	 * Returns the meta object for class '{@link fr.n7.petriNet.Places <em>Places</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Places</em>'.
	 * @see fr.n7.petriNet.Places
	 * @generated
	 */
	EClass getPlaces();

	/**
	 * Returns the meta object for the attribute list '{@link fr.n7.petriNet.Places#getToken <em>Token</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Token</em>'.
	 * @see fr.n7.petriNet.Places#getToken()
	 * @see #getPlaces()
	 * @generated
	 */
	EAttribute getPlaces_Token();

	/**
	 * Returns the meta object for the reference list '{@link fr.n7.petriNet.Places#getArcs <em>Arcs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Arcs</em>'.
	 * @see fr.n7.petriNet.Places#getArcs()
	 * @see #getPlaces()
	 * @generated
	 */
	EReference getPlaces_Arcs();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.petriNet.Places#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.petriNet.Places#getNom()
	 * @see #getPlaces()
	 * @generated
	 */
	EAttribute getPlaces_Nom();

	/**
	 * Returns the meta object for class '{@link fr.n7.petriNet.Cellule <em>Cellule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cellule</em>'.
	 * @see fr.n7.petriNet.Cellule
	 * @generated
	 */
	EClass getCellule();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.petriNet.Cellule#getRéseau <em>Réseau</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Réseau</em>'.
	 * @see fr.n7.petriNet.Cellule#getRéseau()
	 * @see #getCellule()
	 * @generated
	 */
	EReference getCellule_Réseau();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	PetriNetFactory getPetriNetFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link fr.n7.petriNet.impl.ReseauImpl <em>Reseau</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.petriNet.impl.ReseauImpl
		 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getReseau()
		 * @generated
		 */
		EClass RESEAU = eINSTANCE.getReseau();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESEAU__NOM = eINSTANCE.getReseau_Nom();

		/**
		 * The meta object literal for the '<em><b>Cellule</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESEAU__CELLULE = eINSTANCE.getReseau_Cellule();

		/**
		 * The meta object literal for the '{@link fr.n7.petriNet.impl.ArcsImpl <em>Arcs</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.petriNet.impl.ArcsImpl
		 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getArcs()
		 * @generated
		 */
		EClass ARCS = eINSTANCE.getArcs();

		/**
		 * The meta object literal for the '<em><b>Poids</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARCS__POIDS = eINSTANCE.getArcs_Poids();

		/**
		 * The meta object literal for the '<em><b>Places</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ARCS__PLACES = eINSTANCE.getArcs_Places();

		/**
		 * The meta object literal for the '<em><b>Sens</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARCS__SENS = eINSTANCE.getArcs_Sens();

		/**
		 * The meta object literal for the '<em><b>Transitions</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ARCS__TRANSITIONS = eINSTANCE.getArcs_Transitions();

		/**
		 * The meta object literal for the '{@link fr.n7.petriNet.impl.TransitionsImpl <em>Transitions</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.petriNet.impl.TransitionsImpl
		 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getTransitions()
		 * @generated
		 */
		EClass TRANSITIONS = eINSTANCE.getTransitions();

		/**
		 * The meta object literal for the '<em><b>Arcs</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSITIONS__ARCS = eINSTANCE.getTransitions_Arcs();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSITIONS__NOM = eINSTANCE.getTransitions_Nom();

		/**
		 * The meta object literal for the '{@link fr.n7.petriNet.impl.PlacesImpl <em>Places</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.petriNet.impl.PlacesImpl
		 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getPlaces()
		 * @generated
		 */
		EClass PLACES = eINSTANCE.getPlaces();

		/**
		 * The meta object literal for the '<em><b>Token</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PLACES__TOKEN = eINSTANCE.getPlaces_Token();

		/**
		 * The meta object literal for the '<em><b>Arcs</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PLACES__ARCS = eINSTANCE.getPlaces_Arcs();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PLACES__NOM = eINSTANCE.getPlaces_Nom();

		/**
		 * The meta object literal for the '{@link fr.n7.petriNet.impl.CelluleImpl <em>Cellule</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.petriNet.impl.CelluleImpl
		 * @see fr.n7.petriNet.impl.PetriNetPackageImpl#getCellule()
		 * @generated
		 */
		EClass CELLULE = eINSTANCE.getCellule();

		/**
		 * The meta object literal for the '<em><b>Réseau</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CELLULE__RÉSEAU = eINSTANCE.getCellule_Réseau();

	}

} //PetriNetPackage
