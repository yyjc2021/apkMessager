package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OMa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50318OMa extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3050$t = 1;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50318OMa(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.A02 = obj;
        this.A05 = obj2;
        this.A00 = i;
        this.A04 = obj3;
        this.A03 = obj4;
        this.A01 = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f3050$t != 0) {
            NCR ncr = (NCR) this.A05;
            int i = this.A00 + 1;
            NCR.A00((C46875MTz) this.A03, ncr, (C47968MrJ) this.A02, (List) this.A04, (Function0) this.A01, i, true);
        } else if (AbstractC165627oS.A1Y((C2JG) this.A02)) {
            throw AnonymousClass001.A0R("l3");
        }
        return C0Es.A00;
    }
}
