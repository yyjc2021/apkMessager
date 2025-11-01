package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Gwb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35626Gwb implements InterfaceC76223ei {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ EE3 A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C35626Gwb(FbUserSession fbUserSession, EE3 ee3, int i, int i2, boolean z, boolean z2) {
        this.A03 = ee3;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A01 = i2;
        this.A05 = z;
        this.A04 = z2;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        if (set.contains("trending_community_channels")) {
            EE3 ee3 = this.A03;
            SettableFuture settableFutureA00 = EE3.A00(this.A02, this.A00, this.A01, this.A05, this.A04);
            C273418w.A0J(ee3.A02, ee3.A03, settableFutureA00);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
