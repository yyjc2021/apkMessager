package p000X;

/* renamed from: X.6Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133456Ow {
    public final C6M3 A00;
    public final int[] A01;

    public C133456Ow(C6M3 c6m3, int... iArr) {
        if (iArr.length == 0) {
            AbstractC116545dq.A05("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.A00 = c6m3;
        this.A01 = iArr;
    }
}
