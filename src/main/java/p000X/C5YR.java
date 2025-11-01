package p000X;

import com.google.common.base.Optional;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.5YR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5YR {
    public C5YO A00;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return C18M.A00(70);
            case 1:
                return "app_locale";
            case 2:
                return "app_user_id";
            case 3:
                return "lp_checksum";
            case 4:
                return "fields";
            default:
                return "ota_build_number";
        }
    }

    public final ArrayList A01() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA00 = A00(C0RG.A00);
        C5YO c5yo = this.A00;
        arrayListA0t.add(new BasicNameValuePair(strA00, String.valueOf(c5yo.A00)));
        arrayListA0t.add(new BasicNameValuePair(A00(C0RG.A01), c5yo.A04));
        arrayListA0t.add(new BasicNameValuePair(A00(C0RG.A0C), c5yo.A05));
        Optional optional = c5yo.A02;
        if (optional.isPresent()) {
            arrayListA0t.add(new BasicNameValuePair(A00(C0RG.A0N), (String) optional.get()));
        }
        Optional optional2 = c5yo.A03;
        if (optional2.isPresent()) {
            arrayListA0t.add(new BasicNameValuePair(A00(C0RG.A0j), String.valueOf(optional2.get())));
        }
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        for (Integer num : C0RG.A00(3)) {
            c77173i9.A0i(C5YS.A00(num));
        }
        arrayListA0t.add(new BasicNameValuePair(A00(C0RG.A0Y), c77173i9.toString()));
        return arrayListA0t;
    }
}
