package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.7ZB */
/* loaded from: classes4.dex */
public final class C7ZB {
    public Context A00;
    public FbUserSession A01;
    public FbTextView A02;
    public JFW A03;
    public VideoPlayerParams A04;
    public C115545c3 A05;
    public C6IC A06;
    public C155837Qv A07;
    public L6Q A08;
    public C40885JWo A09;
    public String A0A;

    public static final String A00(C7ZB c7zb, String str) {
        if (AbstractC18130li.A0Q(str)) {
            return AbstractC93744aC.A0k(c7zb.A00.getResources(), 2132035223);
        }
        if (AbstractC18140lj.A0d(str, "\u2713 ", false)) {
            str = AbstractC93734aB.A18(str, "\u2713 ".length());
        }
        if (!C24750yX.areEqual(str, AbstractC93744aC.A0k(c7zb.A00.getResources(), 2132035223))) {
            int iA08 = AbstractC18130li.A08(str, "(", 0, false);
            if (iA08 >= 0) {
                C24750yX.A0G(str, 0);
                str = C24750yX.A05(str, iA08 + 1, AbstractC18130li.A07(str, ")", str.length() - 1));
            }
            C24750yX.A0Q(0, str, MDo.__redex_internal_original_name);
            if (!str.endsWith(MDo.__redex_internal_original_name)) {
                return AbstractC10760Rg.A0M(str, 'p');
            }
        }
        return str;
    }
}
