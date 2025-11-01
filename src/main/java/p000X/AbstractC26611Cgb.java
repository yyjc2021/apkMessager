package p000X;

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cgb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26611Cgb {
    public static final C2YA A00(Context context, InterfaceC50855OfR interfaceC50855OfR, Function0 function0, C03R[] c03rArr) throws Resources.NotFoundException {
        int iA04 = AbstractC93754aD.A04(interfaceC50855OfR, c03rArr, 1);
        C03R c03rA17 = C18N.A17(C2Y9.A00(interfaceC50855OfR.getClass()), interfaceC50855OfR);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iA04);
        C0MG.A00(c03rArr, arrayListA0u);
        arrayListA0u.add(c03rA17);
        C03R[] c03rArr2 = (C03R[]) arrayListA0u.toArray(new C03R[arrayListA0u.size()]);
        AbstractC36663HbC.A01(context);
        return AbstractC22352AkD.A0V((C1GB) function0.invoke(), null, c03rArr2);
    }
}
