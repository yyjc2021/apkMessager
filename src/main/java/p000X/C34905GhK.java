package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhK */
/* loaded from: classes7.dex */
public final class C34905GhK implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetThreadParticipantNicknameMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        ModifyThreadParams modifyThreadParams = (ModifyThreadParams) obj;
        ThreadKey threadKey = modifyThreadParams.A02;
        String strA0g = threadKey == null ? modifyThreadParams.A09 : C18O.A0g(threadKey);
        if (strA0g != null && !C24750yX.A0W("t_", 1, strA0g) && !C24750yX.A0W("{", 1, strA0g)) {
            strA0g = AbstractC10760Rg.A0Z("t_", strA0g);
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/nicknames", strA0g);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        ModifyThreadParams.NicknamePair nicknamePair = modifyThreadParams.A05;
        arrayListA0t.add(new BasicNameValuePair("participant_id", nicknamePair.A01));
        arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, modifyThreadParams.A08));
        String str2 = nicknamePair.A00;
        if (AbstractC29281Ij.A0A(str2)) {
            str = "DELETE";
        } else {
            arrayListA0t.add(new BasicNameValuePair("nickname", str2));
            str = "POST";
        }
        C864640t c864640t = new C864640t();
        c864640t.A0D = C18M.A00(2115);
        c864640t.A0E = str;
        ECH.A1H(c864640t, strLocaleSafe, arrayListA0t);
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
