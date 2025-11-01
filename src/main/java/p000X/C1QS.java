package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1QS */
/* loaded from: classes2.dex */
public final class C1QS implements InterfaceC875245n {
    public final boolean A00 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316675792055607L);

    @Override // p000X.InterfaceC875245n
    public C1Qe ALh() {
        return new C1Qe("video_playback_android", new C45W[]{new C1QX(new C30901Qj(new C1QV(), 201L)), new C1QX(new C30901Qj(new C1QV(), 501L)), new C1QX(new C30901Qj(new C1QV(), 1001L)), new C1QX(new C30901Qj(new C1QV(), 3001L))}, new C44H[]{new C1Qa(), new C1Qb(), new C1Qd("navigation_module"), new C1Qd("navigation_endpoint")}, 1904926);
    }

    @Override // p000X.InterfaceC875245n
    public boolean isEnabled() {
        return this.A00;
    }
}
