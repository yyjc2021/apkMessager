package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxT */
/* loaded from: classes6.dex */
public final class C29735DxT extends C0RQ implements Function1 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C0BN $hasSpanToRemove;
    public final /* synthetic */ C066307b $rewindIndexRange;
    public final /* synthetic */ int $rewindToIndex;
    public final /* synthetic */ C0CN $spanEnd;
    public final /* synthetic */ C0CN $spanStart;
    public final /* synthetic */ C1512571x this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29735DxT(FbUserSession fbUserSession, C1512571x c1512571x, C0BN c0bn, C0CN c0cn, C0CN c0cn2, C066307b c066307b, int i) {
        super(1);
        this.this$0 = c1512571x;
        this.$fbUserSession = fbUserSession;
        this.$rewindIndexRange = c066307b;
        this.$spanStart = c0cn;
        this.$spanEnd = c0cn2;
        this.$hasSpanToRemove = c0bn;
        this.$rewindToIndex = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        boolean zA1W;
        C09710Mg c09710Mg = (C09710Mg) obj;
        C24750yX.A0G(c09710Mg, 0);
        C066307b c066307b = this.$rewindIndexRange;
        if (C18N.A1X(C1CO.A08(), 36315099542988231L)) {
            int i2 = c066307b.A00;
            int i3 = c066307b.A01;
            i = c09710Mg.A01;
            zA1W = (i2 <= i && i <= i3) || (c09710Mg.A00 <= i3 && i3 <= i);
        } else {
            i = c09710Mg.A01;
            zA1W = AbstractC165627oS.A1W(i, c066307b.A00);
        }
        if (zA1W) {
            C0CN c0cn = this.$spanStart;
            c0cn.element = Math.min(c0cn.element, c09710Mg.A00);
            C0CN c0cn2 = this.$spanEnd;
            c0cn2.element = Math.max(c0cn2.element, i);
            this.$hasSpanToRemove.element = true;
        }
        return Boolean.valueOf(i > this.$rewindToIndex);
    }
}
