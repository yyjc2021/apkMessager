package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.pando.PandoError;
import com.facebook.pando.Summary;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ntg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49672Ntg implements InterfaceC50510OWb {
    public InterfaceC17960lN A00;
    public C4LW A01;

    @Override // p000X.InterfaceC50510OWb
    public void onError(PandoError pandoError) {
        C4LW c4lw = this.A01;
        String str = pandoError.message;
        List list = C50291OKm.A00;
        C24750yX.A0G(str, 1);
        C50291OKm c50291OKm = new C50291OKm(str);
        c50291OKm.pandoError = pandoError;
        c50291OKm.isRetriable = C50291OKm.A00.contains(Short.valueOf(pandoError.tigonErrorCode));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4lw.onFailure(c50291OKm);
    }

    @Override // p000X.InterfaceC50510OWb
    public /* bridge */ /* synthetic */ void onUpdate(Object obj, Summary summary) {
        C24750yX.A0G(obj, 0);
        this.A01.onSuccess(new GraphQLResult(EnumC94414bQ.A06, summary.toGraphServiceSummary(), obj, this.A00.now()));
    }
}
