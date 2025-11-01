package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QK6 {
    public final C55146Rb5 A00;
    public final C52782PtI A01;
    public final C53524QMp A02;
    public final C53986QkR A03;
    public final C55145Rb1 A04;

    public QK6() {
        C53986QkR c53986QkR = new C53986QkR();
        C53524QMp c53524QMp = new C53524QMp();
        this.A02 = c53524QMp;
        C52782PtI c52782PtI = new C52782PtI();
        c52782PtI.A02 = 6408;
        c52782PtI.A04 = 0;
        c52782PtI.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c52782PtI;
        C55145Rb1 c55145Rb1 = new C55145Rb1();
        this.A04 = c55145Rb1;
        C55146Rb5 c55146Rb5 = new C55146Rb5();
        c55146Rb5.A01 = GlGenericDrawer.DEFAULT_VERTEX_SHADER_STRING;
        c55146Rb5.A00 = YuvConverter.FRAGMENT_SHADER;
        c55146Rb5.A02 = c55145Rb1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c55146Rb5;
        this.A03 = c53986QkR;
        c53524QMp.A00 = null;
    }
}
