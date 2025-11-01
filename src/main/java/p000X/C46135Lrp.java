package p000X;

/* renamed from: X.Lrp */
/* loaded from: classes9.dex */
public final class C46135Lrp extends C41681s6 {
    public int A00;
    public AbstractC49534NqB A01;
    public O0T A02;

    @Override // p000X.C41681s6
    public void A0R(C52122Sr c52122Sr) {
        O0T o0t = this.A02;
        if (o0t != null) {
            synchronized (o0t.A09) {
                o0t.A0C.add(c52122Sr);
            }
        }
    }

    @Override // p000X.C41681s6
    public void A0S(C52122Sr c52122Sr, String str) {
        O0T o0t = this.A02;
        if (o0t != null) {
            synchronized (o0t.A09) {
                o0t.A0C.add(c52122Sr);
                o0t.A0F.set(true);
            }
            if (AbstractC44812L6r.A1Y(o0t.A0D)) {
                o0t.A08.Chr(o0t.A0B, "SurfaceManager_updateState");
            }
        }
    }

    @Override // p000X.C41681s6
    public void A0T(C52122Sr c52122Sr, String str) {
        A0S(c52122Sr, str);
    }
}
