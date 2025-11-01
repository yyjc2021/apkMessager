package p000X;

import android.view.View;
import com.facebook.common.banner.BasicBannerNotificationView;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.4Vk */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC92674Vk implements View.OnClickListener {

    /* renamed from: $t */
    public final int f373$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public ViewOnClickListenerC92674Vk(Object obj, Object obj2, int i) {
        this.f373$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA05;
        int i;
        C867241u c867241u;
        Integer num;
        EBB ebb;
        switch (this.f373$t) {
            case 0:
                iA05 = C0DX.A05(-2144607023);
                InterfaceC93264Ym interfaceC93264Ym = ((BasicBannerNotificationView) this.A00).A00;
                ((View) this.A01).getTag();
                interfaceC93264Ym.Br5();
                i = -2143803295;
                break;
            case 1:
                iA05 = C0DX.A05(-718575930);
                C1BN.A06(C18Q.A09());
                C867341v c867341v = (C867341v) this.A00;
                int iIntValue = c867341v.A02.intValue();
                if (iIntValue == 1) {
                    c867241u = (C867241u) this.A01;
                    num = C0RG.A0u;
                } else if (iIntValue != 2) {
                    c867241u = (C867241u) this.A01;
                    num = iIntValue != 3 ? C0RG.A01 : C0RG.A1O;
                } else {
                    C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) c867341v.A06.get(), AbstractC93724aA.A00(164));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5q(C72M.A03, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
                        c62112rgA0A.Beo();
                    }
                    c867241u = (C867241u) this.A01;
                    num = C0RG.A0j;
                }
                OneLineComposerView oneLineComposerView = c867241u.A00;
                C137276c1 c137276c1 = oneLineComposerView.A0e;
                if (c137276c1 != null) {
                    c137276c1.A01();
                }
                OneLineComposerView.A08(view, oneLineComposerView, num);
                i = 1660429447;
                break;
            case 2:
                iA05 = C0DX.A05(630895814);
                ReqContext reqContextA04 = C03H.A04("OneLineComposerView", ReqContextTypeResolver.resolveName(AnonymousClass000.A00(82)));
                try {
                    C867641y c867641y = (C867641y) this.A01;
                    Integer num2 = (Integer) this.A00;
                    OneLineComposerView oneLineComposerView2 = (OneLineComposerView) c867641y.A00.get();
                    if (oneLineComposerView2 != null) {
                        OneLineComposerView.A08(view, oneLineComposerView2, num2);
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = 1904079978;
                    break;
                } catch (Throwable th) {
                    if (reqContextA04 != null) {
                        try {
                            reqContextA04.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    C0DX.A0B(-2129968294, iA05);
                    throw th;
                }
            default:
                iA05 = C0DX.A05(-1460496328);
                AnonymousClass424 anonymousClass424 = (AnonymousClass424) this.A01;
                C92454Ub c92454Ub = (C92454Ub) this.A00;
                C24750yX.A0G(c92454Ub, 0);
                JNT jnt = c92454Ub.A01;
                if (jnt != null && (ebb = jnt.A00.A00.A06) != null) {
                    ebb.BjR(AbstractC165597oP.A00(57));
                }
                AnonymousClass423 anonymousClass423 = anonymousClass424.A00;
                Integer num3 = c92454Ub.A02;
                C24750yX.A0C(num3);
                anonymousClass423.A00(num3);
                i = -1699524408;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
