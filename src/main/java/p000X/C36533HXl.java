package p000X;

import android.util.SparseArray;
import java.util.List;

/* renamed from: X.HXl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36533HXl implements InterfaceC44374Kvc {
    public final /* synthetic */ HTZ A00;

    public C36533HXl(HTZ htz) {
        this.A00 = htz;
    }

    @Override // p000X.InterfaceC44374Kvc
    public /* bridge */ /* synthetic */ Object get() {
        Object obj = this.A00.A06.get(135);
        if (!(obj instanceof List)) {
            return new SparseArray();
        }
        List list = (List) obj;
        SparseArray sparseArray = new SparseArray(list.size() / 2);
        for (int i = 0; i < list.size(); i += 2) {
            sparseArray.put(((Number) list.get(i)).intValue(), list.get(i + 1));
        }
        return sparseArray;
    }
}
