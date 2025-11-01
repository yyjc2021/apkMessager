package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;

/* renamed from: X.4rH */
/* loaded from: classes4.dex */
public final class C102914rH implements InterfaceC102534qY {
    public final L80 A00 = new C44835L7s(this, 2);
    public final C79B A01;

    public C102914rH(final C79B __db) {
        this.A01 = __db;
    }

    @Override // p000X.InterfaceC102534qY
    public /* synthetic */ C103684t2 BHX(C103674t1 c103674t1) {
        String str = c103674t1.A01;
        return (C103684t2) DBUtil__DBUtil_androidKt.A02(this.A01, new L7d(c103674t1.A00, str, 0), true, false);
    }
}
