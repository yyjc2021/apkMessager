package p000X;

import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;

/* renamed from: X.NqX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49556NqX implements OYd {
    public final /* synthetic */ C46192Lt2 A00;

    public C49556NqX(C46192Lt2 c46192Lt2) {
        this.A00 = c46192Lt2;
    }

    public static C46192Lt2 A00(C49556NqX c49556NqX) {
        C46192Lt2 c46192Lt2 = c49556NqX.A00;
        ((C48390N2d) c46192Lt2.A09.get()).A01("sso_login");
        return c46192Lt2;
    }

    @Override // p000X.OYd
    public void BnK() {
        C46192Lt2 c46192Lt2A00 = A00(this);
        AbstractC44813L6s.A0I(c46192Lt2A00).A0P(C46192Lt2.A03((FirstPartySsoSessionInfo) c46192Lt2A00.A02.get(0)), c46192Lt2A00.A02.size(), 1);
        AbstractC44815L6u.A1I(c46192Lt2A00, 0);
    }

    @Override // p000X.OYd
    public void BnL() {
        C46192Lt2 c46192Lt2A00 = A00(this);
        AbstractC44813L6s.A0I(c46192Lt2A00).A0P(C46192Lt2.A03((FirstPartySsoSessionInfo) c46192Lt2A00.A02.get(1)), c46192Lt2A00.A02.size(), 2);
        AbstractC44815L6u.A1I(c46192Lt2A00, 1);
    }

    @Override // p000X.OYd
    public void BnM() {
        C46192Lt2 c46192Lt2A00 = A00(this);
        AbstractC44813L6s.A0I(c46192Lt2A00).A0P(C46192Lt2.A03((FirstPartySsoSessionInfo) c46192Lt2A00.A02.get(2)), c46192Lt2A00.A02.size(), 3);
        AbstractC44815L6u.A1I(c46192Lt2A00, 2);
    }

    @Override // p000X.OYd
    public void ByG() {
        C46192Lt2 c46192Lt2A00 = A00(this);
        AbstractC44813L6s.A0I(c46192Lt2A00).A0P("", c46192Lt2A00.A02.size(), 1);
        C46192Lt2.A04(c46192Lt2A00);
    }

    @Override // p000X.OYd
    public void CDI() {
    }

    @Override // p000X.OYd
    public void CUn() {
        C46192Lt2 c46192Lt2 = this.A00;
        c46192Lt2.A1b(EnumC46585MGs.A07);
        C0M4 c0m4 = c46192Lt2.A06;
        NPK npkA0J = AbstractC44810L6p.A0J(c0m4);
        AnonymousClass066.A00(c46192Lt2.A00);
        EnumC46611MHt enumC46611MHt = EnumC46611MHt.A0D;
        C62112rg c62112rgA01 = NPK.A01(npkA0J);
        if (c62112rgA01.isSampled()) {
            AbstractC44811L6q.A0x(c62112rgA01, enumC46611MHt.name);
        }
        int size = c46192Lt2.A02.size();
        HashMap mapA0w = AnonymousClass001.A0w();
        NHM.A02(C0RG.A00, mapA0w, size);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(AbstractC44811L6q.A07(c46192Lt2, i).A08);
        }
        AbstractC93744aC.A1M(sbA0k, NHM.A00(C0RG.A15), mapA0w);
        NPK npkA0J2 = AbstractC44810L6p.A0J(c0m4);
        AnonymousClass066.A00(c46192Lt2.A00);
        npkA0J2.A0O(EnumC46611MHt.A2J, mapA0w);
    }
}
