package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pw */
/* loaded from: classes5.dex */
public final class C186408pw extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f420$t = 1;
    public final Object A00;
    public final String A01;

    @NeverInline
    public C186408pw(InterfaceC164647mX interfaceC164647mX, String str) {
        C24750yX.A0G(interfaceC164647mX, 1);
        C24750yX.A0G(str, 2);
        this.A00 = interfaceC164647mX;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this.f420$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186408pw)) {
                return false;
            }
            C186408pw c186408pw = (C186408pw) obj;
            return c186408pw.f420$t == 1 && C24750yX.areEqual(this.A01, c186408pw.A01) && this.A00 == c186408pw.A00;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C186408pw)) {
            return false;
        }
        C186408pw c186408pw2 = (C186408pw) obj;
        return c186408pw2.f420$t == 0 && C24750yX.areEqual(this.A00, c186408pw2.A00) && C24750yX.areEqual(this.A01, c186408pw2.A01);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        if (this.f420$t != 0) {
            iHashCode = AbstractC93734aB.A03(this.A01);
            iHashCode2 = AnonymousClass001.A00(this.A00);
        } else {
            iHashCode = this.A00.hashCode() * 31;
            iHashCode2 = this.A01.hashCode();
        }
        return iHashCode + iHashCode2;
    }

    @NeverInline
    public C186408pw(EnumC78663l7 enumC78663l7, String str) {
        this.A01 = str;
        this.A00 = enumC78663l7;
    }
}
