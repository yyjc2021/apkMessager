package p000X;

import android.content.Context;

/* renamed from: X.DfJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28696DfJ implements Runnable {
    public static final String __redex_internal_original_name = "AiBotImmersiveActiveFragment$observeUiState$1$1$3$1$1";
    public final /* synthetic */ BTS A00;
    public final /* synthetic */ B6C A01;

    public RunnableC28696DfJ(BTS bts, B6C b6c) {
        this.A01 = b6c;
        this.A00 = bts;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Long lA0g;
        B6C b6c = this.A01;
        Object obj = this.A00.A00;
        B6C.A04(b6c);
        EnumC25904CJc enumC25904CJc = obj == C0RG.A01 ? EnumC25904CJc.A04 : EnumC25904CJc.A03;
        Context contextRequireContext = b6c.requireContext();
        String strA03 = C23156Ay8.A03(AbstractC22355AkG.A0Q(b6c));
        AbstractC22353AkE.A18(AbstractC26276Cal.A00(contextRequireContext, enumC25904CJc, AbstractC165607oQ.A12(C23156Ay8.A00(b6c).A03), (strA03 == null || (lA0g = AbstractC18180ln.A0g(strA03)) == null) ? 0L : lA0g.longValue()), b6c, C18O.A0M());
    }
}
