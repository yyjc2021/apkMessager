package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26528CfC {
    public static final C5BD A00(S2B s2b, MigColorScheme migColorScheme, CharSequence charSequence, String str) {
        boolean zA0V = C24750yX.A0V(charSequence, migColorScheme);
        C5BD c5bd = new C5BD();
        c5bd.A02 = charSequence;
        c5bd.A04 = zA0V;
        c5bd.A01 = migColorScheme;
        c5bd.A03 = str;
        if (s2b == null) {
            s2b = S2B.A01;
        }
        c5bd.A00 = s2b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5bd;
    }
}
