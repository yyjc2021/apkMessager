package p000X;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.PtF */
/* loaded from: classes10.dex */
public final class C52779PtF {
    public int A00;
    public InterfaceC55860RrE A01;
    public C53603QRd A02;
    public QQI A03;
    public ExecutorService A04;

    public final C54066QnY A00(C53461QIk c53461QIk, C53733QZw c53733QZw, InterfaceC55959RtF interfaceC55959RtF, C53678QWk c53678QWk, QKM qkm, PeU peU) {
        RCF rcf;
        C53603QRd c53603QRd = this.A02;
        int i = this.A00;
        QQI qqi = this.A03;
        C24750yX.A0G(qqi, 0);
        InterfaceC55738Rnd interfaceC55738Rnd = qqi.A0Z;
        InterfaceC55943Rsu interfaceC55943RsuAJ7 = interfaceC55738Rnd != null ? interfaceC55738Rnd.AJ7(peU) : null;
        InterfaceC55860RrE interfaceC55860RrE = this.A01;
        ExecutorService executorService = this.A04;
        InterfaceC56004Ru8 interfaceC56004Ru8 = qqi.A03;
        C24750yX.A0G(interfaceC56004Ru8, 5);
        C52652Pr0 c52652Pr0 = new C52652Pr0();
        c52652Pr0.A03 = qkm;
        c52652Pr0.A02 = c53678QWk;
        c52652Pr0.A00 = c53461QIk;
        c52652Pr0.A01 = interfaceC55959RtF;
        c52652Pr0.A04 = interfaceC56004Ru8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(c53603QRd, 1);
        C18O.A1O(interfaceC55860RrE, 5, executorService);
        C54066QnY c54066QnY = new C54066QnY();
        c54066QnY.A00 = i;
        c54066QnY.A02 = interfaceC55860RrE;
        c54066QnY.A0K = executorService;
        c54066QnY.A06 = qqi;
        c54066QnY.A0A = c52652Pr0;
        c54066QnY.A03 = c53733QZw;
        c54066QnY.A08 = peU;
        Map map = c53603QRd.A05;
        c54066QnY.A0B = AbstractC10760Rg.A0b(AnonymousClass001.A0c("waterfall_id", map), AnonymousClass001.A0c("asset_id", map), '_');
        c54066QnY.A0D = c53603QRd.A04;
        C51316OqH c51316OqH = qqi.A0A;
        if (c51316OqH == null) {
            throw AnonymousClass001.A0O();
        }
        c54066QnY.A01 = c51316OqH;
        c54066QnY.A04 = qqi.A0V;
        if (interfaceC55943RsuAJ7 != null) {
            rcf = new RCF();
            rcf.A00 = interfaceC55943RsuAJ7;
        } else {
            rcf = null;
        }
        c54066QnY.A07 = rcf;
        c54066QnY.A0G = AnonymousClass001.A0w();
        c54066QnY.A0I = AnonymousClass001.A0x();
        c54066QnY.A0J = AnonymousClass001.A0x();
        c54066QnY.A0H = AnonymousClass001.A0x();
        c54066QnY.A0F = AnonymousClass001.A0w();
        c54066QnY.A0E = AnonymousClass001.A0k();
        c54066QnY.A09 = EnumC52180Pel.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54066QnY;
    }
}
