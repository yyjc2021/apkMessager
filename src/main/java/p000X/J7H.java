package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class J7H {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;

    public void A00(Context context, FbUserSession fbUserSession, C30769Ebg c30769Ebg) {
        try {
            ReqContext reqContextA04 = C03H.A04("ScreenResolver", 0);
            try {
                J4T j4t = (J4T) this.A02.get();
                C118825ig c118825igA00 = ((C36705Hbs) this.A01.get()).A01(fbUserSession, "ScreenResolver").A00(context);
                C40812JTn c40812JTn = (C40812JTn) C1C7.A03(j4t.A01, C1BN.A08(j4t.A00.get()), 115093);
                G4H g4h = new G4H();
                g4h.A02 = null;
                g4h.A00 = c30769Ebg;
                g4h.A01 = c40812JTn;
                g4h.A04 = c118825igA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                j4t.A02 = g4h;
                L02 l02A01 = g4h.A03;
                if (l02A01 == null) {
                    I8Q i8q = (I8Q) c30769Ebg.A0L(775705350, I8Q.class, -1495038476);
                    if (i8q == null) {
                        l02A01 = null;
                    } else {
                        l02A01 = C41935Js1.A01(new C41623Jke(), i8q, g4h.A04);
                    }
                }
                g4h.A03 = l02A01;
                G4H g4h2 = j4t.A02;
                Context context2 = g4h2.A04.A00;
                if (G4H.A00(g4h2) != null) {
                    AbstractC42032JuC.A01(((C36705Hbs) C28231Dh.A01(context2, 114764)).A01(C1BN.A06((InterfaceC90234Iy) AbstractC76803hP.A0G(context2)), "ScreenDataFetchSpec").A00(context2));
                    C24750yX.A0G(context2, 1);
                    C0CO.A02(null);
                    throw C0RU.createAndThrow();
                }
                Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
                if (activity == null) {
                    C18N.A0I(this.A00).DBI("ScreenResolver", "findContextOfType(context, Activity.class) returned null");
                    AbstractC10200Or.A09(context, null);
                } else {
                    AbstractC10200Or.A06(activity, null, 4);
                }
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } finally {
            }
        } catch (Exception e) {
            C18N.A0I(this.A00).softReport("ScreenResolver", e);
        }
    }
}
