package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class LVF extends AbstractC49125Nh8 {
    public static final String[] A01 = {"https://apps.samsung.com", "samsungapps://cloudgame/play"};
    public static final ArrayList A00 = AnonymousClass001.A0v(Collections.singletonList("com.sec.android.app.samsungapps"));

    @Override // p000X.OZW
    public Bundle AJe(String str, String str2, boolean z) {
        Bundle bundleA06 = AbstractC44813L6s.A06(str, str2, z);
        bundleA06.putStringArrayList("package_names", A00);
        return bundleA06;
    }

    @Override // p000X.OZW
    public boolean DG4(Context context, Bundle bundle) {
        String string = bundle.getString("package_name");
        if (string == null) {
            return false;
        }
        return AbstractC49125Nh8.A02(context, new Uri.Builder().scheme("samsungapps").authority("ProductDetail").appendPath(string).build(), bundle);
    }

    @Override // p000X.OZW
    public boolean DG5(Context context, Bundle bundle) {
        String string = bundle.getString("url");
        if (string == null) {
            return false;
        }
        String[] strArr = A01;
        int i = 0;
        while (!string.startsWith(strArr[i])) {
            i++;
            if (i >= 2) {
                return false;
            }
        }
        return AbstractC49125Nh8.A02(context, C0C4.A04(string), bundle);
    }
}
