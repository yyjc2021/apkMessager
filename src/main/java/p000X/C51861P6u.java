package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSize;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.P6u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51861P6u extends AbstractC51863P6w {
    public int A00;
    public int A01;
    public int A02;
    public SurfaceTexture A03;
    public Surface A04;
    public C52654Pr2 A05;
    public QOM A06;
    public boolean A07;
    public boolean A08;
    public float[] A09;
    public Function3 A0A;
    public volatile boolean A0B;

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public void addSurfaceListener(Function1 function1) {
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public Function3 getOnSinkParamsChanged() {
        return this.A0A;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public IVideoSize getSinkSize() {
        return null;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public Surface getSurface() {
        return this.A04;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void notifySourceSizeChanged(int i, int i2) {
        this.A05.A04.A01().post(new RUK(this, i, i2));
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void release() {
        HandlerThreadC51365Orl handlerThreadC51365Orl = this.A05.A04;
        if (AbstractC165637oT.A1W(handlerThreadC51365Orl.getLooper())) {
            handlerThreadC51365Orl.A06.remove(this);
        } else {
            handlerThreadC51365Orl.A01().post(new RSH(this, handlerThreadC51365Orl));
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public void removeSurfaceListener(Function1 function1) {
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void setOnSinkParamsChanged(Function3 function3) {
        this.A0A = function3;
    }
}
