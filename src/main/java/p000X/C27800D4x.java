package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.D4x */
/* loaded from: classes6.dex */
public final class C27800D4x {
    public final C273418w A02 = C273318u.A00(100028);
    public final C273418w A01 = C273318u.A00(98361);
    public final C273418w A00 = C273318u.A00(83053);

    public static final void A00(Context context, C27800D4x c27800D4x, Long l, String str) {
        C18P.A1I(str, context);
        Uri.Builder builderA09 = AbstractC22363AkO.A09(str);
        if (l != null && l.longValue() > 0) {
            builderA09.appendQueryParameter("messenger_communities_core_event_id_to_autoopen", l.toString());
        }
        Uri uriBuild = builderA09.build();
        C24750yX.A0C(uriBuild);
        ((InterfaceC15950gF) C273418w.A0D(c27800D4x.A02)).Bd4(context, uriBuild);
    }

    public final void A01(Context context, FbUserSession fbUserSession, String str) {
        AbstractC93764aE.A13(fbUserSession, str, context);
        ((D8z) C273418w.A0D(this.A00)).A01(context, fbUserSession, str);
    }

    public final void A02(Context context, FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0I(fbUserSession, str);
        C24750yX.A0G(context, 3);
        ((D8z) C273418w.A0D(this.A00)).A02(context, fbUserSession, str, str2);
    }
}
