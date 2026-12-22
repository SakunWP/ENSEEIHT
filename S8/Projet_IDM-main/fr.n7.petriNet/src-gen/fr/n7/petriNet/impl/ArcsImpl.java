/**
 */
package fr.n7.petriNet.impl;

import fr.n7.petriNet.Arcs;
import fr.n7.petriNet.PetriNetPackage;
import fr.n7.petriNet.Places;
import fr.n7.petriNet.Transitions;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EDataTypeUniqueEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Arcs</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.petriNet.impl.ArcsImpl#getPoids <em>Poids</em>}</li>
 *   <li>{@link fr.n7.petriNet.impl.ArcsImpl#getPlaces <em>Places</em>}</li>
 *   <li>{@link fr.n7.petriNet.impl.ArcsImpl#isSens <em>Sens</em>}</li>
 *   <li>{@link fr.n7.petriNet.impl.ArcsImpl#getTransitions <em>Transitions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ArcsImpl extends MinimalEObjectImpl.Container implements Arcs {
	/**
	 * The cached value of the '{@link #getPoids() <em>Poids</em>}' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoids()
	 * @generated
	 * @ordered
	 */
	protected EList<Integer> poids;

	/**
	 * The cached value of the '{@link #getPlaces() <em>Places</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPlaces()
	 * @generated
	 * @ordered
	 */
	protected Places places;

	/**
	 * The default value of the '{@link #isSens() <em>Sens</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSens()
	 * @generated
	 * @ordered
	 */
	protected static final boolean SENS_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isSens() <em>Sens</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSens()
	 * @generated
	 * @ordered
	 */
	protected boolean sens = SENS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getTransitions() <em>Transitions</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransitions()
	 * @generated
	 * @ordered
	 */
	protected Transitions transitions;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ArcsImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PetriNetPackage.Literals.ARCS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Integer> getPoids() {
		if (poids == null) {
			poids = new EDataTypeUniqueEList<Integer>(Integer.class, this, PetriNetPackage.ARCS__POIDS);
		}
		return poids;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Places getPlaces() {
		if (places != null && places.eIsProxy()) {
			InternalEObject oldPlaces = (InternalEObject) places;
			places = (Places) eResolveProxy(oldPlaces);
			if (places != oldPlaces) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PetriNetPackage.ARCS__PLACES, oldPlaces,
							places));
			}
		}
		return places;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Places basicGetPlaces() {
		return places;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPlaces(Places newPlaces) {
		Places oldPlaces = places;
		places = newPlaces;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__PLACES, oldPlaces, places));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isSens() {
		return sens;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSens(boolean newSens) {
		boolean oldSens = sens;
		sens = newSens;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__SENS, oldSens, sens));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Transitions getTransitions() {
		if (transitions != null && transitions.eIsProxy()) {
			InternalEObject oldTransitions = (InternalEObject) transitions;
			transitions = (Transitions) eResolveProxy(oldTransitions);
			if (transitions != oldTransitions) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PetriNetPackage.ARCS__TRANSITIONS,
							oldTransitions, transitions));
			}
		}
		return transitions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Transitions basicGetTransitions() {
		return transitions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTransitions(Transitions newTransitions) {
		Transitions oldTransitions = transitions;
		transitions = newTransitions;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.ARCS__TRANSITIONS, oldTransitions,
					transitions));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case PetriNetPackage.ARCS__POIDS:
			return getPoids();
		case PetriNetPackage.ARCS__PLACES:
			if (resolve)
				return getPlaces();
			return basicGetPlaces();
		case PetriNetPackage.ARCS__SENS:
			return isSens();
		case PetriNetPackage.ARCS__TRANSITIONS:
			if (resolve)
				return getTransitions();
			return basicGetTransitions();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case PetriNetPackage.ARCS__POIDS:
			getPoids().clear();
			getPoids().addAll((Collection<? extends Integer>) newValue);
			return;
		case PetriNetPackage.ARCS__PLACES:
			setPlaces((Places) newValue);
			return;
		case PetriNetPackage.ARCS__SENS:
			setSens((Boolean) newValue);
			return;
		case PetriNetPackage.ARCS__TRANSITIONS:
			setTransitions((Transitions) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case PetriNetPackage.ARCS__POIDS:
			getPoids().clear();
			return;
		case PetriNetPackage.ARCS__PLACES:
			setPlaces((Places) null);
			return;
		case PetriNetPackage.ARCS__SENS:
			setSens(SENS_EDEFAULT);
			return;
		case PetriNetPackage.ARCS__TRANSITIONS:
			setTransitions((Transitions) null);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case PetriNetPackage.ARCS__POIDS:
			return poids != null && !poids.isEmpty();
		case PetriNetPackage.ARCS__PLACES:
			return places != null;
		case PetriNetPackage.ARCS__SENS:
			return sens != SENS_EDEFAULT;
		case PetriNetPackage.ARCS__TRANSITIONS:
			return transitions != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (Poids: ");
		result.append(poids);
		result.append(", sens: ");
		result.append(sens);
		result.append(')');
		return result.toString();
	}

} //ArcsImpl
