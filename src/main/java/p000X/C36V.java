package p000X;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.36V */
/* loaded from: classes2.dex */
public final class C36V extends C4MW implements Serializable {
    public static final AtomicInteger A00 = new AtomicInteger(1);
    public static final long serialVersionUID = 1;
    public final boolean _hasExplicitName;
    public final String _name;
    public final C39171n1 _version;
    public C51885PKo _serializers = null;
    public PJT _deserializers = null;
    public C51885PKo _keySerializers = null;
    public C72433Uj _keyDeserializers = null;
    public C4R2 _abstractTypes = null;
    public C4X6 _valueInstantiators = null;
    public AbstractC39031mR _deserializerModifier = null;
    public AbstractC39151mz _serializerModifier = null;
    public HashMap _mixins = null;
    public LinkedHashSet _subtypes = null;
    public C72653Vp _namingStrategy = null;

    public C36V() {
        Class<?> cls = getClass();
        this._name = cls == C36V.class ? AbstractC10760Rg.A0V("SimpleModule-", A00.getAndIncrement()) : cls.getName();
        this._version = C39171n1.A00;
        this._hasExplicitName = false;
    }

    @Override // p000X.C4MW
    public C39171n1 A00() {
        return this._version;
    }

    @Override // p000X.C4MW
    public String A01() {
        Class<?> cls;
        return (this._hasExplicitName || (cls = getClass()) == C36V.class) ? this._name : cls.getName();
    }

    @Override // p000X.C4MW
    public String A02() {
        return this._name;
    }

    @Override // p000X.C4MW
    public void A03(C4IJ c4ij) {
        C51885PKo c51885PKo = this._serializers;
        if (c51885PKo != null) {
            c4ij.A7Y(c51885PKo);
        }
        PJT pjt = this._deserializers;
        if (pjt != null) {
            c4ij.A5f(pjt);
        }
        C51885PKo c51885PKo2 = this._keySerializers;
        if (c51885PKo2 != null) {
            C47P c47p = ((C39181n2) c4ij).A00;
            C4I5 c4i5 = (C4I5) c47p._serializerFactory;
            C39131mx c39131mx = c4i5._factoryConfig;
            c47p._serializerFactory = c4i5.A0B(new C39131mx(c39131mx._modifiers, c39131mx._additionalSerializers, (InterfaceC39141my[]) C39201n4.A01(c51885PKo2, c39131mx._additionalKeySerializers)));
        }
        C72433Uj c72433Uj = this._keyDeserializers;
        if (c72433Uj != null) {
            C47P c47p2 = ((C39181n2) c4ij).A00;
            C4HK c4hk = (C4HK) c47p2._deserializationContext._factory;
            C39011mP c39011mP = c4hk._factoryConfig;
            C4GF[] c4gfArr = (C4GF[]) C39201n4.A01(c72433Uj, c39011mP._additionalKeyDeserializers);
            c47p2._deserializationContext = new C39081mW(c47p2._deserializationContext, c4hk.A0L(new C39011mP(c39011mP._abstractTypeResolvers, c39011mP._modifiers, c39011mP._additionalDeserializers, c4gfArr, c39011mP._valueInstantiators)));
        }
        C4R2 c4r2 = this._abstractTypes;
        if (c4r2 != null) {
            C47P c47p3 = ((C39181n2) c4ij).A00;
            C4HK c4hk2 = (C4HK) c47p3._deserializationContext._factory;
            C39011mP c39011mP2 = c4hk2._factoryConfig;
            c47p3._deserializationContext = new C39081mW(c47p3._deserializationContext, c4hk2.A0L(new C39011mP((AbstractC39041mS[]) C39201n4.A01(c4r2, c39011mP2._abstractTypeResolvers), c39011mP2._modifiers, c39011mP2._additionalDeserializers, c39011mP2._additionalKeyDeserializers, c39011mP2._valueInstantiators)));
        }
        C4X6 c4x6 = this._valueInstantiators;
        if (c4x6 != null) {
            C47P c47p4 = ((C39181n2) c4ij).A00;
            C4HK c4hk3 = (C4HK) c47p4._deserializationContext._factory;
            C39011mP c39011mP3 = c4hk3._factoryConfig;
            InterfaceC39051mT[] interfaceC39051mTArr = (InterfaceC39051mT[]) C39201n4.A01(c4x6, c39011mP3._valueInstantiators);
            c47p4._deserializationContext = new C39081mW(c47p4._deserializationContext, c4hk3.A0L(new C39011mP(c39011mP3._abstractTypeResolvers, c39011mP3._modifiers, c39011mP3._additionalDeserializers, c39011mP3._additionalKeyDeserializers, interfaceC39051mTArr)));
        }
        AbstractC39151mz abstractC39151mz = this._serializerModifier;
        if (abstractC39151mz != null) {
            c4ij.A5M(abstractC39151mz);
        }
        LinkedHashSet linkedHashSet = this._subtypes;
        if (linkedHashSet != null && linkedHashSet.size() > 0) {
            LinkedHashSet linkedHashSet2 = this._subtypes;
            C72683Vu[] c72683VuArr = (C72683Vu[]) linkedHashSet2.toArray(new C72683Vu[linkedHashSet2.size()]);
            C38621lj c38621lj = (C38621lj) ((C39181n2) c4ij).A00._subtypeResolver;
            if (c38621lj._registeredSubtypes == null) {
                c38621lj._registeredSubtypes = new LinkedHashSet();
            }
            for (C72683Vu c72683Vu : c72683VuArr) {
                c38621lj._registeredSubtypes.add(c72683Vu);
            }
        }
        C72653Vp c72653Vp = this._namingStrategy;
        if (c72653Vp != null) {
            C47P c47p5 = ((C39181n2) c4ij).A00;
            c47p5._serializationConfig = (C38791m0) c47p5._serializationConfig.A0B(c72653Vp);
            c47p5._deserializationConfig = (C38921mD) c47p5._deserializationConfig.A0B(c72653Vp);
        }
        HashMap map = this._mixins;
        if (map != null) {
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                Class cls = (Class) entryA13.getKey();
                Object value = entryA13.getValue();
                C38641ll c38641ll = ((C39181n2) c4ij).A00._mixIns;
                Map mapA0w = c38641ll._localMixIns;
                if (mapA0w == null) {
                    mapA0w = AnonymousClass001.A0w();
                    c38641ll._localMixIns = mapA0w;
                }
                mapA0w.put(new RKO(cls), value);
            }
        }
    }
}
