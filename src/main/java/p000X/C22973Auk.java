package p000X;

import android.content.Context;
import com.facebook.orca.R;

/* renamed from: X.Auk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22973Auk implements InterfaceC89214Ea {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ InterfaceC44543KyP A03;

    public C22973Auk(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A00 = c118825ig;
        this.A02 = interfaceC44543KyP;
        this.A01 = htz;
        this.A03 = interfaceC44543KyP2;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        C118825ig c118825ig = this.A00;
        EBX ebx = (EBX) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0259);
        if (ebx == null) {
            return null;
        }
        ebx.D1i(new N04(c118825ig, this.A01, this.A02, this.A03));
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
        return false;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        EBX ebx = (EBX) this.A00.A01.get(R.id._name_removed__res_0x7f0b0259);
        if (ebx != null) {
            ebx.D1i(null);
        }
    }
}
