package p000X;

import com.facebook.common.util.TriState;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.protocol.params.FetchZeroTokenRequestParams;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Npy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49525Npy implements C4ZB {
    public final /* synthetic */ C48064Msy A00;

    public C49525Npy(C48064Msy c48064Msy) {
        this.A00 = c48064Msy;
    }

    public static void A00(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(new C49525Npy((C48064Msy) it.next()));
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        C48064Msy c48064Msy = this.A00;
        if (AnonymousClass001.A1U(c48064Msy.A02.get())) {
            return ImmutableList.m410of();
        }
        C0M4 c0m4 = c48064Msy.A00;
        C41771sF c41771sF = (C41771sF) c0m4.get();
        C1O2 c1o2 = C1O2.NORMAL;
        C1BN.A0G(AbstractC272018e.A05(65552));
        FetchZeroTokenRequestParams fetchZeroTokenRequestParamsA00 = ((C41791sH) c41771sF.A0B.get()).A00(c1o2, "login");
        C0M4 c0m42 = c48064Msy.A01;
        InterfaceC93664a3 interfaceC93664a3A0F = AbstractC44810L6p.A0F(c0m42);
        TriState triState = TriState.NO;
        C43S c43s = new C43S(triState, interfaceC93664a3A0F, fetchZeroTokenRequestParamsA00, null, "fetchZeroToken");
        C41771sF c41771sF2 = (C41771sF) c0m4.get();
        C1O2 c1o22 = C1O2.DIALTONE;
        AbstractC44810L6p.A1I(AbstractC272018e.A05(65552));
        return ImmutableList.m412of((Object) c43s, (Object) new C43S(triState, AbstractC44810L6p.A0F(c0m42), ((C41791sH) c41771sF2.A0B.get()).A00(c1o22, "login"), null, "fetchZeroTokenForDialtone"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        ZeroToken zeroToken = (ZeroToken) map.get("fetchZeroToken");
        if (zeroToken != null) {
            ((C41771sF) this.A00.A00.get()).A0L(zeroToken, C1O2.NORMAL);
        }
        ZeroToken zeroToken2 = (ZeroToken) map.get("fetchZeroTokenForDialtone");
        if (zeroToken2 != null) {
            ((C41771sF) this.A00.A00.get()).A0L(zeroToken2, C1O2.DIALTONE);
        }
    }
}
