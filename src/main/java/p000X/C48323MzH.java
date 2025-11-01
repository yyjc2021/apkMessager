package p000X;

import android.util.Pair;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.MzH */
/* loaded from: classes9.dex */
public final class C48323MzH {
    public final C0M4 A00 = AbstractC93744aC.A0G();
    public final SeX A01 = (SeX) AbstractC272018e.A05(164015);

    public void A00(String str, List list) {
        try {
            String strValueOf = String.valueOf(2);
            int i = 0;
            for (char c : str.toCharArray()) {
                i += c;
            }
            Pair pairA0e = AbstractC36435HSq.A0e("jazoest", AbstractC10760Rg.A0Z(strValueOf, String.valueOf(i)));
            Object obj = pairA0e.first;
            if (obj != null) {
                list.add(new BasicNameValuePair((String) obj, (String) pairA0e.second));
            }
        } catch (Exception e) {
            C18N.A0I(this.A00).softReport("native_sprinkle", "Failed to generate sprinkle", e);
        }
    }
}
