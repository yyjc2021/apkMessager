package p000X;

import android.util.Log;
import com.facebook.rsys.rtc.RSVideoFrame;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import org.webrtc.VideoSink;

/* renamed from: X.Oml */
/* loaded from: classes10.dex */
public abstract class AbstractC51210Oml extends P4V implements InterfaceC55554RkN {
    public Function3 A00;
    public final Map A01 = C18N.A10();
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, Oln.A00);

    @Override // p000X.P4V, com.facebook.rsys.videorender.gen.VideoRenderProxy
    public void renderFrame(RSVideoFrame rSVideoFrame, Object obj, int i) {
        C24750yX.A0I(rSVideoFrame, obj);
        if ((obj instanceof VideoSink) || (obj instanceof InterfaceC55703Rn4)) {
            super.renderFrame(rSVideoFrame, obj, i);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC50865Og0.A1T(obj, "Cannot render frame on unknown target type: ", sbA0k);
        Log.e("Hera.VideoRenderProxy", sbA0k.toString());
    }
}
