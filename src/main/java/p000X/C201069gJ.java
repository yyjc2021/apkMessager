package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtcactivity.interfaces.DataSender;
import com.google.common.collect.ImmutableSet;
import java.nio.charset.Charset;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.9gJ */
/* loaded from: classes5.dex */
public final class C201069gJ {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(FbUserSession fbUserSession, ImmutableSet immutableSet, Collection collection) {
        if (((C177158Rg) C273418w.A0D(this.A02)).A0A(fbUserSession, false)) {
            try {
                String strA03 = C24750yX.A03(AnonymousClass001.A15().put("effects", new JSONArray((Collection) immutableSet)).put("user_id", AbstractC93744aC.A0f(this.A00, 66270)));
                Charset charsetForName = Charset.forName("UTF-8");
                C24750yX.A0C(charsetForName);
                byte[] bytes = strA03.getBytes(charsetForName);
                C24750yX.A0C(bytes);
                DataSender dataSender = (DataSender) AbstractC93754aD.A0m(this.A00, fbUserSession, 66893);
                if (collection == null) {
                    dataSender.sendDataMessageToPeers("available_interactive_effects", bytes);
                } else {
                    dataSender.sendDataMessageToPeers("available_interactive_effects", bytes, collection);
                }
            } catch (JSONException unused) {
                ((C35261ff) C273418w.A0D(this.A01)).A01("rtc_android_effects_available_json_encode_error");
            }
        }
    }
}
