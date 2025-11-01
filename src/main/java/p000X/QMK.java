package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QMK {
    public final /* synthetic */ C53937QjI A00;

    public QMK(C53937QjI c53937QjI) {
        this.A00 = c53937QjI;
    }

    public void A00(C51782P2n c51782P2n) {
        Map map = c51782P2n.mExtras;
        C18960nH.A0K("AudioPipelineController", "PlatformOutputError %s", c51782P2n, map != null ? map.get("fba_error_code") : StrictModeDI.empty);
        C53937QjI c53937QjI = this.A00;
        InterfaceC56158Rwx interfaceC56158Rwx = c53937QjI.A0J;
        long jA06 = AbstractC165607oQ.A06(c53937QjI);
        Map map2 = c51782P2n.mExtras;
        interfaceC56158Rwx.BfC(c51782P2n, "audio_pipeline_error", "debug", "PlatformOutputError", map2 != null ? AnonymousClass001.A0c("fba_error_code", map2) : null, jA06);
    }
}
