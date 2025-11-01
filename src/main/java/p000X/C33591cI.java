package p000X;

import java.util.Arrays;

/* renamed from: X.1cI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33591cI {
    public final C33511cA A00;
    public final int A01;
    public final InterfaceC33531cC A02;
    public final String A03;

    public C33591cI(InterfaceC33531cC interfaceC33531cC, C33511cA c33511cA, String str) {
        this.A00 = c33511cA;
        this.A02 = interfaceC33531cC;
        this.A03 = str;
        this.A01 = Arrays.hashCode(new Object[]{c33511cA, interfaceC33531cC, str});
    }

    public final boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof C33591cI) {
                    C33591cI c33591cI = (C33591cI) obj;
                    if (!AbstractC94814cG.A01(this.A00, c33591cI.A00) || !AbstractC94814cG.A01(this.A02, c33591cI.A02) || !AbstractC94814cG.A01(this.A03, c33591cI.A03)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.A01;
    }
}
