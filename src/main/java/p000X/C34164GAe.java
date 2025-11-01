package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.RingtoneInfo;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.GAe */
/* loaded from: classes7.dex */
public final class C34164GAe {
    public final FbUserSession A00;
    public final ArrayList A01 = AnonymousClass001.A0t();
    public final Map A02 = AnonymousClass001.A0w();
    public final /* synthetic */ C34423GQp A03;

    public C34164GAe(FbUserSession fbUserSession, C34423GQp c34423GQp) {
        this.A03 = c34423GQp;
        this.A00 = fbUserSession;
    }

    public final void A00(String str, String str2, String str3) {
        boolean zA1W = AbstractC93744aC.A1W(str2);
        if (!str2.equals(C34423GQp.A0D)) {
            C34423GQp c34423GQp = this.A03;
            Context context = c34423GQp.A03;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (AbstractC78843lT.A00(context, uriA04) == null) {
                if (str2.equals(c34423GQp.A02())) {
                    C48c c48cEdit = c34423GQp.A07.edit();
                    c48cEdit.Co4(c34423GQp.A08);
                    c48cEdit.commit();
                    return;
                }
                return;
            }
        }
        RingtoneInfo ringtoneInfo = new RingtoneInfo();
        C2N6.A07(str, "displayName");
        ringtoneInfo.A00 = str;
        ringtoneInfo.A01 = str2;
        ringtoneInfo.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = this.A02;
        if (!map.containsKey(str2)) {
            boolean zEquals = ringtoneInfo.A02.equals("system");
            ArrayList arrayList = this.A01;
            if (zEquals) {
                arrayList.add(ringtoneInfo);
            } else {
                arrayList.add(zA1W ? 1 : 0, ringtoneInfo);
            }
        }
        map.put(str2, ringtoneInfo);
    }
}
