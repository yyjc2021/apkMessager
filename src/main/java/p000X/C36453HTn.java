package p000X;

import android.app.Activity;
import android.content.ContextWrapper;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.HTn */
/* loaded from: classes8.dex */
public final class C36453HTn {
    public final FbUserSession A00;
    public final C0M4 A01;
    public final C0M4 A02 = C271918d.A00(49152);

    public C36453HTn(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A01 = AbstractC93734aB.A0L(fbUserSession, 68397);
    }

    public static void A00(Window window, C36453HTn c36453HTn) {
        ((C93774aF) c36453HTn.A02.get()).A02(window, (MigColorScheme) AbstractC272018e.A07(C18P.A0H(), 66203));
    }

    public void A01(Activity activity) {
        C4IX c4ix;
        C36747Hcb c36747Hcb = new C36747Hcb(this, new C36452HTm(activity, this, 1), 0);
        Object baseContext = activity;
        if (!(activity instanceof C4IX) && (activity instanceof ContextWrapper)) {
            baseContext = activity.getBaseContext();
        }
        if ((baseContext instanceof C4IX) && (c4ix = (C4IX) baseContext) != null) {
            c4ix.A5G(c36747Hcb);
        }
        Window window = activity.getWindow();
        if (window != null) {
            A00(window, this);
        } else {
            AnonymousClass066.A00(window);
            throw C0RU.createAndThrow();
        }
    }
}
