package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigator$Name;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

@Navigator$Name("fragment")
/* renamed from: X.Ouo */
/* loaded from: classes10.dex */
public final class C51529Ouo extends AbstractC53762QaX {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public LifecycleEventObserver A03;
    public List A04;
    public Set A05;
    public Function1 A06;

    /* JADX WARN: Removed duplicated region for block: B:42:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0A7 A00(C54193Qy1 c54193Qy1, C52875Puv c52875Puv, C51529Ouo c51529Ouo) {
        AbstractC53780Qb1 abstractC53780Qb1 = c54193Qy1.A01;
        C24750yX.A0K(abstractC53780Qb1, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleA00 = c54193Qy1.A05.A00();
        String strA0Z = ((C51510OuV) abstractC53780Qb1).A00;
        if (strA0Z == null) {
            throw AnonymousClass001.A0P("Fragment class was not set");
        }
        if (strA0Z.charAt(0) == '.') {
            strA0Z = AbstractC10760Rg.A0Z(c51529Ouo.A01.getPackageName(), strA0Z);
        }
        C0X0 c0x0 = c51529Ouo.A02;
        Fragment fragmentA02 = c0x0.A0c().A02(c51529Ouo.A01.getClassLoader(), strA0Z);
        C24750yX.A0C(fragmentA02);
        fragmentA02.setArguments(bundleA00);
        C0A7 c0a7 = new C0A7(c0x0);
        if (c52875Puv != null) {
            int i = c52875Puv.A00;
            int i2 = c52875Puv.A01;
            int i3 = c52875Puv.A02;
            int i4 = c52875Puv.A03;
            if (i != -1) {
                if (i2 == -1) {
                    i2 = 0;
                }
                if (i3 == -1) {
                    i3 = 0;
                }
                c0a7.A0F(i, i2, i3, i4 != -1 ? i4 : 0);
            } else if (i2 != -1 || i3 != -1 || i4 != -1) {
                i = 0;
                if (i2 == -1) {
                }
                if (i3 == -1) {
                }
                c0a7.A0F(i, i2, i3, i4 != -1 ? i4 : 0);
            }
        }
        c0a7.A0T(fragmentA02, c54193Qy1.A07, c51529Ouo.A00);
        c0a7.A0M(fragmentA02);
        c0a7.A0G = true;
        return c0a7;
    }

    public static final void A01(C51529Ouo c51529Ouo, String str, boolean z, boolean z2) {
        if (z2) {
            AbstractC11850Vz.A08(c51529Ouo.A04, new C44820L7b(str, 1));
        }
        c51529Ouo.A04.add(AbstractC22357AkI.A13(str, z));
    }

    @Override // p000X.AbstractC53762QaX
    public void A06(C53942QjS c53942QjS) {
        C24750yX.A0G(c53942QjS, 0);
        super.A06(c53942QjS);
        C0X0 c0x0 = this.A02;
        c0x0.A0Z.add(new C34548GbL(c53942QjS, this, 0));
        c0x0.A1J(new C34547GbK(c53942QjS, this, 0));
    }

    public final void A08(Fragment fragment, C54193Qy1 c54193Qy1, C53942QjS c53942QjS) {
        ((C51412Oso) new ViewModelProvider(fragment.getViewModelStore(), AbstractC22362AkN.A08(C51412Oso.class, C18N.A10(), new C51134Oki(11)), C33771ck.A00).get(C51412Oso.class)).A00 = AbstractC93734aB.A1C(new C59818TyA(1, c53942QjS, fragment, c54193Qy1, this));
    }
}
