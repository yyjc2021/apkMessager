package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ic7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38901Ic7 extends AbstractC41993JtO {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public L02 A03;

    public static final void A00(FbUserSession fbUserSession, C38901Ic7 c38901Ic7, String str, float f, float f2) {
        C41955JsQ c41955JsQ = (C41955JsQ) C273418w.A0D(c38901Ic7.A02);
        Context context = c38901Ic7.A00;
        c41955JsQ.A02 = context;
        c41955JsQ.A00 = f;
        c41955JsQ.A01 = f2;
        c41955JsQ.A04 = str;
        c41955JsQ.A05 = "native_templates";
        if (!C18N.A1X(C1CO.A08(), 36315151078532656L)) {
            C41955JsQ.A01(c41955JsQ, null);
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(c41955JsQ.A02);
        builder.add((Object) C41955JsQ.A00(fbUserSession, SY2.AL7, c41681s6A0L, c41955JsQ, c41955JsQ.A02.getString(2132035392), "w"));
        builder.add((Object) C41955JsQ.A00(fbUserSession, SY2.A4r, c41681s6A0L, c41955JsQ, c41955JsQ.A02.getString(2132021865), "d"));
        builder.add((Object) C41955JsQ.A00(fbUserSession, SY2.A4O, c41681s6A0L, c41955JsQ, c41955JsQ.A02.getString(2132034676), "r"));
        builder.add((Object) C41955JsQ.A00(fbUserSession, SY2.A3h, c41681s6A0L, c41955JsQ, c41955JsQ.A02.getString(2132019121), "b"));
        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L).A00((Activity) context);
        I11 i11A00 = JCG.A00(c41681s6A0L);
        i11A00.A0r(c41955JsQ.A02.getString(2132023227));
        jyrA00.A0B = new C40600JKr(i11A00);
        jyrA00.A0C = JCH.A00(c41681s6A0L).A0Q(builder.build());
        JB9 jb9A01 = jyrA00.A01(C41955JsQ.A07);
        c41955JsQ.A03 = jb9A01;
        jb9A01.A02();
    }
}
