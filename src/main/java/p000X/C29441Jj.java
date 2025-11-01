package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.1Jj */
/* loaded from: classes2.dex */
public final class C29441Jj extends C4I6 {
    public int[] A00;
    public final Map A03;
    public final Executor A04;
    public final boolean A05;
    public final C29451Jk A06;
    public final C29451Jk A07;
    public final C29451Jk A08;
    public final C29451Jk A09;
    public final C0M4 A02 = new C271818c(49371);
    public final C0M4 A01 = new C271818c(16494);

    public C29441Jj() {
        C29451Jk c29451Jk = new C29451Jk();
        this.A09 = c29451Jk;
        c29451Jk.A00 = 0;
        C29451Jk c29451Jk2 = new C29451Jk();
        this.A07 = c29451Jk2;
        c29451Jk2.A00 = 1;
        C29451Jk c29451Jk3 = new C29451Jk();
        this.A06 = c29451Jk3;
        c29451Jk3.A00 = 3;
        C29451Jk c29451Jk4 = new C29451Jk();
        this.A08 = c29451Jk4;
        c29451Jk4.A00 = 4;
        this.A03 = new HashMap();
        this.A00 = new int[0];
        this.A04 = AbstractC29461Jl.A00();
        this.A05 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162571225873832L);
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return new AnonymousClass055(this.A00, null);
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "ttrc";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        int markerId = interfaceC09780Mr.getMarkerId();
        this.A04.execute(new C3ZO(this.A09, this, markerId));
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        short sAvJ = interfaceC09780Mr.AvJ();
        this.A04.execute(new C3ZO(sAvJ != 3 ? sAvJ != 4 ? this.A07 : this.A06 : this.A08, this, interfaceC09780Mr.getMarkerId()));
    }
}
