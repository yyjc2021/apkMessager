package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.Asd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22845Asd implements InterfaceC89214Ea {
    public final C118825ig A00;
    public final AbstractC22836AsU A01;

    public C22845Asd(C118825ig c118825ig, AbstractC22836AsU abstractC22836AsU) {
        this.A01 = abstractC22836AsU;
        this.A00 = c118825ig;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        return this.A01.A0P((View) obj, this.A00, (HTZ) obj2);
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
        this.A01.A0R((View) obj, this.A00, (HTZ) obj2);
    }
}
