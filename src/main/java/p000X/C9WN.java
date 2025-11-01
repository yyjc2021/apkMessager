package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.9WN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9WN extends AnonymousClass794 {
    public Context A00;
    public FbUserSession A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    @Override // p000X.AnonymousClass794
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A() throws NumberFormatException {
        String str;
        String str2;
        C206969rm c206969rm = (C206969rm) C273418w.A0D(C27791Ba.A00(this.A00, 69384));
        String str3 = this.A02;
        FbUserSession fbUserSession = this.A01;
        C190138xS c190138xS = new C190138xS(this, 2);
        boolean zA0Q = C24750yX.A0Q(0, str3, fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("creator_id", "123");
        graphQlQueryParamSetA0U.A06("thread_id", str3);
        Context context = c206969rm.A00;
        C24750yX.A0G(context, 0);
        AbstractC272018e.A05(69385);
        boolean zA00 = GQO.A00(context, fbUserSession);
        int i = -1;
        try {
            str = context.getPackageManager().getPackageInfo("com.facebook.katana", 0).versionName;
        } catch (Exception unused) {
            if (!zA00) {
            }
        }
        if (str != null && (str2 = C18N.A1b(AbstractC93744aC.A0x(str, "\\.", 2), 0)[0]) != null) {
            int i2 = Integer.parseInt(str2);
            if (i2 > 0) {
                i = i2;
            }
        } else if (!zA00) {
            i = 0;
        }
        graphQlQueryParamSetA0U.A05(ECE.A00(157), Integer.valueOf(i));
        C273418w.A0J(c206969rm.A01, new C90X(c190138xS, c206969rm, 5), AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9GG.class, null, AbstractC93724aA.A00(616), null, "fbandroid", null, -1088365462, 0, 1306115444L, 1306115444L, false, zA0Q))));
    }
}
