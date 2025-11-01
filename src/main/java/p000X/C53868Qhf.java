package p000X;

import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qhf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53868Qhf {
    public static final C53868Qhf A06 = new C53868Qhf(-1, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 655360, false, 10);
    public float A00 = 30.0f;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public boolean A05;

    public C53868Qhf(int i, int i2, int i3, boolean z, int i4) {
        this.A04 = i;
        this.A03 = i2;
        this.A01 = i3;
        this.A02 = i4;
        this.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C53868Qhf A00(int i, int i2) {
        C53868Qhf c53868Qhf = new C53868Qhf();
        c53868Qhf.A04 = -1;
        c53868Qhf.A03 = i;
        c53868Qhf.A01 = i2;
        c53868Qhf.A00 = 30.0f;
        c53868Qhf.A02 = 10;
        c53868Qhf.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53868Qhf;
    }
}
