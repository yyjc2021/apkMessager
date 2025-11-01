package com.facebook.fbavatar.sticker.fetch;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.common.util.TriState;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C22677Apd;
import p000X.C273418w;
import p000X.C30373EKf;
import p000X.C30374EKg;
import p000X.C30688EaN;
import p000X.C30695EaU;
import p000X.C30726Eaz;
import p000X.C30727Eb0;
import p000X.C30728Eb1;
import p000X.C30729Eb2;
import p000X.C30730Eb3;
import p000X.C30731Eb4;
import p000X.C30732Eb5;
import p000X.C30733Eb6;
import p000X.C34049G1v;
import p000X.C36550HYd;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.ECH;
import p000X.EK4;
import p000X.EYh;
import p000X.EYi;
import p000X.EYj;
import p000X.FWL;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.JST;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.facebook.fbavatar.sticker.fetch.MsgrAvatarStickerDataSource$stickerRequestPaginated$2", m489f = "MsgrAvatarStickerDataSource.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class MsgrAvatarStickerDataSource$stickerRequestPaginated$2 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $animatedStickersEnabled;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $fetchStickerTags;
    public final /* synthetic */ String $offsetId;
    public final /* synthetic */ List $otherUsersIds;
    public final /* synthetic */ int $pageSize;
    public final /* synthetic */ boolean $socialStickersEnabled;
    public final /* synthetic */ ThreadKey $threadKey;
    public int label;
    public final /* synthetic */ MsgrAvatarStickerDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgrAvatarStickerDataSource$stickerRequestPaginated$2(FbUserSession fbUserSession, MsgrAvatarStickerDataSource msgrAvatarStickerDataSource, ThreadKey threadKey, String str, List list, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2, boolean z3) {
        super(2, interfaceC09350Kg);
        this.$pageSize = i;
        this.$offsetId = str;
        this.$fetchStickerTags = z;
        this.$animatedStickersEnabled = z2;
        this.$socialStickersEnabled = z3;
        this.$threadKey = threadKey;
        this.$fbUserSession = fbUserSession;
        this.this$0 = msgrAvatarStickerDataSource;
        this.$otherUsersIds = list;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.$pageSize;
        String str = this.$offsetId;
        boolean z = this.$fetchStickerTags;
        boolean z2 = this.$animatedStickersEnabled;
        boolean z3 = this.$socialStickersEnabled;
        return new MsgrAvatarStickerDataSource$stickerRequestPaginated$2(this.$fbUserSession, this.this$0, this.$threadKey, str, this.$otherUsersIds, interfaceC09350Kg, i, z, z2, z3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MsgrAvatarStickerDataSource$stickerRequestPaginated$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0161 A[Catch: InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, TryCatch #2 {InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, blocks: (B:10:0x00a5, B:12:0x00be, B:14:0x00c5, B:16:0x00d7, B:18:0x00e2, B:20:0x00ed, B:22:0x00fe, B:24:0x010c, B:26:0x0115, B:28:0x0123, B:30:0x0131, B:32:0x013e, B:33:0x014a, B:34:0x0153, B:35:0x015b, B:37:0x0161, B:39:0x0170, B:41:0x0176, B:43:0x017c, B:44:0x0183, B:46:0x0189, B:47:0x0190, B:49:0x0196, B:51:0x01a4, B:52:0x01a8, B:54:0x01b3, B:55:0x01c1, B:65:0x01e0, B:66:0x01e8, B:68:0x01f0, B:69:0x01f4, B:72:0x01fe, B:74:0x0207, B:76:0x0210, B:78:0x0216, B:79:0x021a, B:82:0x0231, B:84:0x0237, B:86:0x023f, B:88:0x0246, B:63:0x01da, B:81:0x022f), top: B:97:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e0 A[Catch: InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, TryCatch #2 {InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, blocks: (B:10:0x00a5, B:12:0x00be, B:14:0x00c5, B:16:0x00d7, B:18:0x00e2, B:20:0x00ed, B:22:0x00fe, B:24:0x010c, B:26:0x0115, B:28:0x0123, B:30:0x0131, B:32:0x013e, B:33:0x014a, B:34:0x0153, B:35:0x015b, B:37:0x0161, B:39:0x0170, B:41:0x0176, B:43:0x017c, B:44:0x0183, B:46:0x0189, B:47:0x0190, B:49:0x0196, B:51:0x01a4, B:52:0x01a8, B:54:0x01b3, B:55:0x01c1, B:65:0x01e0, B:66:0x01e8, B:68:0x01f0, B:69:0x01f4, B:72:0x01fe, B:74:0x0207, B:76:0x0210, B:78:0x0216, B:79:0x021a, B:82:0x0231, B:84:0x0237, B:86:0x023f, B:88:0x0246, B:63:0x01da, B:81:0x022f), top: B:97:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f0 A[Catch: InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, TryCatch #2 {InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, blocks: (B:10:0x00a5, B:12:0x00be, B:14:0x00c5, B:16:0x00d7, B:18:0x00e2, B:20:0x00ed, B:22:0x00fe, B:24:0x010c, B:26:0x0115, B:28:0x0123, B:30:0x0131, B:32:0x013e, B:33:0x014a, B:34:0x0153, B:35:0x015b, B:37:0x0161, B:39:0x0170, B:41:0x0176, B:43:0x017c, B:44:0x0183, B:46:0x0189, B:47:0x0190, B:49:0x0196, B:51:0x01a4, B:52:0x01a8, B:54:0x01b3, B:55:0x01c1, B:65:0x01e0, B:66:0x01e8, B:68:0x01f0, B:69:0x01f4, B:72:0x01fe, B:74:0x0207, B:76:0x0210, B:78:0x0216, B:79:0x021a, B:82:0x0231, B:84:0x0237, B:86:0x023f, B:88:0x0246, B:63:0x01da, B:81:0x022f), top: B:97:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0216 A[Catch: InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, TryCatch #2 {InterruptedException | ExecutionException -> 0x0254, TimeoutException -> 0x0267, blocks: (B:10:0x00a5, B:12:0x00be, B:14:0x00c5, B:16:0x00d7, B:18:0x00e2, B:20:0x00ed, B:22:0x00fe, B:24:0x010c, B:26:0x0115, B:28:0x0123, B:30:0x0131, B:32:0x013e, B:33:0x014a, B:34:0x0153, B:35:0x015b, B:37:0x0161, B:39:0x0170, B:41:0x0176, B:43:0x017c, B:44:0x0183, B:46:0x0189, B:47:0x0190, B:49:0x0196, B:51:0x01a4, B:52:0x01a8, B:54:0x01b3, B:55:0x01c1, B:65:0x01e0, B:66:0x01e8, B:68:0x01f0, B:69:0x01f4, B:72:0x01fe, B:74:0x0207, B:76:0x0210, B:78:0x0216, B:79:0x021a, B:82:0x0231, B:84:0x0237, B:86:0x023f, B:88:0x0246, B:63:0x01da, B:81:0x022f), top: B:97:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022d  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        JST jst;
        HT4 ht4A0F;
        HT4 ht4A0D;
        HT4 ht4A0O;
        HT4 ht4A0J;
        HT4 ht4A0K;
        HT4 ht4A0K2;
        ArrayList arrayListA0t;
        Iterator it;
        Integer numValueOf;
        TriState triState;
        String strA0t;
        String strA0t2;
        String strA0m;
        HT4 ht4A0J2;
        HT4 ht4;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05("page_size", new Integer(this.$pageSize));
        graphQlQueryParamSetA0U.A06("offset_id", this.$offsetId);
        graphQlQueryParamSetA0U.A03("msgr_avatar_stickers");
        graphQlQueryParamSetA0U.A04(C18M.A00(1315), Boolean.valueOf(this.$fetchStickerTags));
        graphQlQueryParamSetA0U.A04("fetch_animated_stickers", Boolean.valueOf(this.$animatedStickersEnabled));
        graphQlQueryParamSetA0U.A04("fetch_social_stickers", Boolean.valueOf(this.$socialStickersEnabled));
        graphQlQueryParamSetA0U.A04("is_armadillo_thread", Boolean.valueOf(this.$threadKey.A12()));
        boolean z = this.$socialStickersEnabled;
        List list = this.$otherUsersIds;
        if (z && !list.isEmpty()) {
            graphQlQueryParamSetA0U.A07("user_ids", ImmutableList.copyOf((Collection) list));
        }
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30728Eb1.class, null, "MsgrAvatarQuery", null, "fbandroid", null, -1397750932, 0, 1274166723L, 1274166723L, false, true));
        ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
        c84793wtA0F.A04 = 0L;
        c84793wtA0F.A0A(10);
        try {
            FbUserSession fbUserSession = this.$fbUserSession;
            C273418w.A0G(this.this$0.A02);
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) AbstractC93744aC.A0T(fbUserSession, c84793wtA0F).get(10000L, TimeUnit.MILLISECONDS);
            if (abstractC1519679d == null) {
                return Either.A00(EYj.A00);
            }
            C34049G1v c34049G1v = (C34049G1v) C273418w.A0D(this.this$0.A05);
            HT4 ht42 = (HT4) abstractC1519679d.A03;
            if (ht42 == null || (ht4A0F = AbstractC165607oQ.A0F(ht42, C30727Eb0.class, 1923892987)) == null || (ht4A0D = ECH.A0D(ht4A0F, C30726Eaz.class, 1753531284)) == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0D, EK4.class, 1590339812, 2645995, 305248937)) == null || (ht4A0J = C18N.A0J(ht4A0O, C30373EKf.class, -664008627, -37804246)) == null || !ht4A0J.hasFieldValue(-719005771)) {
                jst = c34049G1v.A01;
            } else {
                HT4 ht4A0J3 = C18N.A0J(ht4A0J, C30695EaU.class, 350007765, 85447564);
                if (ht4A0J3 != null) {
                    ht4A0K = AbstractC165647oU.A0K(ht4A0J3, C30733Eb6.class, -2003949278, 1585629366);
                    if (ht4A0K != null && (ht4 = (HT4) ht4A0K.A0S(C30732Eb5.class, 1586483391)) != null) {
                        ht4A0K2 = AbstractC165647oU.A0K(ht4, C30688EaN.class, 479692161, -126858763);
                    }
                    arrayListA0t = AnonymousClass001.A0t();
                    it = listA0q.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C30730Eb3.class, -291440700);
                        if (ht4A0N != null && (strA0m = ht4A0N.A0m()) != null) {
                            TreeJNI treeJNIA0T = ht4A0V.A0T(C30730Eb3.class, -291440700);
                            int intValue = treeJNIA0T != null ? treeJNIA0T.getIntValue(-1485301112) : 1;
                            TreeJNI treeJNIA0T2 = ht4A0V.A0T(C30730Eb3.class, -291440700);
                            boolean booleanValue = treeJNIA0T2 != null ? treeJNIA0T2.getBooleanValue(-1509651435) : false;
                            HT4 ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, C30730Eb3.class, -291440700);
                            String strA0m2 = (ht4A0N2 == null || (ht4A0J2 = C18N.A0J(ht4A0N2, C30729Eb2.class, 1520220565, -634802899)) == null) ? null : ht4A0J2.A0m();
                            C273418w.A0G(c34049G1v.A02);
                            HT4 ht4A0N3 = AbstractC22353AkE.A0N(ht4A0V, C30730Eb3.class, -291440700);
                            arrayListA0t.add(new C36550HYd(C22677Apd.A00(ht4A0N3 != null ? (C30374EKg) AbstractC165607oQ.A0H(ht4A0N3, C30374EKg.class, 1982634631, 2006618978) : null, strA0m2, intValue, booleanValue), strA0m));
                        }
                    }
                    numValueOf = ht4A0K != null ? Integer.valueOf(AbstractC22354AkF.A01(ht4A0K)) : null;
                    triState = TriState.YES;
                    jst = new JST(triState, c34049G1v.A00, C17700kr.A00, numValueOf == null ? numValueOf.intValue() : 0);
                    if (ht4A0K2 != null && (strA0t = ht4A0K2.A0t(-77796550)) != null && (strA0t2 = ht4A0K2.A0t(-439748141)) != null) {
                        boolean zA1Y = AbstractC22353AkE.A1Y(ht4A0K2);
                        int iIntValue = numValueOf == null ? numValueOf.intValue() : 0;
                        FWL fwl = new FWL();
                        fwl.A02 = zA1Y;
                        fwl.A01 = strA0t2;
                        fwl.A00 = strA0t;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        jst = new JST(triState, fwl, arrayListA0t, iIntValue);
                    }
                } else {
                    ht4A0K = null;
                }
                ht4A0K2 = null;
                List listA0q = ht4A0K == null ? C17700kr.A00 : AbstractC22354AkF.A0q(ht4A0K, C30731Eb4.class, 1884364182);
                arrayListA0t = AnonymousClass001.A0t();
                it = listA0q.iterator();
                while (it.hasNext()) {
                }
                if (ht4A0K != null) {
                }
                triState = TriState.YES;
                jst = new JST(triState, c34049G1v.A00, C17700kr.A00, numValueOf == null ? numValueOf.intValue() : 0);
                if (ht4A0K2 != null) {
                    boolean zA1Y2 = AbstractC22353AkE.A1Y(ht4A0K2);
                    if (numValueOf == null) {
                    }
                    FWL fwl2 = new FWL();
                    fwl2.A02 = zA1Y2;
                    fwl2.A01 = strA0t2;
                    fwl2.A00 = strA0t;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    jst = new JST(triState, fwl2, arrayListA0t, iIntValue);
                }
            }
            if (jst.A01 == TriState.YES && jst.A03.isEmpty()) {
                return Either.A00(EYi.A00);
            }
            Either either = new Either();
            either.A00 = null;
            either.A01 = jst;
            either.A02 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return either;
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0E("MsgrAvatarStickerDataSource", AnonymousClass001.A0Z(e, "Error downloading avatar stickers ", AnonymousClass001.A0k()));
            obj2 = EYh.A00;
            return Either.A00(obj2);
        } catch (TimeoutException unused) {
            obj2 = EYj.A00;
            return Either.A00(obj2);
        }
    }
}
