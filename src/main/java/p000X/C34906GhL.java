package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhL */
/* loaded from: classes7.dex */
public final class C34906GhL implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetThreadThemeMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        String str2;
        ModifyThreadParams modifyThreadParams = (ModifyThreadParams) obj;
        ThreadKey threadKey = modifyThreadParams.A02;
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("t_%s/threadcustomization", threadKey == null ? modifyThreadParams.A09 : C18O.A0g(threadKey));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        ThreadCustomization threadCustomization = modifyThreadParams.A04;
        if (modifyThreadParams.A0B) {
            if (C24750yX.areEqual(threadCustomization.A02, ThreadCustomization.A03.A02)) {
                str = "clear_icon";
                str2 = "true";
            } else {
                str = "emoji";
                str2 = threadCustomization.A02;
            }
            arrayListA0t.add(new BasicNameValuePair(str, str2));
        }
        arrayListA0t.add(new BasicNameValuePair("avatar_sticker_ikid", threadCustomization.A01));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, modifyThreadParams.A08), arrayListA0t);
        ECF.A1P(c864640tA0M, C18M.A00(2116));
        ECH.A1H(c864640tA0M, strLocaleSafe, arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
