package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.navigation.home.drawer.fragment.HomeDrawerSwipeStateController$DrawerSwipeAction;

/* renamed from: X.D4e */
/* loaded from: classes6.dex */
public final class C27787D4e {
    public C273418w A00;
    public C57162hE A01;
    public C22560Anf A02;
    public HomeDrawerSwipeStateController$DrawerSwipeAction A03;
    public InterfaceC30086E7x A04;
    public InterfaceC30087E7y A05;
    public InterfaceC30087E7y A06;
    public float A07;

    public static final float A00(Context context, C27787D4e c27787D4e, float f) {
        float f2;
        float fA02 = c27787D4e.A02(C18N.A0F(context));
        int iOrdinal = c27787D4e.A03.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            f2 = ((AbstractC49292Ff.A00(context) ? -1 : 1) * f) + fA02;
        } else {
            f2 = (AbstractC49292Ff.A00(context) ? -1 : 1) * f;
        }
        if (fA02 <= 0.0f) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Received drawer content width < 0: ");
            sbA0k.append(fA02);
            sbA0k.append(", raw translation: ");
            sbA0k.append(f);
            sbA0k.append(", transformedX: ");
            sbA0k.append(f2);
            C18960nH.A0G("HomeDrawerSwipeStateController", sbA0k.toString());
        }
        return AbstractC066207a.A01(f2, 0.0f, fA02);
    }

    public static final void A01(C41681s6 c41681s6, C27787D4e c27787D4e, InterfaceC30086E7x interfaceC30086E7x, InterfaceC30087E7y interfaceC30087E7y) {
        c27787D4e.A04 = interfaceC30086E7x;
        C273418w.A0G(c27787D4e.A00);
        C57162hE c57162hE = c27787D4e.A01;
        C24750yX.A0G(c57162hE, 1);
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1699150002, c57162hE);
        if (eventTrigger != null) {
            C27156Cpn c27156Cpn = new C27156Cpn();
            c27156Cpn.A00 = interfaceC30086E7x;
            c27156Cpn.A01 = interfaceC30087E7y;
            AbstractC165617oR.A1N(eventTrigger, c27156Cpn);
        }
    }

    public final float A02(Resources resources) {
        float f = this.A07;
        if (f > 0.0f) {
            return f;
        }
        float fA01 = C27826D8i.A00.A01(resources);
        this.A07 = fA01;
        return fA01;
    }
}
