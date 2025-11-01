package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.Navigator$Name;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@Navigator$Name("dialog")
/* renamed from: X.Oun, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51528Oun extends AbstractC53762QaX {
    public Context A00;
    public C0X0 A01;
    public C54191Qxz A02;
    public Map A03;
    public Set A04;

    public static final C09Z A00(C54193Qy1 c54193Qy1, C51528Oun c51528Oun) {
        AbstractC53780Qb1 abstractC53780Qb1 = c54193Qy1.A01;
        C24750yX.A0K(abstractC53780Qb1, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        C51512OuX c51512OuX = (C51512OuX) abstractC53780Qb1;
        String strA0Z = c51512OuX.A00;
        if (strA0Z == null) {
            throw AnonymousClass001.A0P("DialogFragment class was not set");
        }
        if (strA0Z.charAt(0) == '.') {
            strA0Z = AbstractC10760Rg.A0Z(c51528Oun.A00.getPackageName(), strA0Z);
        }
        Fragment fragmentA02 = c51528Oun.A01.A0c().A02(c51528Oun.A00.getClassLoader(), strA0Z);
        C24750yX.A0C(fragmentA02);
        if (!ECK.A1b(C09Z.class, fragmentA02)) {
            String str = c51512OuX.A00;
            if (str != null) {
                throw C18O.A0S("Dialog destination ", str, " is not an instance of DialogFragment");
            }
            throw AnonymousClass001.A0P("DialogFragment class was not set");
        }
        C09Z c09z = (C09Z) fragmentA02;
        c09z.setArguments(c54193Qy1.A05.A00());
        c09z.getLifecycle().addObserver(c51528Oun.A02);
        c51528Oun.A03.put(c54193Qy1.A07, c09z);
        return c09z;
    }

    public static final void A01(C54193Qy1 c54193Qy1, C51528Oun c51528Oun, int i, boolean z) {
        C54193Qy1 c54193Qy12 = (C54193Qy1) AbstractC12100Xa.A0a(AbstractC53762QaX.A03(c51528Oun), i - 1);
        boolean zA15 = AbstractC12100Xa.A15(AbstractC53762QaX.A02(c51528Oun), c54193Qy12);
        c51528Oun.A04().A07(c54193Qy1, z);
        if (c54193Qy12 == null || zA15) {
            return;
        }
        c51528Oun.A04().A02(c54193Qy12);
    }

    @Override // p000X.AbstractC53762QaX
    public void A06(C53942QjS c53942QjS) {
        Lifecycle lifecycle;
        C24750yX.A0G(c53942QjS, 0);
        super.A06(c53942QjS);
        Iterator itA10 = AbstractC22353AkE.A10(c53942QjS.A05.getValue());
        while (itA10.hasNext()) {
            C54193Qy1 c54193Qy1A0S = AbstractC50863Ofy.A0S(itA10);
            C0X0 c0x0 = this.A01;
            String str = c54193Qy1A0S.A07;
            Fragment fragmentA0a = c0x0.A0a(str);
            if (fragmentA0a == null || (lifecycle = fragmentA0a.getLifecycle()) == null) {
                this.A04.add(str);
            } else {
                lifecycle.addObserver(this.A02);
            }
        }
        this.A01.A0Z.add(new C54188Qxu(this, 0));
    }
}
