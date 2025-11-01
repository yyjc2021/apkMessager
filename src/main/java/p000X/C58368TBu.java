package p000X;

import com.facebook.messenger.nulltransport.NullTransport;
import redex.C$StoreFenceHelper;

/* renamed from: X.TBu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58368TBu {
    public C0M4 A00;
    public NullTransport mNullTransport;

    public static final C58368TBu A00(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C58368TBu c58368TBu = new C58368TBu();
        Integer num = C1C7.A00;
        c58368TBu.A00 = new C29931Lm(anonymousClass473, 82243);
        ((C4GJ) C1C7.A04(anonymousClass473, 16585)).A09(new C56244Ryt(c58368TBu, 17));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58368TBu;
    }
}
