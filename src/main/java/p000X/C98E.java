package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.98E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C98E {
    public final Context A00;
    public final FbUserSession A01;
    public final Function0 A02;
    public final Function1 A03;
    public volatile int A04;
    public volatile C189558wN A05;
    public volatile UserKey A06;
    public volatile boolean A07;
    public volatile boolean A08;

    public C98E(Context context, FbUserSession fbUserSession, Function0 function0, Function1 function1, int i) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = i;
        this.A02 = function0;
        this.A03 = function1;
        AbstractC29061Hl.A02(fbUserSession, 66477);
        AbstractC29061Hl.A02(fbUserSession, 100573);
        C273318u.A01(context, 67007);
    }
}
