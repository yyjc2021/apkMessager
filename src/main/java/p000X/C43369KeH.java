package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KeH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43369KeH extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2543$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43369KeH(String str, Object obj, int i) {
        super(0);
        this.f2543$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        if (r3 != null) goto L5;
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Function1 function1;
        Object c25875CHv;
        switch (this.f2543$t) {
            case 0:
                return ((C48907Nd8) this.A00).A00.AH5(this.A01);
            case 1:
                ((C48907Nd8) this.A00).A00.ASS(this.A01);
                return C0Es.A00;
            case 2:
                return ((C48907Nd8) this.A00).A00.CkK(this.A01);
            case 3:
                int length = this.A01.length();
                C38481INa c38481INa = (C38481INa) this.A00;
                return Boolean.valueOf((length == 0 ? c38481INa.A01 : c38481INa.A00).A07());
            case 4:
                function1 = ((IQS) this.A00).A08;
                c25875CHv = new KMK(null, this.A01);
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 5:
                function1 = ((C42774KKv) AbstractC36435HSq.A17(this.A00)).A01;
                String str = this.A01;
                C24750yX.A0G(str, 2);
                C40141J2f c40141J2f = new C40141J2f();
                c40141J2f.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25875CHv = new C25875CHv(c40141J2f);
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 6:
                function1 = AbstractC36437HSs.A0v((C39423Ion) this.A00).A04.A0D;
                break;
            case 7:
                function1 = ((C38509IOc) this.A00).A01;
                c25875CHv = this.A01;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            default:
                function1 = ((C38509IOc) this.A00).A00;
                c25875CHv = this.A01;
                function1.invoke(c25875CHv);
                return C0Es.A00;
        }
    }
}
