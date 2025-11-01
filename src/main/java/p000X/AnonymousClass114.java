package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.114 */
/* loaded from: classes.dex */
public abstract class AnonymousClass114 {
    public final C17I A00;

    public boolean A04(Context context, Intent intent, Object obj) {
        return A03(context, intent, null, obj);
    }

    public abstract void A05(Intent intent, Object obj);

    /* JADX WARN: Removed duplicated region for block: B:123:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x006c A[EDGE_INSN: B:132:0x006c->B:102:0x006c BREAK  A[LOOP:0: B:80:0x0015->B:133:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[LOOP:0: B:80:0x0015->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(Context context, Intent intent, C08800Hc c08800Hc, Object obj) throws JSONException {
        int length;
        C0H5 c0h5A00;
        C19590oK c19590oK;
        C17I c17i = this.A00;
        if (!c17i.D7X()) {
            return true;
        }
        C09C[] c09cArrAiG = c17i.AiG();
        boolean z = false;
        if (c09cArrAiG != null && (length = c09cArrAiG.length) > 0) {
            int i = 0;
            while (true) {
                C09C c09c = c09cArrAiG[i];
                Pattern pattern = c09c.A03;
                if (pattern == null || pattern.matcher(AnonymousClass001.A0Y(obj)).matches()) {
                    try {
                        c0h5A00 = AbstractC07730Ca.A00(context, intent);
                        c19590oK = c09c.A00;
                    } catch (JSONException unused) {
                    }
                    if (c19590oK == null) {
                        if (c09c.A01(intent, c08800Hc)) {
                            z = true;
                            break;
                        }
                        i++;
                        if (i < length) {
                            break;
                        }
                    } else {
                        if (c0h5A00 != null) {
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            jSONObjectA15.put("caller_uid", c0h5A00.A00);
                            String strA05 = c0h5A00.A05();
                            if (strA05 != null) {
                                jSONObjectA15.put("caller_package_name", strA05);
                            }
                            String str = c0h5A00.A02;
                            if (str != null) {
                                jSONObjectA15.put("caller_version_name", str);
                            }
                            String str2 = c0h5A00.A01;
                            if (str2 != null) {
                                jSONObjectA15.put("caller_domain", str2);
                            }
                            if (!c19590oK.A01(null, jSONObjectA15)) {
                            }
                        }
                        i++;
                        if (i < length) {
                        }
                    }
                }
            }
        }
        if (!z) {
            for (C0A5 c0a5 : c17i.Atx()) {
                String str3 = c0a5.A02;
                if (str3 == null || str3.equals(AnonymousClass001.A0Y(obj))) {
                    IntentFilter intentFilter = c0a5.A01;
                    if (intentFilter != null) {
                        boolean z2 = intentFilter.match(c0a5.A00, intent, false, "TAG") > 0;
                        if (c0a5.A03) {
                            if (!z2) {
                            }
                        } else if (z2) {
                        }
                    }
                }
            }
            return true;
        }
        A05(intent, obj);
        return false;
    }

    public AnonymousClass114(C17I c17i) {
        this.A00 = c17i;
    }
}
