package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* loaded from: classes7.dex */
public final class G6I {
    public final GLA A00(Context context, C0X0 c0x0) {
        String string;
        int i;
        int iA04 = AbstractC93754aD.A04(context, c0x0, 1);
        Object objA01 = C272118f.A01(82921);
        C273418w c273418wA01 = C273318u.A01(context, 67053);
        C273418w c273418wA00 = C273518x.A00(82905);
        C273418w c273418wA0O = AbstractC165607oQ.A0O();
        C273418w c273418wA09 = AbstractC22354AkF.A09();
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = context.getSystemService("notification");
            C24750yX.A0K(systemService, AnonymousClass000.A00(318));
            int bubblePreference = ((NotificationManager) systemService).getBubblePreference();
            if (bubblePreference != 1) {
                i = 2132030789;
                if (bubblePreference != iA04) {
                    i = 2132030788;
                }
            } else {
                i = 2132030787;
            }
            string = context.getString(i);
        } else {
            string = null;
        }
        C24750yX.A0G(objA01, 1);
        Intent intentA00 = GPT.A00(context);
        GRY gryA00 = GRY.A00();
        GRY.A01(context, gryA00, 2132030790);
        gryA00.A00 = EnumC34131dQ.A1j;
        gryA00.A02 = new C35592Gut(context, intentA00, c0x0, c273418wA01, c273418wA00, c273418wA09, c273418wA0O);
        if (string != null) {
            gryA00.A07 = string;
        }
        return new GLA(gryA00);
    }
}
