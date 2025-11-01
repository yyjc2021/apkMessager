package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.0mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18410mC {
    public AnonymousClass119 A00;
    public InterfaceC18240lt A01;

    public void A01(Context context, C0H5 c0h5, String str) {
        int i = c0h5.A00;
        try {
            String[] strArrA04 = AbstractC08370Ex.A04(context, i);
            if (strArrA04.length == 1) {
                this.A01.AAL(context, strArrA04[0], str);
                return;
            }
            for (String str2 : strArrA04) {
                try {
                    this.A01.AAL(context, str2, str);
                    return;
                } catch (C0FW unused) {
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("FBPermission '");
            sbA0k.append(str);
            sbA0k.append("' was not granted to UID '");
            sbA0k.append(i);
            sbA0k.append("' (packages: '");
            sbA0k.append(Arrays.toString(strArrA04));
            throw new C0FW(AnonymousClass001.A0e("')", sbA0k));
        } catch (PackageManager.NameNotFoundException e) {
            throw new C16850jD(e);
        } catch (RuntimeException e2) {
            throw new SecurityException(e2);
        }
    }

    public static C18410mC A00(Context context, AnonymousClass119 anonymousClass119) {
        InterfaceC18240lt c18080la = C0Cj.A0e.contains(C0DR.A02(context, context.getPackageName())) ? new C18080la() : new C18120lh();
        C18410mC c18410mC = new C18410mC();
        c18410mC.A01 = c18080la;
        c18410mC.A00 = anonymousClass119;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c18410mC;
    }
}
