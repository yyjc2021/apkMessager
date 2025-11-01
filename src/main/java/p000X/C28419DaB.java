package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.admin.event.OnAdminTextFullImpressionEvent;

/* renamed from: X.DaB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28419DaB implements InterfaceC30531Og {
    public Context A00;
    public C2ON A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public ThreadKey A08;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C2J8 c2j8A0d;
        C2ON c2on;
        int i;
        EnumC25928CKa enumC25928CKa;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.admin.event.OnAdminTextFullImpressionEvent")) {
            throw C18P.A0c(str);
        }
        OnAdminTextFullImpressionEvent onAdminTextFullImpressionEvent = (OnAdminTextFullImpressionEvent) interfaceC872644c;
        C24750yX.A0G(onAdminTextFullImpressionEvent, 0);
        InterfaceC1519178w interfaceC1519178w = onAdminTextFullImpressionEvent.A00;
        if (!AbstractC22357AkI.A0P(this.A03).A1T(C18O.A0g(this.A08)) || !(interfaceC1519178w instanceof BWF)) {
            if (interfaceC1519178w instanceof C7JZ) {
                D9Z d9z = (D9Z) C273418w.A0D(this.A07);
                String str2 = ((C7JZ) interfaceC1519178w).A02;
                C24750yX.A0G(str2, 0);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9z.A00), "gen_ai_studio_msgr_creation_client_event");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA0A, "in_thread_profile_admin_text_impression");
                    AbstractC22363AkO.A1G(c62112rgA0A, "profile_fbid", str2);
                    return;
                }
                return;
            }
            return;
        }
        C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(this.A06);
        FbUserSession fbUserSession = this.A02;
        String str3 = onAdminTextFullImpressionEvent.A01;
        FbSharedPreferences fbSharedPreferencesA03 = C45401z8.A03(c45401z8A0Q);
        C29071Hm c29071HmA05 = C45401z8.A05(c45401z8A0Q);
        String strA00 = AbstractC93724aA.A00(1382);
        if (!fbSharedPreferencesA03.Ac7(C18O.A0K(c29071HmA05.A00(strA00), str3), false)) {
            BWF bwf = (BWF) interfaceC1519178w;
            int iIntValue = bwf.A03.intValue();
            if (iIntValue == 0) {
                enumC25928CKa = EnumC25928CKa.A0H;
            } else {
                if (iIntValue != zA0Q) {
                    throw C18N.A16();
                }
                enumC25928CKa = EnumC25928CKa.A0O;
            }
            ((C143036mS) C273418w.A0D(this.A05)).A0P(this.A00, fbUserSession, enumC25928CKa, bwf.A00, bwf.A04, false);
            C45401z8 c45401z8A0Q2 = AbstractC22357AkI.A0Q(this.A06);
            C18N.A1I(C45401z8.A02(c45401z8A0Q2), C18O.A0K(C45401z8.A04(c45401z8A0Q2, strA00), str3), zA0Q);
        }
        BWF bwf2 = (BWF) interfaceC1519178w;
        CQ1 cq1 = bwf2.A00;
        Integer num = bwf2.A03;
        if (cq1 instanceof C113505Ud) {
            int iIntValue2 = num.intValue();
            if (iIntValue2 == 0) {
                c2j8A0d = AbstractC22357AkI.A0d(this.A04);
                c2on = this.A01;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(c2on, zA0Q ? 1 : 0);
                i = 70;
            } else {
                if (iIntValue2 != zA0Q) {
                    throw C18N.A16();
                }
                c2j8A0d = AbstractC22357AkI.A0d(this.A04);
                c2on = this.A01;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(c2on, zA0Q ? 1 : 0);
                i = 87;
            }
            C2J8.A0F(c2on, c2j8A0d, i);
        }
    }
}
