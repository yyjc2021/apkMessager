package p000X;

import android.content.Context;

/* renamed from: X.AEv */
/* loaded from: classes5.dex */
public final class C21266AEv implements InterfaceC22254Aia {
    @Override // p000X.InterfaceC22254Aia
    public String AXo(Context context) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("_world_tracker:");
        sbA0k.append(Bci());
        sbA0k.append("_real_scale_estimation:");
        sbA0k.append(BaQ(context));
        sbA0k.append("_scene_depth:");
        sbA0k.append(Baw(context));
        sbA0k.append("_segmentation:");
        sbA0k.append(Bb6());
        AbstractC165647oU.A1K(sbA0k, "_hair_segmentation:");
        sbA0k.append("_hand_tracking:");
        sbA0k.append(BY2());
        AbstractC165647oU.A1K(sbA0k, "_xray_supported");
        return sbA0k.toString();
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BVi() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36313905538539463L);
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BWS() {
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313905538080704L)) {
            return false;
        }
        C91B c91b = C91B.A06;
        C91B.A00(c91b);
        return c91b.A02;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BWr() {
        return false;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BXx() {
        return false;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BXy() {
        return false;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BXz() {
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313905538146241L)) {
            return false;
        }
        C91B c91b = C91B.A06;
        C91B.A00(c91b);
        return c91b.A02;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BY2() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36313905538211778L);
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BZP() {
        return false;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BZR() {
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313905538473926L)) {
            return false;
        }
        C91B c91b = C91B.A06;
        C91B.A00(c91b);
        return c91b.A02;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BaQ(Context context) {
        if (context != null) {
            C8CY.A00.A00(context);
        }
        boolean zA00 = C209709yR.A00(context);
        C1BN.A0A();
        return zA00 && C18N.A1X(C1CO.A08(), 36312466724033747L);
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean Baw(Context context) {
        boolean zA00 = C209709yR.A00(context);
        C1BN.A0A();
        return zA00 && C18N.A1X(C1CO.A08(), 36313905538605000L);
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean Bb6() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36313905538277315L);
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BcZ() {
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313905538408389L)) {
            return false;
        }
        C91B c91b = C91B.A05;
        C91B.A00(c91b);
        if (c91b.A01 >= 8) {
            return true;
        }
        C91B c91b2 = C91B.A06;
        C91B.A00(c91b2);
        return c91b2.A01 >= 8;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean Bci() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36313905538342852L);
    }
}
