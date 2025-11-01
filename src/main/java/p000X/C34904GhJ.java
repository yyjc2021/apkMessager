package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.ModifyThreadParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhJ */
/* loaded from: classes7.dex */
public final class C34904GhJ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetThreadMuteUntilMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ModifyThreadParams modifyThreadParams = (ModifyThreadParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("mute_until", Long.toString(modifyThreadParams.A03.A00())));
        ThreadKey threadKey = modifyThreadParams.A02;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("t_%s/mute", threadKey == null ? modifyThreadParams.A09 : C18O.A0g(threadKey));
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "muteThread");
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
