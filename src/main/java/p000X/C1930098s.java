package p000X;

import android.content.res.Resources;
import com.facebook.orca.R;

/* renamed from: X.98s */
/* loaded from: classes5.dex */
public final class C1930098s {
    public C0M4 A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    public static final String A00(Resources resources, long j) {
        if (j <= 0 || j > 2147483647L) {
            return "";
        }
        int i = (int) (j / 3600);
        int i2 = (int) ((j / 60) % 60);
        int i3 = (int) (j % 60);
        boolean zA1T = C18O.A1T(i);
        boolean zA1T2 = C18O.A1T(i2);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (!zA1T) {
            if (zA1T2) {
            }
            sbA0k.append(resources.getQuantityString(R.plurals._name_removed__res_0x7f120151, i3, AnonymousClass001.A1Z(i3)));
            return C24750yX.A03(sbA0k);
        }
        sbA0k.append(resources.getQuantityString(R.plurals._name_removed__res_0x7f12014f, i, AnonymousClass001.A1Z(i)));
        sbA0k.append('\u00a0');
        sbA0k.append(resources.getQuantityString(R.plurals._name_removed__res_0x7f120150, i2, AnonymousClass001.A1Z(i2)));
        sbA0k.append('\u00a0');
        sbA0k.append(resources.getQuantityString(R.plurals._name_removed__res_0x7f120151, i3, AnonymousClass001.A1Z(i3)));
        return C24750yX.A03(sbA0k);
    }
}
