package p000X;

import java.util.List;

/* renamed from: X.0vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23500vC implements InterfaceC24730yV {
    public int A00;
    public List A01;
    public InterfaceC09180Jh A02;
    public InterfaceC24730yV A03;

    public String toString() {
        return AbstractC10760Rg.A0Z(A00(this, false), " (Kotlin reflection is not available)");
    }

    public static final String A00(C23500vC c23500vC, boolean z) {
        String string;
        StringBuilder sbA0k;
        char c;
        InterfaceC09800Mt interfaceC09800Mt;
        InterfaceC09180Jh interfaceC09180Jh = c23500vC.A02;
        if (!(interfaceC09180Jh instanceof InterfaceC09800Mt) || (interfaceC09800Mt = (InterfaceC09800Mt) interfaceC09180Jh) == null) {
            string = interfaceC09180Jh.toString();
        } else {
            Class clsAun = ((InterfaceC09300Jz) interfaceC09800Mt).Aun();
            if ((c23500vC.A00 & 4) != 0) {
                string = "kotlin.Nothing";
            } else if (clsAun.isArray()) {
                string = clsAun.equals(boolean[].class) ? "kotlin.BooleanArray" : clsAun.equals(char[].class) ? "kotlin.CharArray" : clsAun.equals(byte[].class) ? "kotlin.ByteArray" : clsAun.equals(short[].class) ? "kotlin.ShortArray" : clsAun.equals(int[].class) ? "kotlin.IntArray" : clsAun.equals(float[].class) ? "kotlin.FloatArray" : clsAun.equals(long[].class) ? "kotlin.LongArray" : clsAun.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
            } else if (z && clsAun.isPrimitive()) {
                C24750yX.A0K(interfaceC09180Jh, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
                string = AbstractC069308o.A01(interfaceC09800Mt).getName();
            } else {
                string = clsAun.getName();
            }
        }
        List list = c23500vC.A01;
        String strA0k = AbstractC10760Rg.A0k(string, list.isEmpty() ? "" : AbstractC12100Xa.A0b(", ", "<", ">", list, new C24940yw(c23500vC, 4), -1), c23500vC.BZ5() ? "?" : "");
        InterfaceC24730yV interfaceC24730yV = c23500vC.A03;
        if (interfaceC24730yV instanceof C23500vC) {
            String strA00 = A00((C23500vC) interfaceC24730yV, true);
            if (!C24750yX.areEqual(strA00, strA0k)) {
                if (C24750yX.areEqual(strA00, AbstractC10760Rg.A0M(strA0k, '?'))) {
                    sbA0k = AnonymousClass001.A0n(strA0k);
                    c = '!';
                } else {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append('(');
                    sbA0k.append(strA0k);
                    sbA0k.append("..");
                    sbA0k.append(strA00);
                    c = ')';
                }
                return AnonymousClass001.A0g(sbA0k, c);
            }
        }
        return strA0k;
    }

    @Override // p000X.InterfaceC24730yV
    public List AZe() {
        return this.A01;
    }

    @Override // p000X.InterfaceC24730yV
    public InterfaceC09180Jh Aek() {
        return this.A02;
    }

    @Override // p000X.InterfaceC24730yV
    public boolean BZ5() {
        return (this.A00 & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C23500vC)) {
            return false;
        }
        C23500vC c23500vC = (C23500vC) obj;
        return C24750yX.areEqual(this.A02, c23500vC.A02) && C24750yX.areEqual(this.A01, c23500vC.A01) && C24750yX.areEqual(this.A03, c23500vC.A03) && this.A00 == c23500vC.A00;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, this.A02.hashCode() * 31) + this.A00;
    }

    @Override // p000X.InterfaceC09480Ky
    public List getAnnotations() {
        throw C0RU.createAndThrow();
    }
}
