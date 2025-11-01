package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.NmQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49340NmQ implements InterfaceC55930Rsg {
    public C46879MUd A00;
    public String A01;
    public AtomicInteger A02;

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        this.A01 = c53928Qj7.A05;
        if (this.A02.decrementAndGet() == 0) {
            C46879MUd c46879MUd = this.A00;
            C48178MvO c48178MvO = c46879MUd.A04;
            String str = c46879MUd.A00.A01;
            Preconditions.checkNotNull(str);
            String str2 = c46879MUd.A03.A01;
            Preconditions.checkNotNull(str2);
            String str3 = c46879MUd.A01.A01;
            Preconditions.checkNotNull(str3);
            String str4 = c46879MUd.A02.A01;
            EZI ezi = new EZI(2);
            ezi.A0A("submission_identifier", c48178MvO.A05);
            MVG mvg = c48178MvO.A03;
            ezi.A09("submission_time", Integer.valueOf(mvg.A00));
            ezi.A0A("screenshot_file", str2);
            ezi.A0A("hierarchy_file", str);
            ezi.A0A("log_file", str3);
            ezi.A0A("mobile_config_file", str4);
            ezi.A0A("surface_endpoint", c48178MvO.A06);
            ezi.A0A("platform", mvg.A02);
            ezi.A07("is_automated_source", false);
            ezi.A0A("underlying_admin_id_for_additional_profile", mvg.A05);
            ezi.A07("jest_is_local_run", false);
            ezi.A0A("jest_test_identifier", null);
            ezi.A0A("jest_session_identifier", null);
            ezi.A0A("jest_step_label", null);
            ezi.A09("jest_expected_screen_count", null);
            C48114Mtz c48114Mtz = c48178MvO.A04;
            ezi.A09("jest_current_screen_index", c48114Mtz.A00);
            ezi.A0A("jest_test_filename", null);
            ezi.A07("is_sapienz_run", false);
            ezi.A09("sapienz_request_id", null);
            ezi.A0A("diff_number", null);
            FbUserSession fbUserSession = c48178MvO.A01;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            ListenableFuture listenableFutureA04 = C1O9.A02(fbUserSession).A04(AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(Ll6.class, "UIQRSubmitAnalysisMutation", null, "input", "fbandroid", -1183366984, 96, 1115569740L, 1115569740L, false, true)));
            C1E6.A0C(c48114Mtz.A02, LFk.A00(c48178MvO, 51), listenableFutureA04);
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        this.A00.A04.A02.A00(new C47986Mrb());
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
    }
}
