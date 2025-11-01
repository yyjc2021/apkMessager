package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.LithoView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Js5 */
/* loaded from: classes8.dex */
public abstract class AbstractC41938Js5 {
    @NeverInline
    public static final Bundle A00(InterfaceC30062E6z interfaceC30062E6z, InterfaceC44164Ks8 interfaceC44164Ks8, AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(interfaceC30062E6z, 0);
        Bundle bundleA0C = AbstractC22356AkH.A0C(anonymousClass473, 1);
        N4H.A00(bundleA0C, interfaceC30062E6z, "fragment_props");
        N4H.A00(bundleA0C, new KL5(interfaceC44164Ks8), "bottomsheet_container");
        N4H.A00(bundleA0C, anonymousClass473, "session");
        return bundleA0C;
    }

    public static final LithoView A01(Context context, LifecycleOwner lifecycleOwner, C1GB c1gb, EnumC39955Ixc enumC39955Ixc) {
        int iOrdinal = enumC39955Ixc.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            JGK.A00(context);
        }
        return LithoView.A04(AbstractC22352AkD.A0L(context), AbstractC41194Jdi.A00(lifecycleOwner, c1gb, AbstractC22352AkD.A0L(context)));
    }

    public static final C2YA A02(Context context, InterfaceC44164Ks8 interfaceC44164Ks8, AnonymousClass473 anonymousClass473, Function0 function0) throws Resources.NotFoundException {
        C03R[] c03rArr = {C18N.A17(JAC.class, AbstractC33121bL.A05("IMPLEMENTATION")), C18N.A17(InterfaceC44164Ks8.class, interfaceC44164Ks8), C18N.A17(AnonymousClass473.class, anonymousClass473)};
        C24750yX.A0G(context, 0);
        AbstractC36663HbC.A01(context);
        return AbstractC22352AkD.A0V((C1GB) function0.invoke(), c03rArr, null);
    }

    public static final C38508IOb A03(Context context, EnumC39955Ixc enumC39955Ixc, InterfaceC44164Ks8 interfaceC44164Ks8, AnonymousClass473 anonymousClass473, Function0 function0) {
        return new C38508IOb(enumC39955Ixc, new C22687Apn(47, interfaceC44164Ks8, anonymousClass473, function0, context));
    }
}
