package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ew3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31937Ew3 extends C1H4 {
    public FbUserSession A00;
    public AbstractC874845h A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public ENZ A04;
    public Long A05;
    public String A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Long l;
        C2SV c2svA2N;
        HT4 ht4;
        Class cls;
        int i;
        PaginableList paginableListA0E;
        ImmutableList immutableList;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A00, new C480229l(migColorScheme.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        c2h4A00.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, this.A03, null, c41681s62.A0P(2132029837), null, zA1b ? 1 : 0, true, zA1b, zA1b, true));
        ENZ enz = this.A04;
        if (((C112265Nr) enz).A02 == 2) {
            Object obj = ((C112265Nr) enz).A04;
            if (obj instanceof C30794Ec5) {
                ht4 = (HT4) ((HT4) obj).A0V(C30793Ec4.class, -445326435);
                if (ht4 != null) {
                    cls = C31636Epz.class;
                    i = 1736438095;
                    paginableListA0E = ht4.A0E("buyer_hub_orders_paginating", cls, i);
                    if (paginableListA0E == null && (immutableList = paginableListA0E.list) != null && !immutableList.isEmpty()) {
                        C24750yX.A0C(c41681s62.A0C);
                        if (C24750yX.areEqual(this.A06, "user_inbox") && (l = this.A05) != null) {
                            C33711FuL c33711FuL = (C33711FuL) AbstractC272018e.A05(99606);
                            long jLongValue = l.longValue();
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33711FuL.A00), C18M.A00(1737));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A6X("consumer_id", Long.valueOf(jLongValue));
                                c62112rgA0A.Beo();
                            }
                        }
                        C2Sd c2SdA05 = C2SV.A05(c41681s62);
                        c2SdA05.A2W(this.A01);
                        AbstractC22353AkE.A1G(c2SdA05, migColorScheme);
                        c2SdA05.A0J();
                        c2SdA05.A2a(true);
                        c2svA2N = c2SdA05.A2N();
                    }
                }
                Ev2 ev2 = new Ev2();
                ev2.A00 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2svA2N = ev2;
            } else {
                if ((obj instanceof C30801EcE) && (ht4 = (HT4) ((HT4) obj).A0V(C30800EcD.class, -218184853)) != null) {
                    cls = C30799EcC.class;
                    i = -133633705;
                    paginableListA0E = ht4.A0E("buyer_hub_orders_paginating", cls, i);
                    if (paginableListA0E == null) {
                    }
                }
                Ev2 ev22 = new Ev2();
                ev22.A00 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2svA2N = ev22;
            }
        }
        return AbstractC165607oQ.A0Y(c2svA2N, c41681s6, c2h4A00, c29xA0d);
    }
}
