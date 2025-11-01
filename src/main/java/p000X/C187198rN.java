package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.8rN */
/* loaded from: classes5.dex */
public final class C187198rN extends C4I1 {

    /* renamed from: $t */
    public final int f478$t;
    public final Object A00;

    public C187198rN(Object obj, int i) {
        this.f478$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4I1
    public void A03() {
        String strA09;
        if (this.f478$t == 0) {
            C40611px c40611px = (C40611px) this.A00;
            if (!c40611px.A0I() || (strA09 = c40611px.A09()) == null || strA09.length() == 0) {
                return;
            }
            C0M4 c0m4 = c40611px.A0C;
            C8JM.A07((C8JM) c0m4.get(), "link_call_start_succeeded", strA09);
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. url: %s.", "link_call_start_succeeded", strA09);
            C8JM.A06((C8JM) c0m4.get(), "milestone_join_session_mws_connect");
        }
    }

    @Override // p000X.C4I1
    public void A04() {
        if (this.f478$t == 0) {
            C40611px c40611px = (C40611px) this.A00;
            c40611px.A03 = false;
            c40611px.A04 = false;
            c40611px.A06 = false;
            c40611px.A05 = false;
            c40611px.A02 = null;
            c40611px.A08 = false;
            c40611px.A09 = false;
        }
    }

    @Override // p000X.C4I1
    public void A05() {
        if (this.f478$t == 0) {
            C40611px c40611px = (C40611px) this.A00;
            if (c40611px.A0I()) {
                C8JM c8jm = (C8JM) c40611px.A0C.get();
                String strA09 = c40611px.A09();
                C8JM.A07(c8jm, "call_ui_started", strA09);
                AbstractC165627oS.A1P(C78343kV.A03, "call_ui_started", strA09);
            }
        }
    }

    @Override // p000X.C4I1
    public void A08() {
        if (1 - this.f478$t == 0) {
            C40521pm.A00((C40521pm) this.A00);
        }
    }

    @Override // p000X.C4I1
    public boolean A0C(String str, int i) {
        if (this.f478$t != 0) {
            C40521pm.A00((C40521pm) this.A00);
            return false;
        }
        C40611px c40611px = (C40611px) this.A00;
        if (c40611px.A03) {
            C0M4 c0m4 = c40611px.A0C;
            C8JM c8jm = (C8JM) c0m4.get();
            String strA09 = c40611px.A09();
            C62112rg c62112rgA02 = AbstractC187008qz.A02();
            if (c62112rgA02.isSampled()) {
                AbstractC165637oT.A1B(c62112rgA02, "call_ended");
                C49W c49w = c8jm.A09;
                if (c49w.BV1()) {
                    C40531pn c40531pn = (C40531pn) c49w;
                    AbstractC165647oU.A10(c62112rgA02, c40531pn);
                    AbstractC165637oT.A1A(c62112rgA02, c40531pn);
                }
                C8JM.A04(c62112rgA02, c8jm);
                C8JM.A05(c62112rgA02, c8jm);
                C8JM.A03(c62112rgA02, c8jm);
                c62112rgA02.A6Z("event_details", ImmutableMap.m424of((Object) "call_end_reason", (Object) String.valueOf(i)));
                c62112rgA02.A7f("links_link_url", strA09);
                c62112rgA02.Beo();
            }
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s., Link: %s, Reason: %s", "call_ended", strA09, String.valueOf(i));
            C8JM.A06((C8JM) c0m4.get(), "milestone_join_session_end");
        }
        C40611px.A04(c40611px, null);
        return false;
    }
}
