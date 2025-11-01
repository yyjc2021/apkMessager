package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.stickers.keyboardopenparams.StickerLSKeyboardOpenParams;
import com.facebook.messaging.stickers.keyboardopenparams.StickerPackOpenParams;
import com.facebook.messaging.stickers.keyboardopenparams.StickerSuggestionsOpenParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.stickers.keyboardls.avatartab.plugins.core.tabs.AvatarTabImplementation;
import com.facebook.stickers.keyboardls.favoritesttab.plugins.plugins.core.tabs.FavoritesTabImplementation;
import com.facebook.stickers.keyboardls.generatedtab.plugins.core.tabs.GeneratedTabImplementation;
import com.facebook.stickers.keyboardls.recenttab.plugins.core.tabs.RecentTabImplementation;
import com.facebook.stickers.keyboardls.stickerpacktab.plugins.core.tabs.StickerPackTabsImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.widget.CustomViewPager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SIX extends AbstractC42536KBi {
    public FbUserSession A00;
    public U8M A01;

    private void A00(ParcelableSecondaryData parcelableSecondaryData) {
        StickerLSKeyboardOpenParams stickerLSKeyboardOpenParams;
        SIQ siqA0c;
        FbUserSession fbUserSession;
        String str;
        if (parcelableSecondaryData != null && (stickerLSKeyboardOpenParams = (StickerLSKeyboardOpenParams) ParcelableSecondaryData.A01(parcelableSecondaryData, StickerLSKeyboardOpenParams.class, null)) != null) {
            int iIntValue = stickerLSKeyboardOpenParams.A00.intValue();
            if (iIntValue == 1) {
                siqA0c = AbstractC56224RyX.A0c(this);
                fbUserSession = this.A00;
                str = "avatar_tab_id";
            } else if (iIntValue == 2) {
                siqA0c = AbstractC56224RyX.A0c(this);
                fbUserSession = this.A00;
                str = "search_tab_id";
            } else {
                if (iIntValue == 4) {
                    SIQ siqA0c2 = AbstractC56224RyX.A0c(this);
                    Parcelable parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, StickerPackOpenParams.class, null);
                    Preconditions.checkNotNull(parcelableA01);
                    String str2 = ((StickerPackOpenParams) parcelableA01).A00;
                    ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = super.A01;
                    Context context = siqA0c2.getContext();
                    FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
                    SIQ.A0D(fbUserSessionA0N, siqA0c2, str2);
                    if (siqA0c2.A0W == null) {
                        siqA0c2.A0W = C18P.A0i();
                    }
                    ((JVH) ECG.A0t(siqA0c2.A0C)).A00(fbUserSessionA0N, composerInitParamsSpec$ComposerLaunchSource, siqA0c2.A0J, siqA0c2.A0W, str2, AbstractC31971Xk.A00(context));
                    return;
                }
                if (iIntValue == 5) {
                    SIQ siqA0c3 = AbstractC56224RyX.A0c(this);
                    Parcelable parcelableA012 = ParcelableSecondaryData.A01(parcelableSecondaryData, StickerSuggestionsOpenParams.class, null);
                    Preconditions.checkNotNull(parcelableA012);
                    String str3 = ((StickerSuggestionsOpenParams) parcelableA012).A00;
                    SIQ.A0D(AbstractC36439HSu.A0I(siqA0c3), siqA0c3, "search_tab_id");
                    AbstractC57340Slf abstractC57340SlfA00 = SIQ.A00(siqA0c3, siqA0c3.A00);
                    if (abstractC57340SlfA00 == null || !abstractC57340SlfA00.A0E().equals("search_tab_id")) {
                        return;
                    }
                    abstractC57340SlfA00.A09(str3);
                    return;
                }
            }
            SIQ.A0D(fbUserSession, siqA0c, str);
            return;
        }
        SIQ siqA0c4 = AbstractC56224RyX.A0c(this);
        FbUserSession fbUserSession2 = this.A00;
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource2 = super.A01;
        if (siqA0c4.A0W == null) {
            siqA0c4.A0W = C18P.A0i();
        }
        ((JVH) ECG.A0t(siqA0c4.A0C)).A00(fbUserSession2, composerInitParamsSpec$ComposerLaunchSource2, siqA0c4.A0J, siqA0c4.A0W, null, AbstractC31971Xk.A00(siqA0c4.getContext()));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x02d8 A[Catch: all -> 0x03ee, TryCatch #9 {all -> 0x03ee, blocks: (B:9:0x01cc, B:11:0x01da, B:19:0x0223, B:16:0x0219, B:81:0x03c8, B:82:0x03ce, B:20:0x0226, B:22:0x022c, B:46:0x02d5, B:79:0x03c0, B:47:0x02d8, B:49:0x02de, B:51:0x02f5, B:76:0x03b7, B:52:0x02f8, B:54:0x02fe, B:56:0x0315, B:57:0x0318, B:59:0x031e, B:61:0x0377, B:62:0x037a, B:64:0x0380, B:83:0x03cf, B:84:0x03d2, B:86:0x03dc, B:23:0x0234, B:24:0x0247, B:27:0x024e, B:29:0x0251, B:30:0x0277, B:32:0x02ab, B:33:0x02ae, B:35:0x02bc, B:37:0x02c0, B:38:0x02c3, B:41:0x02cf, B:43:0x02d1, B:50:0x02e6, B:74:0x03b5, B:55:0x0306, B:60:0x0326, B:65:0x0388, B:66:0x039d, B:68:0x03a5, B:69:0x03a6, B:72:0x03b3, B:12:0x01e2, B:14:0x0217), top: B:104:0x01cc, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02de A[Catch: all -> 0x03ee, TRY_LEAVE, TryCatch #9 {all -> 0x03ee, blocks: (B:9:0x01cc, B:11:0x01da, B:19:0x0223, B:16:0x0219, B:81:0x03c8, B:82:0x03ce, B:20:0x0226, B:22:0x022c, B:46:0x02d5, B:79:0x03c0, B:47:0x02d8, B:49:0x02de, B:51:0x02f5, B:76:0x03b7, B:52:0x02f8, B:54:0x02fe, B:56:0x0315, B:57:0x0318, B:59:0x031e, B:61:0x0377, B:62:0x037a, B:64:0x0380, B:83:0x03cf, B:84:0x03d2, B:86:0x03dc, B:23:0x0234, B:24:0x0247, B:27:0x024e, B:29:0x0251, B:30:0x0277, B:32:0x02ab, B:33:0x02ae, B:35:0x02bc, B:37:0x02c0, B:38:0x02c3, B:41:0x02cf, B:43:0x02d1, B:50:0x02e6, B:74:0x03b5, B:55:0x0306, B:60:0x0326, B:65:0x0388, B:66:0x039d, B:68:0x03a5, B:69:0x03a6, B:72:0x03b3, B:12:0x01e2, B:14:0x0217), top: B:104:0x01cc, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02fe A[Catch: all -> 0x03ee, TRY_LEAVE, TryCatch #9 {all -> 0x03ee, blocks: (B:9:0x01cc, B:11:0x01da, B:19:0x0223, B:16:0x0219, B:81:0x03c8, B:82:0x03ce, B:20:0x0226, B:22:0x022c, B:46:0x02d5, B:79:0x03c0, B:47:0x02d8, B:49:0x02de, B:51:0x02f5, B:76:0x03b7, B:52:0x02f8, B:54:0x02fe, B:56:0x0315, B:57:0x0318, B:59:0x031e, B:61:0x0377, B:62:0x037a, B:64:0x0380, B:83:0x03cf, B:84:0x03d2, B:86:0x03dc, B:23:0x0234, B:24:0x0247, B:27:0x024e, B:29:0x0251, B:30:0x0277, B:32:0x02ab, B:33:0x02ae, B:35:0x02bc, B:37:0x02c0, B:38:0x02c3, B:41:0x02cf, B:43:0x02d1, B:50:0x02e6, B:74:0x03b5, B:55:0x0306, B:60:0x0326, B:65:0x0388, B:66:0x039d, B:68:0x03a5, B:69:0x03a6, B:72:0x03b3, B:12:0x01e2, B:14:0x0217), top: B:104:0x01cc, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x031e A[Catch: all -> 0x03ee, TRY_LEAVE, TryCatch #9 {all -> 0x03ee, blocks: (B:9:0x01cc, B:11:0x01da, B:19:0x0223, B:16:0x0219, B:81:0x03c8, B:82:0x03ce, B:20:0x0226, B:22:0x022c, B:46:0x02d5, B:79:0x03c0, B:47:0x02d8, B:49:0x02de, B:51:0x02f5, B:76:0x03b7, B:52:0x02f8, B:54:0x02fe, B:56:0x0315, B:57:0x0318, B:59:0x031e, B:61:0x0377, B:62:0x037a, B:64:0x0380, B:83:0x03cf, B:84:0x03d2, B:86:0x03dc, B:23:0x0234, B:24:0x0247, B:27:0x024e, B:29:0x0251, B:30:0x0277, B:32:0x02ab, B:33:0x02ae, B:35:0x02bc, B:37:0x02c0, B:38:0x02c3, B:41:0x02cf, B:43:0x02d1, B:50:0x02e6, B:74:0x03b5, B:55:0x0306, B:60:0x0326, B:65:0x0388, B:66:0x039d, B:68:0x03a5, B:69:0x03a6, B:72:0x03b3, B:12:0x01e2, B:14:0x0217), top: B:104:0x01cc, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0380 A[Catch: all -> 0x03ee, TRY_LEAVE, TryCatch #9 {all -> 0x03ee, blocks: (B:9:0x01cc, B:11:0x01da, B:19:0x0223, B:16:0x0219, B:81:0x03c8, B:82:0x03ce, B:20:0x0226, B:22:0x022c, B:46:0x02d5, B:79:0x03c0, B:47:0x02d8, B:49:0x02de, B:51:0x02f5, B:76:0x03b7, B:52:0x02f8, B:54:0x02fe, B:56:0x0315, B:57:0x0318, B:59:0x031e, B:61:0x0377, B:62:0x037a, B:64:0x0380, B:83:0x03cf, B:84:0x03d2, B:86:0x03dc, B:23:0x0234, B:24:0x0247, B:27:0x024e, B:29:0x0251, B:30:0x0277, B:32:0x02ab, B:33:0x02ae, B:35:0x02bc, B:37:0x02c0, B:38:0x02c3, B:41:0x02cf, B:43:0x02d1, B:50:0x02e6, B:74:0x03b5, B:55:0x0306, B:60:0x0326, B:65:0x0388, B:66:0x039d, B:68:0x03a5, B:69:0x03a6, B:72:0x03b3, B:12:0x01e2, B:14:0x0217), top: B:104:0x01cc, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03dc A[Catch: all -> 0x03ee, LOOP:0: B:84:0x03d2->B:86:0x03dc, LOOP_END, TRY_LEAVE, TryCatch #9 {all -> 0x03ee, blocks: (B:9:0x01cc, B:11:0x01da, B:19:0x0223, B:16:0x0219, B:81:0x03c8, B:82:0x03ce, B:20:0x0226, B:22:0x022c, B:46:0x02d5, B:79:0x03c0, B:47:0x02d8, B:49:0x02de, B:51:0x02f5, B:76:0x03b7, B:52:0x02f8, B:54:0x02fe, B:56:0x0315, B:57:0x0318, B:59:0x031e, B:61:0x0377, B:62:0x037a, B:64:0x0380, B:83:0x03cf, B:84:0x03d2, B:86:0x03dc, B:23:0x0234, B:24:0x0247, B:27:0x024e, B:29:0x0251, B:30:0x0277, B:32:0x02ab, B:33:0x02ae, B:35:0x02bc, B:37:0x02c0, B:38:0x02c3, B:41:0x02cf, B:43:0x02d1, B:50:0x02e6, B:74:0x03b5, B:55:0x0306, B:60:0x0326, B:65:0x0388, B:66:0x039d, B:68:0x03a5, B:69:0x03a6, B:72:0x03b3, B:12:0x01e2, B:14:0x0217), top: B:104:0x01cc, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.AbstractC42536KBi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) {
        long j;
        boolean zA0F;
        boolean zA1S;
        Context context = viewGroup.getContext();
        U8M u8m = this.A01;
        SIQ siq = new SIQ(context, null, 0);
        siq.A0Z = AnonymousClass001.A0w();
        Context context2 = siq.getContext();
        siq.A0H = new LithoView(context2);
        siq.A0G = new C57162hE();
        siq.A0Y = ImmutableList.m410of();
        siq.A0V = ImmutableList.m410of();
        siq.A0X = ImmutableList.m410of();
        siq.A00 = 0;
        siq.A0K = LightColorScheme.A00();
        siq.A03 = new K36(siq, 4);
        siq.A0S = new C42674KGs(siq);
        siq.A0P = u8m;
        siq.A07 = C271818c.A00(115599);
        siq.A0F = C271918d.A00(115414);
        siq.A0B = new C271918d(context2, 131906);
        siq.A0E = C271918d.A00(69268);
        siq.A0A = C271818c.A00(16710);
        siq.A0C = C271918d.A00(115347);
        siq.A0D = C271918d.A00(148125);
        siq.A09 = C271818c.A00(68452);
        siq.A08 = C271918d.A00(83238);
        siq.A06 = (C49Y) C28231Dh.A01(context2, 65619);
        AbstractC93744aC.A17(context2);
        C1Dq c1Dq = new C1Dq((C4DX) siq.A06);
        c1Dq.A05(new C59164TjS(siq, 6), "com.facebook.orca.ACTION_STICKER_SENT_FROM_STAR_TAB");
        siq.A04 = c1Dq.A02();
        C1Dq c1Dq2 = new C1Dq((C4DX) siq.A06);
        c1Dq2.A05(new C59164TjS(siq, 7), AbstractC93724aA.A00(1040));
        siq.A05 = c1Dq2.A02();
        siq.A0T(C01932._name_removed__res_0x7f1e0758);
        FbFrameLayout fbFrameLayout = (FbFrameLayout) AbstractC07540Bh.A02(siq, R.id._name_removed__res_0x7f0b1568);
        siq.A0L = fbFrameLayout;
        ViewParent parent = fbFrameLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(siq.A0L);
        }
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context2, 65552));
        SIQ.A0E(siq);
        siq.A0Z(siq.A0L, siq.A0H);
        C42529KBb c42529KBb = new C42529KBb(siq, 3);
        ExpandableBottomSheetContainer expandableBottomSheetContainer = ((AbstractC39182Ii6) siq).A04;
        if (expandableBottomSheetContainer != null) {
            expandableBottomSheetContainer.A01 = c42529KBb;
        }
        CustomViewPager customViewPager = (CustomViewPager) AbstractC07540Bh.A02(siq, R.id._name_removed__res_0x7f0b156b);
        siq.A0T = customViewPager;
        C0M4 c0m4 = siq.A0F;
        customViewPager.A0T((C0X5) c0m4.get());
        siq.A0T.A0U(siq.A03);
        C58979Tg7 c58979Tg7 = new C58979Tg7();
        c58979Tg7.A00 = context2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        siq.A0Q = c58979Tg7;
        C37628Hu1 c37628Hu1 = (C37628Hu1) c0m4.get();
        c37628Hu1.A00 = siq.A0Q;
        c37628Hu1.A06();
        siq.A0I = (LithoView) AbstractC07540Bh.A02(siq, R.id._name_removed__res_0x7f0b1569);
        FbImageButton fbImageButton = (FbImageButton) AbstractC07540Bh.A02(siq, R.id._name_removed__res_0x7f0b1579);
        siq.A0M = fbImageButton;
        fbImageButton.setImageResource(((C45761zk) ECG.A0t(siq.A0A)).A04(EnumC34131dQ.A4v));
        siq.A0M.setOnClickListener(new DFI(siq, fbUserSessionA06, 75));
        SIQ.A0F(siq);
        TAE tae = (TAE) C1Y5.A00("com_facebook_stickers_keyboardls_plugins_interfaces_tabs_StickerTabsInterfaceSpec", "StickerLSKeyboard", new Object[]{context2, fbUserSessionA06, siq.A0S});
        C57239SjR c57239SjR = new C57239SjR();
        c57239SjR.A00 = tae;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        siq.A0R = c57239SjR;
        C58573TUz c58573TUz = tae.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c58573TUz.A04;
        c1ye.A05("stickers.keyboardls.tabs.StickerTabsInterfaceSpec", "getStickerTabSectionInfo");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(C58573TUz.A00(c58573TUz));
            if (C58573TUz.A05(c58573TUz)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("stickers.keyboardls.searchtab.core.tabs.SearchTabImplementation", "getStickerTabSectionInfo");
                try {
                    try {
                        InterfaceC44608KzS interfaceC44608KzS = c58573TUz.A08;
                        Context context3 = c58573TUz.A01;
                        C24750yX.A0G(interfaceC44608KzS, 0);
                        C24750yX.A0G(context3, 1);
                        String strA0t = C18N.A0t(context3, 2132032699);
                        C39060IfW c39060IfW = new C39060IfW();
                        c39060IfW.A01 = strA0t;
                        c39060IfW.A00 = interfaceC44608KzS;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        TEn tEn = new TEn();
                        tEn.A00(ImmutableList.m411of((Object) c39060IfW));
                        tEn.A00 = 2;
                        arrayListA0u.add(new C58434TFg(tEn));
                        C18P.A18(c1ye);
                        if (C58573TUz.A04(c58573TUz)) {
                            if (C58573TUz.A03(c58573TUz)) {
                            }
                            if (C58573TUz.A02(c58573TUz)) {
                            }
                            if (C58573TUz.A01(c58573TUz)) {
                            }
                            if (C58573TUz.A06(c58573TUz)) {
                            }
                            while (arrayListA0u.size() < C58573TUz.A00(c58573TUz)) {
                            }
                            c1ye.A00();
                            siq.A0Y = arrayListA0u;
                            SIQ.A09(fbUserSessionA06, siq);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return siq;
                        }
                        try {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.keyboardls.recenttab.core.tabs.RecentTabImplementation", "getStickerTabSectionInfo");
                            try {
                                RecentTabImplementation recentTabImplementation = c58573TUz.A09;
                                InterfaceC44608KzS interfaceC44608KzS2 = c58573TUz.A08;
                                Context context4 = c58573TUz.A01;
                                FbUserSession fbUserSession = c58573TUz.A02;
                                C139266fc c139266fc = (C139266fc) C1C7.A04(fbUserSession, 66663);
                                synchronized (c139266fc) {
                                    zA1S = AnonymousClass001.A1S(c139266fc.A02);
                                }
                                if (!zA1S) {
                                    C0M4 c0m42 = recentTabImplementation.A01;
                                    ((C58832TdQ) c0m42.get()).A01 = new C42359K4n(interfaceC44608KzS2, recentTabImplementation, 1);
                                    C58832TdQ c58832TdQ = (C58832TdQ) c0m42.get();
                                    C57677StA c57677StA = new C57677StA();
                                    InterfaceC76673fl interfaceC76673fl = c58832TdQ.A04;
                                    FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552));
                                    try {
                                        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), fbUserSessionA062, C58832TdQ.A05, (BlueServiceOperationFactory) c58832TdQ.A02.get(), AbstractC93724aA.A00(39), -1384081077), true);
                                        C45190LWk c45190LWk = new C45190LWk(11, c57677StA, (C139266fc) C1C7.A03(interfaceC76673fl, fbUserSessionA062, 66663), c58832TdQ);
                                        C4G2 c4g2 = c58832TdQ.A01;
                                        if (c4g2 != null) {
                                            c4g2.CD3(c1ezA00, c57677StA);
                                        }
                                        C1E6.A0C(c58832TdQ.A03, c45190LWk, c1ezA00);
                                        c58832TdQ.A00 = new C475727j(c45190LWk, c1ezA00);
                                    } catch (Exception e) {
                                        C4G2 c4g22 = c58832TdQ.A01;
                                        if (c4g22 != null) {
                                            c4g22.CCM(c57677StA, e);
                                        }
                                    }
                                }
                                arrayListA0u.add(RecentTabImplementation.A00(context4, fbUserSession, interfaceC44608KzS2, recentTabImplementation));
                                C18P.A18(c1ye);
                                try {
                                    if (C58573TUz.A03(c58573TUz)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("stickers.keyboardls.generatedtab.core.tabs.GeneratedTabImplementation", "getStickerTabSectionInfo");
                                        try {
                                            GeneratedTabImplementation generatedTabImplementation = c58573TUz.A07;
                                            arrayListA0u.add(GeneratedTabImplementation.A00(generatedTabImplementation.A00, generatedTabImplementation.A01, generatedTabImplementation, generatedTabImplementation.A03));
                                            C18P.A18(c1ye);
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    }
                                    if (C58573TUz.A02(c58573TUz)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("stickers.keyboardls.favoritesttab.plugins.core.tabs.FavoritesTabImplementation", "getStickerTabSectionInfo");
                                        FavoritesTabImplementation favoritesTabImplementation = c58573TUz.A06;
                                        arrayListA0u.add(FavoritesTabImplementation.A00(favoritesTabImplementation.A00, favoritesTabImplementation.A01, favoritesTabImplementation, favoritesTabImplementation.A03));
                                        C18P.A18(c1ye);
                                    }
                                    if (C58573TUz.A01(c58573TUz)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("stickers.keyboardls.avatartab.core.tabs.AvatarTabImplementation", "getStickerTabSectionInfo");
                                        AvatarTabImplementation avatarTabImplementation = c58573TUz.A05;
                                        TEn tEn2 = new TEn();
                                        C273418w.A0G(avatarTabImplementation.A02);
                                        FbUserSession fbUserSession2 = avatarTabImplementation.A01;
                                        Context context5 = avatarTabImplementation.A00;
                                        String string = context5.getString(2132019016);
                                        InterfaceC44608KzS interfaceC44608KzS3 = avatarTabImplementation.A03;
                                        C24750yX.A0G(fbUserSession2, 1);
                                        C24750yX.A0G(string, 3);
                                        C24750yX.A0G(interfaceC44608KzS3, 4);
                                        C39062IfY c39062IfY = new C39062IfY();
                                        c39062IfY.A01 = fbUserSession2;
                                        c39062IfY.A00 = context5;
                                        c39062IfY.A04 = string;
                                        c39062IfY.A03 = interfaceC44608KzS3;
                                        c39062IfY.A02 = C273318u.A01(context5, 69267);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        tEn2.A00(ImmutableList.m411of((Object) c39062IfY));
                                        tEn2.A00 = 5;
                                        arrayListA0u.add(new C58434TFg(tEn2));
                                        C18P.A18(c1ye);
                                    }
                                    if (C58573TUz.A06(c58573TUz)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("stickers.keyboardls.stickerpacktab.core.tabs.StickerPackTabsImplementation", "getStickerTabSectionInfo");
                                        StickerPackTabsImplementation stickerPackTabsImplementation = c58573TUz.A0A;
                                        InterfaceC44608KzS interfaceC44608KzS4 = c58573TUz.A08;
                                        Context context6 = c58573TUz.A01;
                                        FbUserSession fbUserSession3 = c58573TUz.A02;
                                        C139266fc c139266fc2 = (C139266fc) C1C7.A04(fbUserSession3, 66663);
                                        EnumC142416lP enumC142416lP = EnumC142416lP.A03;
                                        EnumC147146tj enumC147146tj = EnumC147146tj.A06;
                                        synchronized (c139266fc2) {
                                            c139266fc2.A04(enumC147146tj, enumC142416lP).isEmpty();
                                        }
                                        StickerPackTabsImplementation.A01(interfaceC44608KzS4, stickerPackTabsImplementation);
                                        arrayListA0u.add(StickerPackTabsImplementation.A00(context6, fbUserSession3, interfaceC44608KzS4, stickerPackTabsImplementation));
                                        C18P.A18(c1ye);
                                    }
                                    while (arrayListA0u.size() < C58573TUz.A00(c58573TUz)) {
                                        arrayListA0u.add(null);
                                    }
                                    c1ye.A00();
                                    siq.A0Y = arrayListA0u;
                                    SIQ.A09(fbUserSessionA06, siq);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return siq;
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    } catch (Exception e4) {
                        throw e4;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } else if (C58573TUz.A04(c58573TUz)) {
            }
            C0CT.A00(j, 820237276);
            throw th;
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }

    public void A02(LifecycleOwner lifecycleOwner) {
        SIQ siqA0c = AbstractC56224RyX.A0c(this);
        siqA0c.A02 = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(siqA0c);
        C4GG it = siqA0c.A0V.iterator();
        while (it.hasNext()) {
            ((AbstractC57340Slf) it.next()).A0I(lifecycleOwner);
        }
        SIQ.A0G(siqA0c);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean Bqr() {
        View view = super.A00;
        Preconditions.checkNotNull(view);
        return ((AbstractC39182Ii6) view).A0f();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CAw() {
        SIQ siqA0c = AbstractC56224RyX.A0c(this);
        siqA0c.A0W();
        AbstractC57340Slf abstractC57340SlfA00 = SIQ.A00(siqA0c, siqA0c.A00);
        if (abstractC57340SlfA00 != null) {
            abstractC57340SlfA00.A0G();
        }
        C4GG it = siqA0c.A0V.iterator();
        while (it.hasNext()) {
            ((AbstractC57340Slf) it.next()).A03();
        }
        if (siqA0c.A0W != null) {
            FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(siqA0c);
            JVH jvh = (JVH) ECG.A0t(siqA0c.A0C);
            ThreadKey threadKey = siqA0c.A0J;
            String str = siqA0c.A0W;
            AbstractC93754aD.A1K(fbUserSessionA0I, str);
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C273418w.A0D(jvh.A00), C18M.A00(502));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("creation_session_id", str);
                c62112rgA0A.A6X("thread_id", Long.valueOf((threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w()));
                c62112rgA0A.Beo();
            }
            siqA0c.A0W = null;
        }
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB1() {
        SIQ siqA0c = AbstractC56224RyX.A0c(this);
        siqA0c.A0X();
        AbstractC57340Slf abstractC57340SlfA00 = SIQ.A00(siqA0c, siqA0c.A00);
        if (abstractC57340SlfA00 != null) {
            abstractC57340SlfA00.A0G();
        }
        C4GG it = siqA0c.A0V.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
        SIQ siqA0c = AbstractC56224RyX.A0c(this);
        FbUserSession fbUserSession = this.A00;
        siqA0c.A0R.A00();
        ((C40988JaI) C1C7.A04(fbUserSession, 115583)).A05.clear();
        siqA0c.A0W = C18P.A0i();
        A00(parcelableSecondaryData);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB4(ParcelableSecondaryData parcelableSecondaryData) {
        A00(parcelableSecondaryData);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB7() {
        SIQ siqA0c = AbstractC56224RyX.A0c(this);
        siqA0c.A0Y();
        AbstractC57340Slf abstractC57340SlfA00 = SIQ.A00(siqA0c, siqA0c.A00);
        if (abstractC57340SlfA00 != null) {
            C209329xN c209329xN = (C209329xN) siqA0c.A07.get();
            Integer numA01 = SIQ.A01(abstractC57340SlfA00.A0E());
            C24750yX.A0G(numA01, 0);
            Integer num = c209329xN.A00;
            if (num != numA01) {
                c209329xN.A01 = num;
                c209329xN.A00 = numA01;
            }
            abstractC57340SlfA00.A0J(AbstractC36439HSu.A0I(siqA0c));
        }
        C4GG it = siqA0c.A0V.iterator();
        while (it.hasNext()) {
            ((AbstractC57340Slf) it.next()).A04();
        }
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CsU(Bundle bundle) {
        SIQ siqA0c = AbstractC56224RyX.A0c(this);
        FbUserSession fbUserSession = this.A00;
        int i = bundle.getInt("segmented_control_index");
        siqA0c.A00 = i;
        if (i != 0) {
            SIQ.A08(fbUserSession, siqA0c);
            SIQ.A0C(fbUserSession, siqA0c, siqA0c.A00, false, true);
        }
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public Bundle Cti() {
        SIQ siqA0c = AbstractC56224RyX.A0c(this);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("segmented_control_index", siqA0c.A00);
        return bundleA0G;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CxQ(MigColorScheme migColorScheme) {
        View view = super.A00;
        Preconditions.checkNotNull(view);
        ((AbstractC39182Ii6) view).A0c(migColorScheme);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean D84() {
        Preconditions.checkNotNull(super.A00);
        return !((AbstractC39182Ii6) r0).A0g();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJT(C180208df c180208df) {
        ThreadKey threadKey;
        Capabilities capabilities;
        Capabilities capabilities2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (c180208df != null) {
            threadKey = c180208df.A01;
            capabilities = c180208df.A04;
            if (capabilities == null) {
            }
            SIQ siqA0c = AbstractC56224RyX.A0c(this);
            capabilities2 = siqA0c.A0U;
            if (capabilities2 == null) {
                z = capabilities2.A00(149);
            }
            z2 = z != capabilities.A00(149);
            z3 = true;
            if (capabilities.equals(capabilities2)) {
                siqA0c.A0U = capabilities;
                z4 = true;
            } else {
                z4 = false;
            }
            if (threadKey != null || threadKey.equals(siqA0c.A0J)) {
                z3 = z4;
            } else {
                siqA0c.A0J = threadKey;
            }
            FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(siqA0c);
            if (z3) {
                C4GG it = siqA0c.A0V.iterator();
                while (it.hasNext()) {
                    AbstractC57340Slf abstractC57340Slf = (AbstractC57340Slf) it.next();
                    abstractC57340Slf.A07(siqA0c.A0J);
                    abstractC57340Slf.A08(siqA0c.A0U);
                }
                SIQ.A09(fbUserSessionA0I, siqA0c);
            }
            if (z2) {
                return;
            }
            SIQ.A0A(fbUserSessionA0I, siqA0c);
            for (int i = 0; i < siqA0c.A0Y.size(); i++) {
                if (((C58434TFg) siqA0c.A0Y.get(i)).A00 == 3) {
                    C57239SjR c57239SjR = siqA0c.A0R;
                    Capabilities capabilities3 = siqA0c.A0U;
                    Preconditions.checkNotNull(capabilities3);
                    C58573TUz c58573TUz = c57239SjR.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c58573TUz.A04;
                    c1ye.A05("stickers.keyboardls.tabs.StickerTabsInterfaceSpec", "updateCapabilities");
                    try {
                        if (C58573TUz.A04(c58573TUz)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.keyboardls.recenttab.core.tabs.RecentTabImplementation", "updateCapabilities");
                            try {
                                try {
                                    RecentTabImplementation recentTabImplementation = c58573TUz.A09;
                                    InterfaceC44608KzS interfaceC44608KzS = c58573TUz.A08;
                                    Context context = c58573TUz.A01;
                                    FbUserSession fbUserSession = c58573TUz.A02;
                                    recentTabImplementation.A02 = capabilities3;
                                    C58434TFg c58434TFgA00 = RecentTabImplementation.A00(context, fbUserSession, interfaceC44608KzS, recentTabImplementation);
                                    C18P.A18(c1ye);
                                    c1ye.A00();
                                    siqA0c.A0Y.set(i, c58434TFgA00);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
            }
            SIQ.A09(fbUserSessionA0I, siqA0c);
            return;
        }
        threadKey = null;
        capabilities = AbstractC137616cZ.A00;
        SIQ siqA0c2 = AbstractC56224RyX.A0c(this);
        capabilities2 = siqA0c2.A0U;
        if (capabilities2 == null) {
        }
        if (z != capabilities.A00(149)) {
        }
        z3 = true;
        if (capabilities.equals(capabilities2)) {
        }
        if (threadKey != null) {
            z3 = z4;
        }
        FbUserSession fbUserSessionA0I2 = AbstractC36439HSu.A0I(siqA0c2);
        if (z3) {
        }
        if (z2) {
        }
    }
}
