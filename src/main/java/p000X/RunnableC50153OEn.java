package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.OEn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50153OEn implements Runnable {
    public static final String __redex_internal_original_name = "MessageEffectAnimationHandler$onMessageListChangedInner$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C134766Ty A01;
    public final /* synthetic */ C181488gO A02;
    public final /* synthetic */ EnumC171507zT A03;

    @NeverInline
    public RunnableC50153OEn(C134766Ty c134766Ty, C181488gO c181488gO, EnumC171507zT enumC171507zT, int i) {
        this.A01 = c134766Ty;
        this.A02 = c181488gO;
        this.A00 = i;
        this.A03 = enumC171507zT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayoutManager linearLayoutManager;
        C134766Ty c134766Ty = this.A01;
        C181488gO c181488gO = this.A02;
        int i = this.A00;
        EnumC171507zT enumC171507zT = this.A03;
        synchronized (c134766Ty) {
            if (c134766Ty.A0H.isVisible()) {
                if (enumC171507zT == EnumC171507zT.A05) {
                    RecyclerView recyclerView = (RecyclerView) c134766Ty.A02.get();
                    if (recyclerView != null) {
                        AbstractC882949k abstractC882949k = recyclerView.A0K;
                        if ((abstractC882949k instanceof LinearLayoutManager) && ((linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null || linearLayoutManager.A1r() <= i)) {
                        }
                    }
                }
                AbstractC44811L6q.A0N(new C2pS((C60842pM) C273418w.A0D(c134766Ty.A05), EnumC60882pR.A04), "effects").A06(new C3U4(1, c134766Ty, enumC171507zT, c181488gO), C273418w.A0E(c134766Ty.A0D));
            }
        }
    }
}
