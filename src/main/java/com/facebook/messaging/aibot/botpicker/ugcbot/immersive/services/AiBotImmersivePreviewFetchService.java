package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11850Vz;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC16950jO;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC42831uN;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.B89;
import p000X.B8A;
import p000X.B8B;
import p000X.B8C;
import p000X.B8D;
import p000X.B8F;
import p000X.B8G;
import p000X.B8H;
import p000X.B8I;
import p000X.B8J;
import p000X.B8K;
import p000X.B8L;
import p000X.B8X;
import p000X.B8Y;
import p000X.B8Z;
import p000X.BCZ;
import p000X.BO7;
import p000X.BOA;
import p000X.BTP;
import p000X.C06T;
import p000X.C09H;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C1075053c;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22460Am0;
import p000X.C22613AoX;
import p000X.C22684Apk;
import p000X.C22712AqD;
import p000X.C23431B8a;
import p000X.C23432B8b;
import p000X.C23438B8h;
import p000X.C23439B8i;
import p000X.C23440B8j;
import p000X.C23441B8k;
import p000X.C23862BOp;
import p000X.C23924BRb;
import p000X.C23956BSt;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28014DIl;
import p000X.C28018DIp;
import p000X.C28516Dc6;
import p000X.C28999Dkp;
import p000X.C29009Dkz;
import p000X.C34781ei;
import p000X.C42811uK;
import p000X.C4A5;
import p000X.C51X;
import p000X.C53F;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C95214d3;
import p000X.C99824lL;
import p000X.CMG;
import p000X.DA8;
import p000X.DKG;
import p000X.DKI;
import p000X.E6D;
import p000X.EnumC25995CMp;
import p000X.EnumC39746IuF;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164697mc;
import p000X.InterfaceC50532OXf;
import p000X.InterfaceC89604Fx;

