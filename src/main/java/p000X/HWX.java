package p000X;

import com.facebook.video.engine.api.VideoPlayerParams;

/* loaded from: classes8.dex */
public abstract class HWX {
    public static final EnumC36521HWy A00(C6J9 c6j9) {
        if (c6j9 != null) {
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            if (!videoPlayerParams.equals(new VideoPlayerParams(new C6J1()))) {
                boolean z = videoPlayerParams.A0Z != null;
                boolean z2 = videoPlayerParams.A1a;
                return z ? z2 ? EnumC36521HWy.A03 : videoPlayerParams.A1M ? EnumC36521HWy.A07 : EnumC36521HWy.A0A : z2 ? EnumC36521HWy.A05 : videoPlayerParams.A1M ? EnumC36521HWy.A09 : videoPlayerParams.A1I ? EnumC36521HWy.A02 : C24750yX.areEqual(c6j9.A02("CanAutoplayByPreviewKey"), true) ? EnumC36521HWy.A06 : C24750yX.areEqual(c6j9.A02("IsShortFormVideoKey"), true) ? EnumC36521HWy.A0C : EnumC36521HWy.A0B;
            }
        }
        return EnumC36521HWy.A0E;
    }
}
