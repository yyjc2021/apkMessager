package p000X;

import android.content.Context;
import java.util.HashSet;

/* renamed from: X.69Z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C69Z {
    public final Context A00;

    public C69Z(Context context) {
        this.A00 = context;
    }

    public final void A00(InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, AbstractC187598s8 abstractC187598s8, int i, int i2) {
        Context context = this.A00;
        C6D5 c6d5 = (C6D5) C273318u.A05(context, 67097);
        String strValueOf = String.valueOf(interfaceC165077nI.BCz(i));
        int iA01 = C6D5.A01(interfaceC21890AcA, strValueOf);
        C273318u.A05(context, 67097);
        int iA00 = iA01 == -1 ? C6D5.A00(interfaceC161537hH, strValueOf) : -1;
        String strBA8 = interfaceC165077nI.BA8(i);
        if (strBA8 == null) {
            throw AnonymousClass001.A0O();
        }
        abstractC187598s8.A08 = strBA8;
        HashSet hashSet = new HashSet();
        String strValueOf2 = String.valueOf(interfaceC165077nI.BAC(i));
        if (strValueOf2 == null) {
            strValueOf2 = "";
        }
        abstractC187598s8.A02(new C5W0(null, null, null, null, null, null, null, strValueOf2, "", null, "", null, hashSet, 0L, 0L, 0L));
        abstractC187598s8.A0G = c6d5.A0B(interfaceC161537hH, interfaceC21890AcA, iA01, iA00, i2);
        Long lBA7 = interfaceC165077nI.BA7(i);
        abstractC187598s8.A01 = lBA7 != null ? lBA7.longValue() : 0L;
    }
}
