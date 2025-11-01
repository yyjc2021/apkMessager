package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Dhv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28858Dhv implements Runnable {
    public static final String __redex_internal_original_name = "MemoryViewerListenerImpl$onHideMenuClick$1$memoryViewerHideBottomSheetListener$1$onThreadHide$onThreadHiddenCallback$1$2";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ D9D A01;
    public final /* synthetic */ MigColorScheme A02;
    public final /* synthetic */ C93834aM A03;

    public RunnableC28858Dhv(Context context, D9D d9d, MigColorScheme migColorScheme, C93834aM c93834aM) {
        this.A01 = d9d;
        this.A03 = c93834aM;
        this.A02 = migColorScheme;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D9D d9d = this.A01;
        d9d.A02();
        C93834aM c93834aM = this.A03;
        View view = d9d.A01;
        if (view == null) {
            C24750yX.A0O("view");
            throw C0RU.createAndThrow();
        }
        c93834aM.A04(view, this.A02, C18N.A0t(this.A00, 2132023535));
    }
}
