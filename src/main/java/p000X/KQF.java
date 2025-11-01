package p000X;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public abstract class KQF implements Iterable {
    public static void A00(Context context, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw AnonymousClass001.A0P("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        context.startActivities(intentArr, null);
    }
}
