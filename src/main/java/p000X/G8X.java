package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class G8X {
    public final C54492bp A00 = (C54492bp) C272118f.A01(66076);

    public final void A00(FbUserSession fbUserSession, C84793wt c84793wt) {
        C24750yX.A0G(fbUserSession, 0);
        String strA01 = this.A00.A01(fbUserSession);
        if (strA01 == null || AbstractC18130li.A0Q(strA01)) {
            return;
        }
        c84793wt.A07("X-MSGR-Region", strA01);
    }
}
