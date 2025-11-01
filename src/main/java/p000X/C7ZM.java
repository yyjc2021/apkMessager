package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.7ZM */
/* loaded from: classes4.dex */
public final class C7ZM {
    public final Context A00 = FbInjector.A00();

    public String A00(List list) {
        Resources resources;
        int i;
        Object[] array;
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            resources = this.A00.getResources();
            i = 2132029337;
        } else if (list.size() == 2) {
            resources = this.A00.getResources();
            i = 2132029334;
        } else {
            if (list.size() != 3) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(list.subList(0, 3));
                AnonymousClass001.A1J(arrayListA0v, list.size() - 3);
                resources = this.A00.getResources();
                i = 2132029335;
                array = arrayListA0v.toArray();
                return resources.getString(i, array);
            }
            resources = this.A00.getResources();
            i = 2132029338;
        }
        array = list.toArray();
        return resources.getString(i, array);
    }
}
