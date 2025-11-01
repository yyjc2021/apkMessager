package p000X;

import android.content.Context;

/* renamed from: X.DUi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28314DUi implements InterfaceC89214Ea {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;

    public C28314DUi(C118825ig c118825ig, HTZ htz) {
        this.A00 = c118825ig;
        this.A01 = htz;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return obj3 != obj4;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        AH6 ah6;
        C131276Fw c131276Fw;
        C167227rv c167227rvA08;
        C167327sI c167327sIA04;
        CFT cft = ((C26094CRn) AbstractC22353AkE.A0s(this.A01, this.A00)).A00;
        if (cft == null || (ah6 = cft.A03) == null) {
            return;
        }
        C0M4 c0m4 = cft.A01;
        if (c0m4 != null && (c131276Fw = (C131276Fw) c0m4.get()) != null && (c167227rvA08 = c131276Fw.A08(cft.A02)) != null && (c167327sIA04 = c167227rvA08.A04()) != null) {
            c167327sIA04.A1S.remove(ah6);
        }
        cft.A03 = null;
    }
}
