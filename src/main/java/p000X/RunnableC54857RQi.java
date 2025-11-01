package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.RQi */
/* loaded from: classes10.dex */
public final class RunnableC54857RQi implements Runnable {
    public static final String __redex_internal_original_name = "ThreadEmbodimentScrollListener$onScrolled$1";
    public final /* synthetic */ RecyclerView A00;
    public final /* synthetic */ C51542Ov8 A01;

    public RunnableC54857RQi(RecyclerView recyclerView, C51542Ov8 c51542Ov8) {
        this.A01 = c51542Ov8;
        this.A00 = recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0022  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C51542Ov8 c51542Ov8 = this.A01;
        boolean z2 = !this.A00.canScrollVertically(-1);
        if (c51542Ov8.A02 != z2) {
            c51542Ov8.A02 = z2;
            C53898QiE c53898QiE = (C53898QiE) c51542Ov8.A01.getValue();
            c53898QiE.A04 = z2;
            if (!c53898QiE.A02) {
                z = z2;
            }
            C53898QiE.A01(c53898QiE, z);
        }
    }
}
