package p000X;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import com.facebook.rsys.mosaicgrid.gen.FrameSize;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.9kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203159kI {
    public static final FrameSize A00(Context context) {
        int iIntValue;
        WindowManager windowManager;
        Display defaultDisplay;
        C24750yX.A0G(context, 0);
        Object systemService = context.getSystemService("window");
        Integer numValueOf = null;
        if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            numValueOf = Integer.valueOf(defaultDisplay.getRotation());
        }
        return (numValueOf == null || !((iIntValue = numValueOf.intValue()) == 1 || iIntValue == 3)) ? new FrameSize(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT) : new FrameSize(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
    }
}
