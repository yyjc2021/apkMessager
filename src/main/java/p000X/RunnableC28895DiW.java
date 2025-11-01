package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.DiW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28895DiW implements Runnable {
    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentVisible$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C6Xc A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ C8X8[] A05;

    @NeverInline
    public RunnableC28895DiW(C6Xc c6Xc, String str, String str2, List list, C8X8[] c8x8Arr, long j) {
        this.A05 = c8x8Arr;
        this.A04 = list;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = j;
        this.A01 = c6Xc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8X8[] c8x8Arr = this.A05;
        List list = this.A04;
        String str = this.A03;
        String str2 = this.A02;
        long j = this.A00;
        C6Xc c6Xc = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (C8X8 c8x8 : c8x8Arr) {
            arrayListA0t.add(C8X8.A00(c8x8));
        }
        CS7[] cs7Arr = (CS7[]) arrayListA0t.toArray(new CS7[0]);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("visibleData");
        }
        c6Xc.A05(new C28042DJn(CKK.A04, str, str2, AbstractC12100Xa.A0g(arrayListA0t2), cs7Arr, 0, j));
    }
}
