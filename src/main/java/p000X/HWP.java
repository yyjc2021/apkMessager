package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class HWP {
    public static InterfaceC90384Js A02;
    public static InterfaceC90384Js A03;
    public static InterfaceC90384Js A04;
    public static HashSet A05;
    public C53G A00;
    public C53F A01;

    static {
        InterfaceC90384Js interfaceC90384Js = AbstractC33501c9.A00;
        A03 = interfaceC90384Js;
        A04 = interfaceC90384Js;
        A02 = AbstractC33501c9.A02;
    }

    public HWP() {
        A03.get();
        A04.get();
        if (A05 == null) {
            String[] strArrSplit = ((String) A02.get()).split(" ");
            HashSet hashSet = new HashSet(strArrSplit.length);
            Collections.addAll(hashSet, strArrSplit);
            A05 = hashSet;
        }
    }

    @NeverInline
    public C53G A00() {
        C53G c53gA0E = this.A00;
        if (c53gA0E == null) {
            c53gA0E = AbstractC165607oQ.A0E();
            this.A00 = c53gA0E;
        }
        this.A01 = null;
        return c53gA0E;
    }

    public C53F A01() {
        C53F c53fA0G = this.A01;
        if (c53fA0G == null) {
            C53G c53g = this.A00;
            c53fA0G = c53g != null ? AbstractC22352AkD.A0G(c53g) : C53F.A0P;
            this.A01 = c53fA0G;
        }
        return c53fA0G;
    }
}
