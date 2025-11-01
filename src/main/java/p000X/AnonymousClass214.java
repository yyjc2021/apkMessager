package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

/* renamed from: X.214 */
/* loaded from: classes2.dex */
public final class AnonymousClass214 {
    public final C273418w A00 = C273518x.A00(131160);
    public final Deque A01 = new LinkedList();

    private final synchronized void A00(String str, String str2, Object... objArr) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s %s: %s", AnonymousClass216.A00(((InterfaceC17960lN) this.A00.A00.get()).now()), str, str2);
        Deque deque = this.A01;
        if (deque.size() == 5000) {
            deque.removeFirst();
        }
        deque.addLast(StringFormatUtil.formatStrLocaleSafe(strLocaleSafe, Arrays.copyOf(objArr, objArr.length)));
    }

    public void A01(String str, String str2, Throwable th) {
        C24750yX.A0G(th, 2);
        C18960nH.A0H(str, str2, th);
        A00(str, str2, th.getMessage());
    }

    public void A02(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        int length = objArr.length;
        Arrays.copyOf(objArr, length);
        A00(str, str2, Arrays.copyOf(objArr, length));
    }

    public void A03(String str, String str2, Object... objArr) {
        int length = objArr.length;
        C18960nH.A0N(str, str2, Arrays.copyOf(objArr, length));
        A00(str, str2, Arrays.copyOf(objArr, length));
    }
}
