package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class N2W {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public boolean A05;
    public final FbUserSession A08;
    public final C19p A09;
    public final C273418w A07 = AbstractC165607oQ.A0L();
    public final C273418w A06 = C273518x.A00(132724);

    public N2W() {
        C19p c19pA0L = AbstractC165627oS.A0L();
        this.A09 = c19pA0L;
        FbUserSession fbUserSessionA02 = c19pA0L.A02();
        this.A08 = fbUserSessionA02;
        AbstractC22360AkL.A1B(this.A06, fbUserSessionA02);
        this.A05 = C18N.A1X(C1CO.A08(), 36326506972273801L);
    }

    public final void A00(String str) {
        if (C273418w.A0C(this.A07).isMarkerOn(922164096, 1)) {
            C273418w.A0C(this.A07).markerPoint(922164096, 1, "stop_service");
            C273418w.A0C(this.A07).markerAnnotate(922164096, 1, "stop_reason", str);
            C273418w.A0C(this.A07).markerEnd(922164096, 1, (short) 3);
            this.A00 = 0;
            this.A03 = 0;
            this.A02 = 0;
            this.A01 = 0;
            this.A04 = 0;
        }
    }

    public final void A01(String str, int i, int i2) {
        this.A03++;
        if (!C273418w.A0C(this.A07).isMarkerOn(922164096, 1) || this.A03 > 5) {
            return;
        }
        C273418w.A0C(this.A07).markerPoint(922164096, 1, AbstractC10760Rg.A0V("stop_foreground_attempt_", this.A03));
        C273418w.A0C(this.A07).markerAnnotate(922164096, 1, AbstractC10760Rg.A0V("stop_foreground_reason_", this.A03), str);
        C273418w.A0C(this.A07).markerAnnotate(922164096, 1, "media_type_at_stop", i);
        C273418w.A0C(this.A07).markerAnnotate(922164096, 1, "media_count_at_stop", i2);
    }
}
