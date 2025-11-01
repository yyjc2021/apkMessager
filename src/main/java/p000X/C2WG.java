package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2WG */
/* loaded from: classes2.dex */
public final class C2WG {
    public final C273418w A00;
    public final InterfaceC76223ei A01;

    public C2WG(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = C273518x.A00(68033);
        this.A01 = new InterfaceC76223ei() { // from class: X.2WH
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C2WG A01;

            public C2WH(FbUserSession fbUserSession2, C2WG this) {
                c2wg = this;
                fbUserSession = fbUserSession2;
            }

            @Override // p000X.InterfaceC76223ei
            public final void CXC(Set set) {
                if (set.contains("orca_fetch_stories")) {
                    C2WG c2wg = c2wg;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C51442Pk c51442Pk = (C51442Pk) AbstractC29061Hl.A06(fbUserSession2, 65743);
                    ConcurrentMap concurrentMap = c51442Pk.A07;
                    ImmutableSet immutableSetA08 = ImmutableSet.A08(concurrentMap.keySet());
                    concurrentMap.clear();
                    SettableFuture settableFuture = new SettableFuture();
                    C24750yX.A0F(immutableSetA08);
                    c51442Pk.BeF(immutableSetA08, (Executor) c51442Pk.A03.A00.get(), new C61792r9(settableFuture, 25));
                    ConcurrentMap concurrentMap2 = c51442Pk.A06;
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) concurrentMap2.keySet());
                    concurrentMap2.clear();
                    C24750yX.A0F(immutableListCopyOf);
                    C31041Qx c31041QxA05 = C1E6.A05(settableFuture, c51442Pk.BeD(immutableListCopyOf));
                    CallableC62292rz callableC62292rz = new CallableC62292rz(c51442Pk, 3);
                    C26G c26g = C26G.A01;
                    C2AA.A02(new C62552sP((Function1) new C61882rI(4, c2wg, fbUserSession2), 8), c31041QxA05.A01(callableC62292rz, c26g), c26g);
                }
            }

            @Override // p000X.InterfaceC76223ei
            public /* synthetic */ void CXD(Set set, Map map) {
            }
        };
    }
}
