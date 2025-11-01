package p000X;

import android.util.SparseArray;

/* renamed from: X.HdQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36796HdQ implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$10";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C96114ek A02;
    public final /* synthetic */ String A03;

    public RunnableC36796HdQ(C96114ek c96114ek, String str, int i, long j) {
        this.A02 = c96114ek;
        this.A00 = i;
        this.A03 = str;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        C96114ek c96114ek = this.A02;
        SparseArray sparseArray = c96114ek.A03;
        int i = this.A00;
        if (sparseArray.get(i) != null) {
            C96114ek.A03(c96114ek, this.A03, i, this.A01);
        }
    }
}
