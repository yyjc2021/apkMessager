package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.AUv */
/* loaded from: classes5.dex */
public final class RunnableC21649AUv implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewEffectsControllerHandler$playEffect$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC164647mX A01;
    public final /* synthetic */ C166307po A02;
    public final /* synthetic */ EnumC171507zT A03;

    @NeverInline
    public RunnableC21649AUv(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX, C166307po c166307po, EnumC171507zT enumC171507zT) {
        this.A02 = c166307po;
        this.A00 = fbUserSession;
        this.A03 = enumC171507zT;
        this.A01 = interfaceC164647mX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC22066Af2 interfaceC22066Af2;
        C166307po c166307po = this.A02;
        C143916ny c143916ny = c166307po.A06;
        C273418w.A07(c143916ny.A03).A01();
        if (c143916ny.A02) {
            S3Y s3y = c143916ny.A01;
            if (s3y == null) {
                ViewGroup viewGroup = c143916ny.A00;
                if (viewGroup == null) {
                    return;
                }
                S3Y s3y2 = new S3Y(viewGroup.getContext());
                c143916ny.A01 = s3y2;
                viewGroup.addView(s3y2);
                s3y = c143916ny.A01;
                if (s3y == null) {
                    return;
                }
            }
            C199689cE c199689cE = (C199689cE) c166307po.A07.getValue();
            EnumC171507zT enumC171507zT = this.A03;
            InterfaceC164647mX interfaceC164647mX = this.A01;
            C36627Hac c36627Hac = new C36627Hac(9, s3y, c166307po);
            C24750yX.A0G(interfaceC164647mX, 2);
            C0K4 c0k4 = (C0K4) ((Map) c199689cE.A00.getValue()).get(enumC171507zT);
            if (c0k4 == null || (interfaceC22066Af2 = (InterfaceC22066Af2) c0k4.getValue()) == null) {
                return;
            }
            interfaceC22066Af2.Ct1(s3y, interfaceC164647mX, c36627Hac);
        }
    }
}
