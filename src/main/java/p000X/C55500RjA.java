package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlRectDrawer;
import redex.C$StoreFenceHelper;

/* renamed from: X.RjA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55500RjA extends C55146Rb5 {
    public C55500RjA() {
        C55144Rb0 c55144Rb0 = new C55144Rb0();
        this.A01 = GlGenericDrawer.DEFAULT_VERTEX_SHADER_STRING;
        this.A00 = GlRectDrawer.FRAGMENT_SHADER;
        this.A02 = c55144Rb0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
