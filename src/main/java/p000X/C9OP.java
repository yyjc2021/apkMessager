package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OP */
/* loaded from: classes5.dex */
public final class C9OP extends C1H4 {
    public final C4H5 A00;
    public final int A01;
    public final LifecycleOwner A02;
    public final FbUserSession A03;
    public final C6BA A04;
    public final MigColorScheme A05;
    public final C87V A06;
    public final InterfaceC147926v3 A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final boolean A0C;

    public C9OP(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, C6BA c6ba, MigColorScheme migColorScheme, C4H5 c4h5, C87V c87v, InterfaceC147926v3 interfaceC147926v3, CharSequence charSequence, CharSequence charSequence2, C0K4 c0k4, C0K4 c0k42, int i, boolean z) {
        C18P.A1J(fbUserSession, migColorScheme);
        AbstractC165617oR.A1V(c6ba, 6, c4h5);
        this.A03 = fbUserSession;
        this.A06 = c87v;
        this.A05 = migColorScheme;
        this.A01 = i;
        this.A07 = interfaceC147926v3;
        this.A04 = c6ba;
        this.A0C = z;
        this.A09 = charSequence;
        this.A08 = charSequence2;
        this.A02 = lifecycleOwner;
        this.A00 = c4h5;
        this.A0A = c0k4;
        this.A0B = c0k42;
    }

    public static final C9LU A05(Context context, MigColorScheme migColorScheme, CharSequence charSequence) {
        C29T c29t = C29T.A02;
        long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
        int iBCT = migColorScheme.BCT();
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(context);
        C18O.A1M(charSequence, 1, typefaceA00);
        C9LU c9lu = new C9LU();
        c9lu.A04 = charSequence;
        c9lu.A01 = jA0A;
        c9lu.A00 = iBCT;
        c9lu.A02 = typefaceA00;
        c9lu.A03 = C273518x.A00(66287);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lu;
    }

