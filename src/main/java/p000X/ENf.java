package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class ENf {
    public final C273418w A00 = C273318u.A00(82825);
    public final C273418w A01 = C273518x.A00(82827);
    public final C273418w A02 = C273318u.A00(101105);

    public final CharSequence A00(Context context, FbUserSession fbUserSession) {
        CharSequence charSequenceA00;
        C24750yX.A0I(fbUserSession, context);
        if (((C122635pv) C1C7.A02(null, fbUserSession, 83054)).A00()) {
            charSequenceA00 = C18N.A0t(context, 2132025942);
        } else {
            String strA0t = C18N.A0t(context, 2132025933);
            String strA0t2 = C18N.A0t(context, 2132031392);
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(context, new GaD(26, context, fbUserSession, this), AbstractC93754aD.A0Y(context), (EFW) C273418w.A0D(this.A02));
            C0DK c0dkA0D = AbstractC22361AkM.A0D(context, strA0t);
            if (!C18P.A1O() || !C18N.A1X(C1CO.A08(), 36326622936194224L)) {
                c0dkA0D.A03(" ");
                AbstractC165617oR.A15(c0dkA0D, strA0t2, abstractC30254EFdA0h, 33);
            }
            charSequenceA00 = c0dkA0D.A00();
        }
        return charSequenceA00;
    }
}
