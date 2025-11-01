package p000X;

import android.util.ArrayMap;

/* loaded from: classes9.dex */
public final class OFB implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$enqueueAnnotation$1";
    public final /* synthetic */ ArrayMap A00;
    public final /* synthetic */ C139446fu A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OFB(ArrayMap arrayMap, C139446fu c139446fu, String str, String str2) {
        this.A01 = c139446fu;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = arrayMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139446fu c139446fu = this.A01;
        String str = this.A03;
        String str2 = this.A02;
        AbstractC157597aI.A01(this.A00, c139446fu.A01, AbstractC157597aI.A00(str, str2));
    }
}
