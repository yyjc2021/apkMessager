package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.B8D;
import p000X.B8F;
import p000X.B8G;
import p000X.B8H;
import p000X.B8I;
import p000X.BO7;
import p000X.BTP;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0G6;
import p000X.C0G7;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C22684Apk;
import p000X.C22712AqD;
import p000X.C23924BRb;
import p000X.C272118f;
import p000X.C4KY;
import p000X.C51X;
import p000X.C81093pf;
import p000X.C84793wt;
import p000X.DA8;
import p000X.DKD;
import p000X.DKG;
import p000X.DKI;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.InterfaceC50532OXf;
import p000X.InterfaceC89424Fb;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1", m489f = "AiBotImmersivePreviewFetchService.kt", i = {}, m490l = {368}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1 extends C0NU implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $endCursor;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isPrefetch;
    public final /* synthetic */ String $sessionId;
    public final /* synthetic */ boolean $shouldPrefetchAudioUrls;
    public final /* synthetic */ boolean $useCache;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AiBotImmersivePreviewFetchService this$0;

    /* renamed from: com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1$1 */
    public final class C01231 implements InterfaceC17470kT {
        public final /* synthetic */ Context A00;
        public final /* synthetic */ FbUserSession A01;
        public final /* synthetic */ AiBotImmersivePreviewFetchService A02;
        public final /* synthetic */ String A03;
        public final /* synthetic */ C4KY A04;
        public final /* synthetic */ boolean A05;

        public C01231(Context context, FbUserSession fbUserSession, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, String str, C4KY c4ky, boolean z) {
            this.A03 = str;
            this.A02 = aiBotImmersivePreviewFetchService;
            this.A04 = c4ky;
            this.A05 = z;
            this.A00 = context;
            this.A01 = fbUserSession;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:114:0x026e  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0134  */
        /* JADX WARN: Type inference failed for: r12v0, types: [X.0kr] */
        /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Iterable, java.util.List] */
        /* JADX WARN: Type inference failed for: r12v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r14v0, types: [X.0kr] */
        /* JADX WARN: Type inference failed for: r14v1, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r14v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List] */
        @Override // p000X.InterfaceC17470kT
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            C22712AqD c22712AqD;
            ?? A0t;
            ?? A0t2;
            InterfaceC89424Fb interfaceC89424Fb;
            C01231 c01231;
            ThreadKey threadKey;
            String str;
            C4KY c4ky;
            BTP btp;
            B8D b8d;
            C23924BRb c23924BRbA02;
            C23924BRb c23924BRbA00;
            BO7 bo7;
            B8I b8iA0w;
            HT4 ht4;
            BO7 bo72;
            B8I b8iA0w2;
            TreeJNI treeJNIA0S;
            BO7 bo73;
            B8I b8iA0w3;
            ArrayList arrayList;
            ArrayList arrayList2;
            if (C22712AqD.A02(6, interfaceC09350Kg)) {
                c22712AqD = (C22712AqD) interfaceC09350Kg;
                int i = c22712AqD.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c22712AqD.A00 = i - Integer.MIN_VALUE;
                } else {
                    c22712AqD = new C22712AqD(this, interfaceC09350Kg, 6);
                }
            }
            Object objA02 = c22712AqD.A04;
            C0AY c0ay = C0AY.A02;
            int i2 = c22712AqD.A00;
            if (i2 == 0) {
                C0AX.A01(objA02);
                C0AW c0aw = (C0AW) obj;
                Object obj2 = c0aw.value;
                Throwable thA00 = C0AW.A00(obj2);
                if (thA00 == null) {
                    if (obj2 instanceof C0AK) {
                        obj2 = null;
                    }
                    InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj2;
                    ImmutableList immutableListA0q = (interfaceC50532OXf == null || (bo73 = (BO7) interfaceC50532OXf.BAr()) == null || (b8iA0w3 = bo73.A0w()) == null) ? null : AbstractC22354AkF.A0q(b8iA0w3, B8G.class, -717834206);
                    Object obj3 = c0aw.value;
                    if (obj3 instanceof C0AK) {
                        obj3 = null;
                    }
                    InterfaceC50532OXf interfaceC50532OXf2 = (InterfaceC50532OXf) obj3;
                    if (C18O.A1Y((interfaceC50532OXf2 == null || (bo72 = (BO7) interfaceC50532OXf2.BAr()) == null || (b8iA0w2 = bo72.A0w()) == null || (treeJNIA0S = b8iA0w2.A0S(B8H.class, -1649769715)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0S, -1575811850), true)) {
                        Object obj4 = c0aw.value;
                        if (obj4 instanceof C0AK) {
                            obj4 = null;
                        }
                        InterfaceC50532OXf interfaceC50532OXf3 = (InterfaceC50532OXf) obj4;
                        String strA0t = (interfaceC50532OXf3 == null || (bo7 = (BO7) interfaceC50532OXf3.BAr()) == null || (b8iA0w = bo7.A0w()) == null || (ht4 = (HT4) b8iA0w.A0S(B8H.class, -1649769715)) == null) ? null : ht4.A0t(-77796550);
                        if (immutableListA0q != null) {
                            Context context = this.A00;
                            FbUserSession fbUserSession = this.A01;
                            A0t = AnonymousClass001.A0t();
                            Iterator it = immutableListA0q.iterator();
                            while (it.hasNext()) {
                                B8F b8f = (B8F) AbstractC93734aB.A0V(it).A0T(B8F.class, 1314738997);
                                if (b8f != null && (c23924BRbA00 = DA8.A00(context, fbUserSession, b8f)) != null) {
                                    A0t.add(c23924BRbA00);
                                }
                            }
                        } else {
                            A0t = C17700kr.A00;
                        }
                        C51X c51x = (C51X) C272118f.A01(68224);
                        if (immutableListA0q != null) {
                            FbUserSession fbUserSession2 = this.A01;
                            A0t2 = AnonymousClass001.A0t();
                            Iterator it2 = immutableListA0q.iterator();
                            while (it2.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                                ThreadKey threadKeyA03 = ThreadKey.A03(c51x.A02());
                                HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, B8F.class, 1314738997);
                                if (ht4A0N != null && (b8d = (B8D) ht4A0N.A0L(-1655966961, B8D.class, 1076559090)) != null && (c23924BRbA02 = DA8.A02(fbUserSession2, b8d, threadKeyA03)) != null) {
                                    A0t2.add(c23924BRbA02);
                                }
                            }
                        } else {
                            A0t2 = C17700kr.A00;
                        }
                        ArrayList arrayListA0e = AbstractC12100Xa.A0e(A0t2, A0t);
                        if (arrayListA0e.isEmpty() && ((str = this.A03) == null || str.length() == 0)) {
                            AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = this.A02;
                            AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService.A03).A0E("graphql_query_failure", "No preview items");
                            AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService.A03).A07();
                            c4ky = this.A04;
                            btp = new BTP(DKD.A00, (List) null, 6);
                        } else {
                            AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService2 = this.A02;
                            AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService2.A03).A0C("graphql_query_success");
                            C81093pf c81093pfA0O = AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService2.A03);
                            C23924BRb c23924BRb = (C23924BRb) AbstractC12100Xa.A0V(A0t);
                            String string = (c23924BRb == null || (threadKey = c23924BRb.A0B) == null) ? null : AbstractC22352AkD.A0l(threadKey.A02).toString();
                            int size = A0t.size();
                            C81093pf.A06(c81093pfA0O, "first_ai_bot_id", string, 283782262);
                            C81093pf.A06(c81093pfA0O, "number_of_new_bots_fetched", String.valueOf(size), 283782262);
                            C81093pf c81093pfA0O2 = AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService2.A03);
                            C23924BRb c23924BRb2 = (C23924BRb) AbstractC12100Xa.A0V(A0t);
                            String str2 = c23924BRb2 != null ? c23924BRb2.A0D : null;
                            int size2 = A0t2.size();
                            C81093pf.A06(c81093pfA0O2, "first_ai_activity_id", str2, 283782262);
                            C81093pf.A06(c81093pfA0O2, "number_of_new_activities_fetched", String.valueOf(size2), 283782262);
                            C81093pf c81093pfA0O3 = AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService2.A03);
                            AbstractC22354AkF.A1R(c81093pfA0O3, "graphql_query_success", 283782262);
                            C81093pf.A02(c81093pfA0O3, C0RG.A00, 283782262);
                            BTP btp2 = new BTP(DKI.A00, strA0t, arrayListA0e);
                            interfaceC89424Fb = this.A04;
                            interfaceC89424Fb.DGA(btp2);
                            if (this.A05) {
                                Context context2 = this.A00;
                                FbUserSession fbUserSession3 = this.A01;
                                C22712AqD.A00(this, arrayListA0e, interfaceC89424Fb, c22712AqD, 1);
                                objA02 = AiBotImmersivePreviewFetchService.A02(context2, fbUserSession3, btp2, aiBotImmersivePreviewFetchService2, c22712AqD);
                                if (objA02 == c0ay) {
                                    return c0ay;
                                }
                                c01231 = this;
                                arrayList2 = arrayListA0e;
                                interfaceC89424Fb.DGA(objA02);
                                arrayList = arrayList2;
                            } else {
                                c01231 = this;
                                arrayList = arrayListA0e;
                            }
                        }
                    }
                    return C0Es.A00;
                }
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService3 = this.A02;
                c4ky = this.A04;
                AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService3.A03).A0E("graphql_query_failure", thA00.getMessage());
                AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService3.A03).A07();
                String message = thA00.getMessage();
                btp = new BTP((message == null || !AbstractC22354AkF.A1a(message, "101")) ? DKD.A00 : DKG.A00, (List) null, 6);
                c4ky.DGA(btp);
                return C0Es.A00;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                return C0Es.A00;
            }
            interfaceC89424Fb = (InterfaceC89424Fb) c22712AqD.A03;
            ?? r3 = (List) c22712AqD.A02;
            c01231 = (C01231) c22712AqD.A01;
            C0AX.A01(objA02);
            arrayList2 = r3;
            interfaceC89424Fb.DGA(objA02);
            arrayList = arrayList2;
            AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService4 = c01231.A02;
            Context context3 = c01231.A00;
            c22712AqD.A01 = null;
            c22712AqD.A02 = null;
            c22712AqD.A03 = null;
            c22712AqD.A00 = 2;
            if (AiBotImmersivePreviewFetchService.A05(context3, aiBotImmersivePreviewFetchService4, arrayList, c22712AqD) == c0ay) {
                return c0ay;
            }
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(Context context, FbUserSession fbUserSession, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2, boolean z3) {
        super(2, interfaceC09350Kg);
        this.this$0 = aiBotImmersivePreviewFetchService;
        this.$fbUserSession = fbUserSession;
        this.$sessionId = str;
        this.$endCursor = str2;
        this.$useCache = z;
        this.$isPrefetch = z2;
        this.$context = context;
        this.$shouldPrefetchAudioUrls = z3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = this.this$0;
        AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1 aiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1 = new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(this.$context, this.$fbUserSession, aiBotImmersivePreviewFetchService, this.$sessionId, this.$endCursor, interfaceC09350Kg, this.$useCache, this.$isPrefetch, this.$shouldPrefetchAudioUrls);
        aiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1.L$0 = obj;
        return aiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C4KY c4ky = (C4KY) this.L$0;
            C84793wt c84793wtA00 = AiBotImmersivePreviewFetchService.A00(this.$fbUserSession, this.this$0, this.$sessionId, this.$endCursor, this.$useCache, this.$isPrefetch);
            AbstractC22357AkI.A0O(this.this$0.A03).A0C("graphql_query_start");
            AbstractC22354AkF.A1R(AbstractC22357AkI.A0O(this.this$0.A03), "graphql_query_start", 283782262);
            C0G7 c0g7A00 = C0G6.A00(new C22684Apk(c84793wtA00, this.this$0, AbstractC22354AkF.A08(this.$context), this.$fbUserSession, (InterfaceC09350Kg) null, 12, 42));
            String str = this.$endCursor;
            C01231 c01231 = new C01231(this.$context, this.$fbUserSession, this.this$0, str, c4ky, this.$shouldPrefetchAudioUrls);
            this.label = 1;
            if (c0g7A00.collect(c01231, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
