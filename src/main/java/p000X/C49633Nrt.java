package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Nrt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49633Nrt implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f2906$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C49633Nrt(int i, long j, Object obj, Object obj2) {
        this.f2906$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        switch (this.f2906$t) {
            case 0:
                if (set.contains("trending_communities")) {
                    EE2 ee2 = (EE2) this.A02;
                    SettableFuture settableFutureA00 = EE2.A00((FbUserSession) this.A01, this.A00);
                    C273418w.A0J(ee2.A02, ee2.A03, settableFutureA00);
                    break;
                }
                break;
            case 1:
                if (set.contains("get_channel_creation_status_by_task_id")) {
                    ((Cx1) this.A02).A00((FbUserSession) this.A01, this.A00);
                    break;
                }
                break;
            default:
                C24750yX.A0G(set, 0);
                if (set.contains("get_community_leave_delete_status")) {
                    C46892MUz c46892MUz = (C46892MUz) this.A02;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    ((C52742Wq) AbstractC165617oR.A0m(c46892MUz.A02, anonymousClass473, 65699)).A0B(new C49639Nrz(5, this, anonymousClass473, c46892MUz), this.A00);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
