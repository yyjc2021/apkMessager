package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.art.circularpicker.IconEmptyView;
import com.facebook.messaging.montage.model.art.ArtCategoryItem;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.KUm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43012KUm implements Runnable {
    public static final String __redex_internal_original_name = "CircularArtPickerSnapController$3";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C42022Jty A01;

    public RunnableC43012KUm(View view, C42022Jty c42022Jty) {
        this.A01 = c42022Jty;
        this.A00 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Resources.NotFoundException {
        int i;
        int i2;
        JYU jyu;
        IconEmptyView iconEmptyView;
        CircularArtPickerView circularArtPickerView;
        C39199Iix c39199Iix;
        ArtCategoryItem artCategoryItem;
        C42022Jty c42022Jty = this.A01;
        if (c42022Jty.A0B != null) {
            final View view = this.A00;
            int iA03 = ((C46R) view.getLayoutParams()).A00.A03();
            if (iA03 != -1) {
                JQD jqd = c42022Jty.A0B;
                final CircularArtPickerView circularArtPickerView2 = jqd.A01;
                if (CircularArtPickerView.A05(circularArtPickerView2)) {
                    BaseItem baseItem = (BaseItem) view.getTag(R.id._name_removed__res_0x7f0b0ed9);
                    if (baseItem != null) {
                        ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36320635751907957L);
                    }
                    C41865Jql c41865Jql = circularArtPickerView2.A0E;
                    boolean z = false;
                    if (c41865Jql != null && !(baseItem instanceof ArtCategoryItem)) {
                        C40980JaA c40980JaA = c41865Jql.A0D;
                        InterfaceC44438Kwg interfaceC44438Kwg = c41865Jql.A0F;
                        C24750yX.A0G(interfaceC44438Kwg, 0);
                        c40980JaA.A08.remove(interfaceC44438Kwg);
                        InterfaceC44438Kwg interfaceC44438Kwg2 = c41865Jql.A0E;
                        C24750yX.A0G(interfaceC44438Kwg2, 0);
                        c40980JaA.A08.add(interfaceC44438Kwg2);
                        c40980JaA.A00(0.0f);
                        c41865Jql.A0J = null;
                        JVY jvy = circularArtPickerView2.A0E.A0I;
                        if (jvy != null && (c39199Iix = (circularArtPickerView = jvy.A00).A0G) != null && (artCategoryItem = circularArtPickerView.A0L) != null) {
                            Uri uri = artCategoryItem.A01;
                            if (uri == null) {
                                uri = artCategoryItem.A02;
                            }
                            c39199Iix.A0U(uri);
                        }
                        circularArtPickerView2.A0g.setVisibility(0);
                    }
                    BetterRecyclerView betterRecyclerView = circularArtPickerView2.A0i;
                    if (betterRecyclerView.A0g() == 0) {
                        if (view instanceof C39199Iix) {
                            C39199Iix c39199Iix2 = (C39199Iix) view;
                            if (c39199Iix2.A01 && (iconEmptyView = c39199Iix2.A00) != null) {
                                Drawable background = AbstractC07540Bh.A02(iconEmptyView, R.id._name_removed__res_0x7f0b01e4).getBackground();
                                background.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
                                background.setAlpha(255);
                            }
                        }
                        if (view.isSelected()) {
                            return;
                        }
                        if (Objects.equal(circularArtPickerView2.A02, view)) {
                            View view2 = circularArtPickerView2.A02;
                            if (view2 != null && !view2.isSelected()) {
                                circularArtPickerView2.A02.setSelected(true);
                            }
                        } else {
                            View view3 = circularArtPickerView2.A02;
                            if (view3 != null) {
                                view3.setSelected(false);
                            }
                            view.setSelected(true);
                            circularArtPickerView2.A02 = view;
                        }
                        C37523HsI c37523HsI = circularArtPickerView2.A0F;
                        if (c37523HsI != null && c37523HsI.getItemViewType(iA03) == 0 && (jyu = circularArtPickerView2.A0D) != null) {
                            JYI jyi = circularArtPickerView2.A0H;
                            if (jyi != null) {
                                boolean z2 = jyi.A00 == EnumC39797Iv4.A03;
                                C42041JuR c42041JuR = jyu.A00;
                                if (!z2) {
                                    c42041JuR.A0Y();
                                }
                                JYV jyv = c42041JuR.A0T;
                                if (jyv != null) {
                                    C42349K4c c42349K4c = jyv.A00;
                                    CallerContext callerContext = C42349K4c.A1j;
                                    C42349K4c.A0M(c42349K4c, z2, KDC.A00(c42349K4c) && c42349K4c.A11.A0s == EnumC39851Ivw.A05);
                                    c42349K4c.A0T();
                                }
                            }
                        }
                        ArtPickerSection artPickerSection = (ArtPickerSection) view.getTag(R.id._name_removed__res_0x7f0b0eda);
                        C37523HsI c37523HsI2 = circularArtPickerView2.A0F;
                        final CompositionInfo compositionInfoA00 = ((c37523HsI2 != null && c37523HsI2.getItemViewType(iA03) == 0) || baseItem == null || artPickerSection == null) ? null : ((JWB) circularArtPickerView2.A0b.get()).A00(artPickerSection, baseItem);
                        circularArtPickerView2.A0L = null;
                        circularArtPickerView2.A0G = null;
                        circularArtPickerView2.performHapticFeedback(1);
                        JYU jyu2 = circularArtPickerView2.A0D;
                        if (jyu2 != null) {
                            if (baseItem instanceof ArtItem) {
                                ArtItem artItem = (ArtItem) baseItem;
                                EnumC39878IwN enumC39878IwN = artItem.A03;
                                if (enumC39878IwN == null || enumC39878IwN != EnumC39878IwN.LOCATION) {
                                    jyu2.A00(artItem, compositionInfoA00, null);
                                    return;
                                }
                                Map mapEmptyMap = Collections.emptyMap();
                                JYV jyv2 = jyu2.A00.A0T;
                                if (jyv2 != null) {
                                    jyv2.A00(artItem, artPickerSection.A00, mapEmptyMap);
                                    return;
                                }
                                return;
                            }
                            if (!(baseItem instanceof ArtCategoryItem)) {
                                if (baseItem instanceof EffectItem) {
                                    final EffectItem effectItem = (EffectItem) baseItem;
                                    if (compositionInfoA00 != null) {
                                        final FbUserSession fbUserSession = jqd.A00;
                                        C0M4 c0m4 = circularArtPickerView2.A0A;
                                        if (c0m4 == null || circularArtPickerView2.A0O) {
                                            return;
                                        }
                                        C41753Jmy c41753Jmy = (C41753Jmy) c0m4.get();
                                        C41753Jmy.A00(c41753Jmy);
                                        if (!C18N.A1X(C1CO.A08(), 36320004391583624L) || !C41753Jmy.A00(c41753Jmy).A0B || !effectItem.A10) {
                                            CircularArtPickerView.A00(view, fbUserSession, circularArtPickerView2, compositionInfoA00, effectItem);
                                            return;
                                        }
                                        final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((RecyclerView) betterRecyclerView).A0K;
                                        if (linearLayoutManager != null) {
                                            final int iA1t = (linearLayoutManager.A1t() - linearLayoutManager.A1r()) + 1;
                                            circularArtPickerView2.DA2(EnumC39896Iwf.A02, new Runnable() { // from class: X.KZp
                                                public static final String __redex_internal_original_name = "CircularArtPickerView$$ExternalSyntheticLambda7";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    CircularArtPickerView circularArtPickerView3 = circularArtPickerView2;
                                                    LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                                                    int i3 = iA1t;
                                                    View view4 = view;
                                                    EffectItem effectItem2 = effectItem;
                                                    CompositionInfo compositionInfo = compositionInfoA00;
                                                    FbUserSession fbUserSession2 = fbUserSession;
                                                    C37523HsI c37523HsI3 = circularArtPickerView3.A0F;
                                                    if (c37523HsI3 != null) {
                                                        c37523HsI3.A0B(linearLayoutManager2.A1r(), i3, EnumC39719Ito.A01);
                                                    }
                                                    CircularArtPickerView.A00(view4, fbUserSession2, circularArtPickerView3, compositionInfo, effectItem2);
                                                }
                                            }, new Runnable() { // from class: X.KWa
                                                public static final String __redex_internal_original_name = "CircularArtPickerView$$ExternalSyntheticLambda8";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    CircularArtPickerView circularArtPickerView3 = circularArtPickerView2;
                                                    LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                                                    int i3 = iA1t;
                                                    C37523HsI c37523HsI3 = circularArtPickerView3.A0F;
                                                    if (c37523HsI3 != null) {
                                                        c37523HsI3.A0B(linearLayoutManager2.A1r(), i3, EnumC39719Ito.A01);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            ArtCategoryItem artCategoryItem2 = (ArtCategoryItem) baseItem;
                            circularArtPickerView2.A0L = artCategoryItem2;
                            circularArtPickerView2.A0G = (C39199Iix) view;
                            JYI jyi2 = circularArtPickerView2.A0H;
                            if (jyi2 != null && jyi2.A00 == EnumC39797Iv4.A03) {
                                z = true;
                            }
                            FbUserSession fbUserSession2 = jqd.A00;
                            C41865Jql c41865Jql2 = circularArtPickerView2.A0E;
                            if (c41865Jql2 == null) {
                                circularArtPickerView2.A08.get();
                                Context context = circularArtPickerView2.A0a;
                                View viewA02 = AbstractC07540Bh.A02(circularArtPickerView2, R.id._name_removed__res_0x7f0b0211);
                                C18O.A1L(context, 1, fbUserSession2);
                                c41865Jql2 = new C41865Jql();
                                c41865Jql2.A00 = context;
                                c41865Jql2.A05 = fbUserSession2;
                                c41865Jql2.A0B = C273318u.A00(114817);
                                c41865Jql2.A0A = AbstractC165607oQ.A0K();
                                c41865Jql2.A07 = C273518x.A00(16406);
                                c41865Jql2.A08 = C273518x.A00(100815);
                                c41865Jql2.A09 = C273318u.A00(49282);
                                c41865Jql2.A06 = AbstractC29061Hl.A00(context, fbUserSession2, 114903);
                                c41865Jql2.A01 = viewA02;
                                c41865Jql2.A02 = viewA02.findViewById(R.id._name_removed__res_0x7f0b0212);
                                BetterRecyclerView betterRecyclerView2 = (BetterRecyclerView) viewA02.findViewById(R.id._name_removed__res_0x7f0b0214);
                                c41865Jql2.A0L = betterRecyclerView2;
                                C113475Ty c113475TyA0a = AbstractC36439HSu.A0a(c41865Jql2.A09);
                                c113475TyA0a.A09(C41865Jql.A0M);
                                c113475TyA0a.A05 = true;
                                c113475TyA0a.A0A(new C39032If4(c41865Jql2));
                                c41865Jql2.A0K = c113475TyA0a;
                                betterRecyclerView2.A1G(new LinearLayoutManager(viewA02.getContext(), 0, false));
                                C37505Hs0 c37505Hs0 = (C37505Hs0) C1C7.A02(null, fbUserSession2, 114820);
                                c41865Jql2.A0H = c37505Hs0;
                                betterRecyclerView2.A19(c37505Hs0);
                                c41865Jql2.A0C = ((C40265J7g) C28231Dh.A01(context, 114881)).A04;
                                C42682KHa c42682KHa = new C42682KHa(c41865Jql2);
                                if (!betterRecyclerView2.A05) {
                                    betterRecyclerView2.A16.add(betterRecyclerView2.A0B);
                                }
                                betterRecyclerView2.A04 = c42682KHa;
                                betterRecyclerView2.A05 = true;
                                C40980JaA c40980JaAA00 = ((JVG) C273418w.A0D(c41865Jql2.A0B)).A00(viewA02);
                                c40980JaAA00.A09 = true;
                                c41865Jql2.A0D = c40980JaAA00;
                                c41865Jql2.A0F = new KBT(c41865Jql2);
                                c41865Jql2.A0E = new KBS(c41865Jql2);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                circularArtPickerView2.A0E = c41865Jql2;
                            }
                            if (((RecyclerView) betterRecyclerView).A0K != null) {
                                int iA04 = AbstractC22358AkJ.A04(circularArtPickerView2.getContext());
                                int i3 = ((LinearLayoutManager) ((RecyclerView) betterRecyclerView).A0K).A01;
                                View view4 = circularArtPickerView2.A0E.A01;
                                FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(view4);
                                layoutParamsA0J.gravity = iA04 == 1 ? 81 : 21;
                                view4.setLayoutParams(layoutParamsA0J);
                                C41865Jql c41865Jql3 = circularArtPickerView2.A0E;
                                int dimensionPixelSize = 0;
                                if (circularArtPickerView2.A0K != null && ((RecyclerView) betterRecyclerView).A0K != null) {
                                    int i4 = circularArtPickerView2.A0X;
                                    float f = i4;
                                    boolean zA1P = AnonymousClass001.A1P(circularArtPickerView2.A01, 1);
                                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(betterRecyclerView);
                                    if (zA1P) {
                                        i = marginLayoutParamsA0i.bottomMargin;
                                        i2 = ((ViewGroup.LayoutParams) marginLayoutParamsA0i).height;
                                    } else {
                                        i = marginLayoutParamsA0i.rightMargin;
                                        i2 = ((ViewGroup.LayoutParams) marginLayoutParamsA0i).width;
                                    }
                                    dimensionPixelSize = ((int) ((i + (i2 / 2)) - (f / 2.0f))) + i4 + circularArtPickerView2.getResources().getDimensionPixelSize(2132344837);
                                }
                                View view5 = c41865Jql3.A01;
                                ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                                C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                ViewGroup.MarginLayoutParams marginLayoutParamsA0Z = AbstractC36437HSs.A0Z(c41865Jql3.A02, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                int dimensionPixelSize2 = view5.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                                if (i3 != 0) {
                                    marginLayoutParams.rightMargin = dimensionPixelSize;
                                    marginLayoutParamsA0Z.topMargin = dimensionPixelSize2;
                                    marginLayoutParamsA0Z.bottomMargin = dimensionPixelSize2;
                                } else {
                                    marginLayoutParams.bottomMargin = dimensionPixelSize;
                                    marginLayoutParamsA0Z.leftMargin = dimensionPixelSize2;
                                    marginLayoutParamsA0Z.rightMargin = dimensionPixelSize2;
                                }
                                C41865Jql c41865Jql4 = circularArtPickerView2.A0E;
                                c41865Jql4.A0L.post(new RunnableC42939KRr(c41865Jql4));
                                c41865Jql2 = circularArtPickerView2.A0E;
                                c41865Jql2.A0I = new JVY(circularArtPickerView2);
                            }
                            Preconditions.checkNotNull(c41865Jql2);
                            C24750yX.A0G(artCategoryItem2, 0);
                            C37505Hs0 c37505Hs02 = c41865Jql2.A0H;
                            ImmutableList immutableList = artCategoryItem2.A00;
                            Preconditions.checkNotNull(immutableList);
                            c37505Hs02.A02 = immutableList;
                            c37505Hs02.A07();
                            c41865Jql2.A0L.setVisibility(0);
                            circularArtPickerView2.A0E.A0G = circularArtPickerView2.A0C;
                            C42041JuR c42041JuR2 = circularArtPickerView2.A0D.A00;
                            if (!z) {
                                c42041JuR2.A0Y();
                            }
                            JYV jyv3 = c42041JuR2.A0T;
                            if (jyv3 != null) {
                                C42349K4c c42349K4c2 = jyv3.A00;
                                CallerContext callerContext2 = C42349K4c.A1j;
                                C42349K4c.A0M(c42349K4c2, z, KDC.A00(c42349K4c2) && c42349K4c2.A11.A0s == EnumC39851Ivw.A05);
                                c42349K4c2.A0T();
                            }
                            C41865Jql c41865Jql5 = circularArtPickerView2.A0E;
                            C40980JaA c40980JaA2 = c41865Jql5.A0D;
                            InterfaceC44438Kwg interfaceC44438Kwg3 = c41865Jql5.A0E;
                            C24750yX.A0G(interfaceC44438Kwg3, 0);
                            c40980JaA2.A08.remove(interfaceC44438Kwg3);
                            InterfaceC44438Kwg interfaceC44438Kwg4 = c41865Jql5.A0F;
                            C24750yX.A0G(interfaceC44438Kwg4, 0);
                            c40980JaA2.A08.add(interfaceC44438Kwg4);
                            c40980JaA2.A00(1.0f);
                            JYU jyu3 = circularArtPickerView2.A0D;
                            if (jyu3 != null) {
                                jyu3.A02(true);
                            }
                            circularArtPickerView2.A0g.setVisibility(8);
                        }
                    }
                }
            }
        }
    }
}
