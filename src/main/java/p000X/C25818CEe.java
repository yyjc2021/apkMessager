package p000X;

import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;

/* renamed from: X.CEe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25818CEe extends AudioStateManagerListener {
    public final /* synthetic */ MetaAiRsysSdkRealTimeSession A00;

    public C25818CEe(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession) {
        this.A00 = metaAiRsysSdkRealTimeSession;
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener
    public void onError(String str) {
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener
    public void onFirstFramePlayed() {
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener
    public void onFirstFrameRecorded() {
        D3V d3v = (D3V) this.A00.A0E.getValue();
        d3v.A00 = true;
        D3V.A00(d3v, AbstractC165607oQ.A0u(d3v.A03));
        ConnectFunnel.CProxy.markPoint(d3v.A05, 24, null);
    }

    public C25818CEe() {
    }
}
