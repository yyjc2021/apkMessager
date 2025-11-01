package p000X;

import java.io.File;

/* renamed from: X.0sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC21980sa {
    public static final InterfaceC20940qo A01 = new InterfaceC20940qo() { // from class: X.0sY
        @Override // p000X.InterfaceC20940qo
        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
            C24750yX.A0G(c21070r1, 0);
            File fileA03 = AnonymousClass001.A0D(c21070r1).A03("");
            if (fileA03 == null) {
                return null;
            }
            return new C060804o(C21670s2.A00(fileA03));
        }
    };
    public static final InterfaceC20940qo A00 = new InterfaceC20940qo() { // from class: X.0sX
        @Override // p000X.InterfaceC20940qo
        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
            C24750yX.A0G(c21070r1, 0);
            if (C20800qY.A00 == C20800qY.A03) {
                C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                File fileA02 = c0v3A0D.A05;
                if (fileA02 == null) {
                    fileA02 = c0v3A0D.A02();
                }
                AbstractC20710qO abstractC20710qOA00 = C21670s2.A00(fileA02);
                if (abstractC20710qOA00 == null) {
                    return null;
                }
                C20800qY.A00(abstractC20710qOA00);
            }
            return new C060804o(C20800qY.A00);
        }
    };
}
