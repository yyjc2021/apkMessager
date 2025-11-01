package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.Set;

/* renamed from: X.1Hl */
/* loaded from: classes2.dex */
public abstract class AbstractC29061Hl {
    public static final C273418w A00(Context context, AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 1);
        C24750yX.A0G(context, 2);
        Integer num = C1C7.A00;
        return new C273418w(new C29931Lm(context, anonymousClass473, i));
    }

    public static final C273418w A01(InterfaceC76673fl interfaceC76673fl, AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 1);
        Integer num = C1C7.A00;
        return new C273418w(new C29931Lm(interfaceC76673fl, anonymousClass473, i));
    }

    public static final C273418w A02(AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 1);
        Integer num = C1C7.A00;
        return new C273418w(new C29931Lm(anonymousClass473, i));
    }

    public static C31941Xh A03(C1YI c1yi) {
        return (C31941Xh) A06(c1yi.A00.A00, 67406);
    }

    public static final Object A04(Context context, AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 1);
        C24750yX.A0G(context, 2);
        return C1C7.A01(context, null, anonymousClass473, i);
    }

    public static final Object A05(InterfaceC76673fl interfaceC76673fl, AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 1);
        return C1C7.A01(null, interfaceC76673fl, anonymousClass473, i);
    }

    public static final Object A06(AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 1);
        return C1C7.A01(null, null, anonymousClass473, i);
    }

    public static final Set A07(AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 1);
        Set setA06 = C1C7.A06(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, anonymousClass473, i);
        C24750yX.A0C(setA06);
        return setA06;
    }
}
