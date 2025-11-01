package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.stickers.service.models.GenerateText2StickerParams;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OP7 extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $bypassCache;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ SettableFuture $future;
    public final /* synthetic */ String $prompt;
    public final /* synthetic */ String $promptSessionId;
    public final /* synthetic */ ImmutableList $stickerIdsToAnimate;
    public final /* synthetic */ String $threadSessionId;
    public final /* synthetic */ C71T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP7(FbUserSession fbUserSession, C71T c71t, ImmutableList immutableList, SettableFuture settableFuture, String str, String str2, String str3, boolean z) {
        super(1);
        this.$prompt = str;
        this.$bypassCache = z;
        this.$stickerIdsToAnimate = immutableList;
        this.$promptSessionId = str2;
        this.$threadSessionId = str3;
        this.this$0 = c71t;
        this.$fbUserSession = fbUserSession;
        this.$future = settableFuture;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = this.$prompt;
        boolean z = this.$bypassCache;
        ImmutableList immutableList = this.$stickerIdsToAnimate;
        String str2 = this.$promptSessionId;
        String str3 = this.$threadSessionId;
        C24750yX.A0G(str, 1);
        GenerateText2StickerParams generateText2StickerParams = new GenerateText2StickerParams();
        generateText2StickerParams.A02 = str;
        generateText2StickerParams.A05 = z;
        generateText2StickerParams.A01 = (Long) obj;
        generateText2StickerParams.A00 = immutableList;
        generateText2StickerParams.A03 = str2;
        generateText2StickerParams.A04 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C71T c71t = this.this$0;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("prompt", str);
        graphQlQueryParamSetA0U.A06("media_type", "image/png");
        String strA05 = ((C142786m3) C273418w.A0D(c71t.A01)).A05();
        C24750yX.A0C(strA05);
        graphQlQueryParamSetA0U.A05(AbstractC93724aA.A00(1563), Double.valueOf(Double.parseDouble(strA05)));
        graphQlQueryParamSetA0U.A06("caller", AbstractC22351AkC.A00(646));
        graphQlQueryParamSetA0U.A04("bypass_cache", Boolean.valueOf(generateText2StickerParams.A05));
        graphQlQueryParamSetA0U.A07("animate_source_sticker_ids", generateText2StickerParams.A00);
        graphQlQueryParamSetA0U.A06("thread_key", AbstractC93754aD.A0s(generateText2StickerParams.A01));
        graphQlQueryParamSetA0U.A06(AbstractC22351AkC.A00(81), generateText2StickerParams.A03);
        graphQlQueryParamSetA0U.A06(C18M.A00(2168), generateText2StickerParams.A04);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45828Lkq.class, null, "GenerateText2Stickers", null, "fbandroid", null, 1182132890, 0, 1069736903L, 1069736903L, false, true));
        AbstractC93734aB.A1N(c84793wtA0F, 1320400665486574L);
        c84793wtA0F.A04 = 0L;
        ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
        C273418w.A0C(this.this$0.A02).markerStart(625161889, this.$prompt.hashCode());
        SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A06(this.$fbUserSession, 16586)).A06(c84793wtA0F);
        ImmutableList immutableList2 = this.$stickerIdsToAnimate;
        C2AH c2ahA02 = C2AA.A02(new O45(new C22477AmH(35, this.this$0, generateText2StickerParams), 4), settableFutureA06, (immutableList2 == null || immutableList2.isEmpty()) ? C273418w.A0E(this.this$0.A03) : C1E5.A01);
        C71T c71t2 = this.this$0;
        String str4 = this.$prompt;
        C24750yX.A0F(c2ahA02);
        C1E6.A0D(new C49921O4g(str4, c71t2, 7), c2ahA02);
        this.$future.setFuture(c2ahA02);
        return C0Es.A00;
    }
}
