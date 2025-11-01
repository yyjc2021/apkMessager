package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANW implements InterfaceC165467o1 {
    public final MigColorScheme A00;
    public final InterfaceC21901AcL A01;
    public final InterfaceC22133AgJ A02;
    public final InterfaceC875945w A03;
    public final InterfaceC22278Aiy A04;
    public final InterfaceC22290AjA A05;
    public final boolean A06;

    @NeverInline
    public ANW(MigColorScheme migColorScheme, InterfaceC22133AgJ interfaceC22133AgJ, InterfaceC875945w interfaceC875945w, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, boolean z) {
        AbstractC93764aE.A0k(2, migColorScheme, interfaceC22290AjA, interfaceC22278Aiy);
        C24750yX.A0G(interfaceC875945w, 5);
        this.A02 = interfaceC22133AgJ;
        this.A00 = migColorScheme;
        this.A05 = interfaceC22290AjA;
        this.A04 = interfaceC22278Aiy;
        this.A03 = interfaceC875945w;
        this.A06 = z;
        this.A01 = EnumC149266xR.A09;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152  */
    @Override // p000X.InterfaceC165467o1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        String str;
        Uri uri;
        Drawable drawableAas;
        String str2;
        String str3;
        String string;
        Integer num;
        InterfaceC1519178w interfaceC1519178w;
        InterfaceC1519178w interfaceC1519178w2;
        String str4;
        C130906Du c130906Du;
        InterfaceC1519178w interfaceC1519178w3;
        Uri uri2;
        AbstractC93754aD.A1K(c44101wk, c1gb);
        C24750yX.A0G(interfaceC21908AcS, 3);
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C24750yX.A0G(fbUserSessionA0G, 1);
        C167337sJ c167337sJ = new C167337sJ();
        c167337sJ.A00 = fbUserSessionA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c167337sJ.BZY(interfaceC21908AcS, i)) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            C130106Aj c130106Aj = C130106Aj.A00;
            InterfaceC118405he interfaceC118405heB09 = abstractC187088rA.B09(c130106Aj);
            if (interfaceC118405heB09 == null) {
                throw C18N.A0j();
            }
            C186418px c186418px = (C186418px) AbstractC12100Xa.A0a((List) ((C186338pp) interfaceC118405heB09).A00, 0);
            String queryParameter = null;
            if (c186418px != null && (interfaceC1519178w3 = (InterfaceC1519178w) c186418px.A00) != null && (interfaceC1519178w3 instanceof C130906Du) && (uri2 = ((C130906Du) interfaceC1519178w3).A01) != null) {
                queryParameter = uri2.getQueryParameter("enable_white_label_sources");
            }
            if (!C24750yX.areEqual(queryParameter, ConstantsKt.CAMERA_ID_BACK)) {
                C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                C186338pp c186338pp = (C186338pp) abstractC187088rA.B09(c130106Aj);
                if (c186338pp == null || c186338pp.A02 == null) {
                    C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                    InterfaceC118405he interfaceC118405heB092 = abstractC187088rA.B09(c130106Aj);
                    if (interfaceC118405heB092 == null) {
                        throw C18N.A0j();
                    }
                    C186338pp c186338pp2 = (C186338pp) interfaceC118405heB092;
                    C139816gW c139816gW = (C139816gW) c186338pp2.A02;
                    C186418px c186418px2 = (C186418px) AbstractC12100Xa.A0a((List) c186338pp2.A00, 0);
                    String str5 = null;
                    InterfaceC1519178w interfaceC1519178w4 = c186418px2 != null ? (InterfaceC1519178w) c186418px2.A00 : null;
                    if ((interfaceC1519178w4 instanceof C130906Du) && (c130906Du = (C130906Du) interfaceC1519178w4) != null) {
                        str5 = c130906Du.A06;
                    }
                    if (C24750yX.areEqual(str5, C6FS.A0F.actionName) && (c139816gW == null || (str4 = c139816gW.A04) == null || str4.length() == 0)) {
                        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                        InterfaceC118405he interfaceC118405heB093 = abstractC187088rA.B09(c130106Aj);
                        if (interfaceC118405heB093 == null) {
                            throw C18N.A0j();
                        }
                        C186418px c186418px3 = (C186418px) AbstractC12100Xa.A0a((List) ((C186338pp) interfaceC118405heB093).A00, 0);
                        if (c186418px3 != null) {
                            String str6 = c186418px3.A02;
                            InterfaceC1519178w interfaceC1519178w5 = (InterfaceC1519178w) c186418px3.A00;
                            Uri uri3 = (interfaceC1519178w5 == null || !(interfaceC1519178w5 instanceof C130906Du)) ? null : ((C130906Du) interfaceC1519178w5).A01;
                            if (str6 != null) {
                                L8D l8d = new L8D(33, c186418px3, abstractC187088rA, this);
                                C9LC c9lc = new C9LC();
                                c9lc.A01 = fbUserSessionA0G;
                                c9lc.A03 = str6;
                                c9lc.A00 = uri3;
                                c9lc.A02 = c1gb;
                                c9lc.A04 = l8d;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c9lc;
                            }
                        }
                    } else {
                        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                        InterfaceC118405he interfaceC118405heB094 = abstractC187088rA.B09(c130106Aj);
                        if (interfaceC118405heB094 == null) {
                            throw C18N.A0j();
                        }
                        List list2 = (List) ((C186338pp) interfaceC118405heB094).A00;
                        C186418px c186418px4 = (C186418px) AbstractC12100Xa.A0a(list2, 0);
                        C186418px c186418px5 = (C186418px) AbstractC12100Xa.A0a(list2, 1);
                        Uri uri4 = null;
                        String str7 = c186418px4 != null ? c186418px4.A02 : null;
                        String str8 = c186418px5 != null ? c186418px5.A02 : null;
                        if (c186418px4 != null && (interfaceC1519178w2 = (InterfaceC1519178w) c186418px4.A00) != null && (interfaceC1519178w2 instanceof C130906Du)) {
                            uri4 = ((C130906Du) interfaceC1519178w2).A00;
                        }
                        Uri uri5 = (c186418px5 == null || (interfaceC1519178w = (InterfaceC1519178w) c186418px5.A00) == null || !(interfaceC1519178w instanceof C130906Du)) ? null : ((C130906Du) interfaceC1519178w).A01;
                        if (str7 != null && str8 != null) {
                            return new C25193Bry(uri4, uri5, fbUserSessionA0G, c1gb, str7, str8, AXV.A00, AXW.A00, abstractC187088rA.A0F, !this.A02.BWl(abstractC187088rA), this.A06);
                        }
                    }
                } else {
                    C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                    InterfaceC118405he interfaceC118405heB095 = abstractC187088rA.B09(c130106Aj);
                    if (interfaceC118405heB095 == null) {
                        throw C18N.A0j();
                    }
                    C186338pp c186338pp3 = (C186338pp) interfaceC118405heB095;
                    C139816gW c139816gW2 = (C139816gW) c186338pp3.A02;
                    C186418px c186418px6 = (C186418px) AbstractC12100Xa.A0a((List) c186338pp3.A00, 0);
                    EnumC142696ls enumC142696lsA01 = null;
                    if (c186418px6 != null) {
                        str = c186418px6.A02;
                        InterfaceC1519178w interfaceC1519178w6 = (InterfaceC1519178w) c186418px6.A00;
                        if (interfaceC1519178w6 != null && (interfaceC1519178w6 instanceof C130906Du)) {
                            uri = ((C130906Du) interfaceC1519178w6).A01;
                        }
                        InterfaceC1519178w interfaceC1519178w7 = (InterfaceC1519178w) c186338pp3.A01;
                        Uri uri6 = (interfaceC1519178w7 == null && (interfaceC1519178w7 instanceof C130906Du)) ? ((C130906Du) interfaceC1519178w7).A00 : null;
                        InterfaceC22290AjA interfaceC22290AjA = this.A05;
                        int iAzL = interfaceC22290AjA.AzL(context, abstractC187088rA);
                        drawableAas = this.A04.Aas(abstractC187088rA.A08, interfaceC22290AjA.AzO(context, abstractC187088rA), 255);
                        if (drawableAas == null) {
                            drawableAas = new ColorDrawable(iAzL);
                        }
                        if (str != null) {
                            boolean z = C9OS.A0H;
                            MigColorScheme migColorScheme = this.A00;
                            if (c139816gW2 != null) {
                                str2 = c139816gW2.A04;
                                str3 = c139816gW2.A03;
                                Uri uri7 = c139816gW2.A00;
                                if (uri7 != null) {
                                    string = uri7.toString();
                                }
                                num = c139816gW2.A02;
                                if (num != null) {
                                    enumC142696lsA01 = AbstractC139906gg.A01(num);
                                }
                                boolean z2 = abstractC187088rA.A0F;
                                String strA05 = C6EI.A05(abstractC187088rA);
                                String str9 = abstractC187088rA.A05.A06;
                                boolean z3 = this.A06;
                                C22532AnB c22532AnB = new C22532AnB(26, abstractC187088rA, this);
                                L8D l8d2 = new L8D(32, c186418px6, abstractC187088rA, this);
                                C24750yX.A0G(drawableAas, 3);
                                C9OS c9os = new C9OS();
                                c9os.A04 = fbUserSessionA0G;
                                c9os.A06 = migColorScheme;
                                c9os.A00 = drawableAas;
                                c9os.A0C = str;
                                c9os.A02 = uri;
                                c9os.A01 = uri6;
                                c9os.A0B = str2;
                                c9os.A0A = str3;
                                c9os.A09 = string;
                                c9os.A03 = enumC142696lsA01;
                                c9os.A0G = z2;
                                c9os.A08 = strA05;
                                c9os.A07 = str9;
                                c9os.A0F = z3;
                                c9os.A05 = c1gb;
                                c9os.A0D = c22532AnB;
                                c9os.A0E = l8d2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c9os;
                            }
                            str2 = null;
                            str3 = null;
                            string = null;
                            if (c139816gW2 != null) {
                                num = c139816gW2.A02;
                                if (num != null) {
                                }
                            }
                            boolean z22 = abstractC187088rA.A0F;
                            String strA052 = C6EI.A05(abstractC187088rA);
                            String str92 = abstractC187088rA.A05.A06;
                            boolean z32 = this.A06;
                            C22532AnB c22532AnB2 = new C22532AnB(26, abstractC187088rA, this);
                            L8D l8d22 = new L8D(32, c186418px6, abstractC187088rA, this);
                            C24750yX.A0G(drawableAas, 3);
                            C9OS c9os2 = new C9OS();
                            c9os2.A04 = fbUserSessionA0G;
                            c9os2.A06 = migColorScheme;
                            c9os2.A00 = drawableAas;
                            c9os2.A0C = str;
                            c9os2.A02 = uri;
                            c9os2.A01 = uri6;
                            c9os2.A0B = str2;
                            c9os2.A0A = str3;
                            c9os2.A09 = string;
                            c9os2.A03 = enumC142696lsA01;
                            c9os2.A0G = z22;
                            c9os2.A08 = strA052;
                            c9os2.A07 = str92;
                            c9os2.A0F = z32;
                            c9os2.A05 = c1gb;
                            c9os2.A0D = c22532AnB2;
                            c9os2.A0E = l8d22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c9os2;
                        }
                    } else {
                        str = null;
                    }
                    uri = null;
                    InterfaceC1519178w interfaceC1519178w72 = (InterfaceC1519178w) c186338pp3.A01;
                    if (interfaceC1519178w72 == null) {
                        InterfaceC22290AjA interfaceC22290AjA2 = this.A05;
                        int iAzL2 = interfaceC22290AjA2.AzL(context, abstractC187088rA);
                        drawableAas = this.A04.Aas(abstractC187088rA.A08, interfaceC22290AjA2.AzO(context, abstractC187088rA), 255);
                        if (drawableAas == null) {
                        }
                        if (str != null) {
                        }
                    }
                }
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A01;
    }
}
