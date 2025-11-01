package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8It */
/* loaded from: classes5.dex */
public abstract class AbstractC175878It {
    @NeverInline
    public static final FbUserSession A00(Context context, String str) {
        C24750yX.A0G(context, 0);
        InterfaceC21960AdJ interfaceC21960AdJA03 = A03(context);
        if (interfaceC21960AdJA03 != null) {
            return interfaceC21960AdJA03.BMU();
        }
        C19p c19pA0L = AbstractC165627oS.A0L();
        AbstractC78323kT.A02("fbusersession_fallback", C17700kr.A00, C18O.A0x(Property.SYMBOL_Z_ORDER_SOURCE, str));
        return c19pA0L.A02();
    }

    public static final FbUserSession A01(View view, String str) {
        C24750yX.A0G(view, 0);
        Context context = view.getContext();
        C24750yX.A0C(context);
        InterfaceC21960AdJ interfaceC21960AdJA03 = A03(context);
        if (interfaceC21960AdJA03 != null) {
            return interfaceC21960AdJA03.BMU();
        }
        C19p c19pA0L = AbstractC165627oS.A0L();
        AbstractC78323kT.A02("fbusersession_fallback", C17700kr.A00, C18O.A0x(Property.SYMBOL_Z_ORDER_SOURCE, str));
        return c19pA0L.A02();
    }

    public static final FbUserSession A02(Fragment fragment, String str) {
        InterfaceC21960AdJ interfaceC21960AdJA03;
        C24750yX.A0G(fragment, 0);
        Context context = fragment.getContext();
        if (context != null && (interfaceC21960AdJA03 = A03(context)) != null) {
            return interfaceC21960AdJA03.BMU();
        }
        fragment.requireContext();
        C19p c19pA0L = AbstractC165627oS.A0L();
        AbstractC78323kT.A02("fbusersession_fallback", C17700kr.A00, C18O.A0x(Property.SYMBOL_Z_ORDER_SOURCE, str));
        return c19pA0L.A02();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context] */
    public static final InterfaceC21960AdJ A03(Context context) {
        ContextWrapper contextWrapper;
        while (!(context instanceof InterfaceC21960AdJ)) {
            if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null || (context = contextWrapper.getBaseContext()) == 0) {
                return null;
            }
        }
        return (InterfaceC21960AdJ) context;
    }
}
