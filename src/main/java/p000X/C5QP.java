package p000X;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: X.5QP, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5QP {
    public static final String A00(Context context, Integer num) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(num, 1);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? "notification_reply" : "forward_from_encrypted" : "forward_from_open" : "share";
        }
        int iOrdinal = AbstractC40711qG.A00(context).ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? "main_thread_view" : "bubbles" : "chat_heads";
    }

    public static final ArrayList A01(Context context, Integer num) {
        Long[] lArr;
        int i;
        long j;
        long j2;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(num, 1);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                lArr = new Long[2];
                lArr[0] = 227L;
                j2 = 224;
            } else if (iIntValue == 2) {
                lArr = new Long[2];
                lArr[0] = 227L;
                j2 = 225;
            } else if (iIntValue != 3) {
                lArr = new Long[1];
                j = 223;
            } else {
                lArr = new Long[2];
                lArr[0] = 227L;
                j2 = 226;
            }
            lArr[1] = Long.valueOf(j2);
            return AbstractC16250gj.A1E(lArr);
        }
        lArr = new Long[1];
        int iOrdinal = AbstractC40711qG.A00(context).ordinal();
        if (iOrdinal != 1) {
            i = 222;
            if (iOrdinal != 2) {
                i = 220;
            }
        } else {
            i = 221;
        }
        j = i;
        lArr[0] = Long.valueOf(j);
        return AbstractC16250gj.A1E(lArr);
    }
}
