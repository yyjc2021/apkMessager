package p000X;

import android.database.DatabaseUtils;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import java.util.ArrayList;

/* renamed from: X.KIv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42723KIv implements Function {

    /* renamed from: $t */
    public final int f2433$t;

    public C42723KIv(int i) {
        this.f2433$t = i;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        switch (this.f2433$t) {
            case 0:
                return DatabaseUtils.sqlEscapeString(obj == null ? StrictModeDI.empty : obj.toString());
            case 1:
            case 2:
                return ((C58462jc) obj).A0y();
            case 3:
            case 4:
            case 5:
                return ((ThreadSummary) obj).A0l;
            case 6:
                return ((C58462jc) obj).A1K(892270485, 2025398817);
            case 7:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (immutableCollection == null) {
                    return arrayListA0t;
                }
                C4GG it = immutableCollection.iterator();
                while (it.hasNext()) {
                    I5J i5j = (I5J) AbstractC93734aB.A0V(it).A0K(632632009, I5J.class, -1181636035);
                    if (!AbstractC42030JuA.A09(i5j)) {
                        arrayListA0t.add(i5j);
                    }
                }
                return arrayListA0t;
            case 8:
            case 11:
            case 14:
                return C18N.A0K((C58462jc) obj, 869797367, -538753547);
            case 9:
            case 12:
            case 15:
                return ((HT4) obj).A0L(-227250431, C58462jc.class, 635826327);
            case 10:
            case 13:
                return ((HT4) obj).A0K(632632009, I5J.class, -1181636035);
            default:
                return null;
        }
    }
}
