package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes7.dex */
public final class HFV implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverMutations$gameShareAsyncOnMessenger$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC36355HPg A01;
    public final /* synthetic */ C34060G2l A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public HFV(FbUserSession fbUserSession, InterfaceC36355HPg interfaceC36355HPg, C34060G2l c34060G2l, String str, String str2, String str3, String str4, List list) {
        this.A02 = c34060G2l;
        this.A04 = str;
        this.A03 = str2;
        this.A07 = list;
        this.A06 = str3;
        this.A05 = str4;
        this.A00 = fbUserSession;
        this.A01 = interfaceC36355HPg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34060G2l c34060G2l = this.A02;
        C48321MzF c48321MzF = (C48321MzF) C273418w.A0D(c34060G2l.A02);
        String str = this.A04;
        try {
            C53928Qj7 c53928Qj7 = (C53928Qj7) c48321MzF.A00(AnonymousClass001.A0G(str), str).get();
            EZI ezi = new EZI(27);
            ezi.A0A("game_id", this.A03);
            ezi.A0B("thread_id", this.A07);
            ezi.A0A("text", this.A06);
            ezi.A0A("image_file_content_type", "application/base64");
            ezi.A0A("image_file_handle", c53928Qj7.A05);
            String str2 = this.A05;
            if (str2 != null && str2.length() != 0) {
                ezi.A0A("data", str2);
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            ListenableFuture listenableFutureA0p = ECI.A0p((C1OB) AbstractC29061Hl.A06(this.A00, 16586), C99824lL.A02(graphQlQueryParamSetA0U, ECJ.A0D(ezi, graphQlQueryParamSetA0U)), 216762292783668L);
            C273418w.A0J(c34060G2l.A01, new H8D(this.A01, 9), listenableFutureA0p);
        } catch (Exception unused) {
            this.A01.C4R();
        }
    }
}
