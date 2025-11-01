package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.9ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202299ii {
    public static final void A00(Context context, C0X0 c0x0, C9ZT c9zt) {
        long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(((FbUserSessionImpl) C18P.A0K()).A02));
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ucd_msgr_persistent_disclosure_open_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("consumer_id", Long.valueOf(jA0A));
            c62112rgA0A.A5q(c9zt, "entry_point");
            c62112rgA0A.Beo();
        }
        C44827L7j.A02(context, c0x0, null, AbstractC76803hP.A06(), AbstractC165607oQ.A0D("com.bloks.www.messenger.ucd.business.chats.privacy.disclosure").A00(), 90, 48);
    }
}
