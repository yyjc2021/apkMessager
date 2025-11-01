package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.8iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C182448iI extends C99J implements InterfaceC22329Ajq {
    public static final C182448iI A03;
    public static final C182448iI A04;
    public static final C182448iI A05;
    public static final C182448iI A06;
    public static final C182448iI A07;
    public static final C182448iI A08;
    public static final C182448iI A09;
    public static final C182448iI A0A;
    public static final C182448iI A0B;
    public final long A00;
    public final EnumC181448gJ A01;
    public final EnumC182458iJ A02;

    static {
        EnumC181448gJ enumC181448gJ = EnumC181448gJ.A0E;
        EnumC182458iJ enumC182458iJ = EnumC182458iJ.A0K;
        A06 = new C182448iI(enumC181448gJ, enumC182458iJ);
        EnumC182458iJ enumC182458iJ2 = EnumC182458iJ.A0J;
        A07 = new C182448iI(enumC181448gJ, enumC182458iJ2);
        EnumC182458iJ enumC182458iJ3 = EnumC182458iJ.A0I;
        A0A = new C182448iI(enumC181448gJ, enumC182458iJ3);
        A03 = new C182448iI(enumC181448gJ, enumC182458iJ);
        A04 = new C182448iI(enumC181448gJ, enumC182458iJ3);
        EnumC181448gJ enumC181448gJ2 = EnumC181448gJ.A0F;
        A08 = new C182448iI(enumC181448gJ2, enumC182458iJ);
        A09 = new C182448iI(enumC181448gJ2, enumC182458iJ2);
        A05 = new C182448iI(enumC181448gJ2, enumC182458iJ3);
        A0B = new C182448iI(enumC181448gJ2, enumC182458iJ3);
    }

    public C182448iI(EnumC181448gJ enumC181448gJ, EnumC182458iJ enumC182458iJ) {
        this.A01 = enumC181448gJ;
        this.A02 = enumC182458iJ;
        this.A00 = C0CV.A01(C182448iI.class, enumC181448gJ, enumC182458iJ);
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return C24750yX.areEqual(interfaceC22329Ajq.getClass(), C182448iI.class) && this.A02 == ((C182448iI) interfaceC22329Ajq).A02;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return this.A01 == interfaceC22329Ajq.BBO() && this.A00 == interfaceC22329Ajq.Auf();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(C182448iI.class);
        stringHelper.add("mId", this.A00);
        stringHelper.add("mRowType", this.A01);
        stringHelper.add("mRowViewType", this.A02);
        return C24750yX.A03(stringHelper);
    }
}
