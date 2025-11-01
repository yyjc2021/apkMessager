package p000X;

/* renamed from: X.CyT */
/* loaded from: classes6.dex */
public final class C27606CyT {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Long A04;
    public final C273418w A05 = AbstractC22354AkF.A0B();

    public final void A00(String str) {
        Long l = this.A04;
        if (l != null) {
            AbstractC22360AkL.A1C(this.A05, str, l.longValue());
        }
    }

    public final void A01(String str, String str2, String str3) {
        Long l = this.A04;
        if (l != null) {
            AbstractC93744aC.A0O(this.A05).markPointWithEditor(l.longValue(), str).addPointData(str2, str3).markerEditingCompleted();
        }
    }
}
