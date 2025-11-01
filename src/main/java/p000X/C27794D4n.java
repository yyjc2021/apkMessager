package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.D4n */
/* loaded from: classes6.dex */
public final class C27794D4n {
    private final void A00(Context context, FbUserSession fbUserSession, Function1 function1, long j) {
        C273318u.A05(context, 68485);
        if (C31481Sx.A00()) {
            function1.invoke(null);
            return;
        }
        C1E6.A0E(C28534DcO.A00(function1, 39), ((C112695Px) AbstractC272018e.A07(context, 82912)).A04(fbUserSession, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), String.valueOf(j)), false), AbstractC22358AkJ.A10());
    }

    public final void A01(Context context, FbUserSession fbUserSession, Integer num, Function1 function1, long j) {
        C24750yX.A0I(context, fbUserSession);
        C273418w c273418wA00 = C27791Ba.A00(context, 65901);
        if (num == null || num.intValue() != 2) {
            A00(context, fbUserSession, new C29714Dx7(2, j, function1, c273418wA00), j);
        } else {
            C273418w.A0G(c273418wA00);
            function1.invoke(ThreadKey.A0A(j));
        }
    }

    public final void A02(Context context, FbUserSession fbUserSession, Integer num, Function1 function1, long j) {
        C273418w c273418wA00 = C27791Ba.A00(context, 65901);
        if (num == null || num.intValue() != 2) {
            A00(context, fbUserSession, new C29714Dx7(3, j, function1, c273418wA00), j);
        } else {
            C273418w.A0G(c273418wA00);
            function1.invoke(ThreadKey.A0A(j));
        }
    }
}
