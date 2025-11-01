package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.DiV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28894DiV implements Runnable {
    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentFocused$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C6Xc A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ C8X8[] A05;

    @NeverInline
    public RunnableC28894DiV(C6Xc c6Xc, String str, String str2, List list, C8X8[] c8x8Arr, long j) {
        this.A04 = list;
        this.A05 = c8x8Arr;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = j;
        this.A01 = c6Xc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.A04;
        C8X8[] c8x8Arr = this.A05;
        String str = this.A03;
        String str2 = this.A02;
        long j = this.A00;
        C6Xc c6Xc = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("vpvStartData");
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA0t);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (int i = 0; i < c8x8Arr.length; i++) {
        }
        c6Xc.A05(new C28042DJn(CKK.A04, str, str2, arrayListA0g, (CS7[]) arrayListA0t2.toArray(new CS7[0]), 100, j));
    }
}
