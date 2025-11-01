package p000X;

import android.content.Context;

/* renamed from: X.AEw */
/* loaded from: classes5.dex */
public final class C21267AEw implements InterfaceC22254Aia {
    public final C273418w A00 = C18N.A0L();

    @Override // p000X.InterfaceC22254Aia
    public String AXo(Context context) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("_world_tracker:");
        sbA0k.append(true);
        sbA0k.append("_segmentation:");
        sbA0k.append(true);
        AbstractC165647oU.A1K(sbA0k, "_hair_segmentation:");
        sbA0k.append("_hand_tracking:");
        sbA0k.append(true);
        return sbA0k.toString();
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BVi() {
        return false;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BWS() {
        C91B c91b = C91B.A06;
        C91B.A00(c91b);
        return c91b.A02;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BWr() {
        return C18N.A1W(C273418w.A0B(this.A00), C8EW.A01);
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BXx() {
        return true;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BXy() {
        return false;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BXz() {
        C91B c91b = C91B.A06;
        C91B.A00(c91b);
        return c91b.A02;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BY2() {
        return true;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BZP() {
        return true;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BZR() {
        C91B c91b = C91B.A06;
        C91B.A00(c91b);
        return c91b.A02;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BaQ(Context context) {
        return true;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean Baw(Context context) {
        return false;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean Bb6() {
        return true;
    }

    @Override // p000X.InterfaceC22254Aia
    public boolean BcZ() {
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
        return true;
    }
}
