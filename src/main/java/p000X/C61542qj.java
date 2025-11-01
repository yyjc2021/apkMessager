package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Set;

/* renamed from: X.2qj */
/* loaded from: classes2.dex */
public final class C61542qj implements C4EN {
    public String A00 = "";
    public Set A01;
    public final C56912gl A02;

    public C61542qj() {
        this.A01 = C18170lm.A00;
        C56912gl c56912gl = (C56912gl) C272118f.A01(67307);
        this.A02 = c56912gl;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36885295102559858L);
        C24750yX.A0C(strBGD);
        if (strBGD.length() > 0) {
            this.A01 = AbstractC12100Xa.A0x(AbstractC18130li.A0N(strBGD, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0));
            c56912gl.A00().A0T(this);
        }
    }

    @Override // p000X.C4EN
    public synchronized void Btt(C77453ij c77453ij) {
        this.A00 = AbstractC10760Rg.A0o(String.valueOf(c77453ij.A07), String.valueOf(c77453ij.A08), String.valueOf(c77453ij.A04), ':', ':');
    }

    @Override // p000X.C4EN
    public synchronized void Btv(C57032gx c57032gx) {
    }
}
