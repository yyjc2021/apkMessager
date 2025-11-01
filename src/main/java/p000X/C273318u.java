package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.18u */
/* loaded from: classes2.dex */
public final class C273318u {
    public static final C273318u A00 = new C273318u();

    public static final C273418w A00(int i) {
        return new C273418w(new C271918d(i));
    }

    public static final C273418w A01(Context context, int i) {
        C24750yX.A0G(context, 1);
        return new C273418w(new C271918d(context, i));
    }

    public static final C273418w A02(C0LR c0lr, int i) {
        return new C273418w(new C271918d(c0lr, i));
    }

    public static final C273418w A03(InterfaceC76673fl interfaceC76673fl, int i) {
        return new C273418w(new C271918d(interfaceC76673fl, i));
    }

    public static final Object A04(int i) {
        return AbstractC272018e.A05(i);
    }

    public static final Object A05(Context context, int i) {
        C24750yX.A0G(context, 1);
        return AbstractC272018e.A08(context, null, i);
    }

    public static final Object A06(InterfaceC76673fl interfaceC76673fl, int i) {
        return AbstractC272018e.A08(null, interfaceC76673fl, i);
    }

    public static final Set A07(int i) {
        Set setA0A = AbstractC272018e.A0A(i);
        C24750yX.A0C(setA0A);
        return setA0A;
    }

    @NeverInline
    public static final Set A08(Context context, int i) {
        Set set = (Set) AbstractC272018e.A08(context, null, i);
        C24750yX.A0C(set);
        return set;
    }
}
