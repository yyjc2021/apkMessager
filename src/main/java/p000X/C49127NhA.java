package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.NhA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49127NhA implements OZW {
    public static final ArrayList A00 = AnonymousClass001.A0v(Arrays.asList("api.whatsapp.com", "call.whatsapp.com", "chat.whatsapp.com", "whatsapp.com", "www.whatsapp.com", "v.whatsapp.com", "wa.me", "whatsapp://send"));

    @Override // p000X.OZW
    public Bundle AJe(String str, String str2, boolean z) {
        Bundle bundleA06 = AbstractC44813L6s.A06(str, str2, z);
        bundleA06.putStringArrayList("package_names", A00);
        return bundleA06;
    }

    @Override // p000X.OZW
    public boolean DG4(Context context, Bundle bundle) {
        Uri uriBuild = new Uri.Builder().scheme("whatsapp").appendPath("com.whatsapp").build();
        if (!C0Nt.A04(context.getPackageManager(), "com.whatsapp")) {
            return false;
        }
        C09a.A00().A0B().A0B(context, AbstractC93734aB.A0C().setData(uriBuild));
        return true;
    }

    @Override // p000X.OZW
    public boolean DG5(Context context, Bundle bundle) {
        String string = bundle.getString("url");
        if (string != null && string.startsWith("whatsapp://send")) {
            Uri uriA04 = C0C4.A04(string);
            if (C0Nt.A04(context.getPackageManager(), "com.whatsapp")) {
                C09a.A00().A0B().A0B(context, AbstractC93734aB.A0C().setData(uriA04));
                return true;
            }
        }
        return false;
    }
}
