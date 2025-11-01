package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Cwe */
/* loaded from: classes6.dex */
public final class C27522Cwe {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;

    public C27522Cwe() {
        Context contextA0D = C18N.A0D();
        this.A00 = contextA0D;
        this.A01 = AbstractC93734aB.A0W();
        this.A02 = C273318u.A01(contextA0D, 67082);
    }

    public final void A00(View view, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        if (view != null) {
            C273418w.A07(this.A01).A06(new RunnableC28816DhF(view, this, migColorScheme));
        }
    }
}
