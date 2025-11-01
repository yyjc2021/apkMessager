package p000X;

import android.os.Bundle;

/* renamed from: X.0Q8, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0Q8 {
    public static final C0Q8 A03 = new C17U(0);
    public static final C0Q8 A01 = new C17U(1);
    public static final C0Q8 A00 = new C17U(2);
    public static final C0Q8 A02 = new C17U(3);

    public abstract Class A00();

    public void A01(Bundle bundle, C11S c11s, String str, String str2) {
        Object string;
        try {
            switch (((C17U) this).f34$t) {
                case 0:
                    string = bundle.getString(str, null);
                    break;
                case 1:
                    string = Integer.valueOf(bundle.getInt(str, 0));
                    break;
                case 2:
                    string = Boolean.valueOf(bundle.getBoolean(str, false));
                    break;
                case 3:
                    string = Long.valueOf(bundle.getLong(str, Long.MAX_VALUE));
                    break;
                default:
                    string = null;
                    break;
            }
            A03(c11s, string, str2);
        } catch (ClassCastException e) {
            C18960nH.A0H("KeyValueWrapper", "bundleToPreferences got ClassCastException", e);
        }
    }

    public abstract void A02(Bundle bundle, Object obj, String str);

    public abstract void A03(C11S c11s, Object obj, String str);

    public abstract void A04(InterfaceC252510i interfaceC252510i, C11T c11t, Object obj, String str);
}
