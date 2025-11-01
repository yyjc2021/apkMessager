package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdN */
/* loaded from: classes8.dex */
public final class C43320KdN extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2510$t;
    public int A00;
    public long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43320KdN(C37237Hl4 c37237Hl4, EnumC39751IuK enumC39751IuK, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.f2510$t = 2;
        this.A04 = c37237Hl4;
        this.A02 = j;
        this.A03 = enumC39751IuK;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        long j;
        Object obj2;
        long j2;
        Object obj3;
        int i;
        switch (this.f2510$t) {
            case 0:
                j = this.A02;
                obj2 = this.A04;
                j2 = this.A01;
                obj3 = this.A03;
                i = 0;
                break;
            case 1:
                j = this.A02;
                obj3 = this.A03;
                obj2 = this.A04;
                j2 = this.A01;
                i = 1;
                break;
            default:
                return new C43320KdN((C37237Hl4) this.A04, (EnumC39751IuK) this.A03, interfaceC09350Kg, this.A02);
        }
        return new C43320KdN(obj3, obj2, interfaceC09350Kg, i, j, j2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43320KdN) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x00b0 -> B:105:0x00b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x00ea -> B:119:0x00f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0084 -> B:76:0x001a). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C43320KdN.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43320KdN(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, long j, long j2) {
        super(2, interfaceC09350Kg);
        this.f2510$t = i;
        this.A02 = j;
        this.A03 = obj;
        this.A04 = obj2;
        this.A01 = j2;
    }
}
