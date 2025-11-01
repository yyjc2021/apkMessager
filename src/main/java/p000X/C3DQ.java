package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.3DQ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DQ {
    public static final String A00(InterfaceC877046k interfaceC877046k) {
        C24750yX.A0G(interfaceC877046k, 0);
        String strBLr = interfaceC877046k.BLr();
        int iA05 = AbstractC18130li.A05(strBLr, ':', strBLr.length() - 1);
        if (iA05 != -1) {
            strBLr = C24750yX.A05(strBLr, 0, iA05);
        }
        String str = (String) AbstractC12100Xa.A0X(C1GB.generateHierarchy(strBLr));
        return str == null ? StrictModeDI.empty : str;
    }
}