/* loaded from: classes6.dex */
public final class AiBotImmersivePreviewFetchService {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final C84793wt A00(FbUserSession fbUserSession, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, String str, String str2, boolean z, boolean z2) {
        int i;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        A07(aiBotImmersivePreviewFetchService);
        graphQlQueryParamSetA0U.A05("first_page_size", AbstractC22359AkK.A0v(AbstractC93734aB.A0o(fbUserSession, 0), str2 == null ? 72621686459990840L : 72621686460056377L));
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("session_id", str);
        A07(aiBotImmersivePreviewFetchService);
        graphQlQueryParamSetA0U.A05("preview_image_width", AbstractC22359AkK.A0v(C1CO.A08(), 36607264689234067L));
        A07(aiBotImmersivePreviewFetchService);
        graphQlQueryParamSetA0U.A05("preview_image_height", AbstractC22359AkK.A0v(C1CO.A08(), 36607264689299604L));
        graphQlQueryParamSetA0U.A04("is_prefetch", Boolean.valueOf(z2));
        A07(aiBotImmersivePreviewFetchService);
        graphQlQueryParamSetA0U.A04("is_voice_enabled", Boolean.valueOf(C34781ei.A0X(fbUserSession)));
        graphQlQueryParamSetA0U.A04("should_fetch_icebreakers", Boolean.valueOf(AbstractC22357AkI.A0P(aiBotImmersivePreviewFetchService.A01).A1F(fbUserSession)));
        if (str2 != null) {
            graphQlQueryParamSetA0U.A06("end_cursor", str2);
        }
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BO7.class, null, "AiBotImmersivePreviewListQuery", null, "fbandroid", null, -2019446850, 0, 2479897883L, 2479897883L, false, true));
        if (z2 || !z) {
            c84793wtA0F.A04 = 0L;
            ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
            i = 1;
            if (!z2) {
            }
            ((AbstractC91064Mx) c84793wtA0F).A01 = i;
            return c84793wtA0F;
        }
        c84793wtA0F.A0B(C18N.A0B(A01(c84793wtA0F, aiBotImmersivePreviewFetchService), 72621686461432636L));
        i = 2;
        ((AbstractC91064Mx) c84793wtA0F).A01 = i;
        return c84793wtA0F;
    }

    public static C4A5 A01(C84793wt c84793wt, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService) {
        A07(aiBotImmersivePreviewFetchService);
        c84793wt.A0C(((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621686457500467L));
        A07(aiBotImmersivePreviewFetchService);
        return C1CO.A03();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Context context, FbUserSession fbUserSession, BTP btp, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        BTP btp2 = btp;
        if (C22460Am0.A02(43, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(aiBotImmersivePreviewFetchService, interfaceC09350Kg, 43);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C22684Apk c22684Apk = new C22684Apk(fbUserSession, aiBotImmersivePreviewFetchService, btp2, context, (InterfaceC09350Kg) null, 13, 42);
            c22460Am0.A01 = btp;
            c22460Am0.A00 = 1;
            objA00 = AbstractC42831uN.A00(c22460Am0, c22684Apk);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            btp2 = (BTP) c22460Am0.A01;
            C0AX.A01(objA00);
        }
        List list = (List) objA00;
        E6D e6d = (E6D) btp2.A01;
        String str = btp2.A02;
        C24750yX.A0I(e6d, list);
        return new BTP(e6d, str, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(Context context, FbUserSession fbUserSession, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, String str, String str2, String str3, String str4, String str5, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4A0I;
        if (C29009Dkz.A03(30, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(aiBotImmersivePreviewFetchService, interfaceC09350Kg, 30);
            }
        }
        Object objA06 = c29009DkzA01.A01;
        Object obj = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objA06);
            if (str != null && str2 != null && str3 != null && str4 != null) {
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("voice_id", str);
                graphQlQueryParamSetA0U.A06("voice_intensity", str2);
                graphQlQueryParamSetA0U.A06("voice_sentiment", str3);
                graphQlQueryParamSetA0U.A06("prompt", str4);
                graphQlQueryParamSetA0U.A06("persona_id", str5);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BCZ.class, null, "AiBotImmersivePreviewAudioQuery", null, "fbandroid", null, -1136746677, 0, 1632534574L, 1632534574L, false, true));
                c84793wtA0F.A0C(86400L);
                c84793wtA0F.A0B(86400L);
                C95214d3 c95214d3A08 = AbstractC22354AkF.A08(context);
                c29009DkzA01.A00 = 1;
                objA06 = aiBotImmersivePreviewFetchService.A06(fbUserSession, c95214d3A08, c84793wtA0F, c29009DkzA01);
                if (objA06 == obj) {
                    return obj;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA06);
        objA0u = (InterfaceC50532OXf) objA06;
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) objA0u;
        if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null) {
            return ht4A0I.A0t(632934653);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(Context context, FbUserSession fbUserSession, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28999Dkp c28999Dkp;
        Object objA0u;
        String strA0t;
        ?? A0t;
        ?? A0t2;
        List listA0e;
        B8D b8d;
        BO7 bo7;
        B8I b8iA0w;
        HT4 ht4;
        BO7 bo72;
        B8I b8iA0w2;
        TreeJNI treeJNIA0S;
        BO7 bo73;
        B8I b8iA0w3;
        Object obj;
        FbUserSession fbUserSession2 = fbUserSession;
        boolean z2 = z;
        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService2 = aiBotImmersivePreviewFetchService;
        Context context2 = context;
        if (C28999Dkp.A00(1, interfaceC09350Kg)) {
            c28999Dkp = (C28999Dkp) interfaceC09350Kg;
            int i = c28999Dkp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28999Dkp.A00 = i - Integer.MIN_VALUE;
            } else {
                c28999Dkp = new C28999Dkp(aiBotImmersivePreviewFetchService2, interfaceC09350Kg, 1);
            }
        }
        Object objA02 = c28999Dkp.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c28999Dkp.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objA02);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, A00(fbUserSession2, aiBotImmersivePreviewFetchService2, str, null, false, true));
            c28999Dkp.A01 = aiBotImmersivePreviewFetchService2;
            c28999Dkp.A02 = context2;
            c28999Dkp.A03 = fbUserSession2;
            c28999Dkp.A05 = z2;
            c28999Dkp.A00 = 1;
            objA02 = C5L7.A00(settableFutureA0T, c28999Dkp);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    Object obj2 = c28999Dkp.A01;
                    C0AX.A01(objA02);
                    return obj2;
                }
                listA0e = (List) c28999Dkp.A03;
                context2 = (Context) c28999Dkp.A02;
                aiBotImmersivePreviewFetchService2 = (AiBotImmersivePreviewFetchService) c28999Dkp.A01;
                C0AX.A01(objA02);
                obj = objA02;
                c28999Dkp.A01 = obj;
                c28999Dkp.A02 = null;
                c28999Dkp.A03 = null;
                c28999Dkp.A00 = 3;
                return A05(context2, aiBotImmersivePreviewFetchService2, listA0e, c28999Dkp) != c0ay ? c0ay : obj;
            }
            z2 = c28999Dkp.A05;
            fbUserSession2 = (FbUserSession) c28999Dkp.A03;
            context2 = (Context) c28999Dkp.A02;
            aiBotImmersivePreviewFetchService2 = (AiBotImmersivePreviewFetchService) c28999Dkp.A01;
            C0AX.A01(objA02);
        }
        objA0u = (GraphQLResult) objA02;
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            String message = thA00.getMessage();
            return (message == null || !AbstractC22354AkF.A1a(message, "101")) ? BTP.A00() : new BTP(DKG.A00, (List) null, 6);
        }
        boolean z3 = objA0u instanceof C0AK;
        Object obj3 = objA0u;
        if (z3) {
            obj3 = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj3;
        ImmutableList immutableListA0q = (abstractC1519679d == null || (bo73 = (BO7) abstractC1519679d.A03) == null || (b8iA0w3 = bo73.A0w()) == null) ? null : AbstractC22354AkF.A0q(b8iA0w3, B8G.class, -717834206);
        Object obj4 = objA0u;
        if (z3) {
            obj4 = null;
        }
        AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj4;
        if (C18O.A1Y((abstractC1519679d2 == null || (bo72 = (BO7) abstractC1519679d2.A03) == null || (b8iA0w2 = bo72.A0w()) == null || (treeJNIA0S = b8iA0w2.A0S(B8H.class, -1649769715)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0S, -1575811850), true)) {
            if (z3) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) objA0u;
            if (abstractC1519679d3 != null && (bo7 = (BO7) abstractC1519679d3.A03) != null && (b8iA0w = bo7.A0w()) != null && (ht4 = (HT4) b8iA0w.A0S(B8H.class, -1649769715)) != null) {
                strA0t = ht4.A0t(-77796550);
            }
            if (immutableListA0q == null) {
            }
            C51X c51x = (C51X) C272118f.A01(68224);
            if (immutableListA0q == null) {
            }
            listA0e = AbstractC12100Xa.A0e(A0t2, A0t);
            BTP btp = new BTP(DKI.A00, strA0t, listA0e);
            obj = btp;
            if (z2) {
            }
        } else {
            strA0t = null;
            if (immutableListA0q == null) {
                A0t = AnonymousClass001.A0t();
                Iterator it = immutableListA0q.iterator();
                while (it.hasNext()) {
                    B8F b8f = (B8F) AbstractC93734aB.A0V(it).A0T(B8F.class, 1314738997);
                    C23924BRb c23924BRbA00 = b8f != null ? DA8.A00(context2, fbUserSession2, b8f) : null;
                    if (c23924BRbA00 != null) {
                        A0t.add(c23924BRbA00);
                    }
                }
            } else {
                A0t = C17700kr.A00;
            }
            C51X c51x2 = (C51X) C272118f.A01(68224);
            if (immutableListA0q == null) {
                A0t2 = AnonymousClass001.A0t();
                Iterator it2 = immutableListA0q.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    ThreadKey threadKeyA03 = ThreadKey.A03(c51x2.A02());
                    HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, B8F.class, 1314738997);
                    C23924BRb c23924BRbA02 = (ht4A0N == null || (b8d = (B8D) ht4A0N.A0L(-1655966961, B8D.class, 1076559090)) == null) ? null : DA8.A02(fbUserSession2, b8d, threadKeyA03);
                    if (c23924BRbA02 != null) {
                        A0t2.add(c23924BRbA02);
                    }
                }
            } else {
                A0t2 = C17700kr.A00;
            }
            listA0e = AbstractC12100Xa.A0e(A0t2, A0t);
            BTP btp2 = new BTP(DKI.A00, strA0t, listA0e);
            obj = btp2;
            if (z2) {
                c28999Dkp.A01 = aiBotImmersivePreviewFetchService2;
                c28999Dkp.A02 = context2;
                c28999Dkp.A03 = listA0e;
                c28999Dkp.A00 = 2;
                objA02 = A02(context2, fbUserSession2, btp2, aiBotImmersivePreviewFetchService2, c28999Dkp);
                if (objA02 == c0ay) {
                    return c0ay;
                }
                obj = objA02;
            }
        }
        c28999Dkp.A01 = obj;
        c28999Dkp.A02 = null;
        c28999Dkp.A03 = null;
        c28999Dkp.A00 = 3;
        if (A05(context2, aiBotImmersivePreviewFetchService2, listA0e, c28999Dkp) != c0ay) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(Context context, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        String string;
        String string2;
        if (C22613AoX.A03(23, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(aiBotImmersivePreviewFetchService, interfaceC09350Kg, 23);
            }
        }
        Object obj = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C23924BRb c23924BRb = (C23924BRb) it.next();
                C09H c09hA1O = AbstractC16950jO.A1O();
                Uri uri = c23924BRb.A03;
                if (uri != null && (string2 = uri.toString()) != null) {
                    c09hA1O.add(string2);
                }
                Uri uri2 = c23924BRb.A02;
                if (uri2 != null) {
                    string = uri2.toString();
                } else if (uri != null) {
                    AbstractC11850Vz.A05(AbstractC16950jO.A1P(c09hA1O), arrayListA0t);
                } else {
                    String str = c23924BRb.A0E;
                    if (str != null) {
                        c09hA1O.add(str);
                    }
                    string = c23924BRb.A0J;
                }
                if (string != null) {
                    c09hA1O.add(string);
                }
                AbstractC11850Vz.A05(AbstractC16950jO.A1P(c09hA1O), arrayListA0t);
            }
            C53F c53fA0G = AbstractC22352AkD.A0G(AbstractC165607oQ.A0E());
            CallerContext callerContextA0B = CallerContext.A0B(AbstractC93724aA.A00(729));
            InterfaceC164697mc interfaceC164697mcA02 = C1075053c.A02();
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                interfaceC164697mcA02.CiE(Uri.parse(AnonymousClass001.A0h(it2)), c53fA0G, C0RG.A0C, callerContextA0B);
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                String str2 = ((C23924BRb) it3.next()).A0R;
                if (str2 != null) {
                    arrayListA0t2.add(str2);
                }
            }
            ImmersiveMediaPrefetcher immersiveMediaPrefetcher = ImmersiveMediaPrefetcher.A00;
            C22613AoX.A01(context, list, c22613AoXA00, 1);
            if (ImmersiveMediaPrefetcher.A03(context, EnumC39746IuF.A03, immersiveMediaPrefetcher, arrayListA0t2, c22613AoXA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            list = (List) c22613AoXA00.A02;
            context = (Context) c22613AoXA00.A01;
            C0AX.A01(obj);
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            if (((C23924BRb) obj2).A0R == null) {
                arrayListA0t3.add(obj2);
            }
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        Iterator it4 = arrayListA0t3.iterator();
        while (it4.hasNext()) {
            String str3 = ((C23924BRb) it4.next()).A0Q;
            if (str3 != null) {
                arrayListA0t4.add(str3);
            }
        }
        ImmersiveMediaPrefetcher immersiveMediaPrefetcher2 = ImmersiveMediaPrefetcher.A00;
        c22613AoXA00.A01 = null;
        c22613AoXA00.A02 = null;
        c22613AoXA00.A00 = 2;
        if (ImmersiveMediaPrefetcher.A03(context, EnumC39746IuF.A02, immersiveMediaPrefetcher2, arrayListA0t4, c22613AoXA00) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    private final Object A06(FbUserSession fbUserSession, C95214d3 c95214d3, InterfaceC89604Fx interfaceC89604Fx, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        c95214d3.A0A(fbUserSession, new C28014DIl(c42811uKA0u, 5), new C28018DIp(c42811uKA0u, 5), interfaceC89604Fx, C273418w.A0E(this.A04));
        return c42811uKA0u.A0F();
    }

    public static final void A07(AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService) {
        AbstractC22357AkI.A0P(aiBotImmersivePreviewFetchService.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4A0I;
        TreeJNI treeJNIA0L;
        if (C29009Dkz.A03(31, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 31);
            }
        }
        Object objA06 = c29009DkzA01.A01;
        Object obj = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA06);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(anonymousClass067, str, "thread_fbid"), graphQlQueryParamSetA0U, "input");
                InterfaceC89604Fx interfaceC89604FxA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23440B8j.class, "ImmersiveThreadAiGroupActivityLoadCache", null, null, "fbandroid", -1598287267, 0, 1506014356L, 1506014356L, false, true));
                C95214d3 c95214d3A08 = AbstractC22354AkF.A08(context);
                c29009DkzA01.A00 = 1;
                objA06 = A06(fbUserSession, c95214d3A08, interfaceC89604FxA02, c29009DkzA01);
                if (objA06 == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
            }
            objA0u = (InterfaceC50532OXf) objA06;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        Boolean boolA0n = null;
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) objA0u;
        if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (treeJNIA0L = ht4A0I.A0L(-1212425414, C23439B8i.class, -1514312698)) != null) {
            boolA0n = AbstractC22355AkG.A0n(treeJNIA0L, -1867169789);
        }
        if (thA00 != null || !C18O.A1Y(boolA0n, true)) {
            C18960nH.A0Q("AiBotImmersivePreviewFetchService", thA00, "Failed to load message history cache");
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A09(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        TreeJNI treeJNI;
        if (C29009Dkz.A03(32, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 32);
            }
        }
        Object objA06 = c29009DkzA01.A01;
        Object obj = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA06);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "persona_id");
                C06T.A00(c06tA0Q, "HIDE", "request_type");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                InterfaceC89604Fx interfaceC89604FxA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23441B8k.class, "PersonaHideStatusMutation", null, null, "fbandroid", 414423095, 0, 2551577075L, 2551577075L, false, true));
                C95214d3 c95214d3A08 = AbstractC22354AkF.A08(context);
                c29009DkzA01.A00 = 1;
                objA06 = A06(fbUserSession, c95214d3A08, interfaceC89604FxA02, c29009DkzA01);
                if (objA06 == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
            }
            objA0u = (InterfaceC50532OXf) objA06;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Boolean boolA0n = null;
        Object obj2 = objA0u;
        if (objA0u instanceof C0AK) {
            obj2 = null;
        }
        InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj2;
        if (interfaceC50532OXf != null && (treeJNI = (TreeJNI) interfaceC50532OXf.BAr()) != null) {
            boolA0n = AbstractC22355AkG.A0n(treeJNI, 1624833265);
        }
        if (boolA0n == null) {
            C18960nH.A0Q("AiBotImmersivePreviewFetchService", C0AW.A00(objA0u), "Error marking persona as hidden");
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0A(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService;
        Object objA0u;
        C23924BRb c23924BRbA01;
        BOA boa;
        C23432B8b c23432B8bA0w;
        HT4 ht4A0O;
        HT4 ht4A0J;
        BOA boa2;
        C23432B8b c23432B8bA0w2;
        HT4 ht4A0O2;
        HT4 ht4A0J2;
        Context context2 = context;
        FbUserSession fbUserSession2 = fbUserSession;
        if (C22712AqD.A02(7, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 7);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("id", str);
            A07(this);
            graphQlQueryParamSetA0U.A04("is_voice_enabled", Boolean.valueOf(C34781ei.A0X(fbUserSession2)));
            A07(this);
            graphQlQueryParamSetA0U.A05("preview_image_width", AbstractC22352AkD.A0k(C18N.A08(C1CO.A0B(fbUserSession2, 0), 36607264689234067L)));
            A07(this);
            graphQlQueryParamSetA0U.A05("preview_image_height", AbstractC22352AkD.A0k(C18N.A08(C1CO.A08(), 36607264689299604L)));
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BOA.class, null, "ImmersiveThreadAiBotInfo", null, "fbandroid", null, -5307283, 0, 1449924345L, 1449924345L, false, true));
            c84793wtA0F.A0B(C18N.A0B(A01(c84793wtA0F, this), 72621686457566004L));
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
                C22712AqD.A00(this, context2, fbUserSession2, c22712AqD, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22712AqD);
                if (objA00 != c0ay) {
                    aiBotImmersivePreviewFetchService = this;
                }
            } catch (Throwable th) {
                th = th;
                aiBotImmersivePreviewFetchService = this;
                objA0u = AbstractC22352AkD.A0u(th);
                if (C0AW.A00(objA0u) != null) {
                }
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            Object obj = c22712AqD.A01;
            C0AX.A01(objA00);
            return obj;
        }
        fbUserSession2 = (FbUserSession) c22712AqD.A03;
        context2 = (Context) c22712AqD.A02;
        aiBotImmersivePreviewFetchService = (AiBotImmersivePreviewFetchService) c22712AqD.A01;
        try {
            C0AX.A01(objA00);
        } catch (Throwable th2) {
            th = th2;
            objA0u = AbstractC22352AkD.A0u(th);
            if (C0AW.A00(objA0u) != null) {
            }
        }
        objA0u = (GraphQLResult) objA00;
        if (C0AW.A00(objA0u) != null) {
            return null;
        }
        boolean z = objA0u instanceof C0AK;
        Object obj2 = objA0u;
        if (z) {
            obj2 = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        C23862BOp c23862BOp = (abstractC1519679d == null || (boa2 = (BOA) abstractC1519679d.A03) == null || (c23432B8bA0w2 = boa2.A0w()) == null || (ht4A0O2 = AbstractC22353AkE.A0O(c23432B8bA0w2, B8Y.class, -941390668, 956372493, -1158743567)) == null || (ht4A0J2 = C18N.A0J(ht4A0O2, B8X.class, -678441044, -1290731580)) == null) ? null : (C23862BOp) AbstractC165607oQ.A0H(ht4A0J2, C23862BOp.class, 1242864218, -459289746);
        if (z) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) objA0u;
        C23862BOp c23862BOp2 = (abstractC1519679d2 == null || (boa = (BOA) abstractC1519679d2.A03) == null || (c23432B8bA0w = boa.A0w()) == null || (ht4A0O = AbstractC22353AkE.A0O(c23432B8bA0w, C23431B8a.class, 254519497, -1526743966, 1047181184)) == null || (ht4A0J = C18N.A0J(ht4A0O, B8Z.class, -678441044, -1586419636)) == null) ? null : (C23862BOp) AbstractC165607oQ.A0H(ht4A0J, C23862BOp.class, 1242864218, -459289746);
        if (c23862BOp == null || (c23924BRbA01 = DA8.A01(context2, fbUserSession2, c23862BOp)) == null) {
            c23924BRbA01 = c23862BOp2 != null ? DA8.A01(context2, fbUserSession2, c23862BOp2) : null;
        }
        if (c23924BRbA01 != null) {
            List listA07 = C24750yX.A07(c23924BRbA01);
            c22712AqD.A01 = c23924BRbA01;
            c22712AqD.A02 = null;
            c22712AqD.A03 = null;
            c22712AqD.A00 = 2;
            if (A05(context2, aiBotImmersivePreviewFetchService, listA07, c22712AqD) == c0ay) {
                return c0ay;
            }
        }
        return c23924BRbA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0B(Context context, FbUserSession fbUserSession, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4A0I;
        HT4 ht4A0J;
        if (C29009Dkz.A03(33, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 33);
            }
        }
        Object objA06 = c29009DkzA01.A01;
        Object obj = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA06);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(134);
                C24750yX.A0G(list, 0);
                c58472jeA0H.A0B("persona_ids", list);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
                InterfaceC89604Fx interfaceC89604FxA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B8L.class, "AiBotImmersiveThreadBotHasSeenMutation", null, null, "fbandroid", -394421734, 0, 3309234262L, 3309234262L, false, true));
                C95214d3 c95214d3A08 = AbstractC22354AkF.A08(context);
                c29009DkzA01.A00 = 1;
                objA06 = A06(fbUserSession, c95214d3A08, interfaceC89604FxA02, c29009DkzA01);
                if (objA06 == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA06);
            }
            objA0u = (InterfaceC50532OXf) objA06;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) objA0u;
        HT4 ht4A0J2 = (interfaceC50532OXf == null || (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0J = C18N.A0J(ht4A0I, B8K.class, -805521842, 1414892636)) == null) ? null : C18N.A0J(ht4A0J, B8J.class, 96784904, -484046085);
        if (thA00 != null || ht4A0J2 != null) {
            C18960nH.A0Q("AiBotImmersivePreviewFetchService", thA00, AbstractC10760Rg.A0Z("Error marking personas seen: ", ht4A0J2 != null ? ht4A0J2.A0t(-1857640538) : null));
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0C(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4A0F;
        HT4 ht4;
        if (C29009Dkz.A03(29, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 29);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                boolean zA1E = AbstractC22364AkP.A1E(graphQlQueryParamSetA0U, str);
                objA00 = C29009Dkz.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(B8C.class, null, "AiBotBannerInfoQuery", null, "fbandroid", null, -27131458, zA1E ? 1 : 0, 3907274220L, 3907274220L, zA1E, true)), c29009DkzA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) == null) {
            HT4 ht4A0J = null;
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            HT4 ht4A0J2 = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : C18N.A0J(ht4, B8B.class, -2139108459, -1122797351);
            CMG cmg = ht4A0J2 != null ? (CMG) ht4A0J2.A0f(CMG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
            if (ht4A0J2 != null && (ht4A0F = AbstractC22363AkO.A0F(ht4A0J2, B8A.class, -533738333)) != null) {
                ht4A0J = C18N.A0J(ht4A0F, B89.class, 702157299, 776486187);
            }
            if (ht4A0J2 != null && cmg != null && ht4A0J != null) {
                return new C23956BSt((EnumC25995CMp) ht4A0J.A0h(EnumC25995CMp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1906809747), cmg, ht4A0J.A0t(1082060480), ht4A0J.A0t(-1773366604), (String) null, 48, 1);
            }
        }
        return new C23956BSt((EnumC25995CMp) null, (CMG) null, (String) null, (String) null, "Failed to fetch AI Bot Banner info", 31, 1);
    }

    public final void A0D(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 1);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "thread_fbid"), graphQlQueryParamSetA0U, "input");
        SettableFuture settableFutureA0h = AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0U, new C84803wu(C23438B8h.class, "ImmersiveThreadAiGroupActivityInterrupt", null, null, "fbandroid", -362301856, 0, 632284759L, 632284759L, false, true));
        C273418w.A0J(this.A02, new C28516Dc6(0), settableFutureA0h);
    }
}
