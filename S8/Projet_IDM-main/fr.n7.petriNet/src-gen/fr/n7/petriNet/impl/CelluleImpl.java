/**
 */
package fr.n7.petriNet.impl;

import fr.n7.petriNet.Cellule;
import fr.n7.petriNet.PetriNetPackage;
import fr.n7.petriNet.Reseau;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Cellule</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.petriNet.impl.CelluleImpl#getRéseau <em>Réseau</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class CelluleImpl extends MinimalEObjectImpl.Container implements Cellule {
	/**
	 * The cached value of the '{@link #getRéseau() <em>Réseau</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRéseau()
	 * @generated
	 * @ordered
	 */
	protected Reseau réseau;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CelluleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PetriNetPackage.Literals.CELLULE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Reseau getRéseau() {
		if (réseau != null && réseau.eIsProxy()) {
			InternalEObject oldRéseau = (InternalEObject) réseau;
			réseau = (Reseau) eResolveProxy(oldRéseau);
			if (réseau != oldRéseau) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PetriNetPackage.CELLULE__RÉSEAU,
							oldRéseau, réseau));
			}
		}
		return réseau;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Reseau basicGetRéseau() {
		return réseau;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRéseau(Reseau newRéseau) {
		Reseau oldRéseau = réseau;
		réseau = newRéseau;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PetriNetPackage.CELLULE__RÉSEAU, oldRéseau, réseau));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case PetriNetPackage.CELLULE__RÉSEAU:
			if (resolve)
				return getRéseau();
			return basicGetRéseau();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case PetriNetPackage.CELLULE__RÉSEAU:
			setRéseau((Reseau) newValue);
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
		case PetriNetPackage.CELLULE__RÉSEAU:
			setRéseau((Reseau) null);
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
		case PetriNetPackage.CELLULE__RÉSEAU:
			return réseau != null;
		}
		return super.eIsSet(featureID);
	}

} //CelluleImpl
