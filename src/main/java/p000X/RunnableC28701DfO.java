package p000X;

import android.view.View;

/* renamed from: X.DfO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28701DfO implements Runnable {
    public static final String __redex_internal_original_name = "CampusCommunityEmailVerificationLayoutComponent$createBottomButton$1$1$onSuccess$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C24479BgS A01;

    public RunnableC28701DfO(View view, C24479BgS c24479BgS) {
        this.A01 = c24479BgS;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S2B s2b = this.A01.A02;
        if (s2b != null) {
            s2b.onClick(this.A00);
        }
    }
}
