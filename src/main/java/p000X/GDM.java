package p000X;

/* loaded from: classes7.dex */
public final class GDM {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final C273418w A00 = C273518x.A00(100970);

    public final void A00(String str) {
        C273418w.A0C(this.A01).markerEnd(481247024, C18P.A06(str), (short) 2);
    }

    public final void A01(String str) {
        C273418w.A0C(this.A01).markerPoint(481247024, C18P.A06(str), "media_transcode_start");
    }

    public final void A02(String str, String str2) {
        int iA06 = C18P.A06(str2);
        C0M4 c0m4 = this.A01.A00;
        C18N.A0W(c0m4).markerPoint(481247024, iA06, "error", str);
        C18N.A0W(c0m4).markerEnd(481247024, iA06, (short) 3);
    }
}
