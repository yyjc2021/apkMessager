package p000X;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSize;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.On6 */
/* loaded from: classes10.dex */
public final class C51215On6 implements ISurfaceVideoSink {
    public Surface A00;
    public SurfaceView A01;
    public IVideoSize A02;
    public Function3 A03;
    public final SurfaceHolderCallbackC54153QxF A04;
    public final Set A05;
    public final Function1 A06;

    public C51215On6(Function1 function1) {
        this.A06 = function1;
        this.A04 = new SurfaceHolderCallbackC54153QxF(this, 3);
        this.A05 = AbstractC165607oQ.A1B();
    }

    public static void A00(C51215On6 c51215On6) {
        SurfaceHolder holder;
        SurfaceView surfaceView = c51215On6.A01;
        if (surfaceView == null || (holder = surfaceView.getHolder()) == null) {
            return;
        }
        SurfaceHolderCallbackC54153QxF surfaceHolderCallbackC54153QxF = c51215On6.A04;
        holder.removeCallback(surfaceHolderCallbackC54153QxF);
        surfaceHolderCallbackC54153QxF.surfaceDestroyed(holder);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public void addSurfaceListener(Function1 function1) {
        C24750yX.A0G(function1, 0);
        this.A05.add(function1);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public Function3 getOnSinkParamsChanged() {
        return this.A03;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public IVideoSize getSinkSize() {
        return this.A02;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public Surface getSurface() {
        return this.A00;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void notifySourceSizeChanged(int i, int i2) {
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void release() {
        A00(this);
        this.A02 = null;
        A00(this);
        this.A01 = null;
        this.A02 = null;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public void removeSurfaceListener(Function1 function1) {
        C24750yX.A0G(function1, 0);
        this.A05.remove(function1);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void setOnSinkParamsChanged(Function3 function3) {
        this.A03 = function3;
        if (function3 != null) {
            function3.invoke(null, this.A02, null);
        }
    }

    public C51215On6() {
        this(null);
    }
}
