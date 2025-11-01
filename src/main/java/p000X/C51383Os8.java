package p000X;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.Os8 */
/* loaded from: classes10.dex */
public final class C51383Os8 extends TextureView {
    public static final HeroPlayerSetting A0A;
    public long A00;
    public Surface A01;
    public C53860QhX A02;
    public C132016Je A03;
    public QG4 A04;
    public String A05;
    public boolean A06;
    public final int A07;
    public final C118835ih A08;
    public final C115635cD A09;

    static {
        C115265bY c115265bY = new C115265bY();
        c115265bY.A4K = true;
        c115265bY.A3C = "TransitionVideoPlayerV1";
        c115265bY.A7T = true;
        c115265bY.A2I = 60000L;
        c115265bY.A52 = true;
        c115265bY.A23 = 1;
        c115265bY.A0e = 12000;
        c115265bY.A0m = 60000;
        A0A = new HeroPlayerSetting(c115265bY);
    }

    public C51383Os8(Context context, int i) {
        super(context);
        this.A07 = i;
        HashMap mapA0w = AnonymousClass001.A0w();
        HeroPlayerSetting heroPlayerSetting = A0A;
        C115635cD c115635cDA03 = C115635cD.A03(context, null, null, null, heroPlayerSetting, InterfaceC51028Oim.A01, mapA0w, null, null);
        this.A09 = c115635cDA03;
        AtomicLong atomicLong = C118835ih.A0h;
        R9F r9f = new R9F(this);
        R9D r9d = new R9D();
        C118835ih c118835ih = new C118835ih(AnonymousClass001.A09(), AbstractC50863Ofy.A0L(AbstractC93744aC.A08("HeroPlayerInternalThread", -2)), new R9B(), r9d, r9f, c115635cDA03, null, heroPlayerSetting, AnonymousClass001.A0x());
        Boolean boolA0g = C18N.A0g();
        C118835ih.A0A(c118835ih, "setLooping: %s", boolA0g);
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, boolA0g, 19);
        this.A08 = c118835ih;
        this.A02 = new C53860QhX();
        this.A05 = "";
        setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC54158QxN(this));
    }

    public final void A00(long j) {
        C118835ih c118835ih = this.A08;
        C201019gE c201019gE = new C201019gE();
        c201019gE.A00 = (int) j;
        c201019gE.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c118835ih.A0Q(c201019gE, "");
    }
}
