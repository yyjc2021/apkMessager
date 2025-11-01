package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bbc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24179Bbc extends C1H4 {
    public C45761zk A00;
    public MigColorScheme A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93934aX c93934aXA05 = C93914aV.A05(AbstractC22352AkD.A0N(c479229a));
        MigColorScheme migColorScheme = this.A01;
        AbstractC22357AkI.A1M(migColorScheme, c93934aXA05, false);
        c93934aXA05.A2b(true);
        AbstractC22354AkF.A1W(c93934aXA05, c479229a, 2132018509);
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c479229a, 2132018504);
        c141436jZA0W.A00(migColorScheme);
        C45761zk c45761zk = this.A00;
        AbstractC22353AkE.A1E(EnumC34131dQ.A5n, c45761zk, c141436jZA0W);
        c141436jZA0W.A07 = "new_thread_action_key";
        C114015Wm c114015Wm = new C114015Wm(c141436jZA0W);
        C141436jZ c141436jZA0W2 = AbstractC22363AkO.A0W(c479229a, 2132018503);
        c141436jZA0W2.A00(migColorScheme);
        AbstractC22353AkE.A1E(EnumC34131dQ.A2o, c45761zk, c141436jZA0W2);
        c141436jZA0W2.A07 = "more_options_action_key";
        c93934aXA05.A2Y(AbstractC16250gj.A1H(c114015Wm, new C114015Wm(c141436jZA0W2)));
        C28261DSh.A03(c93934aXA05, this, 35);
        return c93934aXA05.A2N();
    }
}
