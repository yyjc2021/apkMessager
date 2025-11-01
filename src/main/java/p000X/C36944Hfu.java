package p000X;

import android.view.View;
import java.util.List;

/* renamed from: X.Hfu */
/* loaded from: classes8.dex */
public final class C36944Hfu implements InterfaceC44565Kyl {

    /* renamed from: $t */
    public final int f2188$t;
    public final Object A00;

    public C36944Hfu(Object obj, int i) {
        this.f2188$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44565Kyl
    public void C2r(C0VV c0vv) {
        if (this.f2188$t == 0) {
            LEH leh = ((LEK) this.A00).A0A;
            if (leh.A0H) {
                leh.A0H = false;
            }
        }
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CLg(C0VV c0vv) {
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CMu(C0A1 c0a1, List list) {
        switch (this.f2188$t) {
            case 0:
                break;
            case 1:
                C24750yX.A0G(c0a1, 0);
                ((C2JG) this.A00).A04(Boolean.valueOf(AnonymousClass001.A1O(AbstractC36435HSq.A0o(c0a1, 8).A00)));
                break;
            case 2:
            default:
                C24750yX.A0G(c0a1, 0);
                C08290Eo c08290Eo = c0a1.A00;
                C0PO c0poA0C = c08290Eo.A0C(7);
                C24750yX.A0C(c0poA0C);
                ((View) this.A00).setPadding(0, c0poA0C.A03, 0, c08290Eo.A0J(8) ? 0 : c0poA0C.A00);
                break;
            case 3:
                C24750yX.A0G(c0a1, 0);
                C0PO c0poA0o = AbstractC36435HSq.A0o(c0a1, 7);
                C24750yX.A0C(c0poA0o);
                ((View) this.A00).setPadding(0, c0poA0o.A03, 0, c0poA0o.A00);
                break;
        }
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CVm(C0VM c0vm, C0VV c0vv) {
        LEK lek;
        C36809Hdd c36809Hdd;
        if (this.f2188$t == 0 && (c36809Hdd = (lek = (LEK) this.A00).A0B) != null && c36809Hdd.A01 == C0RG.A00) {
            lek.A0A.A0H = true;
        }
    }
}
