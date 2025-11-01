package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.96w */
/* loaded from: classes5.dex */
public final class C1927296w {
    public long A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final String A05;
    public final C28051Cd A06;

    public C1927296w(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A03 = C18N.A0L();
        this.A01 = C18P.A0H();
        C273418w c273418wA00 = C273518x.A00(67757);
        this.A04 = c273418wA00;
        this.A06 = C18N.A1X(C273418w.A09(c273418wA00), 36320794666353487L) ? C1DM.A4i : C1DM.A4h;
        this.A05 = C18N.A1X(C273418w.A09(this.A04), 36320794666353487L) ? "sidechat_mustache_link" : "sidechat_mustache";
    }

    @NeverInline
    public static final C28051Cd A00(Context context, C1927296w c1927296w) {
        return C18O.A0K(c1927296w.A06, AbstractC10760Rg.A0N((String) AbstractC272018e.A07(context, 66274), '/'));
    }
}
