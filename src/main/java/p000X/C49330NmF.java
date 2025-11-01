package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.http.interfaces.RequestPriority;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.NmF */
/* loaded from: classes9.dex */
public final class C49330NmF implements C4G0, CallerContextable {
    public static final CallerContext A09 = CallerContext.A06(C49330NmF.class);
    public static final String __redex_internal_original_name = "ConfigBackgroundServiceHandler";
    public C863740i A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;
    public Set A07;
    public Set A08;

    public static final C49330NmF A00(C45U c45u) {
        C49330NmF c49330NmF = new C49330NmF();
        AbstractC272018e.A0E(65947);
        c49330NmF.A02 = C271818c.A00(32921);
        c49330NmF.A08 = AbstractC272018e.A0C(null, 16970);
        c49330NmF.A05 = AbstractC93744aC.A0F();
        c49330NmF.A03 = AbstractC93744aC.A0H();
        c49330NmF.A01 = C271818c.A00(66262);
        c49330NmF.A04 = ECF.A0W(null, 32918);
        c49330NmF.A06 = c45u.BBz();
        c49330NmF.A07 = C28961Hb.A00(C272118f.A02(302), AbstractC272018e.A0C(null, 305));
        C863740i c863740i = new C863740i();
        c49330NmF.A00 = c863740i;
        c863740i.A08 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49330NmF;
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        if (!str.equals("configuration")) {
            throw AbstractC10760Rg.A04("Unhandled operation type: ", str);
        }
        try {
            FbUserSession fbUserSessionA0F = ECI.A0F(this.A06);
            C0M4 c0m4 = this.A01;
            if (!AbstractC93754aD.A1W(c0m4) || ((C4BJ) c0m4.get()).BZ1()) {
                return OperationResult.A02(EnumC37701k2.HTTP_400_AUTHENTICATION);
            }
            C0M4 c0m42 = this.A04;
            C28051Cd c28051CdA06 = ((C29051Hk) ((C43I) c0m42.get()).A00.get()).A06(AbstractC28041Cc.A0B, "config/configuration_last_fetch_build_id", true);
            C0M4 c0m43 = this.A05;
            long jAtr = C18N.A0Q(c0m43).Atr(c28051CdA06, 0);
            C272118f.A01(65933);
            int iA01 = BuildConstants.A01();
            if (jAtr != iA01) {
                C48c c48cA0V = C18P.A0V(c0m43);
                c48cA0V.Cph(((C43I) c0m42.get()).A01());
                c48cA0V.Ck8(c28051CdA06, iA01);
                c48cA0V.commit();
            }
            boolean z = c1nl.A00.getBoolean("forceFetch", false);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (OWB owb : this.A07) {
                C28051Cd c28051Cd = (C28051Cd) ((C43I) c0m42.get()).A01().A06(AnonymousClass001.A0Y(owb));
                long jA06 = C18O.A06(C18N.A0Q(c0m43), c28051Cd);
                long jB0X = owb.B0X();
                if (!z) {
                    C0M4 c0m44 = this.A03;
                    if (jA06 > C18P.A0D(c0m44) || C18P.A0D(c0m44) - jA06 > jB0X) {
                    }
                }
                AbstractC93754aD.A1A((InterfaceC17960lN) this.A03.get(), C18P.A0V(this.A05), c28051Cd);
                C4ZB c4zbAbL = owb.AbL(fbUserSessionA0F);
                if (c4zbAbL != null) {
                    arrayListA0t.add(c4zbAbL);
                }
            }
            RequestPriority requestPriority = z ? RequestPriority.INTERACTIVE : RequestPriority.CAN_WAIT;
            C863740i c863740i = this.A00;
            c863740i.A01 = requestPriority;
            ((C43M) this.A02.get()).A00(A09, c863740i, arrayListA0t, "handleFetchConfiguration");
            Iterator it = this.A08.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return OperationResult.A00;
        } catch (Exception e) {
            return new OperationResult(e);
        }
    }
}
