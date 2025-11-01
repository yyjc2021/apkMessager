package p000X;

import android.net.NetworkInfo;
import android.text.format.Time;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedList;

/* renamed from: X.5rw */
/* loaded from: classes4.dex */
public final class C123635rw {
    public final C17980lP A02 = (C17980lP) C272118f.A01(65752);
    public final LinkedList A01 = new LinkedList();
    public final LinkedList A00 = new LinkedList();

    @NeverInline
    public C123635rw() {
    }

    public static String A00(NetworkInfo networkInfo) {
        StringBuilder sbA0l = AnonymousClass001.A0l(256);
        sbA0l.append("NetworkInfo: ");
        if (networkInfo == null) {
            sbA0l.append(StrictModeDI.empty);
        } else {
            sbA0l.append("type: ");
            sbA0l.append(networkInfo.getTypeName());
            sbA0l.append("[");
            sbA0l.append(networkInfo.getSubtypeName());
            sbA0l.append("], state: ");
            sbA0l.append(networkInfo.getState());
            sbA0l.append("/");
            sbA0l.append(networkInfo.getDetailedState());
            sbA0l.append(", isAvailable: ");
            sbA0l.append(networkInfo.isAvailable());
            sbA0l.append(", isConnected: ");
            sbA0l.append(networkInfo.isConnected());
            sbA0l.append(", isConnectedOrConnecting: ");
            sbA0l.append(networkInfo.isConnectedOrConnecting());
        }
        return sbA0l.toString();
    }

    public synchronized void A01(Integer num, Integer num2) {
        LinkedList linkedList = this.A01;
        if (linkedList.size() >= 10) {
            linkedList.removeFirst();
        }
        Time time = new Time();
        time.set(System.currentTimeMillis());
        linkedList.addLast(StringFormatUtil.formatStrLocaleSafe("%s: %s %s", time.format3339(false), AbstractC120485m5.A00(num), AbstractC120495m6.A00(num2)));
    }
}
