package p000X;

/* renamed from: X.658, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass658 extends AbstractC36490HVj {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ AbstractC36968HgI A02;
    public final /* synthetic */ C4FC A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass658(AbstractC36968HgI abstractC36968HgI, C41681s6 c41681s6, C77983jn c77983jn, C4FC c4fc, EnumC44251wz enumC44251wz, Float f, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        super(c41681s6, c77983jn, enumC44251wz, f, null, i, c41681s6.A03.A01.A0O, z, z2, z3);
        this.A00 = i2;
        this.A03 = c4fc;
        this.A01 = i3;
        this.A02 = abstractC36968HgI;
    }

    @Override // p000X.AbstractC36490HVj
    public C47X A00() {
        C2SW c2sw = new C2SW();
        c2sw.A02 = this.A00;
        c2sw.A06 = this.A03;
        c2sw.A04 = this.A01;
        AbstractC36968HgI abstractC36968HgI = this.A02;
        if (abstractC36968HgI != null) {
            c2sw.A05 = abstractC36968HgI;
        }
        return c2sw;
    }
}
