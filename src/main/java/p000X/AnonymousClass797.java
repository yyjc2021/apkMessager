package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.797, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class AnonymousClass797 implements InterfaceC164377m3 {
    @Override // p000X.InterfaceC164377m3
    public HOV AXh(final ThreadKey threadKey) {
        if (this instanceof C5NY) {
            return (HOV) C273318u.A05(((C5NY) this).A00, 67141);
        }
        if (this instanceof C61V) {
            final C61V c61v = (C61V) this;
            C24750yX.A0G(threadKey, 0);
            return new HOV() { // from class: X.61q
                @Override // p000X.HOV
                public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                    HeterogeneousMap heterogeneousMap = (HeterogeneousMap) obj;
                    C24750yX.A0G(heterogeneousMap, 0);
                    C61V c61v2 = c61v;
                    C1279961d c1279961d = (C1279961d) c61v2.A0C.A00.get();
                    ThreadKey threadKey2 = threadKey;
                    C61Z c61z = (C61Z) heterogeneousMap.A00(c1279961d.Aid(threadKey2).A00);
                    C61Z c61z2 = (C61Z) heterogeneousMap.A00(((C1279761b) c61v2.A09.A00.get()).Aid(threadKey2).A00);
                    C61Z c61z3 = (C61Z) heterogeneousMap.A00(((C1279861c) c61v2.A0B.A00.get()).Aid(threadKey2).A00);
                    C61Z c61z4 = (C61Z) heterogeneousMap.A00(((C1279661a) c61v2.A07.A00.get()).Aid(threadKey2).A00);
                    C61Z c61z5 = (C61Z) heterogeneousMap.A00(((C61W) c61v2.A02.A00.get()).Aid(threadKey2).A00);
                    C61Z c61z6 = ((C1280261g) c61v2.A0I.A00.get()).A02() ? (C61Z) heterogeneousMap.A00(((C1280361h) c61v2.A0D.A00.get()).Aid(threadKey2).A00) : null;
                    C61Z c61z7 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323655113855519L) ? (C61Z) heterogeneousMap.A00(((C9WW) C273418w.A0D(c61v2.A08)).Aid(threadKey2).A00) : null;
                    c61v2.A03.A00.get();
                    FbUserSession fbUserSession = c61v2.A00;
                    C61Z c61z8 = C1280461i.A00(fbUserSession, threadKey2) ? (C61Z) heterogeneousMap.A00(((C133806Qf) c61v2.A04.A00.get()).Aid(threadKey2).A00) : null;
                    C61Z c61z9 = (C61Z) heterogeneousMap.A00(((C1280161f) c61v2.A0K.A00.get()).Aid(threadKey2).A00);
                    C61Z c61z10 = ((C1280561j) c61v2.A01.A00.get()).A00(fbUserSession, threadKey2) ? (C61Z) heterogeneousMap.A00(((C67F) c61v2.A0A.A00.get()).Aid(threadKey2).A00) : null;
                    c61v2.A0J.A00.get();
                    C61Z c61z11 = (C61Z) heterogeneousMap.A00(((C1280761l) c61v2.A0H.A00.get()).Aid(threadKey2).A00);
                    C61Z c61z12 = (threadKey2.A1R() || threadKey2.A15()) ? (C61Z) heterogeneousMap.A00(((C67G) c61v2.A0G.A00.get()).Aid(threadKey2).A00) : null;
                    C61Z c61z13 = ((C1280861m) c61v2.A05.A00.get()).A01(null, fbUserSession, threadKey2) ? (C61Z) heterogeneousMap.A00(((C188588uj) c61v2.A06.A00.get()).Aid(threadKey2).A00) : null;
                    c61v2.A0F.A00.get();
                    return new C6CO(c61z, c61z2, c61z3, c61z4, c61z5, c61z6, c61z7, c61z8, c61z9, c61z10, c61z11, c61z12, c61z13, C1281061o.A00(threadKey2) ? (C61Z) heterogeneousMap.A00(C7VZ.A00(fbUserSession, threadKey2).A00) : null, (C61Z) heterogeneousMap.A00(((C1280061e) c61v2.A0E.A00.get()).Aid(threadKey2).A00));
                }
            };
        }
        if (!(this instanceof AnonymousClass610)) {
            return C130336Bh.A00;
        }
        C24750yX.A0G(threadKey, 0);
        final C6C4 c6c4 = new C6C4(((AnonymousClass610) this).A00, threadKey);
        return new HOV() { // from class: X.6C5
            @Override // p000X.HOV
            public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                Map mapA0E;
                C186318pn c186318pn = (C186318pn) obj;
                C24750yX.A0G(c186318pn, 0);
                Map map = (Map) c186318pn.A01;
                Map mapA00 = map != null ? c6c4.A00(map) : C05A.A0E();
                Object obj3 = (InterfaceC140066gz) c186318pn.A00;
                if (obj3 != null) {
                    mapA0E = new LinkedHashMap();
                    ECS ecs = (ECS) obj3;
                    int count = ecs.mResultSet.getCount();
                    for (int i = 0; i < count; i++) {
                        mapA0E.put(String.valueOf(ecs.mResultSet.getLong(i, 0)), 1);
                    }
                } else {
                    mapA0E = C05A.A0E();
                }
                return C05A.A05(mapA00, mapA0E);
            }
        };
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163097jt AfB(ThreadKey threadKey) {
        if (!(this instanceof C112295Nw)) {
            return C112305Nx.A00;
        }
        C24750yX.A0G(threadKey, 0);
        return ((C112295Nw) this).A00.AfB(threadKey);
    }
}
