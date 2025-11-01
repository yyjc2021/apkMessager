package p000X;

import android.app.Application;
import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1b8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC33001b8 {
    public static final void A00(Context context) {
        C24750yX.A0G(context, 0);
        if ((context.getApplicationContext() instanceof Application) && FbInjector.A02 == null) {
            Context applicationContext = context.getApplicationContext();
            C24750yX.A0K(applicationContext, AnonymousClass000.A00(2));
            FbInjector.setApplication((Application) applicationContext);
        }
        ((C273618z) C272118f.A01(67309)).A02();
    }
}
