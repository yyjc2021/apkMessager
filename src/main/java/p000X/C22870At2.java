package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.At2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22870At2 implements InterfaceC89214Ea {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ InterfaceC50568OZd A01;

    public C22870At2(C118825ig c118825ig, InterfaceC50568OZd interfaceC50568OZd) {
        this.A00 = c118825ig;
        this.A01 = interfaceC50568OZd;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        if (obj3 != null) {
            C36667HbG c36667HbG = (C36667HbG) obj3;
            View viewArK = this.A01.ArK();
            if (viewArK == null) {
                C24750yX.A0K(viewArK, "null cannot be cast to non-null type com.facebook.rendercore.RenderTreeHostView");
                throw C0RU.createAndThrow();
            }
            ((AbstractC36581HZq) viewArK).D40(c36667HbG.A01);
        }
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
        HTZ htz = (HTZ) obj;
        HTZ htz2 = (HTZ) obj2;
        C24750yX.A0G(htz, 0);
        C24750yX.A0G(htz2, 1);
        if (HYL.A0A(this.A00)) {
            if (obj3 != null) {
                return true;
            }
        } else if (htz.B0l(40) != htz2.B0l(40)) {
            return true;
        }
        return false;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
    }
}
