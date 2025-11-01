package p000X;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Preconditions;
import java.util.Iterator;

/* renamed from: X.Hsl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37552Hsl extends AbstractC89334Eq {
    public final FbUserSession A00;
    public final /* synthetic */ JXS A01;

    public C37552Hsl(FbUserSession fbUserSession, JXS jxs) {
        this.A01 = jxs;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        TextView textView;
        int i2;
        JXS jxs = this.A01;
        if (i == 0) {
            C40287J8i c40287J8i = jxs.A0B;
            if (c40287J8i != null) {
                c40287J8i.A01(this.A00);
            }
            jxs.A02.A03();
            jxs.A03.A00();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) jxs.A00.A0K;
            if (!jxs.A0A.A0F || linearLayoutManager == null) {
                return;
            }
            int iA1r = linearLayoutManager.A1r();
            JQ0 jq0 = jxs.A0D;
            if (jq0 != null) {
                if (iA1r == 0) {
                    textView = jq0.A01.A05;
                    Preconditions.checkNotNull(textView);
                    i2 = 8;
                } else {
                    if (iA1r < 1) {
                        return;
                    }
                    C41999JtV c41999JtV = jq0.A01;
                    String str = c41999JtV.A0b;
                    Preconditions.checkNotNull(c41999JtV.A05);
                    c41999JtV.A05.setText(str);
                    textView = c41999JtV.A05;
                    i2 = 0;
                }
                textView.setVisibility(i2);
                return;
            }
            return;
        }
        jxs.A02.A04();
        K5E k5e = jxs.A03;
        if (k5e.A0G) {
            return;
        }
        k5e.A0G = true;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(k5e.A0B);
        int i3 = k5e.A02;
        lightweightQuickPerformanceLoggerA0U.markerStart(i3);
        if (!AbstractC055801y.A01(i3)) {
            Iterator it = k5e.A0E.iterator();
            while (it.hasNext()) {
                if (AbstractC055801y.A01(C18P.A08(it))) {
                }
            }
            return;
        }
        if (AbstractC055801y.A02("frames")) {
            return;
        }
        k5e.A09.A02();
        k5e.A01 = 0;
        k5e.A00 = 0.0d;
        k5e.A03 = 0L;
        k5e.A04 = 0L;
        k5e.A0H = true;
        C51832Rj c51832Rj = k5e.A0A;
        if (c51832Rj.A00 != null) {
            C51842Rk c51842Rk = c51832Rj.A03;
            k5e.A04 = c51842Rk.A03 - c51842Rk.A01;
            k5e.A0F = true;
        }
    }
}
