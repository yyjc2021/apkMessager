package p000X;

import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GRu */
/* loaded from: classes7.dex */
public abstract class AbstractC34435GRu {
    public static final C273418w A00 = C273518x.A00(100174);

    /* JADX WARN: Removed duplicated region for block: B:21:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("calling_class");
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(C18M.A00(1883));
        if (parcelableArrayListExtra != null) {
            z = parcelableArrayListExtra.isEmpty();
        }
        boolean z2 = !z;
        if (!C18M.A00(883).equals(stringExtra) || !z2) {
            return false;
        }
        G5N g5n = (G5N) C273418w.A0D(A00);
        g5n.A00.A01(g5n.A05, "contact_change_event");
        return true;
    }

    public static final boolean A01(List list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (ThreadKey.A0V(ECF.A0m(it))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A02(List list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (ThreadKey.A0W(ECF.A0m(it))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A03(List list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (ThreadKey.A0m(ECF.A0m(it))) {
                    return true;
                }
            }
        }
        return false;
    }
}
