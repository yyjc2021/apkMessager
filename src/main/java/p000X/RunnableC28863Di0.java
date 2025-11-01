package p000X;

import android.view.View;

/* renamed from: X.Di0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28863Di0 implements Runnable {
    public static final String __redex_internal_original_name = "ThemeSelectionUtil$setMetaVerifiedAccountTheme$1$showSnackBar$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ CXQ A02;
    public final /* synthetic */ String A03;

    public RunnableC28863Di0(View view, C273418w c273418w, CXQ cxq, String str) {
        this.A00 = view;
        this.A02 = cxq;
        this.A01 = c273418w;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        if (view != null) {
            ((C93834aM) C273418w.A0D(this.A02.A05)).A03(view, AbstractC165627oS.A0o(this.A01), this.A03);
        }
    }
}
