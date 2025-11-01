package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes7.dex */
public final class GID {
    public final C273418w A01 = C273318u.A00(131137);
    public final C273418w A00 = C273518x.A00(66068);

    public static final PendingIntent A00(Context context, GID gid, String str, String str2, String str3) {
        Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(469));
        intentA07.putExtra("page_id", str);
        intentA07.putExtra("sender_id", str2);
        intentA07.putExtra("action", str3);
        intentA07.setFlags(67108864);
        intentA07.putExtra("from_notification", true);
        C072409y c072409y = new C072409y();
        c072409y.A09();
        c072409y.A08();
        AbstractC93754aD.A15(context, intentA07, c072409y);
        return ECL.A02(context, gid.A01, c072409y);
    }
}