    /* JADX WARN: Code restructure failed: missing block: B:256:0x03da, code lost:
    
        if (r1.length() == 0) goto L257;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0375  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        String strAMf;
        Object next;
        C40937JYr c40937JYr;
        CharSequence charSequenceA01;
        Object next2;
        List list;
        C186318pn c186318pn;
        C1GB c1gbA05;
        C113945We c113945We;
        VideoAttachment videoAttachment;
        Uri uri;
        String string;
        Photo photo;
        ImmutableList immutableList;
        C1H4 c25004Bov;
        Integer num;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(null, num2, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564u = new C1287564u(c41681s62);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c1287564u.A07(anonymousClass277, 1.0f);
        MigColorScheme migColorScheme = this.A05;
        c1287564u.A08(anonymousClass277, migColorScheme.Ap3());
        C1287664v c1287664vA01 = c1287564u.A01();
        Integer num3 = C0RG.A01;
        c2h4A0V.A00(C2H5.A0Y(c41681s62, AbstractC165627oS.A0V(c41681s62), C61692qy.A01(c29xA0P, num3, c1287664vA01, 1)));
        C87V c87v = this.A06;
        FbUserSession fbUserSession = this.A03;
        Context contextA00 = AbstractC480329m.A00(c2h4A0V);
        C6BA c6ba = this.A04;
        int i2 = this.A01;
        CharSequence charSequence = this.A08;
        AbstractC93764aE.A0j(0, fbUserSession, c6ba, c87v);
        if (charSequence != null) {
            c1gbA05 = A05(contextA00, migColorScheme, charSequence);
        } else {
            InterfaceC164647mX interfaceC164647mX = c87v.A00;
            if (interfaceC164647mX instanceof C113935Wc) {
                String str = ((C113935Wc) interfaceC164647mX).A03;
                boolean zA03 = C5x9.A03(str);
                CallerContext callerContext = C85I.A0I;
                c1gbA05 = new C85I(null, AbstractC165637oT.A0I(C61682qx.A00(null, C0RG.A15, 0, C18O.A05(EnumC45451zD.A04)), r13.A00(), 0), null, null, new AnonymousClass853(), null, str, null, contextA00.getString(zA03 ? 2132033446 : 2132033473), null, null, null, null, null, zA03 ? i2 : 0, 255, false, false);
            } else {
                if (interfaceC164647mX instanceof C6EA) {
                    i = 2132025877;
                } else {
                    if (interfaceC164647mX instanceof C5W2) {
                        CharSequence charSequence2 = ((C5W2) interfaceC164647mX).A02;
                        if (charSequence2 == null) {
                            charSequence2 = "";
                        }
                        strAMf = ((C6BB) c6ba).AMf(charSequence2);
                        C24750yX.A0C(strAMf);
                    } else if (interfaceC164647mX instanceof C5WZ) {
                        i = 2132025874;
                        if (AbstractC187088rA.A03(interfaceC164647mX, 0).A0K) {
                            i = 2132025873;
                        }
                    } else if (interfaceC164647mX instanceof C113945We) {
                        i = 2132025880;
                    } else {
                        if (interfaceC164647mX instanceof C113955Wf) {
                            C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C69U.A00);
                            InterfaceC21909AcT interfaceC21909AcT = (c186288pkA0U == null || (list = (List) c186288pkA0U.A00) == null || (c186318pn = (C186318pn) AbstractC12100Xa.A0a(list, 0)) == null) ? null : (InterfaceC21909AcT) c186318pn.A01;
                            if (interfaceC21909AcT instanceof C142726lw) {
                                C142726lw c142726lw = (C142726lw) interfaceC21909AcT;
                                C9DC c9dcA01 = AbstractC210189zT.A01(c142726lw);
                                if (c9dcA01 != null) {
                                    Iterator it = new C6SF().A09(c9dcA01).A03.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            next2 = null;
                                            break;
                                        }
                                        next2 = it.next();
                                        if (((C41901JrM) next2).A00 instanceof C42860KOi) {
                                            break;
                                        }
                                    }
                                    C41901JrM c41901JrM = (C41901JrM) next2;
                                    C42860KOi c42860KOi = (C42860KOi) (c41901JrM != null ? c41901JrM.A00 : null);
                                    if (c42860KOi != null) {
                                        c40937JYr = c42860KOi.A00;
                                        if (c40937JYr != null) {
                                            charSequenceA01 = new C54212bL(contextA00, null, null, -1, -1, -1, -1, 1, -1, true, false, false, true, false, false, true).A01(c40937JYr.A00);
                                            c1gbA05 = A05(contextA00, migColorScheme, charSequenceA01);
                                        }
                                    }
                                } else {
                                    Iterator it2 = c142726lw.A00.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it2.next();
                                        if (C194969Hl.A00(4, next)) {
                                            break;
                                        }
                                    }
                                    C194969Hl c194969Hl = (C194969Hl) next;
                                    if (c194969Hl != null) {
                                        c40937JYr = (C40937JYr) c194969Hl.A00;
                                        if (c40937JYr != null) {
                                        }
                                    }
                                }
                            }
                            strAMf = ((C113955Wf) interfaceC164647mX).A0C;
                        } else {
                            i = 2132025871;
                            if (!(interfaceC164647mX instanceof C6BT)) {
                            }
                        }
                        i = 2132025862;
                    }
                    charSequenceA01 = new C54212bL(contextA00, null, null, -1, -1, -1, -1, 1, -1, true, false, false, true, false, false, true).A01(strAMf);
                    c1gbA05 = A05(contextA00, migColorScheme, charSequenceA01);
                }
                charSequenceA01 = C18N.A0t(contextA00, i);
                c1gbA05 = A05(contextA00, migColorScheme, charSequenceA01);
            }
        }
        Context contextA002 = AbstractC480329m.A00(c2h4A0V);
        InterfaceC147926v3 interfaceC147926v3 = this.A07;
        LifecycleOwner lifecycleOwner = this.A02;
        boolean z = this.A0C;
        C0K4 c0k4 = this.A0A;
        C0K4 c0k42 = this.A0B;
        C24750yX.A0G(interfaceC147926v3, 4);
        C143026mR c143026mR = (C143026mR) c87v.A00.B09(C1296468p.A00);
        if (c143026mR == null || (num = c143026mR.A00) == null || num != num3) {
            InterfaceC164647mX interfaceC164647mX2 = c87v.A00;
            if (interfaceC164647mX2 instanceof C5WZ) {
                C5WZ c5wz = (C5WZ) interfaceC164647mX2;
                if (c5wz != null && (immutableList = c5wz.A01) != null) {
                    photo = (Photo) AbstractC12100Xa.A0V(immutableList);
                    if (photo != null) {
                        float f = photo.A01 == 0 ? 1.0f : photo.A02 / r1;
                        if (C24750yX.areEqual(photo.A0F, "text/json") && lifecycleOwner != null && (interfaceC164647mX2 instanceof C6EA)) {
                            String str2 = photo.A0G;
                            C24750yX.A0C(str2);
                            String strA0Y = AbstractC18140lj.A0Y(str2, "msys://", "content://");
                            String str3 = photo.A0D;
                            C24750yX.A0C(str3);
                            C29X c29xA0O = AbstractC165637oT.A0O(null, num2, 32.0d, 0);
                            boolean z2 = ((AbstractC187088rA) interfaceC164647mX2).A0F;
                            int i3 = C0424R.string.mapbox_style_light;
                            if (z2) {
                                i3 = 2132032905;
                            }
                            String string2 = contextA002.getString(i3);
                            if (string2 != null) {
                                c29xA0O = AbstractC165637oT.A0U(c29xA0O, string2, 0);
                            }
                            c25004Bov = new C25004Bov(lifecycleOwner, c29xA0O, str3, strA0Y, 1.0f);
                        } else {
                            int iAWt = migColorScheme.AWt();
                            C29X c29xA00 = C61682qx.A00(C61672qw.A00(C61672qw.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0j, 0, contextA002.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c) | 9221401712017801216L), C0RG.A15, 0, contextA002.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b) | 9221401712017801216L), C0RG.A0Y, f, 1), num3, 0.0f, 1), C0RG.A0H, 0, C18O.A05(EnumC45451zD.A09));
                            C9MJ c9mj = new C9MJ();
                            c9mj.A01 = fbUserSession;
                            c9mj.A04 = photo;
                            c9mj.A00 = iAWt;
                            c9mj.A05 = interfaceC147926v3;
                            c9mj.A02 = c29xA00;
                            c9mj.A08 = z;
                            c9mj.A03 = interfaceC164647mX2;
                            c9mj.A06 = c0k4;
                            c9mj.A07 = c0k42;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25004Bov = c9mj;
                        }
                    }
                }
                c25004Bov = null;
            } else if (interfaceC164647mX2 instanceof C6EA) {
                C6EA c6ea = (C6EA) interfaceC164647mX2;
                if (c6ea != null) {
                    photo = c6ea.A00;
                    if (photo != null) {
                    }
                }
                c25004Bov = null;
            } else {
                if ((interfaceC164647mX2 instanceof C113945We) && (c113945We = (C113945We) interfaceC164647mX2) != null && (videoAttachment = c113945We.A00) != null && (uri = videoAttachment.A0C) != null && (string = uri.toString()) != null) {
                    C130776Dg c130776Dg = new C130776Dg();
                    c130776Dg.A00(videoAttachment.A0G);
                    c130776Dg.A0K = false;
                    int i4 = videoAttachment.A06;
                    c130776Dg.A02 = i4;
                    int i5 = videoAttachment.A03;
                    c130776Dg.A01 = i5;
                    c130776Dg.A0G = string;
                    c130776Dg.A04 = i4;
                    c130776Dg.A03 = i5;
                    c130776Dg.A0H = string;
                    photo = new Photo(c130776Dg);
                    if (photo != null) {
                    }
                }
                c25004Bov = null;
            }
        } else {
            c25004Bov = null;
        }
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s62);
        AbstractC165607oQ.A1M(c195349JhA05);
        AbstractC165617oR.A1L(c195349JhA05, new C187458rp(this, 4));
        c195349JhA05.A2P(migColorScheme);
        c195349JhA05.A2L(AbstractC480029j.A08(c2h4A0V, 2132025869));
        c195349JhA05.A0L();
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1I(c195349JhA05, enumC45451zD);
        c195349JhA05.A01.A00 = C9YR.A04;
        C196989Pr c196989PrA2N = c195349JhA05.A2N();
        C24750yX.A0C(c196989PrA2N);
        CharSequence charSequence3 = this.A09;
        int iB7S = migColorScheme.B7S();
        C29T c29t = C29T.A05;
        long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(AbstractC480329m.A00(c2h4A0V));
        long jA05 = C18O.A05(EnumC45451zD.A09);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A08, 0, C18O.A05(enumC45451zD)), C0RG.A0u, 0, AbstractC165617oR.A07(AbstractC165627oS.A05(c41681s62.A0C)));
        C9MN c9mn = new C9MN();
        c9mn.A08 = c87v;
        c9mn.A06 = c1gbA05;
        c9mn.A05 = c25004Bov;
        c9mn.A04 = c196989PrA2N;
        c9mn.A09 = charSequence3;
        c9mn.A00 = iB7S;
        c9mn.A02 = jA0A;
        c9mn.A03 = typefaceA00;
        c9mn.A01 = jA05;
        c9mn.A07 = c29xA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c9mn, c41681s6, c2h4A0V);
    }
}
