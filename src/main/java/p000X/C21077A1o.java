package p000X;

import android.content.Context;
import android.view.animation.PathInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function0;

/* renamed from: X.A1o, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21077A1o {
    public static final InterfaceC89594Fw A0E;
    public static final InterfaceC89594Fw A0F;
    public static final InterfaceC89594Fw A0G;
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public AbstractC90674Kz A03;
    public A62 A04;
    public ThreadKey A05;
    public MigColorScheme A06;
    public MediaResource A07;
    public InterfaceC22258Aie A08;
    public C137926d9 A09;
    public C209579xs A0A;
    public C0K4 A0B;
    public Function0 A0C;
    public Function0 A0D;

    static {
        int iA00 = EnumC125495vT.A08.A00();
        PathInterpolator pathInterpolatorA00 = AbstractC22577Anw.A00(C0RG.A0j);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        A0F = new C2S0(pathInterpolatorA00, iA00);
        EnumC125495vT enumC125495vT = EnumC125495vT.A0E;
        A0G = new C2S0(AbstractC22577Anw.A00(C0RG.A15), enumC125495vT.A00());
        A0E = new C2S0(AbstractC22577Anw.A00(C0RG.A0N), enumC125495vT.A00());
    }

    public static final BT5 A00(C21077A1o c21077A1o) {
        Integer num = C0RG.A01;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "RecordingControlsWaveform");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA00.A03(anonymousClass488);
        InterfaceC89594Fw interfaceC89594Fw = A0G;
        c51932RwA00.A02 = interfaceC89594Fw;
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        c51932RwA00.A03(C2IU.A04);
        c51932RwA00.A02 = A0F;
        c51932RwA00.A01(0.75f);
        c51932RwA00.A02(0.75f);
        c51932RwA00.A05 = new C28311DUf(c21077A1o, 1);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "RecordingControlsButtons");
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A02 = interfaceC89594Fw;
        c51932RwA002.A01(0.0f);
        c51932RwA002.A02(0.0f);
        c51932RwA002.A03(C2IU.A08);
        c51932RwA002.A02 = A0E;
        Integer num2 = C0RG.A0N;
        c51932RwA002.A04(new C125505vU(num2, 100.0f));
        c51932RwA002.A05(new C125505vU(num2, 100.0f));
        return new BT5((AbstractC51872Rq) new C56568SHz(c51932RwA00, c51932RwA002), num, false, true);
    }

    public final void A01() {
        A62 a62 = this.A04;
        if (a62 != null) {
            A62.A03(a62, true);
            A62 a622 = this.A04;
            if (a622 != null) {
                a622.A04();
                InterfaceC22258Aie interfaceC22258Aie = this.A08;
                if (interfaceC22258Aie != null) {
                    interfaceC22258Aie.Bgq();
                    return;
                }
                return;
            }
        }
        C24750yX.A0O("audioRecordingAPI");
        throw C0RU.createAndThrow();
    }
}
