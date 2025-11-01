package p000X;

import android.content.Context;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.http.historical.NetworkInfoMap;
import com.facebook.inject.FbInjector;

/* renamed from: X.N0n, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48370N0n {
    public Context A00;
    public C4EB A01;
    public NetworkInfoMap A02;
    public Context A03;
    public final C49Y A04;
    public final FbNetworkManager A05;
    public final C0M4 A06;

    public C48370N0n() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A04 = (C49Y) AbstractC93734aB.A12(contextA00);
        this.A05 = (FbNetworkManager) C272118f.A01(65824);
        this.A06 = C271818c.A00(65750);
        Context contextA002 = FbInjector.A00();
        this.A03 = contextA002;
        NetworkInfoMap networkInfoMap = NetworkInfoMap.A08;
        this.A02 = networkInfoMap;
        networkInfoMap.A04(contextA002.getFilesDir().toString(), "orca_network_map");
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(new C1Dq((C4DX) this.A04), new LAW(this, 3), C18M.A00(352));
        this.A01 = c28301DrA0N;
        c28301DrA0N.Cm1();
    }

    public void finalize() {
        int iA03 = C0DX.A03(719755103);
        try {
            C4EB c4eb = this.A01;
            if (c4eb != null) {
                c4eb.DGl();
            }
            C0DX.A09(-1171740017, iA03);
        } catch (Throwable th) {
            C0DX.A09(116035195, iA03);
            throw th;
        }
    }
}
