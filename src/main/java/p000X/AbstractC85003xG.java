package p000X;

import java.util.ArrayList;

/* renamed from: X.3xG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85003xG {
    public static final void A00(InterfaceC89604Fx interfaceC89604Fx, boolean z, boolean z2) {
        boolean zHasAcsToken = interfaceC89604Fx.hasAcsToken();
        boolean zHasOhaiConfig = interfaceC89604Fx.hasOhaiConfig();
        boolean z3 = z == zHasAcsToken;
        boolean z4 = z2 == zHasOhaiConfig;
        if (z3 && z4) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        if (!z3) {
            if (zHasAcsToken) {
                arrayListA0t2.add("ACS token");
            } else {
                arrayListA0t.add("ACS token");
            }
        }
        if (!z4) {
            if (interfaceC89604Fx.hasOhaiConfig()) {
                arrayListA0t2.add("OHAI config");
            } else {
                arrayListA0t.add("OHAI config");
            }
        }
        if (!arrayListA0t.isEmpty()) {
            throw C18O.A0X("Request was marked with @deidentified, but no ", AbstractC12100Xa.A0b(" or ", "", "", arrayListA0t, null, -1), " was provided.");
        }
        if (!arrayListA0t2.isEmpty()) {
            throw C18O.A0X("Unexpected ", AbstractC12100Xa.A0b(" and ", "", "", arrayListA0t2, null, -1), " was provided to the request.");
        }
    }
}
