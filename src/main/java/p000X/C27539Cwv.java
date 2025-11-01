package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cwv */
/* loaded from: classes6.dex */
public final class C27539Cwv {
    public S2B A00;
    public CharSequence A02;
    public MigColorScheme A01 = LightColorScheme.A00();
    public boolean A03 = true;

    public final C5BD A00() {
        if (this.A03) {
            CharSequence charSequence = this.A02;
            if (charSequence == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            return AbstractC26528CfC.A00(this.A00, this.A01, charSequence, "");
        }
        CharSequence charSequence2 = this.A02;
        if (charSequence2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MigColorScheme migColorScheme = this.A01;
        S2B s2b = S2B.A01;
        C5BD c5bd = new C5BD();
        c5bd.A02 = charSequence2;
        c5bd.A04 = false;
        c5bd.A01 = migColorScheme;
        c5bd.A03 = "";
        c5bd.A00 = s2b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5bd;
    }
}
