package p000X;

import android.net.Uri;

/* renamed from: X.Mkr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47587Mkr {
    public static final Uri A00;
    public static final String A01;

    static {
        String strA0Z = AbstractC10760Rg.A0Z("com.facebook.appmanager", ".nekodirect");
        A01 = strA0Z;
        A00 = Uri.parse(AbstractC10760Rg.A0Z("content://", strA0Z));
    }
}
