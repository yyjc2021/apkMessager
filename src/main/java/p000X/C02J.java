package p000X;

import android.content.Context;
import kotlin.Deprecated;

/* renamed from: X.02J */
/* loaded from: classes.dex */
public final class C02J {
    @Deprecated(message = "Please use the variant provided in VoltronRuntimeModule. This is temporary so\n        FacebookApplication can reference it!")
    public final synchronized C02I A00(Context context, AnonymousClass027 anonymousClass027, AbstractC19810oj abstractC19810oj) {
        C02I c02i;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(abstractC19810oj, 1);
        C24750yX.A0G(anonymousClass027, 2);
        c02i = C02I.A03;
        if (c02i == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            c02i = new C02I(context, anonymousClass027, abstractC19810oj);
            C02I.A03 = c02i;
        } else if (c02i.A02 != abstractC19810oj) {
            throw AnonymousClass001.A0T("Different VoltronModuleLoaders detected!");
        }
        return c02i;
    }
}
