package p000X;

import java.util.ArrayList;

/* renamed from: X.2JT */
/* loaded from: classes2.dex */
public final class C2JT extends ECS {
    public ArrayList A00() {
        int count = this.mResultSet.getCount();
        ArrayList arrayList = new ArrayList(count);
        for (int i = 0; i < count; i++) {
            arrayList.add(new C50792Lr(this, i));
        }
        return arrayList;
    }
}
