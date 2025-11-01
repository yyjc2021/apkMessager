package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.saved.server.UpdateSavedStateParams;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Gh4 */
/* loaded from: classes7.dex */
public final class C34889Gh4 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "UpdateSavedStateMethod";
    public C0M4 A00;
    public InterfaceC76673fl A01;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0034  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        String str2;
        Optional optional;
        UpdateSavedStateParams updateSavedStateParams = (UpdateSavedStateParams) obj;
        String str3 = ((FbUserSessionImpl) C1BN.A08(this.A00.get())).A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Optional optional2 = updateSavedStateParams.A04;
        if (optional2.isPresent()) {
            str = (String) optional2.get();
            str2 = "source_story_id";
        } else {
            Optional optional3 = updateSavedStateParams.A03;
            if (optional3.isPresent()) {
                str = (String) optional3.get();
                str2 = "object_id";
            } else {
                Optional optional4 = updateSavedStateParams.A06;
                if (!optional4.isPresent()) {
                    Optional optional5 = updateSavedStateParams.A02;
                    if (optional5.isPresent()) {
                        str = (String) optional5.get();
                        str2 = "message_id";
                    }
                    optional = updateSavedStateParams.A01;
                    if (optional.isPresent()) {
                        arrayListA0t.add(new BasicNameValuePair("list_id", (String) optional.get()));
                    }
                    arrayListA0t.add(new BasicNameValuePair("action", updateSavedStateParams.A00.toString()));
                    String str4 = updateSavedStateParams.A09;
                    Locale locale = Locale.US;
                    arrayListA0t.add(new BasicNameValuePair("surface", str4.toUpperCase(locale)));
                    arrayListA0t.add(new BasicNameValuePair("mechanism", updateSavedStateParams.A08.toUpperCase(locale)));
                    arrayListA0t.add(new BasicNameValuePair("tracking", (String) updateSavedStateParams.A05.orNull()));
                    return new C864740u(RequestPriority.INTERACTIVE, C0RG.A01, "updateSavedState", "POST", AbstractC10760Rg.A0Z(str3, "/saved"), arrayListA0t);
                }
                str = (String) optional4.get();
                str2 = "url";
            }
        }
        arrayListA0t.add(new BasicNameValuePair(str2, str));
        optional = updateSavedStateParams.A01;
        if (optional.isPresent()) {
        }
        arrayListA0t.add(new BasicNameValuePair("action", updateSavedStateParams.A00.toString()));
        String str42 = updateSavedStateParams.A09;
        Locale locale2 = Locale.US;
        arrayListA0t.add(new BasicNameValuePair("surface", str42.toUpperCase(locale2)));
        arrayListA0t.add(new BasicNameValuePair("mechanism", updateSavedStateParams.A08.toUpperCase(locale2)));
        arrayListA0t.add(new BasicNameValuePair("tracking", (String) updateSavedStateParams.A05.orNull()));
        return new C864740u(RequestPriority.INTERACTIVE, C0RG.A01, "updateSavedState", "POST", AbstractC10760Rg.A0Z(str3, "/saved"), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return Boolean.valueOf(C0FA.A0L(ECG.A0h(c867842a), false));
    }
}
