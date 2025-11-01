package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.publicchats.plugins.threadview.threadviewbutton.NotificationButtonImplementation;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.923 */
/* loaded from: classes5.dex */
public final class AnonymousClass923 implements EA0 {

    /* renamed from: $t */
    public final int f630$t;
    public final Object A00;

    @NeverInline
    public AnonymousClass923(Object obj, int i) {
        this.f630$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0049  */
    @Override // p000X.EA0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BsJ(View view, String str, int i) {
        InterfaceC875145m interfaceC875145mA00;
        boolean z;
        switch (this.f630$t) {
            case 0:
                C24750yX.A0G(view, 1);
                if (i != 35) {
                    throw AnonymousClass001.A0q("MessengerAiStudioTitlebarButtonListenerProvider can only handle ai studio actions");
                }
                try {
                    interfaceC875145mA00 = AbstractC44921yC.A00(view);
                } catch (Exception unused) {
                    interfaceC875145mA00 = null;
                }
                C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    Context contextA0B = AbstractC93734aB.A0B(view);
                    C0X0 c0x0 = (C0X0) this.A00;
                    C2ON c2on = (str == null || !c34781ei.A1T(str)) ? C2ON.A0s : C2ON.A0j;
                    if (!AbstractC31971Xk.A00(contextA0B)) {
                        z = AbstractC40721qH.A00(contextA0B);
                    }
                    c22367AkTA0G.A08(contextA0B, c0x0, c2on, interfaceC875145mA00, false, z);
                    return;
                }
                return;
            case 1:
                NotificationButtonImplementation notificationButtonImplementation = (NotificationButtonImplementation) this.A00;
                Context context = notificationButtonImplementation.A00;
                ((HTL) AbstractC272018e.A05(477)).A14(context, notificationButtonImplementation.A01, new C35535Gty(context, 3)).DAf(notificationButtonImplementation.A03, 1009, true);
                return;
            default:
                C136456aY.A01((C136456aY) this.A00, i);
                return;
        }
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
        if (2 - this.f630$t == 0) {
            C136456aY.A01((C136456aY) this.A00, i);
        }
    }
}
