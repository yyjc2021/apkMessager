package p000X;

import android.util.ArrayMap;

/* renamed from: X.OFz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50191OFz implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$enqueueMarkerPoint$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ ArrayMap A01;
    public final /* synthetic */ C139446fu A02;
    public final /* synthetic */ Pf2 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public RunnableC50191OFz(ArrayMap arrayMap, C139446fu c139446fu, Pf2 pf2, String str, String str2, String str3, long j) {
        this.A02 = c139446fu;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A03 = pf2;
        this.A01 = arrayMap;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139446fu c139446fu = this.A02;
        String str = this.A06;
        String str2 = this.A05;
        String str3 = this.A04;
        Pf2 pf2 = this.A03;
        ArrayMap arrayMap = this.A01;
        C139446fu.A01(c139446fu, pf2, str, str2, str3, this.A00);
        AbstractC157597aI.A01(arrayMap, c139446fu.A01, AbstractC157597aI.A00(str, str2));
    }
}
