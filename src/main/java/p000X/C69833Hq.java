package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C69833Hq {
    public final C273418w A00;
    public final C273418w A01;
    public final C37221j9 A02;

    @NeverInline
    public C69833Hq(FbUserSession fbUserSession, Context context) {
        this.A01 = C273318u.A01(context, 67498);
        this.A00 = C273318u.A01(context, 67497);
        C273418w.A0G(this.A01);
        this.A02 = new C37221j9(context, fbUserSession, EnumC35341fo.A0A);
    }
}
