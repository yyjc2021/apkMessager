package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.9KE */
/* loaded from: classes5.dex */
public final class C9KE extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Integer A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC34141dR enumC34141dR;
        C2JK c2jk;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "audio_lock_button");
        c51932RwA00.A03(C2IU.A03);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        c51932RwA00.A03(C2IU.A00);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        AbstractC165607oQ.A1R(c51932RwA00, MapboxConstants.ANIMATION_DURATION_SHORT);
        C2S1.A00(c479229a, c51932RwA00);
        C26T c26tA0Z = null;
        Integer num = this.A02;
        Integer num2 = C0RG.A0C;
        Integer num3 = num2;
        if (num != num2) {
            C29Y c29y = C29X.A02;
            Integer num4 = C0RG.A01;
            if (num != num4) {
                num2 = C0RG.A0N;
            }
            C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0O(null, num3, C5CC.A00(num2), 0), C0RG.A00, 0);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            MigColorScheme migColorScheme = this.A01;
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            if (num == num4) {
                enumC34141dR = EnumC34141dR.A26;
                c2jk = C2JK.SIZE_36;
            } else {
                enumC34141dR = EnumC34141dR.A3i;
                c2jk = C2JK.SIZE_32;
                num3 = C0RG.A0N;
            }
            int iA00 = C5CC.A00(num3);
            C79083lw c79083lwA05 = C79073lv.A05(c2h4A0V.A00);
            c79083lwA05.A2T(migColorScheme);
            c79083lwA05.A2R(c45761zk.A03(enumC34141dR, c2jk));
            c79083lwA05.A2U("");
            c79083lwA05.A2P(iA00);
            c79083lwA05.A2M(C18O.A1W(num, num4));
            ABH abhA00 = AbstractC202129iR.A00(EnumC41021qm.A04);
            C79073lv c79073lv = c79083lwA05.A01;
            c79073lv.A05 = abhA00;
            c79073lv.A00 = ((AbstractC88894Cm) c79083lwA05).A02.A01(2.0f);
            c79083lwA05.A2C("audio_lock_button");
            c26tA0Z = AbstractC165607oQ.A0Z(c79083lwA05.A2O(), c41681s6, c2h4A0V, c29xA0P);
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(c26tA0Z);
        return C2H5.A0V(c41681s62, c2h4A0V2);
    }
}
