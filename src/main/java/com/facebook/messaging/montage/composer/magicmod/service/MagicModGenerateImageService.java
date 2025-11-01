package com.facebook.messaging.montage.composer.magicmod.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36434HSp;
import p000X.AbstractC41097Jc6;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass473;
import p000X.BGE;
import p000X.BGF;
import p000X.BGG;
import p000X.BGH;
import p000X.BOW;
import p000X.BQ0;
import p000X.BRZ;
import p000X.BTP;
import p000X.BTR;
import p000X.BTS;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0M4;
import p000X.C0WC;
import p000X.C18N;
import p000X.C23966BVf;
import p000X.C23967BVg;
import p000X.C23968BVh;
import p000X.C23969BVi;
import p000X.C24750yX;
import p000X.C26934Clx;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27364CtT;
import p000X.C29001Dkr;
import p000X.C29007Dkx;
import p000X.C29008Dky;
import p000X.C2D2;
import p000X.C4f;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CRN;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MagicModGenerateImageService {
    public final C273418w A01 = C273518x.A00(82880);
    public final C273418w A00 = C273318u.A00(82889);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0030  */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.473] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, C58472je c58472je, MagicModGenerateImageService magicModGenerateImageService, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        Object objA0u;
        FbUserSession fbUserSession2;
        HT4 ht4;
        BOW bow;
        String strA0e;
        FbUserSession fbUserSession3 = fbUserSession;
        String str2 = str;
        if (C29007Dkx.A03(25, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(magicModGenerateImageService, interfaceC09350Kg, 25);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(c58472je, 0);
                graphQlQueryParamSetA0U.A01(c58472je, "params");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession3, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BGH.class, "MessengerGenAIImageMutation", null, null, "fbandroid", -1259549968, 0, 675915348L, 675915348L, false, true)));
                C29007Dkx.A00(fbUserSession3, str2, c29007Dkx, 1);
                objA00 = C5L7.A00(settableFutureA0T, c29007Dkx);
                fbUserSession3 = fbUserSession3;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                str2 = (String) c29007Dkx.A02;
                ?? r3 = (AnonymousClass473) c29007Dkx.A01;
                C0AX.A01(objA00);
                fbUserSession3 = r3;
            }
            objA0u = (GraphQLResult) objA00;
            fbUserSession2 = fbUserSession3;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
            fbUserSession2 = fbUserSession3;
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            strA0e = AbstractC22364AkP.A0e(thA00);
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (bow = (BOW) ht4.A0L(1191845816, BOW.class, -346187622)) == null) {
                C24750yX.A0G("Empty result parsed from server response", 1);
                C23967BVg c23967BVg = new C23967BVg();
                c23967BVg.A00 = "Empty result parsed from server response";
                c23967BVg.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23967BVg;
            }
            if (bow.A0w() == null) {
                ImmutableList immutableListA0c = bow.A0c(-1185250696, BGG.class, 49569237);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                Iterator it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String strA0n = ((HT4) next).A0n();
                    if (strA0n != null && strA0n.length() != 0) {
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(strA0n);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 != null) {
                            arrayListA0y.add(next);
                        }
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0y);
                Iterator it2 = arrayListA0y.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    String strA0n2 = ht4A0V.A0n();
                    if (strA0n2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strValueOf = String.valueOf(strA0n2.hashCode());
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(strA0n2);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    if (uriA042 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    arrayListA1R.add(new BTP(new BTR(strValueOf, uriA042, 11), new BRZ(ht4A0V.A0t(-1424935277), ht4A0V.A0t(-526177007), ht4A0V.A0t(-1876370967), 3), str2));
                }
                if (arrayListA1R.isEmpty()) {
                    C24750yX.A0G("Empty result parsed from server response", 1);
                    C23967BVg c23967BVg2 = new C23967BVg();
                    c23967BVg2.A00 = "Empty result parsed from server response";
                    c23967BVg2.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c23967BVg2;
                }
                C27364CtT c27364CtT = (C27364CtT) AbstractC29061Hl.A06(fbUserSession2, 82876);
                C0WC c0wc = c27364CtT.A04;
                c0wc.D60(AbstractC12100Xa.A0e((Iterable) c0wc.getValue(), arrayListA1R));
                List list = (List) c27364CtT.A07.getValue();
                C24750yX.A0G(list, 1);
                C23966BVf c23966BVf = new C23966BVf();
                c23966BVf.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23966BVf;
            }
            BGE bgeA0w = bow.A0w();
            strA0t = bgeA0w != null ? bgeA0w.A0t(-2109951279) : null;
            strA0e = "Error in server response";
        }
        C24750yX.A0G(strA0e, 1);
        C23967BVg c23967BVg3 = new C23967BVg();
        c23967BVg3.A00 = strA0e;
        c23967BVg3.A01 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23967BVg3;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(FbUserSession fbUserSession, C4f c4f, C27364CtT c27364CtT, MagicModGenerateImageService magicModGenerateImageService, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Object objA0u;
        HT4 ht4;
        BOW bow;
        BTS bts;
        String strA0e;
        C2D2 c2d2;
        MagicModGenerateImageService magicModGenerateImageService2 = magicModGenerateImageService;
        C4f c4f2 = c4f;
        C27364CtT c27364CtT2 = c27364CtT;
        if (C29008Dky.A02(16, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(magicModGenerateImageService2, interfaceC09350Kg, 16);
            }
        }
        Object objA08 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (i2 == 0) {
            C0AX.A01(objA08);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, c4f2.A00, AbstractC36434HSp.A00(402));
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(StringTreeSet.OFFSET_BASE_ENCODING);
            AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "src_image");
            c58472jeA0H.A0A("surface", "MESSENGER");
            c58472jeA0H.A0A("type", AbstractC41097Jc6.A01(((CRN) c4f2).A00));
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(c58472jeA0H, "params");
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BGH.class, "MessengerGenAIImageMutation", null, null, "fbandroid", -1259549968, 0, 675915348L, 675915348L, false, true)));
            c29008Dky.A01 = magicModGenerateImageService2;
            c29008Dky.A02 = fbUserSession;
            c29008Dky.A03 = c4f2;
            c29008Dky.A04 = c27364CtT2;
            c29008Dky.A00 = 1;
            objA08 = C5L7.A00(settableFutureA0T, c29008Dky);
            if (objA08 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                bts = (BTS) c29008Dky.A02;
                c27364CtT2 = (C27364CtT) c29008Dky.A01;
                C0AX.A01(objA08);
                c2d2 = (C2D2) objA08;
                if (c2d2 != null) {
                    strA0e = "failed to fetch bitmap from uri";
                    return new C23969BVi(strA0e, strA0t);
                }
                AbstractC22356AkH.A1U(c27364CtT2.A05, c2d2);
                Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
                C24750yX.A0G(bts, 1);
                C24750yX.A0G(bitmapA0C, 2);
                C23968BVh c23968BVh = new C23968BVh();
                c23968BVh.A01 = bts;
                c23968BVh.A00 = bitmapA0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23968BVh;
            }
            c27364CtT2 = (C27364CtT) c29008Dky.A04;
            c4f2 = (C4f) c29008Dky.A03;
            magicModGenerateImageService2 = (MagicModGenerateImageService) c29008Dky.A01;
            C0AX.A01(objA08);
        }
        objA0u = (GraphQLResult) objA08;
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            strA0e = AbstractC22364AkP.A0e(thA00);
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (bow = (BOW) ht4.A0L(1191845816, BOW.class, -346187622)) == null) {
                return new C23969BVi("Empty result parsed from server response", null);
            }
            if (bow.A0w() != null) {
                BGE bgeA0w = bow.A0w();
                strA0t = bgeA0w != null ? bgeA0w.A0t(-2109951279) : null;
                strA0e = "Error in server response";
            } else {
                HT4 ht4A0N = AbstractC22360AkL.A0N(bow, BGG.class, -1185250696, 49569237);
                if (ht4A0N != null) {
                    String strA0n = ht4A0N.A0n();
                    if (strA0n == null) {
                        bts = null;
                    } else {
                        String strValueOf = String.valueOf(strA0n.hashCode());
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(strA0n);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        BTR btr = new BTR(strValueOf, uriA04, 11);
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0N, BGF.class, -643487239, 636746158);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                        Iterator<E> it = immutableListA0x.iterator();
                        while (it.hasNext()) {
                            TreeJNI treeJNI = (TreeJNI) it.next();
                            int intValue = treeJNI.getIntValue(-872265096);
                            boolean booleanValue = treeJNI.getBooleanValue(120188202);
                            double doubleValue = treeJNI.getDoubleValue(1646948509);
                            BQ0 bq0 = new BQ0();
                            bq0.A01 = intValue;
                            bq0.A02 = booleanValue;
                            bq0.A00 = doubleValue;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1R.add(bq0);
                        }
                        bts = new BTS(26, 42, arrayListA1R, btr);
                    }
                } else {
                    bts = null;
                }
                if (bts == null) {
                    return new C23969BVi("Empty result parsed from server response", null);
                }
                String str = c4f2.A00;
                C24750yX.A0G(str, 0);
                c27364CtT2.A00.put(str, bts);
                BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(magicModGenerateImageService2.A00);
                BTR btr2 = (BTR) bts.A00;
                Uri uri = btr2 != null ? (Uri) btr2.A00 : null;
                c29008Dky.A01 = c27364CtT2;
                c29008Dky.A02 = bts;
                strA0t = null;
                c29008Dky.A03 = null;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 2;
                objA08 = bitmapUtil.A08(uri, c29008Dky);
                if (objA08 == c0ay) {
                    return c0ay;
                }
                c2d2 = (C2D2) objA08;
                if (c2d2 != null) {
                }
            }
        }
        return new C23969BVi(strA0e, strA0t);
    }

    public static final void A02(MagicModGenerateImageService magicModGenerateImageService, Integer num) {
        String str;
        C26934Clx c26934Clx = (C26934Clx) C273418w.A0D(magicModGenerateImageService.A01);
        C24750yX.A0G(num, 1);
        C0M4 c0m4 = c26934Clx.A00.A00;
        C18N.A0W(c0m4).markerStart(457259641);
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        switch (num.intValue()) {
            case 1:
                str = "backdrop";
                break;
            case 2:
                str = "semantic_segmentation";
                break;
            case 3:
                str = "cutout_sticker_semantic_segmentation";
                break;
            default:
                str = "restyle";
                break;
        }
        quickPerformanceLoggerA0W.markerAnnotate(457259641, "request_type", str);
    }

    public static final void A03(MagicModGenerateImageService magicModGenerateImageService, boolean z) {
        C273418w.A0C(((C26934Clx) C273418w.A0D(magicModGenerateImageService.A01)).A00).markerEnd(457259641, z ? (short) 2 : (short) 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(Context context, FbUserSession fbUserSession, C4f c4f, InterfaceC09350Kg interfaceC09350Kg) {
        C29001Dkr c29001Dkr;
        C27364CtT c27364CtT;
        BTS bts;
        MagicModGenerateImageService magicModGenerateImageService;
        if (C29001Dkr.A00(2, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29001Dkr.A00 = i - Integer.MIN_VALUE;
            } else {
                c29001Dkr = new C29001Dkr(this, interfaceC09350Kg, 2);
            }
        }
        Object objA08 = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = c29001Dkr.A00;
        if (i2 == 0) {
            C0AX.A01(objA08);
            A02(this, ((CRN) c4f).A00);
            c27364CtT = (C27364CtT) AbstractC29061Hl.A06(fbUserSession, 82876);
            bts = (BTS) c27364CtT.A02.get(c4f.A00);
            if (bts == null) {
                magicModGenerateImageService = this;
                c29001Dkr.A01 = magicModGenerateImageService;
                c29001Dkr.A02 = fbUserSession;
                c29001Dkr.A03 = null;
                c29001Dkr.A04 = null;
                c29001Dkr.A05 = null;
                c29001Dkr.A06 = null;
                c29001Dkr.A00 = 2;
                objA08 = A01(fbUserSession, c4f, c27364CtT, magicModGenerateImageService, c29001Dkr);
                if (objA08 == c0ay) {
                    return c0ay;
                }
                A03(magicModGenerateImageService, objA08 instanceof C23968BVh);
                return objA08;
            }
            BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(this.A00);
            Uri uri = (Uri) ((BTR) bts.A00).A00;
            c29001Dkr.A01 = this;
            c29001Dkr.A02 = context;
            c29001Dkr.A03 = fbUserSession;
            c29001Dkr.A04 = c4f;
            c29001Dkr.A05 = c27364CtT;
            c29001Dkr.A06 = bts;
            c29001Dkr.A00 = 1;
            objA08 = bitmapUtil.A08(uri, c29001Dkr);
            if (objA08 == c0ay) {
                return c0ay;
            }
            magicModGenerateImageService = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                magicModGenerateImageService = (MagicModGenerateImageService) c29001Dkr.A01;
                C0AX.A01(objA08);
                A03(magicModGenerateImageService, objA08 instanceof C23968BVh);
                return objA08;
            }
            bts = (BTS) c29001Dkr.A06;
            c27364CtT = (C27364CtT) c29001Dkr.A05;
            c4f = (C4f) c29001Dkr.A04;
            fbUserSession = (FbUserSession) c29001Dkr.A03;
            magicModGenerateImageService = (MagicModGenerateImageService) c29001Dkr.A01;
            C0AX.A01(objA08);
        }
        C2D2 c2d2 = (C2D2) objA08;
        if (c2d2 != null) {
            AbstractC22356AkH.A1U(c27364CtT.A05, c2d2);
            C273418w.A0C(((C26934Clx) C273418w.A0D(magicModGenerateImageService.A01)).A00).markerEnd(457259641, (short) 2);
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
            C24750yX.A0G(bts, 1);
            C24750yX.A0G(bitmapA0C, 2);
            C23968BVh c23968BVh = new C23968BVh();
            c23968BVh.A01 = bts;
            c23968BVh.A00 = bitmapA0C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23968BVh;
        }
        c29001Dkr.A01 = magicModGenerateImageService;
        c29001Dkr.A02 = fbUserSession;
        c29001Dkr.A03 = null;
        c29001Dkr.A04 = null;
        c29001Dkr.A05 = null;
        c29001Dkr.A06 = null;
        c29001Dkr.A00 = 2;
        objA08 = A01(fbUserSession, c4f, c27364CtT, magicModGenerateImageService, c29001Dkr);
        if (objA08 == c0ay) {
        }
        A03(magicModGenerateImageService, objA08 instanceof C23968BVh);
        return objA08;
    }
}
