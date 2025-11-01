package p000X;

import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;

/* renamed from: X.CyN */
/* loaded from: classes6.dex */
public final class C27600CyN {
    public C27191CqM A00;
    public BatteryStatsReader A01;
    public InterfaceC186928qq A02;
    public VideoRenderSurface A03;
    public String A04;

    public static void A00(C78333kU c78333kU, C27600CyN c27600CyN, Object obj, String str) {
        c78333kU.A03("MetaAiRsysSdkCall", str);
        c27600CyN.A00.A01.add(obj);
    }

    public final void A01(EnableAudioParameters enableAudioParameters) {
        C29976E3r c29976E3rA01 = C29976E3r.A01(enableAudioParameters, 49);
        InterfaceC186928qq interfaceC186928qq = this.A02;
        if (interfaceC186928qq != null) {
            c29976E3rA01.invoke(interfaceC186928qq);
        } else {
            A00(C78333kU.A00, this, c29976E3rA01, "EnableAudioParameters called before call object is available. Caching the action to execute later");
        }
    }

    public final void A02(String str) {
        C29702Dwv c29702Dwv = new C29702Dwv(str);
        InterfaceC186928qq interfaceC186928qq = this.A02;
        if (interfaceC186928qq != null) {
            c29702Dwv.invoke(interfaceC186928qq);
            return;
        }
        C78333kU.A01("MetaAiRsysSdkCall", "End called before call object is available. Caching the action to execute later");
        C27191CqM c27191CqM = this.A00;
        c27191CqM.A01.add(c29702Dwv);
        c27191CqM.A00 = true;
    }
}
