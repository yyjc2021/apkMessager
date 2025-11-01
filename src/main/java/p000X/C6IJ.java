package p000X;

import java.util.Arrays;

/* renamed from: X.6IJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6IJ extends C7c1 {
    public final EnumC52206Pfv A00;
    public final EnumC51000OiK A01;
    public final String A02;
    public final String A03;

    public C6IJ(EnumC52206Pfv enumC52206Pfv, EnumC51000OiK enumC51000OiK, String str, String str2) {
        C24750yX.A0G(enumC52206Pfv, 2);
        this.A02 = str;
        this.A00 = enumC52206Pfv;
        this.A03 = str2;
        this.A01 = enumC51000OiK;
    }

    @Override // p000X.C7c1
    public String toString() {
        return AbstractC93744aC.A0v("%s: errorStage - %s, errorCode - %s", Arrays.copyOf(new Object[]{super.toString(), this.A02, this.A00}, 3));
    }
}
