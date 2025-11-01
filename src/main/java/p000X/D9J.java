package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class D9J {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final InterfaceC12540aG A00(D9J d9j) {
        return C273418w.A03(d9j.A00);
    }

    public static final void A01(C2ON c2on, D9J d9j, String str, String str2, String str3, String str4, String str5, boolean z) {
        String strA00 = D48.A01.A00(str2, str5);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9j.A00), C18M.A00(1612));
        if (c62112rgA0A.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            AbstractC22352AkD.A1E(c62112rgA0A, C05A.A0D(AbstractC22357AkI.A14("is_blocking_nux", z), C18N.A17("nux_type", str2), C18N.A17("regional_nux_type", str3), C18N.A17("nux_key", strA00), C18N.A17("thread_experience", str4)));
            c62112rgA0A.A5q(c2on, "entrypoint");
            c62112rgA0A.Beo();
        }
    }

    public final void A02(CNE cne, C2ON c2on, CNF cnf, String str, String str2, String str3, int i, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_ai_home_agent_click");
        if (c62112rgA0A.isSampled()) {
            AbstractC22361AkM.A19(c62112rgA0A, Long.valueOf(j), str, str2);
            C62112rg.A07(c62112rgA0A, "screen_type", i);
            c62112rgA0A.A5q(cnf, "section_name");
            c62112rgA0A.A5q(cne, "agent_creation_type");
            c62112rgA0A.A7f("extra_section_name", str3);
            AbstractC22356AkH.A16(c2on, c62112rgA0A);
        }
        DAQ.A01("agent_clicked", 283782991);
    }

    public final void A03(CNE cne, C2ON c2on, CNF cnf, String str, String str2, String str3, int i, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_ai_home_agent_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC22361AkM.A19(c62112rgA0A, Long.valueOf(j), str, str2);
            C62112rg.A07(c62112rgA0A, "screen_type", i);
            c62112rgA0A.A5q(cnf, "section_name");
            c62112rgA0A.A5q(cne, "agent_creation_type");
            c62112rgA0A.A7f("extra_section_name", str3);
            AbstractC22356AkH.A16(c2on, c62112rgA0A);
        }
    }

    public final void A04(CNE cne, C2ON c2on, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1619));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c2on, "entry_point");
            c62112rgA0A.A7f("persona_id", str);
            c62112rgA0A.A5q(cne, "agent_creation_type");
            c62112rgA0A.Beo();
        }
    }

    public final void A05(CNE cne, C2ON c2on, String str, String str2) {
        C24750yX.A0G(str2, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1609));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c2on, "entry_point");
            c62112rgA0A.A7f("agent_name", str);
            c62112rgA0A.A7f("persona_id", str2);
            c62112rgA0A.A5q(cne, "agent_creation_type");
            c62112rgA0A.Beo();
        }
    }

    public final void A06(C2ON c2on) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1611));
        if (c62112rgA0A.isSampled()) {
            AbstractC22356AkH.A16(c2on, c62112rgA0A);
        }
    }

    public final void A07(C2ON c2on) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1621));
        if (c62112rgA0A.isSampled()) {
            AbstractC22356AkH.A16(c2on, c62112rgA0A);
        }
    }

    @NeverInline
    public final void A08(C2ON c2on) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1622));
        if (c62112rgA0A.isSampled()) {
            AbstractC22356AkH.A16(c2on, c62112rgA0A);
        }
    }

    public final void A09(C2ON c2on, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1613));
        if (c62112rgA0A.isSampled()) {
            AbstractC22356AkH.A16(c2on, c62112rgA0A);
        }
        DAQ.A01("search_result_clicked", 283782991);
    }

    public final void A0A(C2ON c2on, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_ai_home_screen_shown");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c2on, "entry_point");
            c62112rgA0A.A5N("is_bloks", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
        String strValueOf = String.valueOf(c2on);
        DAQ.A00(283782991);
        if (strValueOf == null) {
            strValueOf = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        DAQ.A02("entry_point", strValueOf, 283782991);
    }

    public final void A0B(Integer num, String str, boolean z) {
        C24750yX.A0G(num, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1608));
        if (c62112rgA0A.isSampled()) {
            int iIntValue = num.intValue();
            c62112rgA0A.A5q(iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? EnumC26004CNe.SEND_MESSAGE : EnumC26004CNe.COPY_LINK : EnumC26004CNe.SHARE_LINK : EnumC26004CNe.SHARE_TO_FACEBOOK, "share_option");
            c62112rgA0A.A7f("persona_id", str);
            c62112rgA0A.A5q(z ? CNE.UGC : CNE.FIRST_PARTY, "agent_creation_type");
            c62112rgA0A.Beo();
        }
    }
}
