package p000X;

import com.facebook.smartcapture.logging.SmartCaptureQpl;

/* renamed from: X.Puu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52874Puu {
    public C52765Pt0 A00;
    public C174698Dn A01;
    public InterfaceC56158Rwx A02;
    public boolean A03;
    public volatile boolean A04;
    public volatile boolean A05;
    public volatile boolean A06;

    public void A00(Exception exc, Integer num) {
        C51784P2p c51784P2p;
        C174698Dn c174698Dn;
        int i;
        Integer num2;
        if (exc == null) {
            c51784P2p = C51784P2p.A01("Error when capturing photo.");
        } else {
            c51784P2p = new C51784P2p(exc.getMessage() != null ? exc.getMessage() : "Error when capturing photo.", exc);
        }
        AbstractC21080A2f.A00(c51784P2p, this.A02, this.A03 ? C0RG.A00 : num, "CaptureEventLoggingHandler", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, hashCode());
        if (!this.A04 && (num == C0RG.A0C || ((num == (num2 = C0RG.A00) && !this.A00.A01) || num != num2))) {
            this.A04 = true;
            this.A01.A00.C3c(7);
        }
        if (num == C0RG.A00) {
            c174698Dn = this.A01;
            i = 17;
        } else {
            if (num != C0RG.A0C) {
                return;
            }
            c174698Dn = this.A01;
            i = 18;
        }
        c174698Dn.A00.C3c(i);
    }

    public void A01(Integer num) {
        C174698Dn c174698Dn;
        int i;
        C52765Pt0 c52765Pt0 = this.A00;
        Integer num2 = C0RG.A00;
        if ((num == num2 && c52765Pt0.A02 && !c52765Pt0.A01 && c52765Pt0.A00 == num2) || this.A03 || ((num == (num2 = C0RG.A0N) && c52765Pt0.A00 != num2) || (num == (num2 = C0RG.A0C) && c52765Pt0.A01 && c52765Pt0.A00 == num2))) {
            AbstractC21080A2f.A01(this.A02, num2, "CaptureEventLoggingHandler", hashCode());
        }
        if (!this.A05 && (num == C0RG.A0C || ((num == num2 && !this.A00.A01) || num != num2))) {
            this.A05 = true;
            this.A01.A00.C3d(7);
        }
        if (num == num2) {
            c174698Dn = this.A01;
            i = 17;
        } else {
            if (num != C0RG.A0C) {
                return;
            }
            c174698Dn = this.A01;
            i = 18;
        }
        c174698Dn.A00.C3d(i);
    }

    public void A02(boolean z, Integer num) {
        C174698Dn c174698Dn;
        int i;
        this.A03 = z;
        if (!this.A06) {
            this.A06 = true;
            this.A01.A00.C3h(7);
        }
        if (num == C0RG.A00) {
            c174698Dn = this.A01;
            i = 17;
        } else {
            if (num != C0RG.A0C) {
                return;
            }
            c174698Dn = this.A01;
            i = 18;
        }
        c174698Dn.A00.C3h(i);
    }
}
