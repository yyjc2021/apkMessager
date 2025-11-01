package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1fe */
/* loaded from: classes2.dex */
public final class C35251fe {
    public final C35261ff A02 = (C35261ff) C272118f.A01(16661);
    public final C0SJ A00 = new C0SJ(5);
    public final AtomicInteger A01 = new AtomicInteger(0);

    public final View A00(LayoutInflater layoutInflater, ViewGroup viewGroup, C41001qk c41001qk) {
        View viewInflate;
        C24750yX.A0G(layoutInflater, 0);
        C24750yX.A0G(c41001qk, 1);
        C41011ql c41011ql = (C41011ql) this.A00.get(c41001qk);
        if (c41011ql != null) {
            if (c41011ql.A05 <= c41011ql.A06) {
                c41011ql.A00.A01(c41011ql.A05 == c41011ql.A01.length ? "android.messenger.preinflater.preinflates_exhausted" : "android.messenger.preinflater.view_not_ready");
            }
            View[] viewArr = c41011ql.A01;
            int length = viewArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    viewInflate = null;
                    break;
                }
                viewInflate = viewArr[i];
                if (viewInflate != null) {
                    viewArr[i] = null;
                    c41011ql.A06++;
                    c41011ql.A00.A01("android.messenger.preinflater.preinflated_view_used");
                    break;
                }
                i++;
            }
            if (viewInflate != null && viewGroup != null) {
                viewInflate.setLayoutParams(c41001qk.A02);
            }
        } else {
            viewInflate = null;
        }
        if (viewInflate == null) {
            C02M.A07("normal_inflation for %s", c41001qk.A04, -1984640447);
            try {
                viewInflate = layoutInflater.inflate(c41001qk.A00, viewGroup, false);
                C24750yX.A0C(viewInflate);
                C02M.A00(-242018422);
            } catch (Throwable th) {
                C02M.A00(-1933104228);
                throw th;
            }
        }
        return viewInflate;
    }

    public final synchronized void A01() {
        C0SJ c0sj = this.A00;
        int size = c0sj.size();
        for (int i = 0; i < size; i++) {
            C41011ql c41011ql = (C41011ql) c0sj.A06(i);
            if (c41011ql != null) {
                c41011ql.interrupt();
            }
        }
        c0sj.clear();
    }

    public final synchronized void A02(Context context, C41001qk c41001qk) {
        C24750yX.A0G(c41001qk, 1);
        C41011ql c41011ql = new C41011ql(context, this.A02, c41001qk, this.A01);
        this.A00.put(c41001qk, c41011ql);
        c41011ql.start();
    }
}
