package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GKh */
/* loaded from: classes7.dex */
public final class C34371GKh {
    public final Context A00 = C18N.A0D();
    public final C273418w A01 = AbstractC22354AkF.A0G();

    /* JADX WARN: Removed duplicated region for block: B:60:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0026 A[PHI: r4
      0x0026: PHI (r4v2 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:61:0x0024, B:59:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A00(FbUserSession fbUserSession, C5TO c5to) {
        boolean z;
        EnumC25990CMk enumC25990CMk;
        boolean z2;
        int i;
        int i2;
        if ((c5to != null ? c5to.A00 : null) != EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED || (c5to.A09 == null && c5to.A05 == null)) {
            z = false;
            enumC25990CMk = c5to != null ? c5to.A01 : null;
        } else {
            z = true;
            if (!C18N.A1X(AbstractC165617oR.A0Q(this.A01), 72340890081368175L)) {
            }
        }
        if (enumC25990CMk == EnumC25990CMk.YES) {
            C273418w.A0G(this.A01);
            z2 = C18N.A1X(C1CO.A05(fbUserSession), 72340890082941057L);
        }
        if (c5to != null) {
            String str = c5to.A09;
            if (str != null) {
                Context context = this.A00;
                if (z2) {
                    i2 = 2132029178;
                } else {
                    i2 = 2132018227;
                    if (z) {
                        i2 = 2132030072;
                    }
                }
                String strA0f = C18O.A0f(context, str, i2);
                if (strA0f != null) {
                    return strA0f;
                }
            }
            String str2 = c5to.A05;
            if (str2 != null) {
                Context context2 = this.A00;
                if (z2) {
                    i = 2132029178;
                } else {
                    i = 2132018227;
                    if (z) {
                        i = 2132030072;
                    }
                }
                String strA0f2 = C18O.A0f(context2, str2, i);
                if (strA0f2 != null) {
                    return strA0f2;
                }
            }
        }
        return C18N.A0t(this.A00, 2132018226);
    }

    public final CharSequence A01(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme, C5TO c5to, Integer num, String str) {
        AbstractC22361AkM.A0y(0, context, migColorScheme, num);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
        if (!str.equals(C34781ei.A0E(fbUserSession))) {
            return A00(fbUserSession, c5to);
        }
        c0m4A0I.get();
        return GQ1.A00.A01(context, migColorScheme, C34781ei.A0A(), " \u00b7 ", num, context.getString(2132026384), context.getString(2132026385));
    }

    public final String A02(FbUserSession fbUserSession, C5TO c5to, String str) {
        C24750yX.A0G(str, 2);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
        if (!str.equals(C34781ei.A0E(fbUserSession))) {
            return A00(fbUserSession, c5to);
        }
        c0m4A0I.get();
        return C34781ei.A0A();
    }
}
