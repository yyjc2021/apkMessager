package p000X;

import android.preference.Preference;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fkm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33149Fkm {
    @NeverInline
    public static final C32742Faf A00(Preference preference, UBW ubw, boolean z) {
        int iA04 = AbstractC93754aD.A04(preference, ubw, 0);
        C32742Faf c32742Faf = new C32742Faf();
        c32742Faf.A01 = preference;
        c32742Faf.A00 = iA04;
        c32742Faf.A04 = z;
        c32742Faf.A02 = ubw;
        c32742Faf.A03 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32742Faf;
    }
}
