package p000X;

import android.content.Context;
import java.util.HashMap;

/* renamed from: X.3JG */
/* loaded from: classes2.dex */
public final class C3JG {
    public final C273418w A00 = C273518x.A00(65995);
    public final C273418w A01 = C273318u.A00(114782);

    /* JADX WARN: Removed duplicated region for block: B:32:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, Integer num, String str, String str2) {
        String str3;
        C24750yX.A0G(str, 2);
        if (context != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("session_id", str);
            mapA0w.put("user_id", str2);
            if (num == null) {
                str3 = "";
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    str3 = "Abandon";
                } else if (iIntValue == 2) {
                    str3 = "Scroll";
                } else if (iIntValue == 3) {
                    str3 = "Tap";
                }
            }
            mapA0w.put("event_id", str3);
            C21L c21l = (C21L) C273418w.A0D(this.A00);
            HUN hun = (HUN) C273418w.A0D(this.A01);
            C32650FTk c32650FTk = new C32650FTk();
            c32650FTk.A00 = mapA0w;
            c21l.A01(context, c32650FTk, hun, "699924626438476");
        }
    }
}
