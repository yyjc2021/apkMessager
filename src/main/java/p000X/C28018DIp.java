package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.nativepagereply.privatereply.commentview.activity.PrivateReplyCommentViewActivity;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DIp */
/* loaded from: classes6.dex */
public final class C28018DIp implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1231$t;
    public final Object A00;

    public C28018DIp(Object obj, int i) {
        this.f1231$t = i;
        this.A00 = obj;
    }

    public static Object A00(InterfaceC89604Fx interfaceC89604Fx, C79W c79w, C42811uK c42811uK, int i) {
        c79w.ASb(new C28014DIl(c42811uK, i), new C28018DIp(c42811uK, i), interfaceC89604Fx);
        return c42811uK.A0F();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:466:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x03b3 A[PHI: r7
      0x03b3: PHI (r7v10 boolean) = (r7v5 boolean), (r7v11 boolean) binds: [B:510:0x03b1, B:508:0x03ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:526:0x03f8 A[PHI: r6 r7
      0x03f8: PHI (r6v15 java.lang.String) = 
      (r6v14 java.lang.String)
      (r6v14 java.lang.String)
      (r6v19 java.lang.String)
      (r6v19 java.lang.String)
      (r6v19 java.lang.String)
     binds: [B:510:0x03b1, B:512:0x03b7, B:521:0x03e6, B:523:0x03ec, B:525:0x03f6] A[DONT_GENERATE, DONT_INLINE]
      0x03f8: PHI (r7v6 boolean) = (r7v5 boolean), (r7v10 boolean), (r7v10 boolean), (r7v10 boolean), (r7v10 boolean) binds: [B:510:0x03b1, B:512:0x03b7, B:521:0x03e6, B:523:0x03ec, B:525:0x03f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x03fb A[PHI: r4 r6 r7
      0x03fb: PHI (r4v26 boolean) = (r4v23 boolean), (r4v28 boolean) binds: [B:527:0x03f9, B:525:0x03f6] A[DONT_GENERATE, DONT_INLINE]
      0x03fb: PHI (r6v18 java.lang.String) = (r6v15 java.lang.String), (r6v19 java.lang.String) binds: [B:527:0x03f9, B:525:0x03f6] A[DONT_GENERATE, DONT_INLINE]
      0x03fb: PHI (r7v9 boolean) = (r7v6 boolean), (r7v10 boolean) binds: [B:527:0x03f9, B:525:0x03f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0431 A[PHI: r4 r6 r7
      0x0431: PHI (r4v24 boolean) = (r4v23 boolean), (r4v26 boolean), (r4v26 boolean), (r4v26 boolean) binds: [B:527:0x03f9, B:529:0x03ff, B:531:0x040c, B:533:0x0412] A[DONT_GENERATE, DONT_INLINE]
      0x0431: PHI (r6v16 java.lang.String) = (r6v15 java.lang.String), (r6v18 java.lang.String), (r6v18 java.lang.String), (r6v18 java.lang.String) binds: [B:527:0x03f9, B:529:0x03ff, B:531:0x040c, B:533:0x0412] A[DONT_GENERATE, DONT_INLINE]
      0x0431: PHI (r7v7 boolean) = (r7v6 boolean), (r7v9 boolean), (r7v9 boolean), (r7v9 boolean) binds: [B:527:0x03f9, B:529:0x03ff, B:531:0x040c, B:533:0x0412] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0481 A[PHI: r4
      0x0481: PHI (r4v20 boolean) = (r4v17 boolean), (r4v21 boolean) binds: [B:557:0x047f, B:555:0x047c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:567:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x04cb A[PHI: r2
      0x04cb: PHI (r2v22 boolean) = (r2v20 boolean), (r2v23 boolean) binds: [B:568:0x04a9, B:566:0x04a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x04d0 A[PHI: r4
      0x04d0: PHI (r4v18 boolean) = (r4v17 boolean), (r4v20 boolean) binds: [B:557:0x047f, B:559:0x048c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v41, types: [X.C5H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v96, types: [X.0Kg] */
    /* JADX WARN: Type inference failed for: r2v36, types: [X.0Kg] */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) throws NumberFormatException {
        String str;
        Function1 function1;
        Object obj;
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        boolean booleanValue;
        HT4 ht4A0I;
        ?? A0y;
        HT4 ht4A0J;
        String strA0m;
        HT4 ht4A0I2;
        HT4 ht4A0J2;
        String strA0n;
        HT4 ht4A0J3;
        Integer numValueOf;
        ImmutableList immutableListA0q;
        boolean z;
        boolean z2;
        InterfaceC44249KtV interfaceC44249KtVBGv;
        TreeJNI treeJNIA0S;
        HT4 ht4A0I3;
        HT4 ht4A0F;
        InterfaceC89424Fb interfaceC89424Fb;
        C5F c5f;
        boolean z3;
        boolean z4;
        C23850BOd c23850BOd;
        BIF bifA0w;
        BIF bifA0w2;
        BIF bifA0w3;
        HT4 ht4;
        HT4 ht4A0I4;
        C23850BOd c23850BOd2;
        BIF bifA0w4;
        TreeJNI treeJNIA0S2;
        HT4 ht4A0I5;
        C23850BOd c23850BOd3;
        BIF bifA0w5;
        HT4 ht4A0I6;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        HT4 ht4A0I7;
        HT4 ht4A0J6;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNIA0L2;
        TreeJNI treeJNIA0L3;
        ?? A1R;
        int readHoldCount;
        String strA0k;
        HT4 ht4A0J7;
        C23783BLo c23783BLo;
        String str2;
        InterfaceC89104Dm interfaceC89104Dm;
        InterfaceC89104Dm interfaceC89104Dm2;
        switch (this.f1231$t) {
            case 0:
                function1 = (Function1) this.A00;
                if (interfaceC50532OXf != null && (obj = (InterfaceC30174EBi) interfaceC50532OXf.BAr()) != null && (obj2 = (InterfaceC30173EBh) ((HT4) obj).A0L(-1475026643, C23396B6r.class, -930181209)) != null) {
                    TreeJNI treeJNIA0L4 = (TreeJNI) obj2;
                    i = -340990826;
                    booleanValue = treeJNIA0L4.getBooleanValue(i);
                    AbstractC165617oR.A1Z(function1, booleanValue);
                    return;
                }
                booleanValue = false;
                AbstractC165617oR.A1Z(function1, booleanValue);
                return;
            case 1:
                ((Function2) this.A00).invoke(Boolean.valueOf((interfaceC50532OXf == null || (obj5 = (InterfaceC30176EBk) interfaceC50532OXf.BAr()) == null || (obj6 = (InterfaceC30175EBj) ((HT4) obj5).A0L(-1058732202, C23398B6t.class, 232052388)) == null) ? false : AbstractC22353AkE.A1X((TreeJNI) obj6)), (interfaceC50532OXf == null || (obj3 = (InterfaceC30176EBk) interfaceC50532OXf.BAr()) == null || (obj4 = (InterfaceC30175EBj) ((HT4) obj3).A0L(-1058732202, C23398B6t.class, 232052388)) == null) ? null : ((HT4) obj4).A0t(329868490));
                return;
            case 2:
                function1 = (Function1) this.A00;
                if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (treeJNIA0L4 = ht4A0I.A0L(1683542421, B73.class, 2117118621)) != null) {
                    i = -1867169789;
                    booleanValue = treeJNIA0L4.getBooleanValue(i);
                    AbstractC165617oR.A1Z(function1, booleanValue);
                    return;
                }
                booleanValue = false;
                AbstractC165617oR.A1Z(function1, booleanValue);
                return;
            case 3:
                ((C2JG) this.A00).A05(new C43769Kkr(interfaceC50532OXf, 21));
                return;
            case 4:
            case 21:
            default:
                ((InterfaceC89424Fb) this.A00).DGA(new C0AW(interfaceC50532OXf));
                return;
            case 5:
                ((InterfaceC09350Kg) this.A00).resumeWith(interfaceC50532OXf);
                return;
            case 6:
            case 10:
                interfaceC89104Dm = (InterfaceC09350Kg) this.A00;
                interfaceC89104Dm.resumeWith(new C25860CHg(interfaceC50532OXf == null ? interfaceC50532OXf.BAr() : null));
                return;
            case 7:
                InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                HT4 ht4A0I8 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                if (ht4A0I8 == null || (ht4A0J = C18N.A0J(ht4A0I8, B9V.class, -1591254273, -1980721381)) == null) {
                    A0y = C17700kr.A00;
                } else {
                    ImmutableList immutableListA0c = ht4A0J.A0c(-340323263, B9U.class, 979585754);
                    A0y = AbstractC22356AkH.A0y(immutableListA0c);
                    Iterator it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        if (ht4A0V.hasFieldValue(-1244194300) && ht4A0V.getBooleanValue(-1244194300) && (strA0m = ht4A0V.A0m()) != null) {
                            A0y.add(strA0m);
                        }
                    }
                }
                interfaceC09350Kg.resumeWith(new C25860CHg(A0y));
                return;
            case 8:
            case 9:
                InterfaceC89104Dm interfaceC89104Dm3 = (InterfaceC89104Dm) this.A00;
                boolean zBV1 = interfaceC89104Dm3.BV1();
                interfaceC89104Dm = interfaceC89104Dm3;
                if (!zBV1) {
                    return;
                }
                interfaceC89104Dm.resumeWith(new C25860CHg(interfaceC50532OXf == null ? interfaceC50532OXf.BAr() : null));
                return;
            case 11:
                if (interfaceC50532OXf == null || (ht4A0I2 = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0J2 = C18N.A0J(ht4A0I2, BA4.class, 975359892, -339542167)) == null || (strA0n = ht4A0J2.A0n()) == null) {
                    ((CwV) this.A00).A00();
                    return;
                }
                CwV cwV = (CwV) this.A00;
                PicSquare picSquare = new PicSquare(new PicSquareUrlWithSize(50, strA0n), new PicSquareUrlWithSize(80, strA0n), new PicSquareUrlWithSize(320, strA0n));
                C23126Axd c23126Axd = cwV.A02;
                C27100Cor c27100Cor = (C27100Cor) c23126Axd.A05.getValue();
                C0M4 c0m4 = c27100Cor.A01.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                int i2 = c27100Cor.A00;
                quickPerformanceLoggerA0W.markerPoint(744820896, i2, "SAVED");
                C18N.A0W(c0m4).markerEnd(744820896, i2, (short) 2);
                C26075CQs c26075CQs = (C26075CQs) C273418w.A0D(cwV.A01);
                FbUserSession fbUserSession = cwV.A00;
                C44T c44t = (C44T) C272118f.A01(69405);
                InterfaceC76673fl interfaceC76673fl = c26075CQs.A00.A00.A00;
                User user = (User) AbstractC272018e.A09(interfaceC76673fl, 66265);
                C1CP c1cpA0g = AbstractC22352AkD.A0g();
                c1cpA0g.A02(user);
                c1cpA0g.A0h = picSquare;
                c44t.Ctl(new User(c1cpA0g));
                UserKey userKey = user.A0n;
                C48332Ba c48332Ba = (C48332Ba) C1C7.A03(interfaceC76673fl, fbUserSession, 65744);
                C1CP c1cpA0g2 = AbstractC22352AkD.A0g();
                c1cpA0g2.A01(user.A0h, user.A17);
                c1cpA0g2.A0h = picSquare;
                c48332Ba.A02(ImmutableList.m411of((Object) new User(c1cpA0g2)), new String[]{C18M.A00(546)});
                C2NI c2ni = (C2NI) AbstractC272018e.A09(interfaceC76673fl, 67092);
                C24750yX.A0F(userKey);
                c2ni.A00(userKey);
                ((C22G) c23126Axd.A03.getValue()).A00(c23126Axd.A00, CK5.A06);
                return;
            case 12:
                if (interfaceC50532OXf == null || (ht4A0I7 = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0J6 = C18N.A0J(ht4A0I7, BBH.class, 1373977221, -1229909314)) == null || (treeJNIA0L = ht4A0J6.A0L(-1480249367, BBG.class, 803210889)) == null) {
                    return;
                }
                if (treeJNIA0L.hasFieldValue(-605646766)) {
                    C26188CXe c26188CXe = (C26188CXe) this.A00;
                    C22G c22gA0G = AbstractC22357AkI.A0G(c26188CXe.A07);
                    C23J c23j = c26188CXe.A05;
                    HT4 ht4A0J8 = C18N.A0J(ht4A0I7, BBH.class, 1373977221, -1229909314);
                    AbstractC22353AkE.A1C(c22gA0G, c23j, (ht4A0J8 == null || (treeJNIA0L2 = ht4A0J8.A0L(-1480249367, BBG.class, 803210889)) == null || !treeJNIA0L2.getBooleanValue(-605646766)) ? false : true);
                    return;
                }
                return;
            case 13:
                HT4 ht4A0I9 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                boolean booleanValue2 = (ht4A0I9 == null || (treeJNIA0L3 = ht4A0I9.A0L(-1231008683, BCI.class, 1597292263)) == null) ? false : treeJNIA0L3.getBooleanValue(957040796);
                C26895ClK c26895ClK = (C26895ClK) this.A00;
                if (booleanValue2) {
                    C23333B4d c23333B4d = c26895ClK.A00;
                    c23333B4d.A04 = C0RG.A0C;
                    C0M4 c0m42 = c23333B4d.A0E.A00;
                    C37601jo c37601jo = (C37601jo) c0m42.get();
                    str = "fbUserSession";
                    if (c23333B4d.A00 != null) {
                        if (C18N.A08(C37601jo.A00(c37601jo), 36605061371272651L) == 1) {
                            c23333B4d.A04 = C0RG.A0Y;
                            C23333B4d.A02(c23333B4d);
                        }
                        C37601jo c37601jo2 = (C37601jo) c0m42.get();
                        if (c23333B4d.A00 != null) {
                            if (C18N.A08(C37601jo.A00(c37601jo2), 36605061371272651L) == 2) {
                                C23333B4d.A03(c23333B4d);
                            }
                            c23333B4d.A0G.A00();
                            return;
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 14:
                str2 = "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<@[FlexibleNullability] Response of com.facebook.messaging.montage.data.common.graphql.GraphCoroutineExecutorImpl.execute?>";
                interfaceC89104Dm2 = (InterfaceC09350Kg) this.A00;
                C24750yX.A0K(interfaceC50532OXf, str2);
                interfaceC89104Dm2.resumeWith(interfaceC50532OXf);
                return;
            case 15:
                InterfaceC89424Fb interfaceC89424Fb2 = (InterfaceC89424Fb) this.A00;
                C24750yX.A0K(interfaceC50532OXf, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<@[FlexibleNullability] Response of com.facebook.messaging.montage.data.common.graphql.GraphCoroutineExecutorImpl.flow?>");
                interfaceC89424Fb2.DGA(interfaceC50532OXf);
                return;
            case 16:
                PrivateReplyCommentViewActivity privateReplyCommentViewActivity = (PrivateReplyCommentViewActivity) this.A00;
                privateReplyCommentViewActivity.A05 = interfaceC50532OXf != null ? (C23687BHw) interfaceC50532OXf.BAr() : null;
                AbstractC272018e.A05(83003);
                FbUserSession fbUserSession2 = privateReplyCommentViewActivity.A00;
                if (fbUserSession2 == null) {
                    str = "fbUserSession";
                } else {
                    BOZ boz = privateReplyCommentViewActivity.A04;
                    if (boz == null) {
                        str = "commItemPart";
                    } else {
                        String strA0m2 = boz.A0m();
                        AbstractC22363AkO.A1T(strA0m2 != null ? C18O.A0c(strA0m2) : null, AbstractC93754aD.A0K(), fbUserSession2, "biim_private_reply_comment_detail_impression");
                        LithoView lithoView = privateReplyCommentViewActivity.A02;
                        if (lithoView == null) {
                            str = "postLithoView";
                        } else {
                            C41681s6 c41681s6 = privateReplyCommentViewActivity.A01;
                            if (c41681s6 != null) {
                                lithoView.A10(PrivateReplyCommentViewActivity.A1A(c41681s6, privateReplyCommentViewActivity));
                                return;
                            }
                            str = "componentContext";
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
                if (interfaceC50532OXf != null && (ht4A0I3 = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0F = AbstractC165607oQ.A0F(ht4A0I3, BI8.class, -108209411)) != null) {
                    ht4A0J3 = C18N.A0J(ht4A0F, BI7.class, 177039049, -894982986);
                    if (ht4A0J3 != null) {
                        numValueOf = Integer.valueOf(AbstractC22354AkF.A01(ht4A0J3));
                        immutableListA0q = AbstractC22354AkF.A0q(ht4A0J3, C23849BOc.class, -1467300700);
                    }
                    if (ht4A0J3 != null || (treeJNIA0S = ht4A0J3.A0S(BI6.class, 263291682)) == null) {
                        z = false;
                        if (ht4A0J3 == null) {
                            HT4 ht42 = (HT4) ht4A0J3.A0S(BI6.class, 263291682);
                            String strA0t = ht42 != null ? ht42.A0t(-77796550) : null;
                            InterfaceC89424Fb interfaceC89424Fb3 = (InterfaceC89424Fb) this.A00;
                            if (interfaceC50532OXf == null || (interfaceC44249KtVBGv = interfaceC50532OXf.BGv()) == null) {
                                z2 = false;
                                InterfaceC44249KtV interfaceC44249KtVBGv2 = interfaceC50532OXf == null ? null : interfaceC50532OXf.BGv();
                                Summary summary = interfaceC44249KtVBGv2 instanceof Summary ? (Summary) interfaceC44249KtVBGv2 : null;
                                C5F c5f2 = new C5F();
                                c5f2.A02 = numValueOf;
                                c5f2.A01 = immutableListA0q;
                                c5f2.A04 = z;
                                c5f2.A03 = strA0t;
                                c5f2.A05 = z2;
                                c5f2.A00 = summary;
                                c5f = c5f2;
                                interfaceC89424Fb = interfaceC89424Fb3;
                            } else {
                                z2 = true;
                                if (!interfaceC44249KtVBGv.isFinal()) {
                                }
                            }
                        }
                    } else {
                        z = true;
                        if (!AbstractC22353AkE.A1Y(treeJNIA0S)) {
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC89424Fb.DGA(c5f);
                    return;
                }
                ht4A0J3 = null;
                numValueOf = null;
                immutableListA0q = null;
                if (ht4A0J3 != null) {
                    z = false;
                    if (ht4A0J3 == null) {
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC89424Fb.DGA(c5f);
                return;
            case 18:
                String strA0t2 = null;
                List listA0p = (interfaceC50532OXf == null || (ht4A0I5 = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (c23850BOd3 = (C23850BOd) ht4A0I5.A0O(C23850BOd.class, 2075952816)) == null || (bifA0w5 = c23850BOd3.A0w()) == null) ? null : AbstractC22353AkE.A0p(bifA0w5, BID.class, -492943953);
                if (interfaceC50532OXf == null || (ht4A0I4 = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (c23850BOd2 = (C23850BOd) ht4A0I4.A0O(C23850BOd.class, 2075952816)) == null || (bifA0w4 = c23850BOd2.A0w()) == null || (treeJNIA0S2 = bifA0w4.A0S(BIE.class, -116935764)) == null) {
                    z3 = false;
                    if (interfaceC50532OXf != null) {
                        HT4 ht4A0I10 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                        if (ht4A0I10 == null) {
                            z4 = false;
                            if (interfaceC50532OXf != null) {
                                HT4 ht4A0I11 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                                int iA01 = (ht4A0I11 == null || (c23850BOd = (C23850BOd) ht4A0I11.A0O(C23850BOd.class, 2075952816)) == null || (bifA0w = c23850BOd.A0w()) == null) ? 0 : AbstractC22354AkF.A01(bifA0w);
                                InterfaceC89424Fb interfaceC89424Fb4 = (InterfaceC89424Fb) this.A00;
                                if (listA0p == null) {
                                    listA0p = C17700kr.A00;
                                }
                                ?? c5h = new C5H();
                                c5h.A02 = listA0p;
                                c5h.A00 = iA01;
                                c5h.A04 = z4;
                                c5h.A03 = z3;
                                c5h.A01 = strA0t2;
                                c5f = c5h;
                                interfaceC89424Fb = interfaceC89424Fb4;
                            }
                        } else {
                            C23850BOd c23850BOd4 = (C23850BOd) ht4A0I10.A0O(C23850BOd.class, 2075952816);
                            if (c23850BOd4 != null && (bifA0w3 = c23850BOd4.A0w()) != null && (ht4 = (HT4) bifA0w3.A0S(BIE.class, -116935764)) != null) {
                                strA0t2 = ht4.A0t(-77796550);
                            }
                            C23850BOd c23850BOd5 = (C23850BOd) ht4A0I10.A0O(C23850BOd.class, 2075952816);
                            if (c23850BOd5 != null && (bifA0w2 = c23850BOd5.A0w()) != null) {
                                z4 = true;
                                if (!bifA0w2.getBooleanValue(111603192)) {
                                }
                            }
                        }
                    }
                } else {
                    z3 = true;
                    if (!AbstractC22353AkE.A1Y(treeJNIA0S2)) {
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC89424Fb.DGA(c5f);
                return;
            case 19:
                ((C4LW) this.A00).onSuccess(interfaceC50532OXf);
                return;
            case 20:
                C24750yX.A0G(interfaceC50532OXf, 0);
                NotePromptsLoader notePromptsLoader = (NotePromptsLoader) this.A00;
                notePromptsLoader.A00 = C273418w.A00(notePromptsLoader.A02) + ((Number) notePromptsLoader.A09.getValue()).doubleValue();
                HT4 ht4A0I12 = AbstractC22352AkD.A0I(interfaceC50532OXf);
                if (ht4A0I12 != null) {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0I12, BMN.class, 812108682, -137315433);
                    A1R = AnonymousClass177.A1R(immutableListA0x);
                    Iterator it2 = immutableListA0x.iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC93734aB.A0V(it2), BLW.class, 17734473, -1768609312);
                        String strA0m3 = ht4A0K.A0m();
                        NotePrompt notePrompt = null;
                        notePrompt = null;
                        notePrompt = null;
                        notePrompt = null;
                        if (strA0m3 != null && (strA0k = ht4A0K.A0k()) != null && (ht4A0J7 = C18N.A0J(ht4A0K, BLS.class, 106164915, 529651072)) != null && (c23783BLo = (C23783BLo) ht4A0J7.A0W(C23783BLo.class, 795697904, 2645995, 931936464)) != null) {
                            long j = Long.parseLong(strA0m3);
                            User userA00 = C27778D3s.A00(c23783BLo);
                            long timeValue = ht4A0K.getTimeValue(1932333101);
                            long timeValue2 = ht4A0K.getTimeValue(767170141);
                            TreeJNI treeJNIA0L5 = ht4A0K.A0L(-1960086446, BLU.class, -1268437826);
                            NotePrompt notePrompt2 = new NotePrompt(null, null, userA00, Double.valueOf(ht4A0K.getDoubleValue(-1716261559)), strA0k, C17700kr.A00, treeJNIA0L5 != null ? AbstractC22354AkF.A01(treeJNIA0L5) : 0, j, timeValue, timeValue2, AbstractC22362AkN.A1a(c23783BLo));
                            HT4 ht4A0J9 = C18N.A0J(ht4A0K, BLT.class, -1804424115, -513726140);
                            ArrayList arrayListA00 = NotePromptsLoader.A00(notePrompt2, ht4A0J9 != null ? (C23776BLh) AbstractC165607oQ.A0H(ht4A0J9, C23776BLh.class, 1908316937, 2000429021) : null);
                            NotePromptResponse notePromptResponse = arrayListA00 != null ? (NotePromptResponse) AbstractC12100Xa.A0V(arrayListA00) : null;
                            HT4 ht4A0J10 = C18N.A0J(ht4A0K, BLV.class, 879445966, -1324791536);
                            ArrayList arrayListA002 = NotePromptsLoader.A00(notePrompt2, ht4A0J10 != null ? (C23776BLh) AbstractC165607oQ.A0H(ht4A0J10, C23776BLh.class, 1908316937, 2000429021) : null);
                            NotePromptResponse notePromptResponse2 = arrayListA002 != null ? (NotePromptResponse) AbstractC12100Xa.A0V(arrayListA002) : null;
                            HT4 ht4A0J11 = C18N.A0J(ht4A0K, BLR.class, -226974636, -1675493111);
                            ArrayList arrayListA003 = NotePromptsLoader.A00(notePrompt2, ht4A0J11 != null ? (C23776BLh) AbstractC165607oQ.A0H(ht4A0J11, C23776BLh.class, 1908316937, 2000429021) : null);
                            long j2 = notePrompt2.A03;
                            User user2 = notePrompt2.A06;
                            String str3 = notePrompt2.A08;
                            long j3 = notePrompt2.A01;
                            long j4 = notePrompt2.A02;
                            int i3 = notePrompt2.A00;
                            boolean z5 = notePrompt2.A0A;
                            Double d = notePrompt2.A07;
                            C18P.A1I(user2, str3);
                            notePrompt = new NotePrompt(notePromptResponse, notePromptResponse2, user2, d, str3, arrayListA003, i3, j2, j3, j4, z5);
                        }
                        A1R.add(notePrompt);
                    }
                } else {
                    A1R = C17700kr.A00;
                }
                C27184CqF c27184CqF = notePromptsLoader.A07;
                List<NotePrompt> listA0j = AbstractC12100Xa.A0j(A1R);
                ReentrantReadWriteLock reentrantReadWriteLock = c27184CqF.A01;
                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                int i4 = 0;
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                    for (int i5 = 0; i5 < readHoldCount; i5++) {
                        lock.unlock();
                    }
                } else {
                    readHoldCount = 0;
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    Map map = c27184CqF.A00;
                    map.clear();
                    for (NotePrompt notePrompt3 : listA0j) {
                        map.put(notePrompt3.A06.A17, notePrompt3);
                    }
                    while (i4 < readHoldCount) {
                        lock.lock();
                        i4++;
                    }
                    writeLock.unlock();
                    C3JI c3ji = notePromptsLoader.A06;
                    if (c3ji != null) {
                        c3ji.A00(AbstractC07670Bu.A00(AbstractC12100Xa.A0j(A1R)));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    while (i4 < readHoldCount) {
                        lock.lock();
                        i4++;
                    }
                    writeLock.unlock();
                    throw th;
                }
            case 22:
                C4LW c4lw = ((C23114AxQ) this.A00).A02;
                C24750yX.A0K(interfaceC50532OXf, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<@[FlexibleNullability] Result of com.facebook.xapp.messaging.data.graphql.livedata.GraphqlLiveDataFactory.GraphObserverLiveData?>");
                c4lw.onSuccess(interfaceC50532OXf);
                return;
            case 23:
                InterfaceC89104Dm interfaceC89104Dm4 = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm4.BV1()) {
                    str2 = "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<@[FlexibleNullability] com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.datasource.graphql.FetchMusicSongDetailsResponse?>";
                    interfaceC89104Dm2 = interfaceC89104Dm4;
                    C24750yX.A0K(interfaceC50532OXf, str2);
                    interfaceC89104Dm2.resumeWith(interfaceC50532OXf);
                    return;
                }
                return;
            case 24:
                if (interfaceC50532OXf == null || (ht4A0I6 = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null) {
                    return;
                }
                HT4 ht4A0J12 = C18N.A0J(ht4A0I6, C23843BNw.class, 661345833, 1035220133);
                if (ht4A0J12 != null && (ht4A0J5 = C18N.A0J(ht4A0J12, C23840BNt.class, -1078605289, 913249105)) != null) {
                    AbstractC165607oQ.A0H(ht4A0J5, C23839BNs.class, -1629470417, 1974234927).getIntValue(840659559);
                }
                HT4 ht4A0J13 = C18N.A0J(ht4A0I6, C23843BNw.class, 661345833, 1035220133);
                if (ht4A0J13 == null || (ht4A0J4 = C18N.A0J(ht4A0J13, C23842BNv.class, 603475790, 716582296)) == null) {
                    return;
                }
                AbstractC165607oQ.A0H(ht4A0J4, C23841BNu.class, -1629470417, -1898290862).getIntValue(840659559);
                return;
        }
    }
}
