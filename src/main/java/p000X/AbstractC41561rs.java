package p000X;

import android.content.Context;
import android.os.Build;

/* renamed from: X.1rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC41561rs {
    public static final C0PO A00(C0A1 c0a1, boolean z, boolean z2) {
        Object value;
        C24750yX.A0G(c0a1, 0);
        C03b c03bA01 = AnonymousClass016.A01(new C61772r7(c0a1, 0));
        C03b c03bA012 = AnonymousClass016.A01(new C61772r7(c0a1, 1));
        if (z) {
            value = c03bA01.getValue();
            if (!z2) {
                C0PO c0po = (C0PO) value;
                C0PO c0po2 = (C0PO) c03bA012.getValue();
                return C0PO.A00(c0po.A01 - c0po2.A01, c0po.A03 - c0po2.A03, c0po.A02 - c0po2.A02, c0po.A00 - c0po2.A00);
            }
        } else {
            if (!z2) {
                return C0PO.A04;
            }
            value = c03bA012.getValue();
        }
        return (C0PO) value;
    }

    public static final boolean A01(Context context) {
        C24750yX.A0G(context, 0);
        return Build.VERSION.SDK_INT >= 35 && context.getApplicationInfo().targetSdkVersion >= 35;
    }
}
