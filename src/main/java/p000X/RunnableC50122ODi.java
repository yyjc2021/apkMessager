package p000X;

import android.net.Uri;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.ODi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50122ODi implements Runnable {
    public static final String __redex_internal_original_name = "PaymentsIdvProtocol$1";
    public final /* synthetic */ EZI A00;
    public final /* synthetic */ MZ1 A01;
    public final /* synthetic */ C49190Nix A02;

    public RunnableC50122ODi(EZI ezi, MZ1 mz1, C49190Nix c49190Nix) {
        this.A02 = c49190Nix;
        this.A01 = mz1;
        this.A00 = ezi;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImmutableMap immutableMap = this.A01.A00;
        if (!immutableMap.containsKey("identity_document")) {
            SettableFuture settableFuture = this.A02.A05;
            if (settableFuture != null) {
                settableFuture.set(null);
                return;
            }
            return;
        }
        File fileA0G = AnonymousClass001.A0G(((Uri) immutableMap.get("identity_document")).getPath());
        C49190Nix c49190Nix = this.A02;
        C104054tn c104054tn = ((C104034tl) c49190Nix.A04.get()).A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        ((Executor) c49190Nix.A03.get()).execute(new OFT(c104054tn, c49190Nix, settableFutureA0f, fileA0G, C53W.A00(fileA0G.getPath())));
        try {
            C53928Qj7 c53928Qj7 = (C53928Qj7) settableFutureA0f.get();
            EZI ezi = this.A00;
            ezi.A0A("identity_document_handle", c53928Qj7.A05);
            c49190Nix.A02 = ezi;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            C84803wu c84803wu = new C84803wu(C45879Llj.class, "UserVerificationMutation", null, "input", "fbandroid", 2016830107, 192, 2054436059L, 2054436059L, false, true);
            ((C84783ws) c84803wu).A00 = graphQlQueryParamSetA0U;
            C1F6 c1f6 = new C1F6();
            ECG.A1R(c1f6, 109250890);
            ECG.A1R(c1f6, 1735518709);
            ECG.A1R(c1f6, -338181066);
            c1f6.build();
            C2AH c2ahA00 = L7T.A00(C1O9.A02(c49190Nix.A01).A04(new C99824lL(c84803wu)), this, 27);
            SettableFuture settableFuture2 = c49190Nix.A05;
            if (settableFuture2 != null) {
                settableFuture2.setFuture(c2ahA00);
            }
        } catch (InterruptedException | ExecutionException e) {
            SettableFuture settableFuture3 = c49190Nix.A05;
            if (settableFuture3 != null) {
                settableFuture3.setException(e);
            }
        }
    }
}
