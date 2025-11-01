package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.msys.DgwNetworkSessionPluginImpl;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: X.1bP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33161bP {
    public final DgwNetworkSessionPluginImpl A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public C33161bP() {
        C273418w c273418wA00 = C273518x.A00(65938);
        this.A01 = c273418wA00;
        this.A03 = C273518x.A00(65939);
        this.A02 = C273518x.A00(67666);
        this.A05 = C273518x.A00(66076);
        this.A04 = C273518x.A00(65868);
        C33311bg c33311bg = DgwNetworkSessionPluginImpl.Companion;
        DGWClient dGWClientA00 = ((C1VO) c273418wA00.A00.get()).A00();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA00 = ((C1VQ) this.A03.A00.get()).A00();
        C24750yX.A0C(scheduledThreadPoolExecutorA00);
        this.A00 = new DgwNetworkSessionPluginImpl(dGWClientA00, scheduledThreadPoolExecutorA00);
    }

    public static final String A00(FbUserSession fbUserSession, C33161bP c33161bP) {
        C0M4 c0m4 = c33161bP.A04.A00;
        if (!((C1VZ) C273418w.A0D(((C33351bn) c0m4.get()).A02)).A00().enableFetchRegionHintFromWww) {
            return ((C54492bp) C273418w.A0D(c33161bP.A05)).A02(fbUserSession);
        }
        String strBGH = C273418w.A0B(((C33351bn) c0m4.get()).A04).BGH(C33351bn.A05);
        return strBGH == null ? "" : strBGH;
    }
}
