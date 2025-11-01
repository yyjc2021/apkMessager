package p000X;

import java.util.List;

/* renamed from: X.SjX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57245SjX {
    public AnonymousClass033 A00;
    public C57124Set A01;

    public final boolean A00(long j) {
        Object obj;
        List list = this.A01.A01;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (((C57328SlS) obj).A02 == j) {
                break;
            }
            i++;
        }
        C57328SlS c57328SlS = (C57328SlS) obj;
        if (c57328SlS != null) {
            return c57328SlS.A09;
        }
        return false;
    }
}
