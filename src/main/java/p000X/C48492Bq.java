package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.Map;

/* renamed from: X.2Bq */
/* loaded from: classes2.dex */
public final class C48492Bq implements InterfaceC89954Hn, C4LJ, InterfaceC76113eW {
    public final C0Js A00;
    public final C273418w A03 = C273518x.A00(67292);
    public final C273418w A02 = C273518x.A00(66005);
    public final C273418w A01 = C273518x.A00(67636);

    public C48492Bq() {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        this.A00 = awakeTimeSinceBootClock;
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
    }

    @Override // p000X.C4LJ
    public /* bridge */ /* synthetic */ Integer AnA() {
        return 2;
    }

    @Override // p000X.InterfaceC76113eW
    public void CEM(C672332t c672332t) {
        C24750yX.A0G(c672332t, 0);
        String str = c672332t.A0D;
        if (str != null) {
            C1PO c1po = (C1PO) C273418w.A0D(this.A01);
            c1po.A05.A01(new C55802eT(c672332t, this, str));
        }
    }

    @Override // p000X.InterfaceC76113eW
    public void CEN(final C672332t c672332t) {
        C24750yX.A0G(c672332t, 0);
        final String str = c672332t.A0D;
        C1PO c1po = (C1PO) C273418w.A0D(this.A01);
        c1po.A05.A01(new InterfaceC55812eU(c672332t, this, str) { // from class: X.3VT
            public final Long A00;
            public final String A01;
            public final String A02;
            public final String A03;
            public final String A04;
            public final String A05;

            {
                this.A04 = str == null ? "" : str;
                C0Js c0Js = this.A00;
                c0Js.now();
                this.A02 = c672332t.A0C;
                String str2 = c672332t.A0B;
                this.A05 = str2 == null ? "" : str2;
                String str3 = c672332t.A0K;
                this.A01 = str3 == null ? "" : str3;
                this.A00 = Long.valueOf(c0Js.now());
                this.A03 = str;
            }

            @Override // p000X.InterfaceC55812eU
            public Long Agx() {
                return this.A00;
            }

            @Override // p000X.InterfaceC873144l
            public String Aif() {
                return "DSPNavigationData";
            }

            @Override // p000X.InterfaceC55812eU
            public String Ajf() {
                return "external_navigation_class_name";
            }

            @Override // p000X.InterfaceC55812eU
            public String Ajg() {
                return "external_navigation";
            }

            @Override // p000X.InterfaceC55812eU
            public String Ajh() {
                return this.A01;
            }

            @Override // p000X.InterfaceC55812eU
            public String Amv() {
                return this.A02;
            }

            @Override // p000X.InterfaceC55812eU
            public String An0() {
                return this.A03;
            }

            @Override // p000X.InterfaceC873144l
            public String Aug() {
                return this.A04;
            }

            @Override // p000X.InterfaceC55812eU
            public String Axo() {
                return "";
            }

            @Override // p000X.InterfaceC55812eU
            public String BEu() {
                return "";
            }

            @Override // p000X.InterfaceC55812eU
            public String BEv() {
                return this.A05;
            }
        });
    }

    @Override // p000X.C4LJ
    public void CGq(final C48442Bl c48442Bl) {
        boolean zA1V;
        Object obj;
        AbstractC38141kx abstractC38141kx;
        AbstractC38141kx abstractC38141kxA0G;
        C24750yX.A0G(c48442Bl, 0);
        if (((C1SY) this.A03.A00.get()).A05) {
            Map mapA05 = c48442Bl.A05();
            final String strA0L = null;
            if (mapA05 != null && (obj = mapA05.get("last_event_context")) != null && (obj instanceof C2L6) && (abstractC38141kx = (AbstractC38141kx) obj) != null && (abstractC38141kxA0G = abstractC38141kx.A0G("event_trace_id")) != null) {
                strA0L = abstractC38141kxA0G.A0L();
            }
            C0M4 c0m4 = this.A01.A00;
            ((C1PO) c0m4.get()).A05.A01(new InterfaceC55812eU(this, c48442Bl, strA0L) { // from class: X.3VU
                public final Long A00;
                public final String A01;
                public final String A02;
                public final String A03;
                public final String A04;
                public final String A05;
                public final String A06;
                public final String A07;
                public final String A08;

                {
                    this.A05 = strA0L == null ? "" : strA0L;
                    C0Js c0Js = this.A00;
                    c0Js.now();
                    String str = c48442Bl.A05;
                    this.A08 = str == null ? "" : str;
                    this.A07 = c48442Bl.A04;
                    String str2 = c48442Bl.A03;
                    this.A02 = str2 != null ? str2 : "";
                    this.A01 = c48442Bl.A02;
                    this.A03 = (String) c48442Bl.A02("dest_module_uri");
                    this.A00 = Long.valueOf(c0Js.now());
                    this.A04 = strA0L;
                    this.A06 = (String) c48442Bl.A02("manual_logging_reason");
                }

                @Override // p000X.InterfaceC55812eU
                public Long Agx() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC873144l
                public String Aif() {
                    return "DSPNavigationData";
                }

                @Override // p000X.InterfaceC55812eU
                public String Ajf() {
                    return this.A01;
                }

                @Override // p000X.InterfaceC55812eU
                public String Ajg() {
                    return this.A02;
                }

                @Override // p000X.InterfaceC55812eU
                public String Ajh() {
                    return this.A03;
                }

                @Override // p000X.InterfaceC55812eU
                public String Amv() {
                    return "navigation_v2";
                }

                @Override // p000X.InterfaceC55812eU
                public String An0() {
                    return this.A04;
                }

                @Override // p000X.InterfaceC873144l
                public String Aug() {
                    return this.A05;
                }

                @Override // p000X.InterfaceC55812eU
                public String Axo() {
                    return this.A06;
                }

                @Override // p000X.InterfaceC55812eU
                public String BEu() {
                    return this.A07;
                }

                @Override // p000X.InterfaceC55812eU
                public String BEv() {
                    return this.A08;
                }
            });
            C1PN c1pn = (C1PN) C273418w.A0D(this.A02);
            if (c1pn.A09) {
                zA1V = c1pn.A08;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c1pn.A0A, 36318462498649998L);
                c1pn.A08 = zA1V;
                c1pn.A09 = true;
            }
            if (zA1V) {
                String strA00 = ((C1PO) c0m4.get()).A00(C0RG.A0Y);
                c48442Bl.A06(strA00, "trigger_id");
                ((C1PO) c0m4.get()).A01(null, strA00);
            }
        }
    }
}
