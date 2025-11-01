package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NQ */
/* loaded from: classes5.dex */
public final class C9NQ extends C1H4 {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C4H5 A02;
    public final ProfileDirectorySummary A03;
    public final boolean A04;
    public final MigColorScheme A05;

    public C9NQ(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, C4H5 c4h5, ProfileDirectorySummary profileDirectorySummary, boolean z) {
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, c4h5);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A05 = migColorScheme;
        this.A02 = c4h5;
        this.A03 = profileDirectorySummary;
        this.A04 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C187458rp(this, 6));
        MigColorScheme migColorScheme = this.A05;
        C9NO c9no = new C9NO(c49332FjA0b, null, C9YR.A04, migColorScheme, AbstractC480029j.A08(c479229a, 2132031054), true);
        C29Y c29y = C29X.A02;
        C187458rp c187458rp = new C187458rp(this, 5);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, c187458rp);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564u = new C1287564u(c41681s62);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c1287564u.A07(anonymousClass277, 1.0f);
        c1287564u.A08(anonymousClass277, migColorScheme.Aw9());
        c2h4A0V.A00(C2H5.A0Y(c41681s62, AbstractC165627oS.A0V(c41681s62), C61692qy.A01(c29xA0P, C0RG.A01, c1287564u.A01(), 1)));
        FbUserSession fbUserSession = this.A00;
        Context context = c41681s62.A0C;
        boolean z = this.A04;
        int i = C01903.profile_directory_banner_background;
        if (z) {
            i = C01903.profile_directory_banner_background_dark;
        }
        Drawable drawable = context.getDrawable(i);
        ProfileDirectorySummary profileDirectorySummary = this.A03;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(profileDirectorySummary, 5);
        C9NN c9nn = new C9NN();
        c9nn.A01 = fbUserSession;
        c9nn.A03 = migColorScheme;
        c9nn.A00 = drawable;
        c9nn.A02 = c9no;
        c9nn.A04 = profileDirectorySummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(c9nn, c41681s6, c2h4A0V, c29xA0Y);
    }
}
