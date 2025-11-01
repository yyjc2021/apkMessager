package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlRectDrawer;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rf7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55308Rf7 extends C0RQ implements Function0 {
    public static final C55308Rf7 A00 = new C55308Rf7();

    public C55308Rf7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C55147Rb6 c55147Rb6 = new C55147Rb6();
        c55147Rb6.A02 = GlGenericDrawer.DEFAULT_VERTEX_SHADER_STRING;
        c55147Rb6.A01 = GlRectDrawer.FRAGMENT_SHADER;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55147Rb6;
    }
}
