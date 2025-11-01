package p000X;

import java.util.Map;

/* renamed from: X.Mri, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47992Mri {
    public int A00;
    public Map A01;

    public static int A00(C47992Mri c47992Mri, Class cls) {
        Number number;
        int iIntValue;
        C82663sU c82663sU = (C82663sU) c47992Mri.A01.get(cls);
        return (c82663sU == null || (number = (Number) c82663sU.A00) == null || (iIntValue = number.intValue()) == 0) ? c47992Mri.A00 : iIntValue;
    }
}
