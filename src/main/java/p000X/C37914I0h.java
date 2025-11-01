package p000X;

/* renamed from: X.I0h, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37914I0h extends AbstractC37931I1b {
    public SY2 A00;
    public EnumC41571rt A01;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        I1T i1tA01 = AbstractC41831JpM.A01(this.A04);
        SY2 sy2 = this.A00;
        if (sy2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        i1tA01.A0s(sy2);
        i1tA01.A0r();
        i1tA01.A0q();
        EnumC41571rt enumC41571rt = this.A01;
        if (enumC41571rt == null) {
            enumC41571rt = EnumC41571rt.A1U;
        }
        ((I13) i1tA01).A04 = enumC41571rt;
        return i1tA01.ACd(c40334JAd);
    }
}
