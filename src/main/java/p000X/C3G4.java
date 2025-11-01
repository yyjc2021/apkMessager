package p000X;

import android.net.Uri;

/* renamed from: X.3G4, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3G4 {
    public static final Uri A00;
    public static final Uri A01;
    public static final Uri A02;
    public static final String A03;

    static {
        String strA0Z = AbstractC10760Rg.A0Z("com.facebook.appmanager", ".attribution");
        A03 = strA0Z;
        A02 = Uri.parse(AbstractC10760Rg.A0Z("content://", strA0Z));
        A01 = new Uri.Builder().scheme("content").authority(strA0Z).appendPath("device_id").build();
        A00 = new Uri.Builder().scheme("content").authority(strA0Z).appendPath("attribution_info").build();
    }
}
