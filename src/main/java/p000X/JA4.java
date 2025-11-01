package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class JA4 {
    public FbUserSession A00;
    public C273418w A01;
    public Context A02;
    public HT1 A03;

    public HT1 A00(Context context) {
        C24750yX.A0G(context, 0);
        if (this.A03 == null) {
            throw AnonymousClass001.A0P("Ensure attachContextScopedResources() being called before calling getResources(context)");
        }
        if (!C24750yX.areEqual(this.A02, context)) {
            throw AnonymousClass001.A0P("Ensure attachContextScopedResources() and getResources(context) use the same context");
        }
        HT1 ht1 = this.A03;
        if (ht1 != null) {
            return ht1;
        }
        C24750yX.A0O("resources");
        throw C0RU.createAndThrow();
    }

    public void A01(Context context) {
        C24750yX.A0G(context, 0);
        this.A02 = context;
        this.A03 = ((HT1) C273418w.A0D(this.A01)).A05(context);
    }

    public void A02(Resources resources) {
        C24750yX.A0G(resources, 0);
        HT1 ht1 = this.A03;
        if (ht1 == null) {
            C24750yX.A0O("resources");
            throw C0RU.createAndThrow();
        }
        ht1.A04(resources.getConfiguration(), resources.getDisplayMetrics());
    }
}
