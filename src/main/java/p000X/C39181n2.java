package p000X;

/* renamed from: X.1n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39181n2 implements C4IJ {
    public final /* synthetic */ C47P A00;

    public C39181n2(C47P c47p) {
        this.A00 = c47p;
    }

    @Override // p000X.C4IJ
    public void A5M(AbstractC39151mz abstractC39151mz) {
        C47P c47p = this.A00;
        C4I5 c4i5 = (C4I5) c47p._serializerFactory;
        C39131mx c39131mx = c4i5._factoryConfig;
        c47p._serializerFactory = c4i5.A0B(new C39131mx((AbstractC39151mz[]) C39201n4.A01(abstractC39151mz, c39131mx._modifiers), c39131mx._additionalSerializers, c39131mx._additionalKeySerializers));
    }

    @Override // p000X.C4IJ
    public void A5f(InterfaceC39021mQ interfaceC39021mQ) {
        C47P c47p = this.A00;
        C4HK c4hk = (C4HK) c47p._deserializationContext._factory;
        C39011mP c39011mP = c4hk._factoryConfig;
        InterfaceC39021mQ[] interfaceC39021mQArr = (InterfaceC39021mQ[]) C39201n4.A01(interfaceC39021mQ, c39011mP._additionalDeserializers);
        C4GF[] c4gfArr = c39011mP._additionalKeyDeserializers;
        c47p._deserializationContext = new C39081mW(c47p._deserializationContext, c4hk.A0L(new C39011mP(c39011mP._abstractTypeResolvers, c39011mP._modifiers, interfaceC39021mQArr, c4gfArr, c39011mP._valueInstantiators)));
    }

    @Override // p000X.C4IJ
    public void A7Y(InterfaceC39141my interfaceC39141my) {
        C47P c47p = this.A00;
        C4I5 c4i5 = (C4I5) c47p._serializerFactory;
        C39131mx c39131mx = c4i5._factoryConfig;
        c47p._serializerFactory = c4i5.A0B(new C39131mx(c39131mx._modifiers, (InterfaceC39141my[]) C39201n4.A01(interfaceC39141my, c39131mx._additionalSerializers), c39131mx._additionalKeySerializers));
    }
}
