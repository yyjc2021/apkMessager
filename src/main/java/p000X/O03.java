package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class O03 implements InterfaceC55939Rsq {
    public final C273418w A00 = ECG.A0M();

    @NeverInline
    public static final C1Ed A00(O03 o03) {
        return (C1Ed) C273418w.A0D(o03.A00);
    }

    public boolean A01(String str, boolean z) {
        C1Ed c1EdA00 = A00(this);
        C1DO c1do = C1DO.A0A;
        String strBGV = c1EdA00.BGV(c1do, "", 18860837781438967L);
        C24750yX.A0C(strBGV);
        if (strBGV.length() != 0 && !C18O.A0w(strBGV, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).contains(str)) {
            return false;
        }
        C1Ed c1EdA002 = A00(this);
        return z ? c1EdA002.Ac4(18297887826907853L) : c1EdA002.AcD(c1do, 18297887826907853L);
    }

    @Override // p000X.InterfaceC55939Rsq
    public String Ap0() {
        String strBGD = A00(this).BGD(18863642393772915L);
        C24750yX.A0C(strBGD);
        return strBGD;
    }

    @Override // p000X.InterfaceC55939Rsq
    public void BXv() {
    }

    @Override // p000X.InterfaceC55939Rsq
    public boolean BaL(String str) {
        String strBGV = A00(this).BGV(C1DO.A0A, "", 18863642393379696L);
        C24750yX.A0C(strBGV);
        if (strBGV.length() == 0 || C18O.A0w(strBGV, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).contains(str)) {
            return A00(this).Ac4(18300692439901618L);
        }
        return false;
    }

    @Override // p000X.InterfaceC55939Rsq
    public void BbH() {
    }

    @Override // p000X.InterfaceC55939Rsq
    public boolean BbJ() {
        return A00(this).Ac4(18297887827104462L);
    }
}
