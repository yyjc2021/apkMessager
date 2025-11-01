package p000X;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Random;

/* loaded from: classes7.dex */
public final class F56 extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        if (C18P.A1Q(66155)) {
            String str = ((H3B) C32393FEv.A00((C32393FEv) c34199GCc.A02, 70)).payload;
            C0M4 c0m4 = this.A01;
            c0m4.get();
            long jNextInt = new Random().nextInt();
            C0M4 c0m42 = this.A01;
            ((C5v7) c0m42.get()).A03(jNextInt, "trigger_source_iris");
            ((C5v7) c0m42.get()).A04(jNextInt, AnonymousClass000.A00(250));
            C5v7 c5v7 = (C5v7) c0m42.get();
            EnumC125695vq enumC125695vq = EnumC125695vq.IRIS;
            c5v7.A05(jNextInt, "delivery_channel", enumC125695vq.toString());
            if (str == null) {
                ((C5v7) c0m4.get()).A09(C0RG.A08, jNextInt);
                C78343kV.A03.A06("DeltaRtcMultiwaySignalingHandler", "Multiway Iris payload is null", new Object[0]);
                return;
            }
            try {
                ((LCi) this.A02.get()).A03(enumC125695vq, Long.valueOf(jNextInt), Base64.decode(str, 0), Math.round(str.length() * 0.6d));
            } catch (IllegalArgumentException e) {
                ((C5v7) c0m4.get()).A0A(C0RG.A07, e.getMessage(), jNextInt);
                C78343kV.A03.A06("DeltaRtcMultiwaySignalingHandler", "Error decoding multiway Iris payload", new Object[0]);
            }
        }
    }
}
