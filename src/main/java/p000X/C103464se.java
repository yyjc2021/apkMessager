package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.4se */
/* loaded from: classes4.dex */
public final class C103464se implements InterfaceC102524qX {
    public final L80 A00 = new C44835L7s(this, 6);
    public final C79B A01;

    public C103464se(final C79B __db) {
        this.A01 = __db;
    }

    @Override // p000X.InterfaceC102524qX
    public /* synthetic */ void BUK(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            DBUtil__DBUtil_androidKt.A02(this.A01, new C44819L7a(this, new C103604su((String) it.next(), str), 10), false, true);
        }
    }
}
