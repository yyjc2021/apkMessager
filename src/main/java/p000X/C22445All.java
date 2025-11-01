package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipAssetsDownloader;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipRepository;
import com.facebook.messaging.avatar.plugins.setting.mesetting.AvatarMidPreferenceSectionSetting;
import com.facebook.messaging.avatar.plugins.setting.preference.AvatarTopPreferencesSectionSetting;
import com.facebook.messaging.avatar.plugins.setting.profile.AvatarTopProfileSectionSetting;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.avatar.socialstickers.p026ui.SocialStickersDisclaimerFragment;
import com.facebook.messaging.avatar.stickersuggestions.repository.StickerSuggestionsRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.All */
/* loaded from: classes6.dex */
public final class C22445All extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f918$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22445All(Object obj, int i) {
        super(0);
        this.f918$t = i;
        this.A00 = obj;
    }

    public static C03b A00(Object obj, int i) {
        return AnonymousClass016.A01(new C22445All(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0614  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        Parcelable parcelable;
        String str;
        AvatarCoinFlipRepository avatarCoinFlipRepository;
        C0X0 c0x0;
        C0X0 c0x02;
        String str2;
        String str3;
        ImmutableList immutableListBuild;
        switch (this.f918$t) {
            case 0:
                AbstractC22352AkD.A1T(this.A00);
                return C0Es.A00;
            case 1:
                int[] iArr = C25169Bra.A06;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColors(C25169Bra.A06);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                return gradientDrawable;
            case 2:
                AbstractC272018e.A05(164170);
                C25169Bra c25169Bra = (C25169Bra) this.A00;
                int[] iArr2 = C25169Bra.A06;
                FbUserSession fbUserSession = c25169Bra.A00;
                C24750yX.A0G(fbUserSession, 1);
                AvatarCoinFlipRepository avatarCoinFlipRepository2 = new AvatarCoinFlipRepository();
                avatarCoinFlipRepository2.A00 = fbUserSession;
                avatarCoinFlipRepository2.A01 = AbstractC29061Hl.A02(fbUserSession, 82633);
                avatarCoinFlipRepository2.A06 = A00(avatarCoinFlipRepository2, 7);
                avatarCoinFlipRepository2.A02 = AbstractC29061Hl.A02(fbUserSession, 67685);
                avatarCoinFlipRepository2.A04 = C273318u.A00(82632);
                avatarCoinFlipRepository2.A05 = A00(avatarCoinFlipRepository2, 6);
                avatarCoinFlipRepository2.A03 = C273318u.A00(68671);
                avatarCoinFlipRepository = avatarCoinFlipRepository2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return avatarCoinFlipRepository;
            case 3:
                C27345Ct4 c27345Ct4 = (C27345Ct4) this.A00;
                if (c27345Ct4.A07 != null) {
                    z = c27345Ct4.A06 != null;
                }
                return Boolean.valueOf(z);
            case 4:
                AbstractC272018e.A05(164167);
                return new C26759Cj6(((AvatarCoinFlipAssetsDownloader) this.A00).A00);
            case 5:
                File fileA01 = ((FBCask) C272118f.A01(131131)).A01((FbUserSession) this.A00, 260695574);
                if (fileA01.exists()) {
                    return fileA01;
                }
                fileA01.mkdirs();
                return fileA01;
            case 6:
                AbstractC272018e.A05(164168);
                FbUserSession fbUserSession2 = ((AvatarCoinFlipRepository) this.A00).A00;
                C24750yX.A0G(fbUserSession2, 1);
                AvatarCoinFlipAssetsDownloader avatarCoinFlipAssetsDownloader = new AvatarCoinFlipAssetsDownloader();
                avatarCoinFlipAssetsDownloader.A00 = fbUserSession2;
                avatarCoinFlipAssetsDownloader.A02 = C273318u.A00(101085);
                avatarCoinFlipAssetsDownloader.A03 = A00(avatarCoinFlipAssetsDownloader, 4);
                avatarCoinFlipAssetsDownloader.A01 = C273518x.A00(16691);
                avatarCoinFlipRepository = avatarCoinFlipAssetsDownloader;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return avatarCoinFlipRepository;
            case 7:
                AbstractC272018e.A05(164169);
                FbUserSession fbUserSession3 = ((AvatarCoinFlipRepository) this.A00).A00;
                C24750yX.A0G(fbUserSession3, 1);
                CSE cse = new CSE();
                cse.A00 = AbstractC29061Hl.A02(fbUserSession3, 82634);
                cse.A01 = C273318u.A00(82632);
                avatarCoinFlipRepository = cse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return avatarCoinFlipRepository;
            case 8:
                C170317xO c170317xO = (C170317xO) this.A00;
                C209039wd c209039wd = (C209039wd) C273418w.A0D(c170317xO.A03);
                ThreadKey threadKey = c170317xO.A06;
                Set set = c209039wd.A03;
                if (!set.contains(threadKey)) {
                    C9ZC.A00(C9ZC.A06, threadKey, C209039wd.A00(c209039wd), Calendar.getInstance().getTimeInMillis());
                    set.add(threadKey);
                }
                return C0Es.A00;
            case 9:
                C170327xP c170327xP = ((C170317xO) this.A00).A05;
                Context context = (Context) c170327xP.A03.get();
                if (context != null && (c0x0 = c170327xP.A00) != null) {
                    C273418w.A0D(c170327xP.A01);
                    D3m.A00(c0x0, AbstractC93764aE.A08(context), C9ZC.A07, null, null);
                }
                return C0Es.A00;
            case 10:
                C170317xO c170317xO2 = (C170317xO) this.A00;
                C9ZC.A00(C9ZC.A07, c170317xO2.A06, C209039wd.A00((C209039wd) C273418w.A0D(c170317xO2.A03)), Calendar.getInstance().getTimeInMillis());
                return C0Es.A00;
            case 11:
                C170317xO c170317xO3 = (C170317xO) this.A00;
                C170327xP c170327xP2 = c170317xO3.A05;
                FbUserSession fbUserSession4 = c170317xO3.A00;
                Context context2 = (Context) c170327xP2.A03.get();
                if (context2 != null && (c0x02 = c170327xP2.A00) != null) {
                    ((D3m) C273418w.A0D(c170327xP2.A01)).A01(context2, c0x02, fbUserSession4, c170327xP2.A02, "\u1f44d");
                }
                return C0Es.A00;
            case 12:
                C9ZC.A00(C9ZC.A09, null, C209039wd.A00((C209039wd) C273418w.A0D(((C170317xO) this.A00).A03)), Calendar.getInstance().getTimeInMillis());
                return C0Es.A00;
            case 13:
                AbstractC27301CsG abstractC27301CsG = (AbstractC27301CsG) this.A00;
                return new BW5(new BT7(DFG.A00(abstractC27301CsG, 35), null, abstractC27301CsG.A01, null), abstractC27301CsG instanceof C0Y ? ((C0Y) abstractC27301CsG).A00 : ((C0X) abstractC27301CsG).A00, abstractC27301CsG.A02, null, abstractC27301CsG.A03, null, true, true);
            case 14:
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                return AbstractC29061Hl.A04(baseMigBottomSheetDialogFragment.requireContext(), baseMigBottomSheetDialogFragment.fbUserSession, 82834);
            case 15:
                AbstractC272018e.A05(82822);
                AvatarMidPreferenceSectionSetting avatarMidPreferenceSectionSetting = (AvatarMidPreferenceSectionSetting) this.A00;
                return C27685Czu.A00(avatarMidPreferenceSectionSetting.A00, avatarMidPreferenceSectionSetting.A01, avatarMidPreferenceSectionSetting.A02);
            case 16:
                AbstractC272018e.A05(82822);
                AvatarTopPreferencesSectionSetting avatarTopPreferencesSectionSetting = (AvatarTopPreferencesSectionSetting) this.A00;
                return C27685Czu.A00(avatarTopPreferencesSectionSetting.A00, avatarTopPreferencesSectionSetting.A01, avatarTopPreferencesSectionSetting.A02);
            case 17:
                AbstractC272018e.A05(82822);
                AvatarTopProfileSectionSetting avatarTopProfileSectionSetting = (AvatarTopProfileSectionSetting) this.A00;
                return C27685Czu.A00(avatarTopProfileSectionSetting.A00, avatarTopProfileSectionSetting.A01, avatarTopProfileSectionSetting.A02);
            case 18:
                C6T c6t = (C6T) this.A00;
                FbUserSession fbUserSession5 = c6t.A00;
                if (fbUserSession5 != null) {
                    return C1C7.A02(c6t.requireContext(), fbUserSession5, 66868);
                }
                str2 = "fbUserSession";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 19:
                return AbstractC165617oR.A0l((Fragment) this.A00, 132832);
            case 20:
                C6T c6t2 = (C6T) this.A00;
                if (c6t2.getContext() != null) {
                    AbstractC272018e.A05(81947);
                    FbUserSession fbUserSession6 = c6t2.A00;
                    if (fbUserSession6 != null) {
                        D3m.A00(AbstractC22352AkD.A09(c6t2), fbUserSession6, C9ZC.A03, null, null);
                    }
                    str2 = "fbUserSession";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 21:
                C6T c6t3 = (C6T) this.A00;
                FbUserSession fbUserSession7 = c6t3.A00;
                if (fbUserSession7 != null) {
                    return C1C7.A02(c6t3.requireContext(), fbUserSession7, 16586);
                }
                str2 = "fbUserSession";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 22:
                AbstractC272018e.A05(147652);
                FbUserSession fbUserSession8 = ((C6T) this.A00).A00;
                if (fbUserSession8 != null) {
                    C26076CQt c26076CQt = new C26076CQt();
                    c26076CQt.A00 = A00(fbUserSession8, 23);
                    avatarCoinFlipRepository = c26076CQt;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return avatarCoinFlipRepository;
                }
                str2 = "fbUserSession";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 23:
                AbstractC272018e.A05(67686);
                return new C141316jM((FbUserSession) this.A00);
            case 24:
                SocialStickersDisclaimerFragment socialStickersDisclaimerFragment = ((C24328Be1) this.A00).A01.A00;
                C26290Caz c26290Caz = SocialStickersDisclaimerFragment.A05;
                C0M4 c0m4 = socialStickersDisclaimerFragment.A00;
                if (c0m4 == null) {
                    str2 = "interactor";
                } else {
                    C141246jD c141246jD = (C141246jD) c0m4.get();
                    c141246jD.A01 = true;
                    MailboxFeature mailboxFeature = (MailboxFeature) ((C141316jM) c141246jD.A03.getValue()).A03.getValue();
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C22463Am3.A00(mailboxFeature, mailboxFutureImplA04, 8), false);
                    if (socialStickersDisclaimerFragment.A01 != null) {
                        Object value = socialStickersDisclaimerFragment.A04.getValue();
                        C24750yX.A0G(value, 0);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "avatar_privacy_bottom_sheet_disclaimer_impression");
                        if (!c62112rgA0A.isSampled()) {
                            return null;
                        }
                        if (value.equals(DisclaimerTriggerSource.StickerTrayOpen.A00)) {
                            str3 = "sticker_tray_opened";
                        } else if (value instanceof DisclaimerTriggerSource.StickerReceive) {
                            str3 = "social_sticker_received";
                        } else if (value.equals(DisclaimerTriggerSource.StickerSend.A00)) {
                            str3 = "social_sticker_sent";
                        } else {
                            if (!value.equals(DisclaimerTriggerSource.DxmaTap.A00)) {
                                throw C18N.A16();
                            }
                            str3 = "dxma_tapped";
                        }
                        AbstractC93734aB.A1M(c62112rgA0A, str3);
                        AbstractC22361AkM.A17(c62112rgA0A);
                        c62112rgA0A.Beo();
                        return null;
                    }
                    str2 = "logger";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 25:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                return (bundle == null || (parcelable = bundle.getParcelable("arg_disclaimer_trigger_source")) == null) ? DisclaimerTriggerSource.StickerTrayOpen.A00 : parcelable;
            case 26:
                C6P c6p = ((C24329Be2) this.A00).A02.A00;
                c6p.A05.getValue();
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "avatar_privacy_settings_screen_tap_learn_more");
                if (c62112rgA0A2.isSampled()) {
                    AbstractC22361AkM.A17(c62112rgA0A2);
                    c62112rgA0A2.Beo();
                }
                GTB gtb = (GTB) c6p.A04.getValue();
                FbUserSession fbUserSession9 = c6p.A00;
                if (fbUserSession9 != null) {
                    AbstractC22355AkG.A13(c6p.getContext(), fbUserSession9, gtb, "https://www.messenger.com/help/440676478272953");
                    return C0Es.A00;
                }
                str2 = "fbUserSession";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 27:
                Bundle bundle2 = ((Fragment) this.A00).mArguments;
                Serializable serializable = bundle2 != null ? bundle2.getSerializable("arg_entry_point") : null;
                C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.avatar.socialstickers.logging.PrivacyScreenEntryPoint");
                return serializable;
            case 28:
                C6P c6p2 = (C6P) this.A00;
                FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(c6p2, c6p2.A01);
                EnumC25912CJk enumC25912CJk = (EnumC25912CJk) c6p2.A03.getValue();
                int iA04 = AbstractC93754aD.A04(fbUserSessionA0C, enumC25912CJk, 1);
                AbstractC272018e.A05(147652);
                C26076CQt c26076CQt2 = new C26076CQt();
                c26076CQt2.A00 = A00(fbUserSessionA0C, 23);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C22G c22g = (C22G) C272118f.A01(67682);
                C27686Czv c27686Czv = (C27686Czv) AbstractC272018e.A05(82817);
                C18P.A1K(c22g, c27686Czv);
                C23121AxX c23121AxX = new C23121AxX();
                c23121AxX.A02 = fbUserSessionA0C;
                c23121AxX.A06 = c26076CQt2;
                c23121AxX.A03 = c22g;
                c23121AxX.A04 = c27686Czv;
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                c23121AxX.A01 = mutableLiveDataA0A;
                c23121AxX.A00 = mutableLiveDataA0A;
                ((C141316jM) c26076CQt2.A00.getValue()).A00(C22557Anc.A01(C22557Anc.A01(c23121AxX, 24), 20));
                C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(981));
                if (c62112rgA0A3.isSampled()) {
                    AbstractC22361AkM.A17(c62112rgA0A3);
                    int iOrdinal = enumC25912CJk.ordinal();
                    if (iOrdinal == 0) {
                        str = "bottom_sheet_disclaimer";
                    } else if (iOrdinal == 1) {
                        str = "user_settings";
                    } else if (iOrdinal == 3) {
                        str = "deeplink";
                    } else {
                        if (iOrdinal != iA04) {
                            throw C18N.A16();
                        }
                        str = "avatar_details";
                    }
                    AbstractC93734aB.A1M(c62112rgA0A3, str);
                    c62112rgA0A3.Beo();
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23121AxX;
            case 29:
                StickerSuggestionsRepository stickerSuggestionsRepository = (StickerSuggestionsRepository) this.A00;
                C273418w.A0G(stickerSuggestionsRepository.A01);
                FbUserSession fbUserSession10 = stickerSuggestionsRepository.A00;
                return AbstractC29061Hl.A06(fbUserSession10, C18N.A1X(C1CO.A0A(fbUserSession10), 36320339401523451L) ? 82845 : 82846);
            case 30:
                C24969BoM c24969BoM = (C24969BoM) this.A00;
                int[] iArr3 = C24969BoM.A04;
                C23136Axn c23136Axn = (C23136Axn) c24969BoM.A01.A00.getValue();
                C6XW c6xw = c23136Axn.A02;
                FbUserSession fbUserSession11 = c23136Axn.A00;
                C24750yX.A0G(fbUserSession11, 0);
                C6XW.A00(c6xw).A03(fbUserSession11, C5U1.A00, true);
                return null;
            case 31:
                return this.A00;
            case 32:
                return AbstractC22353AkE.A0t(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC22360AkL.A0I(this.A00);
            case 34:
                AbstractC272018e.A05(147669);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment2 = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession12 = baseMigBottomSheetDialogFragment2.fbUserSession;
                Context contextRequireContext = baseMigBottomSheetDialogFragment2.requireContext();
                C24750yX.A0G(fbUserSession12, 1);
                DGW dgw = new DGW();
                dgw.A01 = fbUserSession12;
                dgw.A00 = contextRequireContext;
                avatarCoinFlipRepository = dgw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return avatarCoinFlipRepository;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66204);
            case 36:
                AbstractC272018e.A05(67771);
                AnonymousClass622 anonymousClass622 = (AnonymousClass622) this.A00;
                AnonymousClass289 anonymousClass289 = AnonymousClass622.A07;
                return new C173998Ak(anonymousClass622.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C9WU c9wu = (C9WU) this.A00;
                AnonymousClass289 anonymousClass2892 = C9WU.A0H;
                return ((C112095Na) AbstractC29061Hl.A06(c9wu.A01, 68019)).A00(c9wu.A0D);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C26766CjD c26766CjD = ((C206769rK) this.A00).A00;
                if (c26766CjD != null) {
                    C9WU.A00(c26766CjD.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC272018e.A05(67771);
                C5OH c5oh = (C5OH) this.A00;
                AnonymousClass289 anonymousClass2893 = C5OH.A0A;
                return new C173998Ak(c5oh.A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC272018e.A05(67771);
                C140376hY c140376hY = (C140376hY) this.A00;
                AnonymousClass289 anonymousClass2894 = C140376hY.A0C;
                return new C173998Ak(c140376hY.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C26767CjE c26767CjE = ((C27489Cvy) this.A00).A00;
                if (c26767CjE != null) {
                    C140376hY c140376hY2 = c26767CjE.A00;
                    AnonymousClass289 anonymousClass2895 = C140376hY.A0C;
                    c140376hY2.A0A = true;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C27489Cvy c27489Cvy = (C27489Cvy) this.A00;
                c27489Cvy.A01 = null;
                c27489Cvy.A00 = null;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C5OG c5og = (C5OG) this.A00;
                return ((C112095Na) AbstractC29061Hl.A06(c5og.A02, 68019)).A00(c5og.A08);
            case 44:
                Context contextA0C = AbstractC165647oU.A0C(this.A00);
                C26077CQu c26077CQu = new C26077CQu();
                c26077CQu.A00 = contextA0C;
                avatarCoinFlipRepository = c26077CQu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return avatarCoinFlipRepository;
            case 45:
                final C5OE c5oe = (C5OE) this.A00;
                return new InterfaceC36417HRx() { // from class: X.89n
                    @Override // p000X.HRT
                    public void onError(Throwable th) {
                    }

                    @Override // p000X.InterfaceC36417HRx
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        AbstractCollection abstractCollection = (AbstractCollection) obj;
                        C24750yX.A0G(abstractCollection, 0);
                        C5OE c5oe2 = c5oe;
                        String str4 = ((FbUserSessionImpl) ((C19p) C273418w.A0D(c5oe2.A04)).A02()).A02;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = abstractCollection.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (!C24750yX.areEqual(str4, ((LiveLocationSharer) next).A04)) {
                                arrayListA0t.add(next);
                            }
                        }
                        ImmutableList.Builder builder = ImmutableList.builder();
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            builder.add((Object) C18N.A0a(((LiveLocationSharer) it2.next()).A04));
                        }
                        ImmutableList immutableListA01 = C1C4.A01(builder);
                        Future future = c5oe2.A03;
                        if (future != null) {
                            future.cancel(false);
                        }
                        c5oe2.A03 = C2AA.A02(new C187318rZ((Function1) new C22557Anc(c5oe2, 33), 4), ((C114305Yu) C273418w.A0D(c5oe2.A05)).A00(immutableListA01).A00(), C273418w.A0E(c5oe2.A06));
                    }
                };
            case 46:
                return new C1737489j((C5OE) this.A00);
            case 47:
                AbstractC272018e.A05(67771);
                C5O6 c5o6 = (C5O6) this.A00;
                AnonymousClass289 anonymousClass2896 = C5O6.A09;
                return new C173998Ak(c5o6.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC272018e.A05(67771);
                C1281961x c1281961x = (C1281961x) this.A00;
                AnonymousClass289 anonymousClass2897 = C1281961x.A08;
                return new C173998Ak(c1281961x.A00);
            default:
                C24330Be3 c24330Be3 = (C24330Be3) this.A00;
                C142566lf c142566lf = c24330Be3.A03;
                InterfaceC22212Ahp interfaceC22212Ahp = c24330Be3.A01;
                Long l = c142566lf.A0E;
                if (l == null && c142566lf.A0F == null) {
                    immutableListBuild = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (l != null) {
                        long jLongValue = l.longValue();
                        String str4 = c142566lf.A0I;
                        MFO mfo = c142566lf.A02 != 1 ? MFO.SECONDARY : MFO.PRIMARY;
                        int i = c142566lf.A01;
                        String str5 = c142566lf.A0J;
                        C24750yX.A0C(str5);
                        HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
                        C24750yX.A0C(heterogeneousMapA00);
                        builder.add((Object) new C27294Cs9(new ViewOnClickListenerC27919DEs(interfaceC22212Ahp, heterogeneousMapA00, str5, i, jLongValue), mfo, str4));
                    }
                    Long l2 = c142566lf.A0F;
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue();
                        String str6 = c142566lf.A0K;
                        MFO mfo2 = c142566lf.A03 != 1 ? MFO.SECONDARY : MFO.PRIMARY;
                        int i2 = c142566lf.A01;
                        String str7 = c142566lf.A0L;
                        C24750yX.A0C(str7);
                        HeterogeneousMap heterogeneousMapA002 = c142566lf.A00();
                        C24750yX.A0C(heterogeneousMapA002);
                        builder.add((Object) new C27294Cs9(new ViewOnClickListenerC27919DEs(interfaceC22212Ahp, heterogeneousMapA002, str7, i2, jLongValue2), mfo2, str6));
                    }
                    immutableListBuild = builder.build();
                }
                C24750yX.A0C(immutableListBuild);
                return immutableListBuild;
        }
    }
}
