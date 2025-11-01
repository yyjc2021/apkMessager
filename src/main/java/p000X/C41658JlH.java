package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.JlH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41658JlH {
    public final /* synthetic */ C42348K4b A00;

    public C41658JlH(C42348K4b c42348K4b) {
        this.A00 = c42348K4b;
    }

    public void A00() {
        C42348K4b c42348K4b = this.A00;
        c42348K4b.A0u = false;
        ImmutableList immutableList = c42348K4b.A0W.A01;
        if (immutableList == null || immutableList.isEmpty()) {
            return;
        }
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C42348K4b.A0C(c42348K4b, AbstractC36435HSq.A0w(it));
        }
    }

    public C41658JlH() {
    }
}
