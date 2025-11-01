package p000X;

import android.net.Uri;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class M1q extends L8R {
    public final HashMap A02(Set set) {
        C114045Wp c114045Wp;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            MZ9 mz9 = (MZ9) it.next();
            if (A01(mz9) && (c114045Wp = (C114045Wp) this.A01.BAh(mz9.A00())) != null) {
                File file = c114045Wp.A00;
                if (file.exists()) {
                    mapA0w.put(mz9, Uri.fromFile(file));
                }
            }
        }
        return mapA0w;
    }
}
