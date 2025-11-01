package p000X;

import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.xapp.messaging.composer.permission.event.LaunchPermissionSettingsEvent;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DYS implements InterfaceC30136E9w {

    /* renamed from: $t */
    public final int f1374$t;
    public final Object A00;

    @NeverInline
    public DYS(Object obj, int i) {
        this.f1374$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC30136E9w
    public void Bu0() {
        C137236bs c137236bs;
        switch (this.f1374$t) {
            case 0:
                c137236bs = ((C24862Bmd) this.A00).A08;
                break;
            case 1:
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                c41999JtV.A0c = true;
                ((L77) c41999JtV.A0J.get()).A02();
                return;
            case 2:
                C89744Gn c89744Gn = ((C25208BsL) this.A00).A03;
                C170877yM c170877yM = new C170877yM();
                c170877yM.A02(new LaunchPermissionSettingsEvent());
                c89744Gn.A00(c170877yM);
                return;
            default:
                c137236bs = (C137236bs) this.A00;
                break;
        }
        AbstractC167517se.A02(c137236bs, new LaunchPermissionSettingsEvent());
    }

    @Override // p000X.InterfaceC30136E9w
    public void CSw() {
        C137236bs c137236bs;
        Class cls;
        switch (this.f1374$t) {
            case 0:
                c137236bs = ((C24862Bmd) this.A00).A08;
                cls = DYf.class;
                break;
            case 1:
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                c41999JtV.A0G.get();
                C6F3 c6f3 = new C6F3();
                Integer numA10 = AbstractC93734aB.A10();
                c6f3.A00 = numA10;
                c6f3.A01 = numA10;
                C41999JtV.A03(c41999JtV, new RequestPermissionsConfig(c6f3));
                return;
            case 2:
                C89744Gn c89744Gn = ((C25208BsL) this.A00).A03;
                C170877yM c170877yM = new C170877yM();
                c170877yM.A02(C7VO.A00(C22697Apx.class));
                c89744Gn.A00(c170877yM);
                return;
            default:
                c137236bs = (C137236bs) this.A00;
                cls = C70F.class;
                break;
        }
        AbstractC167517se.A02(c137236bs, C7VO.A00(cls));
    }
}
