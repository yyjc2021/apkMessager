package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Set;

/* renamed from: X.EMl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30422EMl implements InterfaceC76223ei {
    public final /* synthetic */ C477928l A00;
    public final /* synthetic */ C475527g A01;
    public final /* synthetic */ InterfaceC90764Lk A02;
    public final /* synthetic */ ImmutableList A03;
    public final /* synthetic */ SettableFuture A04;

    public C30422EMl(C477928l c477928l, C475527g c475527g, InterfaceC90764Lk interfaceC90764Lk, ImmutableList immutableList, SettableFuture settableFuture) {
        this.A01 = c475527g;
        this.A00 = c477928l;
        this.A03 = immutableList;
        this.A04 = settableFuture;
        this.A02 = interfaceC90764Lk;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) {
        if (set.contains("orca_contact_list")) {
            C475527g.A03(this.A00, this.A01, new EDK(this, this, 31), null);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
