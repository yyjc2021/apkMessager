package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import java.util.regex.Matcher;

/* renamed from: X.Nzn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49810Nzn implements InterfaceC09450Kv {
    public C48029MsN A00;

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        C48029MsN c48029MsN;
        String str;
        C118825ig c118825ig;
        String str2;
        String strGroup;
        int iA00 = C0D8.A00(-118342478);
        C24750yX.A0G(intent, 1);
        if (AnonymousClass001.A1W("com.google.android.gms.auth.api.phone.SMS_RETRIEVED", intent)) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                i = -1454869312;
            } else {
                Object obj = extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.google.android.gms.common.api.Status");
                int i2 = ((Status) obj).A00;
                if (i2 != 0) {
                    if (i2 == 15) {
                        c48029MsN = this.A00;
                        str = null;
                        c118825ig = c48029MsN.A00;
                        str2 = "timeout";
                        C48029MsN.A00(c48029MsN, c118825ig, str2, str);
                    }
                    i = -1381266324;
                } else {
                    C47756Mnf c47756Mnf = (C47756Mnf) C272118f.A01(132470);
                    c48029MsN = this.A00;
                    C24750yX.A0G(c48029MsN, 1);
                    Object obj2 = extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                    AbstractC44810L6p.A1J(obj2);
                    Matcher matcher = c47756Mnf.A00.matcher((String) obj2);
                    if (!matcher.find() || (strGroup = matcher.group(2)) == null || strGroup.length() == 0) {
                        str = null;
                        c118825ig = c48029MsN.A00;
                        str2 = "error";
                        C48029MsN.A00(c48029MsN, c118825ig, str2, str);
                        i = -1381266324;
                    } else {
                        C48029MsN.A00(c48029MsN, c48029MsN.A00, "success", strGroup);
                        i = -1381266324;
                    }
                }
            }
        } else {
            i = -1381266324;
        }
        C0D8.A01(i, iA00);
    }
}
