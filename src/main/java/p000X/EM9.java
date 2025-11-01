package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes7.dex */
public final class EM9 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public InterfaceC09450Kv A04;
    public Map A05;

    public final synchronized void A00(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (A02()) {
            Map map = this.A05;
            Queue arrayDeque = (Queue) map.get(str);
            if (arrayDeque == null) {
                C273418w.A0G(this.A03);
                arrayDeque = new ArrayDeque(C18N.A08(C1CO.A0B(this.A01, 0), 36592605965976588L));
                map.put(str, arrayDeque);
            }
            arrayDeque.add(StringFormatUtil.formatStrLocaleSafe("%d: %s", Long.valueOf(C273418w.A00(this.A02)), str2));
        }
    }

    public final synchronized void A01(String str, String str2, Object... objArr) {
        C24750yX.A0G(str, 0);
        A00(str, StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArr, objArr.length)));
    }

    public final boolean A02() {
        this.A03.A00.get();
        C24750yX.A0G(this.A01, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311130989202195L);
    }
}
