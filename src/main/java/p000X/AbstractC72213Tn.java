package p000X;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3Tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC72213Tn implements InterfaceC883849v {
    public C1HG A00;
    public C2O5 A01;
    public C32411Zu A02;

    public abstract Map A01();

    public boolean A02(String str, String str2) throws JSONException, IOException {
        boolean zA0U = C24750yX.A0U(str, str2);
        if (str2.length() == 0 || str.length() == 0) {
            return zA0U;
        }
        File fileA0F = AnonymousClass001.A0F(this.A00.A00, str);
        if ("always".equalsIgnoreCase(str2)) {
            return this.A02.A05(fileA0F);
        }
        String strA00 = C1SX.A00(fileA0F);
        C2O5 c2o5 = this.A01;
        JSONObject jSONObjectA01 = c2o5.A01(strA00);
        String strOptString = jSONObjectA01.optString("last_cleaned_hash", "");
        if (strOptString == null) {
            throw AnonymousClass001.A0O();
        }
        if (strOptString.equalsIgnoreCase(str2)) {
            return zA0U;
        }
        boolean zA05 = this.A02.A05(fileA0F);
        try {
            jSONObjectA01.put("last_cleaned_hash", str2);
            c2o5.A02(strA00, jSONObjectA01);
            return zA05;
        } catch (JSONException e) {
            AbstractC19000nL.A04("DefaultRemoteWipeController", "Failed to store last cleaned hash in metadata store", e);
            return zA05;
        }
    }

    @Override // p000X.InterfaceC883849v
    public /* bridge */ /* synthetic */ void CJJ(C1S5 c1s5, C4KT c4kt, File file) {
        C24750yX.A0H(c1s5, 0, file);
        String strA00 = AbstractC118035gp.A00(c1s5.A03, c1s5.A02, c1s5.A00);
        String strA0c = AnonymousClass001.A0c(strA00, A01());
        if (strA0c != null) {
            int length = strA00.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean z2 = C24750yX.A00(strA00.charAt(i2), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String string = strA00.subSequence(i, length + 1).toString();
            int length2 = strA0c.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length2) {
                int i4 = length2;
                if (!z3) {
                    i4 = i3;
                }
                boolean z4 = C24750yX.A00(strA0c.charAt(i4), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z4) {
                    i3++;
                } else {
                    z3 = true;
                }
            }
            if (A02(string, strA0c.subSequence(i3, length2 + 1).toString())) {
                file.mkdirs();
            }
        }
    }
}
