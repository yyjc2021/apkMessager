package p000X;

/* renamed from: X.0Iy, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Iy extends C0Kd {
    public C0Ix A00 = new C0Ix(true);

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0Ix(true);
    }

    public static C14810eD A00(C0Iy c0Iy, String str) {
        C0Ix c0Ix = c0Iy.A00;
        C14810eD c14810eD = (C14810eD) c0Ix.tagLocationDetails.get(str);
        if (c14810eD != null) {
            return c14810eD;
        }
        C14810eD c14810eD2 = new C14810eD();
        c0Ix.tagLocationDetails.put(str, c14810eD2);
        return c14810eD2;
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0Ix c0Ix = (C0Ix) abstractC14600ds;
        synchronized (this) {
            c0Ix.A0A(this.A00);
        }
        return true;
    }
}
