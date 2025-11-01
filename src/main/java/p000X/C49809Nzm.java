package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import java.util.regex.Matcher;

/* renamed from: X.Nzm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49809Nzm implements InterfaceC09450Kv {
    public C48037MsX A00;

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        String strGroup;
        int iA00 = C0D8.A00(-683053224);
        C24750yX.A0G(intent, 1);
        ND9 nd9 = new ND9(false);
        if (AnonymousClass001.A1W("com.google.android.gms.auth.api.phone.SMS_RETRIEVED", intent)) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                i = -1244396874;
            } else {
                Object obj = extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.google.android.gms.common.api.Status");
                if (((Status) obj).A00 == 0) {
                    C24750yX.A0G(this.A00, 1);
                    Object obj2 = extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                    AbstractC44810L6p.A1J(obj2);
                    Matcher matcher = nd9.A01.matcher((String) obj2);
                    if (!matcher.find() || (strGroup = matcher.group(2)) == null || strGroup.length() == 0) {
                        ((L8B) C273418w.A0D(nd9.A00)).A0B("Invalid code");
                    } else {
                        L8B.A00(L8C.A0D, (L8B) C273418w.A0D(nd9.A00), C0RG.A0s, C0RG.A01, C0RG.A0Y, C0RG.A1O);
                    }
                }
                i = -2029231840;
            }
        } else {
            i = -2029231840;
        }
        C0D8.A01(i, iA00);
    }
}
