package p000X;

import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.quickinvite.protocol.methods.SendInviteMethod$Params;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhT */
/* loaded from: classes7.dex */
public final class C34914GhT implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SendInviteMethod";

    /* JADX WARN: Removed duplicated region for block: B:41:0x0016  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        boolean z;
        SendInviteMethod$Params sendInviteMethod$Params = (SendInviteMethod$Params) obj;
        Preconditions.checkNotNull(sendInviteMethod$Params.A01, "Product required");
        String str = sendInviteMethod$Params.A05;
        if (str == null && sendInviteMethod$Params.A02 == null) {
            z = false;
            if (sendInviteMethod$Params.A04 != null) {
            }
        } else {
            z = true;
        }
        Preconditions.checkArgument(z, "Recipient required");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("recipient_id", str));
        }
        String str2 = sendInviteMethod$Params.A03;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("message", str2));
        }
        String str3 = sendInviteMethod$Params.A04;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("phone", str3));
        }
        String str4 = sendInviteMethod$Params.A02;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("email", str4));
        }
        ImmutableMap immutableMap = sendInviteMethod$Params.A00;
        if (immutableMap != null && !immutableMap.isEmpty()) {
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
            while (c4ggA0S.hasNext()) {
                AbstractC93764aE.A11(c2l6A0v, c4ggA0S);
            }
            arrayListA0t.add(new BasicNameValuePair("context", c2l6A0v.toString()));
        }
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "graphQuickInviteSendInvite");
        c864640t.A0F = StringFormatUtil.formatStrLocaleSafe("%s/invites", Uri.encode("256002347743983"));
        c864640t.A0J = arrayListA0t;
        c864640t.A06 = C0RG.A0C;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
