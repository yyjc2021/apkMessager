package p000X;

import android.content.res.Resources;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes7.dex */
public final class GJJ {
    public FrameLayout A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C136646ar A08;
    public C7n9 A09;
    public C33804Fvz A0A;
    public ThreadSummary A0B;
    public InterfaceC164267lr A0C;
    public FbTextView A0D;
    public C43961wV A0E;
    public String A0F;

    public static void A00(GJJ gjj) {
        C136646ar c136646ar = gjj.A08;
        if (c136646ar != null) {
            c136646ar.A1c();
            gjj.A08.A1f();
        }
        gjj.A00.setVisibility(8);
        gjj.A0E.A03();
        C33804Fvz c33804Fvz = gjj.A0A;
        if (c33804Fvz != null) {
            C41958JsT.A02(c33804Fvz.A00);
        }
    }

    public static void A01(GJJ gjj, User user) throws Resources.NotFoundException {
        C136646ar c136646ar = gjj.A08;
        if (c136646ar != null) {
            ThreadSummary threadSummary = gjj.A0B;
            c136646ar.A1t(null, threadSummary.A0i, null, user, ((AnonymousClass402) gjj.A05.get()).A01(threadSummary).isEmpty() ? C5TE.A06 : Capabilities.A02, C60V.A00, "ephemeral_media_viewer_show_composer", false);
        }
    }
}
