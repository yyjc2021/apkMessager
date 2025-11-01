package p000X;

import java.util.Map;

/* loaded from: classes6.dex */
public final class DWL implements InterfaceC30163EAx {
    public final /* synthetic */ C23341B4m A00;
    public final /* synthetic */ BRU A01;

    public DWL(C23341B4m c23341B4m, BRU bru) {
        this.A00 = c23341B4m;
        this.A01 = bru;
    }

    @Override // p000X.InterfaceC30163EAx
    public void Bfb() {
    }

    @Override // p000X.InterfaceC30163EAx
    public void Bfu(boolean z) {
        String str;
        String strA02;
        int i;
        String strA04;
        Long lValueOf;
        Long lValueOf2;
        String str2;
        Map mapA0E;
        C23341B4m c23341B4m = this.A00;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
        C2ON c2onA01 = C23341B4m.A01(c23341B4m);
        BRU bru = this.A01;
        String str3 = bru.A0B;
        if (z) {
            String str4 = bru.A08;
            str = bru.A0A;
            Integer numValueOf = Integer.valueOf(C23109AxG.A00(c23341B4m).A00);
            strA02 = C27840D9e.A02(c23341B4m);
            i = 0;
            long jA02 = C27862DAx.A02(str3);
            long jA01 = C27862DAx.A01(str4);
            if (str4 == null) {
                str = null;
            }
            strA04 = C27862DAx.A04(false, false, false);
            mapA0E = C18O.A0x("agent_index", AbstractC93754aD.A0s(numValueOf));
            lValueOf = Long.valueOf(jA02);
            lValueOf2 = Long.valueOf(jA01);
            str2 = "preview_screen_icebreaker_clicked";
        } else {
            String str5 = bru.A08;
            str = bru.A0A;
            strA02 = C27840D9e.A02(c23341B4m);
            i = 0;
            long jA022 = C27862DAx.A02(str3);
            long jA012 = C27862DAx.A01(str5);
            if (str5 == null) {
                str = null;
            }
            strA04 = C27862DAx.A04(false, false, false);
            lValueOf = Long.valueOf(jA022);
            lValueOf2 = Long.valueOf(jA012);
            str2 = "text_screen_icebreaker_clicked";
            mapA0E = C05A.A0E();
        }
        C27862DAx.A05(c2onA01, c27862DAxA0N, lValueOf, lValueOf2, str2, str, strA02, strA04, mapA0E, i);
    }

    @Override // p000X.InterfaceC30163EAx
    public void Bfv() {
        C23341B4m c23341B4m = this.A00;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
        C2ON c2onA01 = C23341B4m.A01(c23341B4m);
        BRU bru = this.A01;
        String str = bru.A0B;
        String str2 = bru.A08;
        String str3 = bru.A0A;
        String strA02 = C27840D9e.A02(c23341B4m);
        long jA02 = C27862DAx.A02(str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2onA01, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_icebreaker_impression", str3, strA02, C27862DAx.A04(false, false, false), C05A.A0E(), 0);
        if (C23341B4m.A04(c23341B4m).A0E) {
            C81093pf c81093pfA0O = AbstractC22357AkI.A0O(c23341B4m.A0Z);
            c81093pfA0O.A02 = true;
            c81093pfA0O.A0D("icebreakers_shown");
            C81093pf.A01(c81093pfA0O);
        }
    }

    @Override // p000X.InterfaceC30163EAx
    public void BhE() {
        C23938BRp c23938BRp;
        C23341B4m c23341B4m = this.A00;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
        C2ON c2onA01 = C23341B4m.A01(c23341B4m);
        BRU bru = this.A01;
        String str = bru.A0B;
        String str2 = bru.A08;
        String str3 = bru.A0A;
        C0WC c0wc = C23341B4m.A04(c23341B4m).A0D;
        c27862DAxA0N.A0A(c2onA01, (c0wc == null || (c23938BRp = (C23938BRp) c0wc.getValue()) == null) ? null : Integer.valueOf(c23938BRp.A00), str, str2, str3, C27840D9e.A02(c23341B4m), false, false, false);
    }

    @Override // p000X.InterfaceC30163EAx
    public void BhV() {
    }

    @Override // p000X.InterfaceC30163EAx
    public void Bhj() {
        C23341B4m c23341B4m = this.A00;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
        C2ON c2onA01 = C23341B4m.A01(c23341B4m);
        BRU bru = this.A01;
        c27862DAxA0N.A0B(c2onA01, Integer.valueOf(C23109AxG.A00(c23341B4m).A00), bru.A0B, bru.A08, C27840D9e.A02(c23341B4m), false, false);
    }

    @Override // p000X.InterfaceC30163EAx
    public void CFV() {
    }
}
