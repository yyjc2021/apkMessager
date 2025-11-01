package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GCx */
/* loaded from: classes7.dex */
public final class C34215GCx {
    public final C273418w A00;
    public final C273418w A01;
    public final EnumC113335Tj A02;
    public final FRXParams A03;
    public final String A04;
    public final Context A05;
    public final FbUserSession A06;

    public C34215GCx(Context context, FbUserSession fbUserSession, FRXParams fRXParams, String str) {
        AbstractC165637oT.A1P(fbUserSession, context, fRXParams);
        this.A06 = fbUserSession;
        this.A05 = context;
        this.A04 = str;
        this.A03 = fRXParams;
        this.A00 = C273318u.A01(context, 99629);
        this.A01 = C273318u.A01(context, 83189);
        EnumC113335Tj enumC113335Tj = fRXParams.A00;
        C24750yX.A0C(enumC113335Tj);
        this.A02 = enumC113335Tj;
    }

    public final void A00(FbUserSession fbUserSession, HP3 hp3, GDX gdx, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0I(fbUserSession, threadKey);
        ((C32986Fgj) C273418w.A0D(this.A00)).A00(fbUserSession, gdx, threadKey, new C30357EJp(6, hp3, this, fbUserSession, threadKey), str2, str);
    }

    public final void A01(FbUserSession fbUserSession, HP3 hp3, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0I(fbUserSession, threadKey);
        ((C32986Fgj) C273418w.A0D(this.A00)).A00(fbUserSession, null, threadKey, new C30357EJp(6, hp3, this, fbUserSession, threadKey), str2, str);
    }
}
