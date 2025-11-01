package p000X;

/* renamed from: X.Kdh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43340Kdh extends C0NU implements C08Q {

    /* renamed from: $t */
    public final int f2530$t;
    public Object A00;
    public Object A01;
    public boolean A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43340Kdh(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(4, interfaceC09350Kg);
        this.f2530$t = i;
        this.A03 = obj;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5;
        int i;
        int i2 = this.f2530$t;
        boolean zA1U = AnonymousClass001.A1U(obj2);
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj4;
        switch (i2) {
            case 0:
                obj5 = this.A03;
                i = 0;
                break;
            case 1:
                obj5 = this.A03;
                i = 1;
                break;
            case 2:
                obj5 = this.A03;
                i = 2;
                break;
            case 3:
                obj5 = this.A03;
                i = 3;
                break;
            default:
                obj5 = this.A03;
                i = 4;
                break;
        }
        C43340Kdh c43340Kdh = new C43340Kdh(obj5, interfaceC09350Kg, i);
        c43340Kdh.A00 = obj;
        c43340Kdh.A02 = zA1U;
        c43340Kdh.A01 = obj3;
        return c43340Kdh.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean z;
        Object obj3;
        C39705ItX c39705ItX;
        String str;
        StringBuilder sbA0k;
        String str2;
        EnumC39758IuR enumC39758IuR;
        String strA0e;
        Integer num;
        int i;
        int i2 = this.f2530$t;
        C0AX.A01(obj);
        switch (i2) {
            case 0:
                Object obj4 = this.A00;
                z = this.A02;
                Object obj5 = this.A01;
                C39705ItX c39705ItX2 = C39705ItX.A00;
                String str3 = ((C42895KPv) this.A03).A06;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                AbstractC36440HSv.A1B(obj4, "LOW: Link Connection Inputs Changed [transportEvent=", sbA0k2, z);
                sbA0k2.append(", systemEvent=");
                sbA0k2.append(obj5);
                c39705ItX2.mo3i(str3, C18P.A0p(sbA0k2));
                if (obj5 != EnumC39786Iut.A03) {
                    enumC39758IuR = EnumC39758IuR.A03;
                    strA0e = "The android OS bluetooth is disabled";
                    num = C0RG.A00;
                    i = 1040;
                    break;
                } else {
                    enumC39758IuR = EnumC39758IuR.A02;
                    strA0e = "The android OS bluetooth is enabled.";
                    num = C0RG.A00;
                    i = 1039;
                    break;
                }
            case 1:
                Object obj6 = this.A00;
                z = this.A02;
                Object obj7 = this.A01;
                C39705ItX c39705ItX3 = C39705ItX.A00;
                String str4 = ((C42895KPv) this.A03).A06;
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                AbstractC36440HSv.A1B(obj6, "MEDIUM: Link Connection Inputs Changed [transportEvent=", sbA0k3, z);
                sbA0k3.append(", systemEvent=");
                sbA0k3.append(obj7);
                c39705ItX3.mo3i(str4, C18P.A0p(sbA0k3));
                enumC39758IuR = (obj7 == EnumC39786Iut.A03 && (obj6 == EnumC39787Iuu.A02 || obj6 == EnumC39787Iuu.A04)) ? EnumC39758IuR.A02 : EnumC39758IuR.A03;
                if (obj6 != EnumC39787Iuu.A02) {
                    StringBuilder sbA0k4 = AnonymousClass001.A0k();
                    sbA0k4.append("The android OS indicated that something is connected, but it's unclear whether it's ");
                    sbA0k4.append(EnumC39827IvY.A06);
                    strA0e = AnonymousClass001.A0e(" or something else.", sbA0k4);
                    num = C0RG.A00;
                    i = 1002;
                    break;
                } else {
                    strA0e = "The android OS indicated a connection.";
                    num = C0RG.A00;
                    i = 1001;
                    break;
                }
            case 2:
                obj2 = this.A00;
                z = this.A02;
                obj3 = this.A01;
                c39705ItX = C39705ItX.A00;
                str = ((C42894KPu) this.A03).A03;
                sbA0k = AnonymousClass001.A0k();
                str2 = "HIGH: Link Connection Inputs Changed [transportEvent=";
                AbstractC36440HSv.A1B(obj2, str2, sbA0k, z);
                sbA0k.append(", addressPort=");
                sbA0k.append(obj3);
                c39705ItX.mo3i(str, C18P.A0p(sbA0k));
                enumC39758IuR = EnumC39758IuR.A02;
                strA0e = "The android OS indicated a connection.";
                num = C0RG.A00;
                i = 1010;
                break;
            case 3:
                obj2 = this.A00;
                z = this.A02;
                obj3 = this.A01;
                c39705ItX = C39705ItX.A00;
                str = ((C42894KPu) this.A03).A03;
                sbA0k = AnonymousClass001.A0k();
                str2 = "LOW: Link Connection Inputs Changed [transportEvent=";
                AbstractC36440HSv.A1B(obj2, str2, sbA0k, z);
                sbA0k.append(", addressPort=");
                sbA0k.append(obj3);
                c39705ItX.mo3i(str, C18P.A0p(sbA0k));
                enumC39758IuR = EnumC39758IuR.A02;
                strA0e = "The android OS indicated a connection.";
                num = C0RG.A00;
                i = 1010;
                break;
            default:
                obj2 = this.A00;
                z = this.A02;
                obj3 = this.A01;
                c39705ItX = C39705ItX.A00;
                str = ((C42894KPu) this.A03).A03;
                sbA0k = AnonymousClass001.A0k();
                str2 = "MEDIUM: Link Connection Inputs Changed [transportEvent=";
                AbstractC36440HSv.A1B(obj2, str2, sbA0k, z);
                sbA0k.append(", addressPort=");
                sbA0k.append(obj3);
                c39705ItX.mo3i(str, C18P.A0p(sbA0k));
                enumC39758IuR = EnumC39758IuR.A02;
                strA0e = "The android OS indicated a connection.";
                num = C0RG.A00;
                i = 1010;
                break;
        }
        return new C0MK(enumC39758IuR, Boolean.valueOf(z), new BT8(num, strA0e, i));
    }
}
