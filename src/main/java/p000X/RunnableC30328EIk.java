package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import java.util.Map;

/* renamed from: X.EIk */
/* loaded from: classes7.dex */
public final class RunnableC30328EIk implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerContextualRepliesController$loadSuggestions$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C30313EHt A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public RunnableC30328EIk(FbUserSession fbUserSession, C30313EHt c30313EHt, String str, String str2, String str3) {
        this.A01 = c30313EHt;
        this.A04 = str;
        this.A03 = str2;
        this.A00 = fbUserSession;
        this.A02 = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x004f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Map map;
        Map map2;
        C30313EHt c30313EHt = this.A01;
        C30335EIr c30335EIr = (C30335EIr) C273418w.A0D(c30313EHt.A07);
        String str = this.A04;
        String str2 = this.A03;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        String str3 = this.A02;
        FbUserSession fbUserSession = this.A00;
        C30329EIl c30329EIl = new C30329EIl(fbUserSession, c30313EHt, str, str3);
        C24750yX.A0G(str, 0);
        Object objA02 = C1C7.A02(null, fbUserSession, 99696);
        C30334EIq c30334EIq = (C30334EIq) objA02;
        synchronized (objA02) {
            if (C18N.A1X(C1CO.A03(), 72339734737652509L) || (map2 = (Map) c30334EIq.A00.get(str)) == null) {
                z = false;
            } else {
                boolean zIsEmpty = map2.isEmpty();
                z = true;
                if (zIsEmpty) {
                }
            }
        }
        if (z) {
            return;
        }
        synchronized (objA02) {
            map = c30334EIq.A00;
            Map map3 = (Map) map.get(str);
            if (map3 != null) {
                map3.containsKey(str2);
            }
        }
        synchronized (objA02) {
            if (!map.containsKey(str)) {
                map.put(str, AnonymousClass001.A0w());
            }
        }
        if (FbInjector.A02 == null) {
            FbInjector.A00();
        }
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("bucket_id", str);
        graphQlQueryParamSetA0U.A06("conversation_guide_caller_id", "messenger_android_stories");
        graphQlQueryParamSetA0U.A04("fetch_suggested_replies_cache_hash", C18P.A0b(C1CO.A03(), 72339734735883020L));
        graphQlQueryParamSetA0U.A04("include_fb_note", C18P.A0b(C1CO.A03(), 72339734737324827L));
        C84783ws c84783ws = new C84783ws(EJ0.class, null, "FbStoriesConversationGuideQuery", null, "fbandroid", null, 4979418, 0, 2657314683L, 2657314683L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        AbstractC93734aB.A1N(c84793wtA00, 719684625506878L);
        C273418w.A0J(c30335EIr.A00, new EJ7(c30329EIl, c30334EIq, str, 11), c1obA02.A06(c84793wtA00));
    }
}
