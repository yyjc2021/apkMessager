package p000X;

import android.content.Context;

/* renamed from: X.2oe */
/* loaded from: classes2.dex */
public abstract class AbstractC60422oe {
    public static InterfaceC76513fS A00(Context context) {
        InterfaceC75473d7 c60452oh;
        synchronized (AbstractC60432of.class) {
            c60452oh = AbstractC60432of.A00;
            if (c60452oh == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                c60452oh = new C60452oh(new C60442og(context));
                AbstractC60432of.A00 = c60452oh;
            }
        }
        return (InterfaceC76513fS) ((C60452oh) c60452oh).A00.DNX();
    }
}
