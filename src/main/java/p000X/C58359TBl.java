package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TBl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58359TBl {
    public final TET A00;
    public final TET A01;

    public C58359TBl() {
        AnonymousClass033 anonymousClass033 = new AnonymousClass033(1);
        TET tet = new TET();
        tet.A00 = anonymousClass033;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tet;
        AnonymousClass033 anonymousClass0332 = new AnonymousClass033(1);
        TET tet2 = new TET();
        tet2.A00 = anonymousClass0332;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = tet2;
    }
}
