package p000X;

import android.net.Uri;

/* renamed from: X.2oB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC60162oB {
    public static final Uri A00;
    public static final String A01;

    static {
        String strA0Z = AbstractC10760Rg.A0Z("com.facebook.appmanager", ".modules");
        A01 = strA0Z;
        A00 = new Uri.Builder().scheme("content").authority(strA0Z).build();
    }
}
