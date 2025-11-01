package p000X;

/* renamed from: X.2Rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51932Rw extends C49U {
    public void A01(float f) {
        A04(new C51962Rz(f));
    }

    public void A02(float f) {
        A05(new C51962Rz(f));
    }

    public void A03(AnonymousClass488 anonymousClass488) {
        A00();
        this.A01 = new C51952Ry(C0RG.A01, anonymousClass488);
    }

    public void A04(InterfaceC89614Fy interfaceC89614Fy) {
        C51952Ry c51952Ry = this.A01;
        if (c51952Ry == null || c51952Ry.A00 != C0RG.A01) {
            throw AnonymousClass001.A0T("Must specify a single property using #animate() before specifying an appearFrom value!");
        }
        this.A03 = interfaceC89614Fy;
    }

    public void A05(InterfaceC89614Fy interfaceC89614Fy) {
        C51952Ry c51952Ry = this.A01;
        if (c51952Ry == null || c51952Ry.A00 != C0RG.A01) {
            throw AnonymousClass001.A0T("Must specify a single property using #animate() before specifying an disappearTo value!");
        }
        this.A04 = interfaceC89614Fy;
    }

    public void A06(AnonymousClass488... anonymousClass488Arr) {
        A00();
        this.A01 = new C51952Ry(C0RG.A00, anonymousClass488Arr);
    }
}
