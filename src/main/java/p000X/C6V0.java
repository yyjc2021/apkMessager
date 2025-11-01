package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6V0 */
/* loaded from: classes4.dex */
public final class C6V0 extends C79Z {
    public boolean A00;
    public final FbUserSession A01;
    public final InterfaceC162517ir A04;
    public final InterfaceC164467mE A05;
    public final EAJ A06;
    public final InterfaceC163717ku A07;
    public final InterfaceC1519378y A08;
    public final C6V3 A09;
    public final Context A0A;
    public final AbstractC90674Kz A0B;
    public final C6V1 A03 = (C6V1) AbstractC272018e.A05(67368);
    public final C273418w A02 = C273518x.A00(100584);

    public C6V0(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC163697ks interfaceC163697ks, InterfaceC162517ir interfaceC162517ir, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, EAJ eaj, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        this.A0A = context;
        this.A06 = eaj;
        this.A07 = interfaceC163717ku;
        this.A08 = interfaceC1519378y;
        this.A05 = interfaceC164467mE;
        this.A04 = interfaceC162517ir;
        this.A01 = fbUserSession;
        this.A0B = abstractC90674Kz;
        interfaceC163697ks.Cm5(this);
        AbstractC272018e.A05(67520);
        this.A09 = new C6V3(interfaceC164467mE.getContext(), interfaceC163717ku.BH4(), fbUserSession, abstractC90674Kz, eaj.BJM(), interfaceC141096ir, interfaceC165037nE);
    }

    public static final C135176Vn A00(C6V0 c6v0) {
        return (C135176Vn) C28231Dh.A01(c6v0.A05.getContext(), 68295);
    }

    public static final C135646Xp A01(C6V0 c6v0) {
        return (C135646Xp) C28231Dh.A01(c6v0.A05.getContext(), 67510);
    }

    public static final C135156Vl A02(C6V0 c6v0) {
        return (C135156Vl) C28231Dh.A01(c6v0.A05.getContext(), 82957);
    }

    public static final void A03(C6V0 c6v0) {
        Integer num;
        C6V3 c6v3 = c6v0.A09;
        C182218hm c182218hm = c6v3.A05;
        C135646Xp c135646XpA01 = A01(c6v0);
        if (c182218hm == null || !((num = c182218hm.A0E) == C0RG.A15 || num == C0RG.A0A)) {
            if (c135646XpA01.A06()) {
                c6v3.A07();
                return;
            }
            return;
        }
        Object obj = ((EDI) c135646XpA01).A00;
        if (obj != null) {
            C135656Xq c135656Xq = (C135656Xq) obj;
            if (c135656Xq.A09.A06()) {
                c135646XpA01.A06 = false;
                c135656Xq.A09.A03();
            }
        }
        Object obj2 = ((EDI) c6v0.A03).A00;
        if (obj2 != null) {
            ((C135706Xv) obj2).A00.A03();
        }
    }
}
