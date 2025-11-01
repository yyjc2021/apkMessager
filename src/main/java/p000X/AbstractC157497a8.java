package p000X;

import android.net.Uri;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.7a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157497a8 {
    public static C109795Cw A00(Uri uri, C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg, MigColorScheme migColorScheme) {
        C06D.A02(uri);
        C06D.A02(c53292Zf);
        C06D.A02(migColorScheme);
        C109795Cw c109795Cw = new C109795Cw();
        c109795Cw.A01 = uri;
        c109795Cw.A02 = c53292Zf;
        c109795Cw.A03 = enumC53302Zg;
        c109795Cw.A04 = migColorScheme;
        c109795Cw.A05 = "";
        c109795Cw.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109795Cw;
    }

    public static C109795Cw A01(Uri uri, C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg, MigColorScheme migColorScheme, String str, int i) {
        C06D.A02(uri);
        C06D.A02(c53292Zf);
        C06D.A02(migColorScheme);
        C109795Cw c109795Cw = new C109795Cw();
        c109795Cw.A01 = uri;
        c109795Cw.A02 = c53292Zf;
        c109795Cw.A03 = enumC53302Zg;
        c109795Cw.A04 = migColorScheme;
        c109795Cw.A05 = str;
        c109795Cw.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109795Cw;
    }
}
