package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.Di7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28870Di7 implements Runnable {
    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentUnfocused$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C6Xc A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ C8X8[] A04;

    @NeverInline
    public RunnableC28870Di7(C6Xc c6Xc, String str, String str2, C8X8[] c8x8Arr, long j) {
        this.A04 = c8x8Arr;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = j;
        this.A01 = c6Xc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8X8[] c8x8Arr = this.A04;
        String str = this.A03;
        String str2 = this.A02;
        long j = this.A00;
        C6Xc c6Xc = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int length = c8x8Arr.length;
        for (int i = 0; i < length; i++) {
        }
        c6Xc.A05(new C28042DJn(CKK.A07, str, str2, C17700kr.A00, (CS7[]) arrayListA0t.toArray(new CS7[0]), 100, j));
    }
}
