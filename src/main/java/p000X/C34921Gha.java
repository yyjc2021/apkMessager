package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Gha */
/* loaded from: classes7.dex */
public final class C34921Gha implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetThreadEphemeralityMethod";
    public final C77713jH A00 = (C77713jH) C272118f.A01(32774);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ModifyThreadParams modifyThreadParams = (ModifyThreadParams) obj;
        Preconditions.checkArgument(modifyThreadParams.A0C);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("offline_threading_id", AbstractC93744aC.A0j()));
        ThreadKey threadKey = modifyThreadParams.A02;
        String strA0g = threadKey == null ? modifyThreadParams.A09 : C18O.A0g(threadKey);
        arrayListA0t.add(new BasicNameValuePair("thread_key", strA0g));
        arrayListA0t.add(new BasicNameValuePair("new_thread_ttl", String.valueOf(modifyThreadParams.A00)));
        long j = modifyThreadParams.A00;
        if (j == EnumC182298hz.TTL_OFF.value) {
            j = modifyThreadParams.A01;
        }
        arrayListA0t.add(new BasicNameValuePair("xmat_ttl", String.valueOf(j)));
        if (strA0g != null && !C24750yX.A0W("t_", 1, strA0g) && !C24750yX.A0W("{", 1, strA0g)) {
            strA0g = AbstractC10760Rg.A0Z("t_", strA0g);
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/ephemeral_thread_modes", strA0g);
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "setThreadEphemeralMode");
        c864640t.A0F = strLocaleSafe;
        c864640t.A0J = arrayListA0t;
        c864640t.A06 = C0RG.A00;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
