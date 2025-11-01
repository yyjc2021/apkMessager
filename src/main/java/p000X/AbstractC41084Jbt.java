package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jbt */
/* loaded from: classes8.dex */
public abstract class AbstractC41084Jbt {
    @NeverInline
    public static final int A00(Activity activity, String str) {
        if (AbstractC08530Ft.A00(activity, str) == 0) {
            return 0;
        }
        return AbstractC36554HYh.A07(activity, str) ? -1 : -2;
    }

    public static final KAA A01(C479229a c479229a, String str, Function1 function1) {
        Context contextA00 = AbstractC480329m.A00(c479229a);
        ComponentActivity componentActivity = (ComponentActivity) C2J4.A00(c479229a, new C36442HSy(contextA00, 12), new Object[]{contextA00});
        C40889JWs c40889JWs = (C40889JWs) C2J4.A00(c479229a, new C22410AlA(str, componentActivity, 2), new Object[]{str, componentActivity});
        C2JG c2jgA00 = C2JB.A00(c479229a, new C36442HSy(c40889JWs, 14));
        C2JI.A00(c479229a, new HTR(39, c40889JWs, c2jgA00), new Object[]{c40889JWs, c2jgA00});
        InterfaceC88454Ae interfaceC88454Ae = C20Q.A00;
        C24750yX.A0G(interfaceC88454Ae, 1);
        C45111yW c45111yW = c479229a.A06.A07;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) (c45111yW == null ? interfaceC88454Ae.AjN() : c45111yW.A00(interfaceC88454Ae));
        if (lifecycleOwner == null) {
            lifecycleOwner = componentActivity;
        }
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Object objA00 = C2J4.A00(c479229a, new C36442HSy(c40889JWs, 13), new Object[]{c40889JWs});
        C2JI.A00(c479229a, new HTR(41, lifecycle, objA00), new Object[]{lifecycle, objA00});
        Object objA002 = C2J4.A00(c479229a, C43443KfY.A00, new Object[0]);
        C24750yX.A0C(objA002);
        String str2 = (String) objA002;
        C2JI.A00(c479229a, new L9D(componentActivity, function1, c40889JWs, str2, 1), new Object[]{str2, c40889JWs, componentActivity});
        int i = ((JYT) c2jgA00.A00()).A00;
        C24750yX.A0G(c40889JWs, 2);
        KAA kaa = new KAA();
        kaa.A00 = i;
        kaa.A01 = c40889JWs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return kaa;
    }
}
