package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.44v */
/* loaded from: classes3.dex */
public class C873844v {
    public AbstractC36968HgI A00;
    public C45251ym A01;
    public C28941DjH A02;
    public final Runnable A03 = new Runnable() { // from class: X.2So
        public static final String __redex_internal_original_name = "RecyclerEventsController$clearRefreshRunnable$1";

        public RunnableC52092So() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C45251ym c45251ym = this.A00.A01;
            if (c45251ym == null || !c45251ym.A0E) {
                return;
            }
            c45251ym.A08(false);
        }
    };

    public RecyclerView A02() {
        C45251ym c45251ym = this.A01;
        if (c45251ym != null) {
            return c45251ym.A04;
        }
        return null;
    }

    public final void A03() {
        C45251ym c45251ym = this.A01;
        if (c45251ym == null || !c45251ym.A0E) {
            return;
        }
        if (AbstractC42311tU.A01()) {
            c45251ym.A08(false);
            return;
        }
        Runnable runnable = this.A03;
        c45251ym.removeCallbacks(runnable);
        c45251ym.post(runnable);
    }

    @NeverInline
    public final void A04(int i, int i2) {
        C45251ym c45251ym = this.A01;
        if (c45251ym != null) {
            AbstractC882949k abstractC882949k = c45251ym.A04.A0K;
            if (abstractC882949k instanceof LinearLayoutManager) {
                ((LinearLayoutManager) abstractC882949k).CuE(i, i2);
            } else {
                A05(i, false);
            }
        }
    }

    @NeverInline
    public final void A05(int i, boolean z) {
        C45251ym c45251ym = this.A01;
        if (c45251ym != null) {
            RecyclerView recyclerView = c45251ym.A04;
            if (z) {
                recyclerView.A0z(i);
            } else {
                recyclerView.A0w(i);
            }
        }
    }
}
