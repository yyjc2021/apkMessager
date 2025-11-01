package p000X;

/* renamed from: X.5I4 */
/* loaded from: classes4.dex */
public abstract class C5I4 {
    public static final C5I5 A03 = new C5I4() { // from class: X.5I5
        public C5I5() {
            new C5I6(C0RG.A0C, "    ", "type", false, false, false, false, false, true, false, false, false, true, false, false, false);
            C5I8 c5i8 = C5I7.A00;
        }
    };
    public final C5I6 A00;
    public final C5I9 A01 = new C5I9();
    public final C5I8 A02;

    public C5I4(C5I6 c5i6, C5I8 c5i8) {
        this.A00 = c5i6;
        this.A02 = c5i8;
    }

    public final Object A00(String str, C4DL c4dl) {
        C24750yX.A0G(str, 1);
        C5IE c5ie = !this.A00.A03 ? new C5IE(str) : new C5IP(str);
        Object objAN9 = new C5IH(c4dl.getDescriptor(), this, c5ie, null, C5IG.A04).AN9(c4dl);
        if (c5ie.A04() == 10) {
            return objAN9;
        }
        AbstractC1518178l.A02(AbstractC10760Rg.A0b("Expected EOF after parsing, but had ", " instead", c5ie.A00.charAt(((AbstractC1518178l) c5ie).A00 - 1)), c5ie);
        throw C0RU.createAndThrow();
    }

    public final String A01(Object obj, InterfaceC874545e interfaceC874545e) {
        C111095Iv c111095Iv = new C111095Iv();
        try {
            new C111135Iz(this, this.A00.A0D ? new C5J1(this, c111095Iv) : new C111125Iy(c111095Iv), C5IG.A04, new InterfaceC111115Ix[C5IG.A00.size()]).AR7(obj, interfaceC874545e);
            return c111095Iv.toString();
        } finally {
            c111095Iv.A01();
        }
    }
}
