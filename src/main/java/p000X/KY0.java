package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class KY0 implements Runnable {
    public static final String __redex_internal_original_name = "NTDelayActionController$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC41993JtO A01;
    public final /* synthetic */ C40787JSh A02;
    public final /* synthetic */ WeakReference A03;

    public KY0(AbstractC41993JtO abstractC41993JtO, C40787JSh c40787JSh, WeakReference weakReference, int i) {
        this.A02 = c40787JSh;
        this.A03 = weakReference;
        this.A00 = i;
        this.A01 = abstractC41993JtO;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118825ig c118825ig = (C118825ig) this.A03.get();
        if (c118825ig == null) {
            this.A02.A03.removeCallbacks(null);
            return;
        }
        try {
            int i = this.A00;
            C40787JSh c40787JSh = this.A02;
            if (i < c40787JSh.A00 || c40787JSh.A02) {
                return;
            }
            this.A01.A06();
        } catch (Exception e) {
            AbstractC41934Js0.A00(c118825ig, e);
        }
    }
}
