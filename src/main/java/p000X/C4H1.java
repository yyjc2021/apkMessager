package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;

/* renamed from: X.4H1 */
/* loaded from: classes3.dex */
public final class C4H1 {
    public final C0M4 A00 = new C271818c(131160);
    public final LinkedList A01 = new LinkedList();

    @NeverInline
    public C4H1() {
    }

    public static void A00(C4H1 c4h1, ThreadKey threadKey, String str, int i) {
        LinkedList linkedList = c4h1.A01;
        synchronized (linkedList) {
            long jNow = ((InterfaceC17960lN) c4h1.A00.get()).now();
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s : %s, threadKey = %s, instanceKey = %d", AbstractC10760Rg.A0v(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(new Date(jNow)), " (", ")", jNow), str, threadKey == null ? StrictModeDI.empty : threadKey.A0z(), Integer.valueOf(i));
            while (linkedList.size() >= 250) {
                linkedList.removeFirst();
            }
            linkedList.add(strLocaleSafe);
        }
    }

    public void A01(ThreadKey threadKey, String str) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320085995962369L)) {
            A00(this, threadKey, str, threadKey == null ? 0 : threadKey.A0z().hashCode());
        }
    }
}
