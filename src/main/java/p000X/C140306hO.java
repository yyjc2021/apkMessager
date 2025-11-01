package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.messaging.pagesurface.sharebubble.PageShareView;
import com.facebook.orca.R$layout.C01932;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import redex.C$StoreFenceHelper;

/* renamed from: X.6hO */
/* loaded from: classes4.dex */
public final class C140306hO extends AEU {
    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e05e9, viewGroup, false);
        C24750yX.A0F(viewInflate);
        C24750yX.A0G(viewInflate, 1);
        return new C7LI(viewInflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:251:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        Uri uriA04;
        LithoView lithoView;
        int i;
        boolean z;
        boolean z2;
        I8V i8vBHs;
        I8V i8vBHs2;
        HT4 ht4A0J;
        String strA0t;
        String str;
        I8V i8vBHs3;
        ImmutableList immutableListA0Z;
        I8V i8vBHs4;
        TreeJNI treeJNIA0L;
        I8V i8vBHs5;
        ImmutableList immutableListA0Z2;
        String strA0w;
        I8V i8vBHs6;
        Enum enumA0h;
        GlyphView glyphView;
        Context context;
        EnumC41571rt enumC41571rt;
        I8V i8vBHs7;
        String strA0l;
        I8V i8vBHs8;
        HT4 ht4A0J2;
        I8V i8vBHs9;
        HT4 ht4A0J3;
        HT4 ht4;
        I8V i8vBHs10;
        HT4 ht42;
        String strA0t2;
        TreeJNI treeJNIA0L2;
        I8V i8vBHs11;
        AbstractC93764aE.A13(fbUserSession, jo0, interfaceC22304AjR);
        View view = jo0.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.pagesurface.sharebubble.PageShareView");
        PageShareView pageShareView = (PageShareView) view;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        pageShareView.A00 = c118265hNBG0;
        GaF gaF = null;
        if (c118265hNBG0 != null && (treeJNIA0L2 = c118265hNBG0.A0L(-2120982461, C121885oW.class, 423528630)) != null && (i8vBHs11 = c118265hNBG0.BHs()) != null) {
            gaF = new GaF(1, i8vBHs11, c118265hNBG0, treeJNIA0L2, pageShareView);
        }
        pageShareView.setOnClickListener(gaF);
        if (c118265hNBG0 != null && (i8vBHs10 = c118265hNBG0.BHs()) != null) {
            TreeJNI treeJNIA0L3 = !i8vBHs10.getBooleanValue(1209329306) ? i8vBHs10.A0L(1901043637, C58462jc.class, -1362304281) : null;
            if (treeJNIA0L3 != null) {
                pageShareView.A02.setVisibility(8);
                C43961wV c43961wV = pageShareView.A0A;
                c43961wV.A04();
                StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = pageShareView.A01;
                staticMapView$StaticMapOptions.A0B = null;
                staticMapView$StaticMapOptions.A02 = null;
                staticMapView$StaticMapOptions.A0A = null;
                staticMapView$StaticMapOptions.A03 = null;
                staticMapView$StaticMapOptions.A05 = null;
                staticMapView$StaticMapOptions.A06 = null;
                staticMapView$StaticMapOptions.A07 = null;
                staticMapView$StaticMapOptions.A00 = 1.0f;
                staticMapView$StaticMapOptions.A01 = 1.0f;
                staticMapView$StaticMapOptions.A0C.clear();
                staticMapView$StaticMapOptions.A09 = null;
                staticMapView$StaticMapOptions.A0B = String.valueOf(13);
                staticMapView$StaticMapOptions.A00(treeJNIA0L3.getDoubleValue(-1439978388), treeJNIA0L3.getDoubleValue(137365935));
                ((AbstractC37308Hn4) c43961wV.A01()).A05(staticMapView$StaticMapOptions);
            } else {
                HT4 ht4A0J4 = C18N.A0J(i8vBHs10, C58462jc.class, -939045718, -1857733202);
                if (ht4A0J4 != null) {
                    HT4 ht4A0J5 = C18N.A0J(ht4A0J4, C58462jc.class, 106642994, 791418117);
                    if (ht4A0J5 == null || (ht42 = (HT4) ht4A0J5.A0R(C119085j7.class, 537206042)) == null || (strA0t2 = ht42.A0t(116076)) == null) {
                        pageShareView.A02.setVisibility(8);
                        pageShareView.A0A.A03();
                    } else {
                        FbDraweeView fbDraweeView = pageShareView.A02;
                        fbDraweeView.setVisibility(0);
                        pageShareView.A0A.A03();
                        TreeJNI treeJNIA0L4 = ht4A0J4.A0L(97604824, C58462jc.class, 2012977238);
                        ((HTF) fbDraweeView.A00.A00()).A00 = treeJNIA0L4 == null ? new PointF(0.5f, 0.5f) : new PointF((float) treeJNIA0L4.getDoubleValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), (float) treeJNIA0L4.getDoubleValue(121));
                        Uri uriA042 = null;
                        try {
                            uriA042 = C0C4.A04(strA0t2);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        fbDraweeView.A08(uriA042, CallerContext.A06(PageShareView.class));
                    }
                }
            }
        }
        String strA0t3 = null;
        if (c118265hNBG0 != null && (i8vBHs9 = c118265hNBG0.BHs()) != null && (ht4A0J3 = C18N.A0J(i8vBHs9, C58462jc.class, 130530872, 1430196536)) != null && (ht4 = (HT4) ht4A0J3.A0R(C119085j7.class, 537206042)) != null) {
            strA0t3 = ht4.A0t(116076);
        }
        TreeJNI treeJNIA0L5 = null;
        if (strA0t3 != null) {
            try {
                uriA04 = C0C4.A04(strA0t3);
            } catch (SecurityException | UnsupportedOperationException unused2) {
                uriA04 = null;
            }
        } else {
            uriA04 = null;
        }
        pageShareView.A03.A08(uriA04, CallerContext.A06(PageShareView.class));
        boolean zA1X = C18N.A1X(C1CO.A08(), 36311491766455530L);
        if (c118265hNBG0 == null || (i8vBHs8 = c118265hNBG0.BHs()) == null || (ht4A0J2 = C18N.A0J(i8vBHs8, C58462jc.class, -196775883, -625036663)) == null || !zA1X) {
            lithoView = pageShareView.A08;
            i = 8;
        } else {
            C41681s6 c41681s6 = new C41681s6(pageShareView.getContext());
            lithoView = pageShareView.A08;
            double doubleValue = ht4A0J2.getDoubleValue(109264530);
            String strA0t4 = ht4A0J2.A0t(94842723);
            if (strA0t4 == null) {
                strA0t4 = "";
            }
            int color = Color.parseColor(strA0t4);
            double doubleValue2 = ht4A0J2.getDoubleValue(109250890);
            C9LH c9lh = new C9LH();
            c9lh.A04 = fbUserSession;
            c9lh.A01 = doubleValue;
            c9lh.A02 = color;
            c9lh.A00 = doubleValue2;
            c9lh.A03 = 40;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c9lh, c41681s6);
            i = 0;
            anonymousClass209A01.A01(false);
            lithoView.A12(anonymousClass209A01.A00());
        }
        lithoView.setVisibility(i);
        if (c118265hNBG0 == null || (i8vBHs7 = c118265hNBG0.BHs()) == null || (strA0l = i8vBHs7.A0l()) == null || strA0l.length() == 0) {
            pageShareView.A0D.setVisibility(8);
            if (c118265hNBG0 == null) {
                pageShareView.A05.setVisibility(8);
            }
            boolean zA0C = C1CO.A0C(36311491766455530L);
            if (c118265hNBG0 != null && (i8vBHs6 = c118265hNBG0.BHs()) != null) {
                treeJNIA0L5 = i8vBHs6.A0L(-196775883, C58462jc.class, -625036663);
            }
            if (treeJNIA0L5 == null) {
                z = zA0C ? false : true;
            }
            z2 = (c118265hNBG0 != null || (i8vBHs5 = c118265hNBG0.BHs()) == null || (immutableListA0Z2 = i8vBHs5.A0Z(1909244103)) == null || immutableListA0Z2.isEmpty() || (strA0w = C18N.A0w(immutableListA0Z2, 0)) == null || strA0w.length() == 0) ? false : true;
            BetterTextView betterTextView = pageShareView.A0F;
            if (z) {
                betterTextView.setVisibility(8);
                pageShareView.A04.setVisibility(8);
            } else {
                betterTextView.setVisibility(0);
                pageShareView.A04.setVisibility(0);
                double doubleValue3 = (c118265hNBG0 == null || (i8vBHs4 = c118265hNBG0.BHs()) == null || (treeJNIA0L = i8vBHs4.A0L(-196775883, C58462jc.class, -625036663)) == null) ? 0.0d : treeJNIA0L.getDoubleValue(109264530);
                NumberFormat numberFormat = NumberFormat.getInstance(((C1D3) C273418w.A0D(pageShareView.A06)).A04());
                C24750yX.A0K(numberFormat, "null cannot be cast to non-null type java.text.DecimalFormat");
                DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
                decimalFormat.applyPattern("#.#");
                String str2 = decimalFormat.format(doubleValue3);
                C24750yX.A0C(str2);
                betterTextView.setText(str2);
            }
            if (z2) {
                pageShareView.A0B.setVisibility(8);
            } else {
                BetterTextView betterTextView2 = pageShareView.A0B;
                betterTextView2.setVisibility(0);
                if (c118265hNBG0 == null || (i8vBHs3 = c118265hNBG0.BHs()) == null || (immutableListA0Z = i8vBHs3.A0Z(1909244103)) == null || (str = (String) immutableListA0Z.get(0)) == null) {
                    str = "";
                }
                betterTextView2.setText(str);
            }
            if (z || !z2) {
                pageShareView.A0E.setVisibility(8);
            } else {
                pageShareView.A0E.setVisibility(0);
            }
            if (c118265hNBG0 != null || (i8vBHs2 = c118265hNBG0.BHs()) == null || (ht4A0J = C18N.A0J(i8vBHs2, C58462jc.class, -1147692044, -364030129)) == null || (strA0t = ht4A0J.A0t(434280568)) == null || strA0t.length() == 0) {
                pageShareView.A0C.setVisibility(8);
                if (c118265hNBG0 == null) {
                    return;
                }
            } else {
                BetterTextView betterTextView3 = pageShareView.A0C;
                betterTextView3.setVisibility(0);
                betterTextView3.setText(strA0t);
            }
            i8vBHs = c118265hNBG0.BHs();
            if (i8vBHs == null) {
                CallToActionContainerView callToActionContainerView = pageShareView.A09;
                ImmutableList immutableListA03 = AbstractC121895oX.A03(c118265hNBG0.A0c(-1685376370, C121885oW.class, 423528630));
                String strA0m = i8vBHs.A0m();
                if (strA0m == null) {
                    throw AnonymousClass001.A0O();
                }
                callToActionContainerView.A0H(EnumC32459FLb.A0M, strA0m, immutableListA03);
                return;
            }
            return;
        }
        BetterTextView betterTextView4 = pageShareView.A0D;
        betterTextView4.setVisibility(0);
        betterTextView4.setText(strA0l);
        I8V i8vBHs12 = c118265hNBG0.BHs();
        if (i8vBHs12 != null && (enumA0h = i8vBHs12.A0h(EnumC25982CMc.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1700459158)) != null) {
            if (enumA0h != EnumC25982CMc.BLUE_VERIFIED) {
                if (enumA0h == EnumC25982CMc.GRAY_VERIFIED) {
                    glyphView = pageShareView.A05;
                    glyphView.setVisibility(0);
                    context = pageShareView.getContext();
                    enumC41571rt = EnumC41571rt.A2H;
                }
                pageShareView.A05.setVisibility(8);
            } else {
                glyphView = pageShareView.A05;
                glyphView.setVisibility(0);
                context = pageShareView.getContext();
                enumC41571rt = EnumC41571rt.A01;
            }
            glyphView.A00(C41601rw.A02.A03(context, enumC41571rt));
        }
        boolean zA0C2 = C1CO.A0C(36311491766455530L);
        if (c118265hNBG0 != null) {
            treeJNIA0L5 = i8vBHs6.A0L(-196775883, C58462jc.class, -625036663);
        }
        if (treeJNIA0L5 == null) {
        }
        if (c118265hNBG0 != null) {
        }
        BetterTextView betterTextView5 = pageShareView.A0F;
        if (z) {
        }
        if (z2) {
        }
        if (z) {
            pageShareView.A0E.setVisibility(8);
        }
        if (c118265hNBG0 != null) {
            pageShareView.A0C.setVisibility(8);
            if (c118265hNBG0 == null) {
            }
        }
        i8vBHs = c118265hNBG0.BHs();
        if (i8vBHs == null) {
        }
    }
}
