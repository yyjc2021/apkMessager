package p000X;

import android.content.res.Resources;
import com.facebook.rsys.call.gen.CallParticipant;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8xb */
/* loaded from: classes5.dex */
public final class C190228xb {
    public static final String A00(Resources resources, int i) {
        int i2;
        if (i == 2 || i == 3) {
            i2 = 2132035446;
        } else if (i != 6) {
            switch (i) {
                case 10:
                    i2 = 2132035476;
                    break;
                case 11:
                    i2 = 2132035482;
                    break;
                case 12:
                    i2 = 2132035485;
                    break;
                case 13:
                    i2 = 2132035457;
                    break;
                case 14:
                    i2 = 2132035472;
                    break;
                case 15:
                    i2 = 2132035462;
                    break;
                case 16:
                    i2 = 2132035483;
                    break;
                default:
                    return null;
            }
        } else {
            i2 = 2132035455;
        }
        return resources.getString(i2);
    }

    public static final String A01(Resources resources, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = 0;
        Integer[] numArr = {7, AbstractC165607oQ.A11(), 6, 2};
        do {
            int iIntValue = numArr[i].intValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((CallParticipant) it.next()).state == iIntValue) {
                        return A00(resources, iIntValue);
                    }
                }
            }
            i++;
        } while (i < 4);
        return resources.getString(2132035192);
    }
}
