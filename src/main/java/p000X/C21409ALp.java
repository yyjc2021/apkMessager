package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.ALp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21409ALp implements C67T {
    public static final C21409ALp A00 = new C21409ALp();

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        EnumC198409Yv enumC198409Yv;
        String strA0A;
        C24750yX.A0G(interfaceC165077nI, 1);
        String strBIV = interfaceC165077nI.BIV(i);
        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
        C7FP c7fpAYP = interfaceC113135SiB8u != null ? interfaceC113135SiB8u.AYP() : null;
        int iAzp = interfaceC165077nI.Azp(i);
        Integer num = (Integer.valueOf(iAzp) == null || iAzp != 1) ? C0RG.A00 : C0RG.A01;
        if (c7fpAYP != null) {
            enumC198409Yv = (EnumC198409Yv) c7fpAYP.A09("stream_status_type", EnumC198409Yv.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            strA0A = c7fpAYP.A0A("stream_status");
        } else {
            enumC198409Yv = null;
            strA0A = null;
        }
        if (num == C0RG.A00 || strA0A == null) {
            return null;
        }
        if (strBIV != null && strBIV.length() != 0) {
            return null;
        }
        C198019Wu c198019Wu = new C198019Wu();
        c198019Wu.A01 = strA0A;
        c198019Wu.A00 = enumC198409Yv;
        return c198019Wu;
    }
}
