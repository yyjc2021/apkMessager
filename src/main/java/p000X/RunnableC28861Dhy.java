package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.Dhy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28861Dhy implements Runnable {
    public static final String __redex_internal_original_name = "TranslateContextMessageMenuItem$showErrorPopup$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C21199ACd A03;

    public RunnableC28861Dhy(Context context, View view, C273418w c273418w, C21199ACd c21199ACd) {
        this.A01 = view;
        this.A03 = c21199ACd;
        this.A00 = context;
        this.A02 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C93834aM c93834aM = (C93834aM) C273418w.A0D(this.A02);
        AbstractC22359AkK.A17(this.A00, this.A01, this.A03.A09, c93834aM, 2132025692);
    }
}
