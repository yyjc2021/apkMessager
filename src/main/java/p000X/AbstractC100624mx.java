package p000X;

import java.io.File;
import java.util.ArrayList;

/* renamed from: X.4mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC100624mx {
    public static C0SJ A00(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        if (size != arrayList2.size()) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(size, arrayList2.size(), "processes has ", "; newestFilesUploaded has "));
        }
        C0SJ c0sj = new C0SJ(size);
        for (int i = 0; i < size; i++) {
            String str = (String) arrayList2.get(i);
            c0sj.put(arrayList.get(i), str != null ? new File(str) : null);
        }
        return c0sj;
    }
}
