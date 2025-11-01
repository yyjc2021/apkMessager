package p000X;

import com.facebook.msys.cql.dataclasses.ThreadMetadataAdapter;
import java.util.ArrayList;

/* renamed from: X.2JS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2JS extends ECS {
    public ThreadMetadataAdapter A00;

    public ArrayList A00() {
        int count = this.mResultSet.getCount();
        ArrayList arrayList = new ArrayList(count);
        for (int i = 0; i < count; i++) {
            arrayList.add(new C50802Ls(this, i));
        }
        return arrayList;
    }
}
