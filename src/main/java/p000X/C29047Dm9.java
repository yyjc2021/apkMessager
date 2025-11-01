package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dm9 */
/* loaded from: classes6.dex */
public final class C29047Dm9 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1467$t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29047Dm9(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f1467$t = i;
        this.A01 = j;
        this.A03 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        long j;
        int i;
        Object obj3;
        long j2;
        Object obj4;
        int i2;
        switch (this.f1467$t) {
            case 0:
                obj2 = this.A03;
                j = this.A01;
                i = 0;
                C29047Dm9 c29047Dm9 = new C29047Dm9(obj2, interfaceC09350Kg, i, j);
                c29047Dm9.A02 = obj;
                return c29047Dm9;
            case 1:
                obj2 = this.A03;
                j = this.A01;
                i = 1;
                C29047Dm9 c29047Dm92 = new C29047Dm9(obj2, interfaceC09350Kg, i, j);
                c29047Dm92.A02 = obj;
                return c29047Dm92;
            case 2:
                return new C29047Dm9((InterfaceC30159EAt) this.A02, (C43021uj) this.A03, interfaceC09350Kg);
            case 3:
                obj3 = this.A03;
                j2 = this.A01;
                obj4 = this.A02;
                i2 = 3;
                return new C29047Dm9(obj3, obj4, interfaceC09350Kg, i2, j2);
            case 4:
                obj3 = this.A03;
                j2 = this.A01;
                obj4 = this.A02;
                i2 = 4;
                return new C29047Dm9(obj3, obj4, interfaceC09350Kg, i2, j2);
            case 5:
                j2 = this.A01;
                obj3 = this.A03;
                obj4 = this.A02;
                i2 = 5;
                return new C29047Dm9(obj3, obj4, interfaceC09350Kg, i2, j2);
            case 6:
                obj2 = this.A03;
                j = this.A01;
                i = 6;
                C29047Dm9 c29047Dm922 = new C29047Dm9(obj2, interfaceC09350Kg, i, j);
                c29047Dm922.A02 = obj;
                return c29047Dm922;
            case 7:
                obj3 = this.A03;
                j2 = this.A01;
                obj4 = this.A02;
                i2 = 7;
                return new C29047Dm9(obj3, obj4, interfaceC09350Kg, i2, j2);
            default:
                C29047Dm9 c29047Dm93 = new C29047Dm9(interfaceC09350Kg, (InterfaceC17500kW) this.A02, this.A01);
                c29047Dm93.A03 = obj;
                return c29047Dm93;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29047Dm9) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:153:0x004c, B:159:0x005d], limit reached: 136 */
    /* JADX WARN: Path cross not found for [B:159:0x005d, B:153:0x004c], limit reached: 136 */
    /* JADX WARN: Removed duplicated region for block: B:153:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x012c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0242 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x0075 -> B:151:0x0044). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:192:0x012a -> B:186:0x010b). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C29047Dm9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29047Dm9(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f1467$t = i;
        this.A03 = obj;
        this.A01 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29047Dm9(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW, long j) {
        super(2, interfaceC09350Kg);
        this.f1467$t = 8;
        this.A02 = interfaceC17500kW;
        this.A01 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29047Dm9(InterfaceC30159EAt interfaceC30159EAt, C43021uj c43021uj, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1467$t = 2;
        this.A03 = c43021uj;
        this.A02 = interfaceC30159EAt;
    }
}
