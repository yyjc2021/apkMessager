package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGM implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GDX A01;
    public final /* synthetic */ C32986Fgj A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public HGM(FbUserSession fbUserSession, GDX gdx, C32986Fgj c32986Fgj, ThreadKey threadKey, String str, String str2) {
        this.A04 = str;
        this.A05 = str2;
        this.A02 = c32986Fgj;
        this.A00 = fbUserSession;
        this.A01 = gdx;
        this.A03 = threadKey;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C58472je c58472jeA0H;
        String str;
        C30655EZq c30655EZq = new C30655EZq();
        GraphQlCallInput ezi = new EZI(43);
        ezi.A0A("rapid_reporting_prompt_node_token", this.A04);
        String str2 = this.A05;
        if (str2 != null) {
            ezi.A0A("responsible_id", str2);
        }
        C32986Fgj c32986Fgj = this.A02;
        GDX gdx = this.A01;
        if (gdx != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            FLV flvA00 = gdx.A00();
            int iOrdinal = flvA00.ordinal();
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 4) {
                c58472jeA0H = AbstractC22352AkD.A0H(91);
                str = flvA00 == FLV.A02 ? "CELEBRITY_SELECTOR" : flvA00 == FLV.A04 ? "PAGE_SELECTOR" : "PERSON_SELECTOR";
            } else if (iOrdinal != 3) {
                C18960nH.A0P("FeedbackReportMutator", "Unsupported evidence type: %s", flvA00);
            } else {
                c58472jeA0H = AbstractC22352AkD.A0H(91);
                str = "SELECTED_MESSAGES";
            }
            c58472jeA0H.A0A("type", str);
            c58472jeA0H.A0A("payload", gdx.A00);
            arrayListA0t.add(c58472jeA0H);
            ezi.A0B("evidence_payload", arrayListA0t);
        }
        ThreadKey threadKey = this.A03;
        if (!ThreadKey.A0k(threadKey) && ThreadKey.A0q(threadKey)) {
            ThreadKey.A0M(threadKey.A02, threadKey.A05);
        }
        ViewerContext viewerContextBO7 = c32986Fgj.A00.BO7();
        if (viewerContextBO7 == null || !viewerContextBO7.mIsPageContext) {
            throw AnonymousClass001.A0T("Tincan retrieveMessagesData is no longer supported as part of Tincan deprecation");
        }
        c30655EZq.A02(ezi, "input");
        return new C99824lL(c30655EZq);
    }
}
