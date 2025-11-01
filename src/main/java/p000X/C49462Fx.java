package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Fx */
/* loaded from: classes2.dex */
public final class C49462Fx extends AbstractC89014Dc {
    public final boolean A00;
    public final /* synthetic */ C49402Fq A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public C49462Fx(C49402Fq c49402Fq, Integer num, List list, boolean z) {
        this.A01 = c49402Fq;
        C24750yX.A0G(num, 1);
        C24750yX.A0G(list, 2);
        C17700kr c17700kr = C17700kr.A00;
        super(num, list, c17700kr, c17700kr);
        this.A00 = z;
    }

    @Override // p000X.AbstractC89014Dc
    public String A09() {
        String string;
        C49402Fq c49402Fq = this.A01;
        Function0 function0 = c49402Fq.A03;
        if (function0 == null || (string = (String) function0.invoke()) == null) {
            Object objB6a = c49402Fq.A01.B6a();
            C24750yX.A0G(objB6a, 0);
            StringBuilder sb = new StringBuilder();
            sb.append("poolKey:");
            sb.append(objB6a);
            string = sb.toString();
        }
        return C0CQ.A02(string, StringTreeSet.OFFSET_BASE_ENCODING);
    }

    @Override // p000X.AbstractC89014Dc
    public boolean A0J() {
        return this.A00;
    }

    @Override // p000X.AbstractC89014Dc
    public long A0M() {
        return this.A01.A00;
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this.A01.A01;
    }
}
