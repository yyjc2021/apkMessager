package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GSb */
/* loaded from: classes7.dex */
public final class C34441GSb {
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final C273418w A07 = AbstractC93734aB.A0X();
    public int A00 = Integer.MIN_VALUE;
    public final ArrayList A08 = AnonymousClass001.A0t();
    public Integer A01 = C0RG.A00;

    public static final int A00(C34441GSb c34441GSb, Integer num) {
        switch (num.intValue()) {
            case 0:
                return c34441GSb.A06 ? 5 : 2;
            case 1:
            case 2:
            case 5:
                return !c34441GSb.A06 ? 1 : 6;
            case 3:
                return 3;
            case 4:
                return 4;
            case 6:
                return !c34441GSb.A06 ? 7 : 6;
            default:
                throw AnonymousClass001.A0L("Unsupported ChannelInviteLayoutMode");
        }
    }

    public static final int A01(InterfaceC36423HSd interfaceC36423HSd) {
        if (interfaceC36423HSd == EL0.A0z) {
            return 1;
        }
        if (interfaceC36423HSd == EL0.A0D) {
            return 2;
        }
        if (interfaceC36423HSd == EL0.A0T) {
            return 3;
        }
        if (interfaceC36423HSd == EL0.A10) {
            return 4;
        }
        if (interfaceC36423HSd == EL0.A0I) {
            return 7;
        }
        if (interfaceC36423HSd == EL0.A0n) {
            return 5;
        }
        if (interfaceC36423HSd == EL0.A0y) {
            return 6;
        }
        return interfaceC36423HSd == EL0.A0H ? 8 : Integer.MIN_VALUE;
    }

    public static final String A02(C34441GSb c34441GSb) {
        String str;
        int iIntValue = c34441GSb.A01.intValue();
        if (iIntValue == 5 || iIntValue == 2) {
            return "your_facebook_friends";
        }
        if (iIntValue != 1 || (str = c34441GSb.A04) == null) {
            return null;
        }
        return C24750yX.A04(str);
    }

    public static void A03(C62112rg c62112rg, C34441GSb c34441GSb) {
        c62112rg.A6X("group_id", c34441GSb.A02);
        c62112rg.A6X("thread_id", c34441GSb.A03);
    }

    private final void A04(InterfaceC36423HSd interfaceC36423HSd, String str, String str2, int i, int i2, boolean z) {
        if (this.A05 == null || this.A02 == null) {
            C18960nH.A0E("CommunityMessagingSearchSpecificLogger", "searchSessionId or groupId was not initialized!");
            return;
        }
        ArrayList arrayList = this.A08;
        boolean zContains = arrayList.contains(str);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A07), C18M.A00(2067));
        if (c62112rgA0A.isSampled()) {
            String str3 = this.A05;
            if (str3 == null) {
                C24750yX.A0O("searchSessionId");
                throw C0RU.createAndThrow();
            }
            c62112rgA0A.A7f("search_session_id", str3);
            A03(c62112rgA0A, this);
            ECJ.A12(c62112rgA0A, "surface", this.A00);
            c62112rgA0A.A6X("ui_section_position", C18N.A0l(i));
            c62112rgA0A.A6X("result_fbid", C18O.A0c(str));
            c62112rgA0A.A5N(AbstractC93724aA.A00(364), Boolean.valueOf(zContains));
            c62112rgA0A.A5N(AbstractC93724aA.A00(371), AbstractC22353AkE.A0q(z));
            c62112rgA0A.A7f("search_query_string", str2);
            ECJ.A12(c62112rgA0A, "ui_section", A01(interfaceC36423HSd));
            c62112rgA0A.A6X("result_index", C18N.A0l(i2));
            c62112rgA0A.A7f("suggested_group_name", A02(this));
            c62112rgA0A.Beo();
        }
        if (zContains) {
            int i3 = this.A00;
            if (i3 == 3 || i3 == 4) {
                arrayList.clear();
            }
        }
    }

    public final void A05(FO9 fo9, String str) {
        if (this.A05 == null || this.A02 == null) {
            C18960nH.A0E("CommunityMessagingSearchSpecificLogger", "searchSessionId or groupId  was not initialized!");
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A07), C18M.A00(2066));
        if (c62112rgA0A.isSampled()) {
            String str2 = this.A05;
            if (str2 == null) {
                C24750yX.A0O("searchSessionId");
                throw C0RU.createAndThrow();
            }
            c62112rgA0A.A7f("search_session_id", str2);
            c62112rgA0A.A7f("search_query_string", str);
            c62112rgA0A.A5q(fo9, C18M.A00(180));
            ECJ.A12(c62112rgA0A, "surface", this.A00);
            c62112rgA0A.Beo();
        }
    }

    public final void A06(InterfaceC36423HSd interfaceC36423HSd, String str, String str2, int i, int i2) {
        if (this.A05 == null || this.A02 == null) {
            C18960nH.A0E("CommunityMessagingSearchSpecificLogger", "searchSessionId or groupId was not initialized!");
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A07), C18M.A00(2069));
        if (c62112rgA0A.isSampled()) {
            String str3 = this.A05;
            if (str3 == null) {
                C24750yX.A0O("searchSessionId");
                throw C0RU.createAndThrow();
            }
            c62112rgA0A.A7f("search_session_id", str3);
            A03(c62112rgA0A, this);
            ECJ.A12(c62112rgA0A, "surface", this.A00);
            c62112rgA0A.A6X("ui_section_position", C18N.A0l(i));
            c62112rgA0A.A6X("search_query_length", C18N.A0l(str2.length()));
            c62112rgA0A.A6X("result_fbid", C18O.A0c(str));
            c62112rgA0A.A7f("search_query_string", str2);
            ECJ.A12(c62112rgA0A, "ui_section", A01(interfaceC36423HSd));
            c62112rgA0A.A6X("result_index", C18N.A0l(i2));
            c62112rgA0A.A7f("suggested_group_name", A02(this));
            c62112rgA0A.Beo();
        }
        this.A08.add(str);
    }

    public final void A07(Integer num) {
        C24750yX.A0G(num, 0);
        this.A00 = A00(this, num);
        this.A01 = num;
    }

    public final void A08(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C30244EEs c30244EEs = (C30244EEs) it.next();
            A04(c30244EEs.A08, c30244EEs.A0I, str, c30244EEs.A02, c30244EEs.A03, c30244EEs.A0P);
        }
    }

    public final void A09(List list, int i) {
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i + i2;
            A04(null, (String) it.next(), "", i3, i3, false);
            i2++;
        }
    }
}
