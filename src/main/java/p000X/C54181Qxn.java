package p000X;

import java.util.ArrayList;

/* renamed from: X.Qxn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54181Qxn implements C0U1 {
    public final /* synthetic */ String A00;

    public C54181Qxn(String str) {
        this.A00 = str;
    }

    @Override // p000X.C0U1
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        synchronized (QVO.A02) {
            C0SJ c0sj = QVO.A01;
            String str = this.A00;
            ArrayList arrayList = (ArrayList) c0sj.get(str);
            if (arrayList == null) {
                return;
            }
            c0sj.remove(str);
            for (int i = 0; i < arrayList.size(); i++) {
                ((C0U1) arrayList.get(i)).accept(obj);
            }
        }
    }
}
