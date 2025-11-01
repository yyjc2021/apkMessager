package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2RY */
/* loaded from: classes2.dex */
public final class C2RY implements C4BP {
    public C4BP A00;

    private final Object A00(Function1 function1) {
        C4BP c4bp = this.A00;
        if (c4bp != null) {
            return function1.invoke(c4bp);
        }
        throw AnonymousClass001.A0P("Delegate StateUpdater not set");
    }

    @Override // p000X.C4BP
    public AbstractC64162vT A99(AbstractC64162vT abstractC64162vT, String str, boolean z) {
        C24750yX.A0G(abstractC64162vT, 1);
        return (AbstractC64162vT) A00(new C62022rW(abstractC64162vT, str, 0, z));
    }

    @Override // p000X.C4BP
    public boolean ADg(C2JH c2jh, Object obj, boolean z) {
        C24750yX.A0G(c2jh, 0);
        return ((Boolean) A00(new C61912rL(0, c2jh, obj, z))).booleanValue();
    }

    @Override // p000X.C4BP
    public boolean ADh(C2JH c2jh, Function1 function1, boolean z) {
        C24750yX.A0G(function1, 0);
        C24750yX.A0G(c2jh, 1);
        return ((Boolean) A00(new C61912rL(1, c2jh, function1, z))).booleanValue();
    }

    @Override // p000X.C4BP
    public Object AdD(Object obj, String str, int i, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(obj, 2);
        return A00(new C2Rc(obj, str, i, z));
    }

    @Override // p000X.C4BP
    public C52052Sj An1(C57162hE c57162hE, int i) {
        C24750yX.A0G(c57162hE, 0);
        return (C52052Sj) A00(new C22691Apr(i, 4, c57162hE));
    }

    @Override // p000X.C4BP
    public C52052Sj An2(String str) {
        C24750yX.A0G(str, 0);
        return (C52052Sj) A00(new C22373AkZ(str, 11));
    }

    @Override // p000X.C4BP
    public boolean BXe() {
        return ((Boolean) A00(C51882Rr.A00)).booleanValue();
    }

    @Override // p000X.C4BP
    public void Ck0(Object obj, Object obj2, String str, int i, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(obj, 2);
        A00(new C51782Rd(obj, obj2, str, i, z));
    }

    @Override // p000X.C4BP
    public void CpO(String str, boolean z) {
        C24750yX.A0G(str, 0);
        A00(new C74943cE(str, z));
    }

    @Override // p000X.C4BP
    public void Cz5(boolean z) {
        A00(new C51892Rs(z));
    }

    @Override // p000X.C4BP
    public void DIA(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        C24750yX.A0G(c2jh, 0);
        C24750yX.A0G(interfaceC76693fn, 1);
        A00(new C5UE(interfaceC76693fn, c2jh, str, z));
    }

    @Override // p000X.C4BP
    public void DIB(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        A00(new C29730DxN(c2jh, interfaceC76693fn, str, C24750yX.A0U(c2jh, interfaceC76693fn) ? 1 : 0, z));
    }

    @Override // p000X.C4BP
    public void DJH(C52122Sr c52122Sr, String str, String str2, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(c52122Sr, 1);
        A00(new C64772wa(c52122Sr, str, str2, z));
    }

    @Override // p000X.C4BP
    public void DJI(C52122Sr c52122Sr, String str, boolean z) {
        C24750yX.A0G(c52122Sr, 1);
        A00(new C62022rW(c52122Sr, str, 1, z));
    }

    @Override // p000X.C4BP
    public void DJJ(C52122Sr c52122Sr, String str, String str2, boolean z) {
        C24750yX.A0I(str, c52122Sr);
        A00(new C74953cF(c52122Sr, str, str2, z));
    }
}
