package p000X;

import java.io.File;

/* renamed from: X.1l1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38181l1 {
    public final C38161kz A00;
    public final C38161kz A01;

    public C38181l1(C38161kz c38161kz) {
        this.A00 = c38161kz;
        File parentFile = c38161kz.getParentFile();
        String strA0Z = AbstractC10760Rg.A0Z(c38161kz.getName(), ".tmp");
        C24750yX.A0G(strA0Z, 2);
        this.A01 = new C38161kz(parentFile, strA0Z);
    }
}
