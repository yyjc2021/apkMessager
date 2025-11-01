package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class H7A implements Function {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C34651Gd3 A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ ImmutableList A03;
    public final /* synthetic */ String A04;

    public H7A(C34651Gd3 c34651Gd3, ThreadSummary threadSummary, ImmutableList immutableList, String str, int i) {
        this.A01 = c34651Gd3;
        this.A04 = str;
        this.A00 = i;
        this.A02 = threadSummary;
        this.A03 = immutableList;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ImmutableList immutableListA0c;
        HT4 ht4A0J;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C30895Edk.class, 1026442562, -1887029512)) == null) {
            C273418w.A06(this.A01.A03).DBI("group_context_query_result", "Graphql GroupContextQuery result is null");
            immutableListA0c = C18N.A0c();
        } else {
            immutableListA0c = AbstractC93764aE.A0R(ht4A0J, 257796207);
        }
        C273418w.A0G(this.A01.A04);
        return C34238GEg.A00(this.A02, this.A03, immutableListA0c, this.A04, this.A00);
    }
}
