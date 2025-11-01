package p000X;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Nrs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49632Nrs implements InterfaceC76223ei {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ Function2 A03;

    public C49632Nrs(C273418w c273418w, C273418w c273418w2, Function2 function2, long j) {
        this.A00 = j;
        this.A01 = c273418w;
        this.A03 = function2;
        this.A02 = c273418w2;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) {
        C24750yX.A0G(set, 0);
        if (set.contains("get_community_leave_delete_status")) {
            ((C52742Wq) C273418w.A0D(this.A01)).A0B(new C49639Nrz(8, this.A03, this.A02, this), this.A00);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
