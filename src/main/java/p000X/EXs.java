package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes7.dex */
public final class EXs extends GDA {
    public final C33712FuM A00 = (C33712FuM) AbstractC272018e.A05(101173);
    public final FbUserSession A01;

    public EXs() {
        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
        this.A01 = fbUserSessionA02;
        A02(new Gf2(fbUserSessionA02, this), StringFormatUtil.formatStrLocaleSafe("fb-messenger://platform/cta/postback/?cta_id=%s", "{cta_id}"));
    }
}
