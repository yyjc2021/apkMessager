package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;

/* renamed from: X.JUg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40829JUg {
    public long A00;
    public Context A01;
    public C23J A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C56522fu A08;
    public J8Q A09;
    public EnumC39769Iuc A0A;
    public TRl A0B;
    public HashMap A0C;
    public boolean A0D;
    public boolean A0E;
    public long A0F;

    public static final void A00(FbUserSession fbUserSession, C40829JUg c40829JUg, String str) {
        long jA01 = C273418w.A01(c40829JUg.A03);
        if (jA01 - c40829JUg.A0F >= c40829JUg.A00) {
            c40829JUg.A0F = jA01;
            C23J c23j = c40829JUg.A02;
            if (AnonymousClass001.A1U(c23j.getValue())) {
                return;
            }
            EnumC39769Iuc enumC39769Iuc = c40829JUg.A0A;
            if (enumC39769Iuc == EnumC39769Iuc.A02 || enumC39769Iuc == EnumC39769Iuc.A03) {
                Function2 function2 = c40829JUg.A09.A00.A1D.A0B.A0T;
                if (function2 != null) {
                    function2.invoke(str, c23j);
                    return;
                }
                return;
            }
            String queryParameter = AbstractC93734aB.A0F(str).getQueryParameter("hash");
            if (queryParameter == null || queryParameter.length() == 0) {
                return;
            }
            if (c40829JUg.A0D && c40829JUg.A0E) {
                return;
            }
            c40829JUg.A0D = true;
            if (c40829JUg.A0E) {
                return;
            }
            GLO glo = (GLO) C273418w.A0D(c40829JUg.A05);
            String string = c40829JUg.A09.A01.A0A.toString();
            C62112rg c62112rgA0A = C18O.A0A(GLO.A00(glo), "qr_code_camera_scan");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("qr_unique_id", queryParameter);
                AbstractC93734aB.A1M(c62112rgA0A, string);
                c62112rgA0A.Beo();
            }
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("hash", queryParameter);
            SettableFuture settableFutureA06 = c1obA02.A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(I5Y.class, AbstractC76793hO.A00(334), null, null, "fbandroid", 431949314, 0, 2981254146L, 2981254146L, false, true)));
            C273418w.A0J(c40829JUg.A07, new EJ7(fbUserSession, c40829JUg, queryParameter, 2), settableFutureA06);
        }
    }
}
