package p000X;

import android.os.Bundle;
import java.util.Set;

/* renamed from: X.Cgd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26613Cgd {
    public static final void A00(Bundle bundle, Object obj, String str) {
        if (obj != null) {
            return;
        }
        Set<String> setKeySet = bundle.keySet();
        C24750yX.A0C(setKeySet);
        String strA0j = C18O.A0j(", ", AbstractC12100Xa.A0l(setKeySet), null);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Required argument '");
        sbA0k.append(str);
        sbA0k.append("' is missing from ");
        sbA0k.append(bundle);
        sbA0k.append(", included keys are [");
        sbA0k.append(strA0j);
        throw AnonymousClass001.A0P(AnonymousClass001.A0g(sbA0k, ']'));
    }
}
