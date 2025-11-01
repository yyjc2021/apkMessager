package p000X;

import android.content.res.Resources;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.68B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C68B implements C67T {
    public static final C68B A00 = new C68B();

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
        C24750yX.A0G(interfaceC165077nI, 1);
        String strA0k = null;
        if (!interfaceC165077nI.BZy(i) || !C6DK.A02(interfaceC165077nI, i)) {
            return null;
        }
        String strBIV = interfaceC165077nI.BIV(i);
        if (strBIV != null && strBIV.length() != 0) {
            strA0k = strBIV;
        }
        Resources resources = (Resources) C272118f.A01(65574);
        C131206Fh c131206Fh = new C131206Fh();
        if (strA0k == null) {
            strA0k = AbstractC93744aC.A0k(resources, 2132021507);
        }
        c131206Fh.A00 = strA0k;
        return c131206Fh;
    }
}
