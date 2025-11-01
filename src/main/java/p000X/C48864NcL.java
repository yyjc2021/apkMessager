package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.NcL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48864NcL implements C0L8 {
    public static final C48864NcL A00 = new C48864NcL();

    @Override // p000X.C0L8
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Object obj2 = ((C82663sU) obj).A00;
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        MX4 mx4A00 = N6Z.A00(obj2);
        M7P m7p = new M7P();
        m7p.A00 = mx4A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m7p;
    }
}
