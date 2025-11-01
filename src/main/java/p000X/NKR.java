package p000X;

import com.facebook.video.creativeediting.model.FBMask;
import com.instagram.common.clips.model.ClipsMask;

/* loaded from: classes9.dex */
public final class NKR {
    public static final /* synthetic */ NKR A01 = new NKR();
    public static final FBMask A00 = A00(ClipsMask.A09);

    public static final FBMask A00(ClipsMask clipsMask) {
        String str = clipsMask.A07;
        C2N6.A07(str, "shapeType");
        float f = clipsMask.A00;
        float f2 = clipsMask.A01;
        float f3 = clipsMask.A03;
        float f4 = clipsMask.A02;
        boolean z = clipsMask.A08;
        Float f5 = clipsMask.A06;
        return new FBMask(clipsMask.A04, clipsMask.A05, f5, str, f, f2, f4, f3, z);
    }
}
