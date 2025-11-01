package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

@Deprecated
/* loaded from: classes7.dex */
public abstract class Ft0 {
    public static final Uri A00;
    public static final Uri A01;
    public static final Uri A02;
    public static final Uri A03;
    public static final Uri A04;
    public static final Uri A05;
    public static final Uri A06;
    public static final Uri A07;
    public static final Uri A08;
    public static final String A09;
    public static final String A0A;
    public static final Map A0B;
    public static final Map A0C;
    public static final String[] A0D;

    static {
        String strA0Z = AbstractC10760Rg.A0Z("com.facebook.katana", ".provider.ContactsConnectionsProvider");
        A09 = strA0Z;
        A0A = AbstractC10760Rg.A0k("content://", strA0Z, "/");
        Integer numA11 = AbstractC165607oQ.A11();
        A0D = new String[]{"_id", "_count", "user_id", "display_name", "sort_name", "user_image_url", "contact_type", "first_name", "last_name", "cell", "other", "search_token"};
        A0B = AnonymousClass001.A0w();
        int i = 0;
        while (true) {
            String[] strArr = A0D;
            if (i >= 12) {
                ImmutableMap.Builder builderA15 = ECF.A15();
                builderA15.put("_id", 1);
                builderA15.put("_count", 1);
                builderA15.put("user_id", 1);
                builderA15.put("display_name", numA11);
                builderA15.put("sort_name", numA11);
                builderA15.put("user_image_url", numA11);
                builderA15.put("contact_type", numA11);
                builderA15.put("first_name", numA11);
                builderA15.put("last_name", numA11);
                builderA15.put("cell", numA11);
                builderA15.put("other", numA11);
                A0C = ECF.A16(builderA15, "search_token", numA11);
                A00 = GLW.A00(C0RG.A00);
                A01 = GLW.A00(C0RG.A01);
                A03 = GLW.A00(C0RG.A0C);
                A02 = GLW.A00(C0RG.A0N);
                A05 = GLW.A00(C0RG.A0Y);
                A04 = GLW.A00(C0RG.A0j);
                A06 = GLW.A00(C0RG.A15);
                A08 = GLW.A00(C0RG.A1G);
                A07 = GLW.A00(C0RG.A1O);
                return;
            }
            C18N.A1N(strArr[i], A0B, i);
            i++;
        }
    }
}
