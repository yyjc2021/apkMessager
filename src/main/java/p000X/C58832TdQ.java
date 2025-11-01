package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import redex.C$StoreFenceHelper;

/* renamed from: X.TdQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58832TdQ implements C4EX, CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(C58832TdQ.class);
    public static final String __redex_internal_original_name = "RecentStickersLoader";
    public C475727j A00;
    public C4G2 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static final C58832TdQ A00(C45U c45u) {
        C58832TdQ c58832TdQ = new C58832TdQ();
        c58832TdQ.A02 = new C271918d((InterfaceC76673fl) null, 65947);
        c58832TdQ.A03 = C271818c.A00(16398);
        c58832TdQ.A04 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58832TdQ;
    }

    @Override // p000X.C4EX
    public void AEA() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A01 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
