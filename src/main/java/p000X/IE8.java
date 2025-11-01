package p000X;

import com.facebook.messaging.notify.JoinRequestNotification;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class IE8 extends AbstractC37843Hyi {

    /* renamed from: $t */
    public final int f2241$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public IE8(Object obj, Object obj2, int i) {
        this.f2241$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        AbstractC62992t9 abstractC62992t9;
        Boolean boolA0g;
        switch (this.f2241$t) {
            case 0:
                GKW.A01(null, (GKW) this.A00, (JoinRequestNotification) this.A01);
                return;
            case 1:
            case 2:
            default:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                boolA0g = null;
                break;
            case 3:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                boolA0g = C18N.A0g();
                break;
        }
        abstractC62992t9.set(boolA0g);
    }
}
