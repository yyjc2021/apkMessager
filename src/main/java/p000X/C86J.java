package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.86J, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C86J implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C166877qy A01;
    public final C86I A02;
    public final InterfaceC22053Aep A03;
    public final boolean A04;

    public C86J(C86I c86i, InterfaceC22053Aep interfaceC22053Aep, boolean z) {
        C24750yX.A0G(interfaceC22053Aep, 1);
        C24750yX.A0G(c86i, 2);
        this.A03 = interfaceC22053Aep;
        this.A02 = c86i;
        this.A04 = z;
        this.A00 = EnumC149266xR.A0d;
        this.A01 = new C166877qy();
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        List list2 = list;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list2, 5);
        if (!this.A01.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mXA00 = C6EQ.A00(c131016Ek.A00);
        if (interfaceC164647mXA00 == null) {
            throw AnonymousClass001.A0O();
        }
        HeterogeneousMap heterogeneousMap = c131016Ek.A01.A01;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323715243463244L)) {
            list2 = C17700kr.A00;
        }
        return new C86K(c1gb, c44101wk, c6ba, heterogeneousMap, this.A02, this.A03, interfaceC164647mXA00, list2, i, this.A04);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
