package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.common.dextricks.DexStore;
import java.util.ArrayList;

/* renamed from: X.0Hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08840Hg {
    public static final AbstractC19670oU A00(Context context, Intent intent) {
        C0H5 c0h5A01 = C0H4.A01(context, intent, null, DexStore.DAYS_TO_MS_FACTOR, 0L);
        if (c0h5A01 == null) {
            return AbstractC18700mg.A00();
        }
        ArrayList arrayList = new ArrayList();
        String str = c0h5A01.A01;
        if (str != null) {
            arrayList.add(str);
        }
        return new C08850Hh(intent, arrayList);
    }
}
