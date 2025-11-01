package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bizrtc.pagertcsettings.PageAudioAndVideoCallsSettingActivity;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.navigation.home.drawer.events.handlers.interop.ThirdPartyChatsOptInStateEventHandler;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.base.ThreadSettingsNotificationsRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow;
import com.facebook.messaging.payments.p2m.qrscanner.QRScannerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.collect.SingletonImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AlF */
/* loaded from: classes6.dex */
public final class C22415AlF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f894$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22415AlF(Object obj, int i) {
        super(0);
        this.f894$t = i;
        this.A00 = obj;
    }

    public static C22415AlF A00(Object obj, int i) {
        return new C22415AlF(obj, i);
    }

    public static boolean A01(C0M4 c0m4) {
        return ((FbSharedPreferences) c0m4.get()).Ac7(DPA.A00().A06(AbstractC93724aA.A00(333)), false);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C27802D5c c27802D5c;
        C2KO c2ko;
        NuxFragment nuxFragment;
        String str;
        switch (this.f894$t) {
            case 0:
                AbstractC22352AkD.A1S(this.A00);
                return C0Es.A00;
            case 1:
                C27854DAh c27854DAh = (C27854DAh) this.A00;
                c27854DAh.A0F = null;
                C27854DAh.A02(c27854DAh);
                return C0Es.A00;
            case 2:
                C27854DAh c27854DAh2 = (C27854DAh) this.A00;
                C273418w.A0G(c27854DAh2.A07);
                Context contextA00 = C41681s6.A00(c27854DAh2.A0B);
                MigColorScheme migColorScheme = c27854DAh2.A0E;
                C24750yX.A0I(contextA00, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(contextA00, migColorScheme);
                c23061AwO.A04();
                c23061AwO.A0M(2132034620);
                c23061AwO.A05(2132025970);
                DDF.A04(c23061AwO, c27854DAh2, MinidumpReader.MODULE_FULL_SIZE, 2132021600);
                c23061AwO.A07(DialogInterfaceOnClickListenerC27910DCy.A00);
                c23061AwO.A03();
                return C0Es.A00;
            case 3:
                C27854DAh c27854DAh3 = (C27854DAh) this.A00;
                if (C27854DAh.A05(c27854DAh3)) {
                    ((C34419GQl) C273418w.A0D(c27854DAh3.A08)).A03(c27854DAh3.A04);
                    C27854DAh.A03(c27854DAh3, AbstractC93744aC.A0k(AbstractC165607oQ.A09(c27854DAh3.A0B), 2132032578));
                    DP8 dp8 = new DP8(c27854DAh3, 2);
                    Long l = c27854DAh3.A0J;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        C34422GQo c34422GQo = (C34422GQo) C273418w.A0D(c27854DAh3.A09);
                        EditText editText = c27854DAh3.A02;
                        if (editText != null) {
                            String strA0p = AbstractC22356AkH.A0p(editText);
                            EditText editText2 = c27854DAh3.A01;
                            if (editText2 != null) {
                                c34422GQo.A08(dp8, c27854DAh3.A0F, strA0p, AbstractC22356AkH.A0p(editText2), jLongValue);
                            }
                            str = "messageText";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        str = "titleText";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                return C0Es.A00;
            case 4:
                C27854DAh c27854DAh4 = (C27854DAh) this.A00;
                if (C27854DAh.A05(c27854DAh4)) {
                    ((C34419GQl) C273418w.A0D(c27854DAh4.A08)).A03(c27854DAh4.A04);
                    C27854DAh.A03(c27854DAh4, AbstractC93744aC.A0k(AbstractC165607oQ.A09(c27854DAh4.A0B), 2132032578));
                    DP8 dp82 = new DP8(c27854DAh4, 3);
                    C34422GQo c34422GQo2 = (C34422GQo) C273418w.A0D(c27854DAh4.A09);
                    EditText editText3 = c27854DAh4.A02;
                    if (editText3 != null) {
                        String strA0p2 = AbstractC22356AkH.A0p(editText3);
                        EditText editText4 = c27854DAh4.A01;
                        if (editText4 != null) {
                            c34422GQo2.A07(dp82, c27854DAh4.A0F, strA0p2, AbstractC22356AkH.A0p(editText4));
                        }
                        str = "messageText";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str = "titleText";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 5:
                C27854DAh c27854DAh5 = (C27854DAh) this.A00;
                c27854DAh5.A0G.ARf(RequestHideSoftInput.A03);
                FKM fkm = FKM.A03;
                CropImageParams cropImageParams = new CropImageParams();
                C5VO c5vo = C5VO.A0G;
                new SingletonImmutableSet(c5vo);
                PickMediaDialogFragment pickMediaDialogFragmentA06 = PickMediaDialogFragment.A06(new PickMediaDialogParams(cropImageParams, fkm, null, new SingletonImmutableSet(c5vo), false));
                pickMediaDialogFragmentA06.A08 = new C28146DNw(c27854DAh5, 4);
                AbstractC26430CdL.A00(pickMediaDialogFragmentA06, c27854DAh5.A03);
                return C0Es.A00;
            case 6:
                C27854DAh c27854DAh6 = ((C25251Bt6) this.A00).A02;
                EditText editText5 = c27854DAh6.A01;
                str = "messageText";
                if (editText5 != null) {
                    TextWatcher textWatcher = c27854DAh6.A00;
                    if (textWatcher == null) {
                        str = "messageTextWatcher";
                    } else {
                        editText5.removeTextChangedListener(textWatcher);
                        EditText editText6 = c27854DAh6.A02;
                        if (editText6 != null) {
                            editText6.getText().clear();
                            EditText editText7 = c27854DAh6.A01;
                            if (editText7 != null) {
                                editText7.getText().clear();
                                TextInputLayout textInputLayout = c27854DAh6.A0H;
                                if (textInputLayout == null) {
                                    str = "messageContainer";
                                } else {
                                    textInputLayout.A0Y(null);
                                    LithoView lithoView = c27854DAh6.A0C;
                                    if (lithoView != null) {
                                        lithoView.A10(null);
                                        c27854DAh6.A0K = false;
                                        c27854DAh6.A0F = null;
                                        c27854DAh6.A0J = null;
                                        c27854DAh6.A05 = null;
                                        return C0Es.A00;
                                    }
                                    str = "lithoView";
                                }
                            }
                        } else {
                            str = "titleText";
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                return AbstractC272018e.A07(AbstractC165617oR.A09(this.A00), 66826);
            case 8:
                return ((C34422GQo) this.A00).A03();
            case 9:
                return AbstractC29061Hl.A06(((C31969EwZ) this.A00).A01, 83014);
            case 10:
                return AbstractC93744aC.A0P(((C31969EwZ) this.A00).A02.A02);
            case 11:
                return new C35695Gyt(this.A00, 4);
            case 12:
                InterfaceC44551KyX interfaceC44551KyX = (InterfaceC44551KyX) AbstractC22354AkF.A0w(this.A00);
                if (interfaceC44551KyX != null) {
                    interfaceC44551KyX.cancel();
                }
                return C0Es.A00;
            case 13:
                ((C24792BlV) this.A00).A03.A01.A1k();
                return C0Es.A00;
            case 14:
            case 20:
                return Float.valueOf(C27826D8i.A00.A01(AbstractC22358AkJ.A0E(((C479229a) this.A00).A06)));
            case 15:
            case 21:
                return Boolean.valueOf(AbstractC49292Ff.A00(AbstractC165617oR.A09(this.A00)));
            case 16:
                return Float.valueOf(AbstractC165617oR.A00(AbstractC22358AkJ.A0E(((C479229a) this.A00).A06), AbstractC22353AkE.A01()) * 4.0f);
            case 17:
                C22994Av5 c22994Av5 = (C22994Av5) this.A00;
                C22994Av5 c22994Av52 = C22994Av5.$redex_init_class;
                InterfaceC30085E7w interfaceC30085E7w = c22994Av5.A07;
                if (!(interfaceC30085E7w instanceof C152617Bx) || interfaceC30085E7w == null) {
                    return null;
                }
                LightColorScheme.A00();
                MigColorScheme migColorScheme2 = c22994Av5.A08;
                C24750yX.A0G(migColorScheme2, 0);
                EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                return new C1087458v(migColorScheme2, enumC45451zD.A00(), enumC45451zD.A00(), 0, 0);
            case 18:
                return AbstractC272018e.A07(AbstractC165617oR.A09(this.A00), 83037);
            case 19:
                return Float.valueOf(C27826D8i.A00(AbstractC22358AkJ.A0E(((C479229a) this.A00).A06)));
            case 22:
                return Integer.valueOf(((int) TypedValue.applyDimension(1, 0.8f, AbstractC22358AkJ.A0J(((C479229a) this.A00).A06))) * 2);
            case 23:
                return AbstractC29061Hl.A06(((ThirdPartyChatsOptInStateEventHandler) this.A00).A01, 82339);
            case 24:
                AbstractC140106h3 abstractC140106h3 = (AbstractC140106h3) this.A00;
                Context contextRequireContext = abstractC140106h3.requireContext();
                C33843Fwl c33843Fwl = new C33843Fwl(abstractC140106h3);
                View view = abstractC140106h3.mView;
                if (view == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                C0X0 c0x0 = abstractC140106h3.mFragmentManager;
                FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
                FbUserSession fbUserSession = abstractC140106h3.A00;
                if (fbUserSession != null) {
                    return C33845Fwn.A00(contextRequireContext, c0x0, fbUserSession, interfaceC875145mA00, c33843Fwl);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 25:
                return AbstractC140106h3.A01((AbstractC140106h3) this.A00);
            case 26:
                AbstractC140106h3 abstractC140106h32 = (AbstractC140106h3) this.A00;
                Context contextRequireContext2 = abstractC140106h32.requireContext();
                C22598AoH c22598AoH = new C22598AoH(abstractC140106h32, 0);
                FolderNameDrawerFolderKey folderNameDrawerFolderKey2 = AbstractC140106h3.A0U;
                FbUserSession fbUserSession2 = abstractC140106h32.A00;
                if (fbUserSession2 != null) {
                    return C26962CmQ.A00(contextRequireContext2, fbUserSession2, c22598AoH);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 27:
                C0M4 c0m4 = ((DPA) this.A00).A00.A00;
                Set<C28051Cd> setAvC = ((C19F) C18N.A0R(c0m4)).AvC(DPA.A00());
                TreeSet treeSet = new TreeSet();
                for (C28051Cd c28051CdA00 : setAvC) {
                    if (!(c28051CdA00 instanceof C28061Ce)) {
                        C28081Cg c28081Cg = C28061Ce.A01;
                        C24750yX.A0G(c28051CdA00, 0);
                        c28051CdA00 = C28081Cg.A00(c28051CdA00, c28081Cg);
                    }
                    treeSet.add(c28051CdA00);
                }
                boolean z = !treeSet.isEmpty();
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28061Ce c28061CeA00 = DPA.A00();
                String strA00 = AbstractC93724aA.A00(333);
                boolean zAc7 = fbSharedPreferencesA0R.Ac7(c28061CeA00.A06(strA00), false);
                boolean zA01 = A01(c0m4);
                boolean zA012 = A01(c0m4);
                boolean zA013 = A01(c0m4);
                C18N.A0R(c0m4).Ac7(DPA.A00().A06(strA00), false);
                return new C23912BQp(z, zAc7, zA01, zA012, zA013, A01(c0m4), A01(c0m4), A01(c0m4));
            case 28:
                return C00F.A00(((DP9) this.A00).A00);
            case 29:
                ((E98) this.A00).Bp5();
                return C0Es.A00;
            case 30:
            case 32:
                nuxFragment = (NuxFragment) this.A00;
                nuxFragment.A1e(null, null);
                return C0Es.A00;
            case 31:
                nuxFragment = (NuxFragment) this.A00;
                Intent intentA0E = C18N.A0E(nuxFragment.getContext(), PageAudioAndVideoCallsSettingActivity.class);
                intentA0E.putExtra(ECE.A00(669), EnumC32456FKy.A02);
                AbstractC10200Or.A09(nuxFragment.getContext(), intentA0E);
                nuxFragment.A1e(null, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                String lowerCase = ((AbstractC30199ECs) this.A00).A04().toLowerCase(Locale.ROOT);
                C24750yX.A0C(lowerCase);
                return new C28051Cd(AbstractC10760Rg.A0k("/notifications/banner/", lowerCase, "/last_impression_log_time"));
            case 34:
                ThreadSettingsNotificationsRow threadSettingsNotificationsRow = (ThreadSettingsNotificationsRow) this.A00;
                C273418w.A0G(threadSettingsNotificationsRow.A03);
                return GFP.A00(threadSettingsNotificationsRow.A00, threadSettingsNotificationsRow.A01, threadSettingsNotificationsRow.A02, threadSettingsNotificationsRow.A04, threadSettingsNotificationsRow.A05, threadSettingsNotificationsRow.A06, threadSettingsNotificationsRow.A07);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow threadSettingsThreadLevelCustomizingDisabledNotificationsRow = (ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow) this.A00;
                C273418w.A0G(threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A03);
                return GFP.A00(threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A00, threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A01, threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A02, threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A04, threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A05, threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A06, threadSettingsThreadLevelCustomizingDisabledNotificationsRow.A07);
            case 36:
                ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow threadSettingsThreadLevelCustomizingEnabledNotificationsRow = (ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow) this.A00;
                C273418w.A0G(threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A03);
                return GFP.A00(threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A00, threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A01, threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A02, threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A04, threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A05, threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A06, threadSettingsThreadLevelCustomizingEnabledNotificationsRow.A07);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                QRScannerFragment.A06((QRScannerFragment) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((Bs5) this.A00).A08.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C23193Ayl(((C24822Blz) this.A00).A01, 3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C27096Con(((C24822Blz) this.A00).A08, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C120685mW c120685mW = new C120685mW();
                Iterator itA10 = AbstractC22353AkE.A10(((C24394Bf5) this.A00).A00.A00);
                while (itA10.hasNext()) {
                    BTJ btj = (BTJ) itA10.next();
                    c120685mW.A02(btj.A02 ? new BTS(C0RG.A01, C0RG.A00, 7) : null, (CharSequence) btj.A01);
                }
                return c120685mW.A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24516Bh3 c24516Bh3 = (C24516Bh3) this.A00;
                InterfaceC875145m interfaceC875145m = c24516Bh3.A01.A03;
                if (interfaceC875145m.Baj()) {
                    C2KN c2kn = C2KN.A0O;
                    B44 b44 = new B44();
                    AbstractC22362AkN.A18(b44, c2kn);
                    interfaceC875145m.DA5(b44, B44.__redex_internal_original_name);
                }
                c27802D5c = (C27802D5c) C273418w.A0D(c24516Bh3.A00);
                c2ko = C2KO.A0B;
                c27802D5c.A02(EnumC81693qi.A1b, c2ko, C2KS.A06);
                return C0Es.A00;
            case 44:
                C24517Bh4 c24517Bh4 = (C24517Bh4) this.A00;
                InterfaceC875145m interfaceC875145m2 = c24517Bh4.A01.A03;
                if (interfaceC875145m2.Baj()) {
                    C2KN c2kn2 = C2KN.A0O;
                    B3b b3b = new B3b();
                    AbstractC22362AkN.A18(b3b, c2kn2);
                    interfaceC875145m2.DA5(b3b, B3b.__redex_internal_original_name);
                }
                c27802D5c = (C27802D5c) C273418w.A0D(c24517Bh4.A00);
                c2ko = C2KO.A0x;
                c27802D5c.A02(EnumC81693qi.A1b, c2ko, C2KS.A06);
                return C0Es.A00;
            case 45:
                ((C23106AxD) ((C23368B5o) this.A00).A0D.getValue()).A02();
                return C0Es.A00;
            case 46:
                C23106AxD c23106AxD = (C23106AxD) ((C23368B5o) this.A00).A0D.getValue();
                D96 d96A00 = c23106AxD.A03.A00((CLL) c23106AxD.A0A.getValue());
                if (d96A00 instanceof C5K) {
                    C5K c5k = (C5K) d96A00;
                    if (!c5k.A03.A00()) {
                        C27559CxY c27559CxY = (C27559CxY) C273418w.A0D(c5k.A04);
                        Context context = c5k.A00;
                        C43081up c43081upA13 = AbstractC22356AkH.A13(c5k.A01);
                        C24750yX.A0G(context, 0);
                        if (c27559CxY.A09 && c27559CxY.A0A && !c27559CxY.A0B) {
                            c27559CxY.A0B = true;
                            C27559CxY.A00(context, c27559CxY, c43081upA13, (int) ((C34841eo) C273418w.A0D(c27559CxY.A01)).A02(c27559CxY.A00));
                        }
                    }
                } else if (d96A00 instanceof C5L) {
                    C5L c5l = (C5L) d96A00;
                    if (c5l.A01 && !c5l.A09.A00() && !c5l.A04) {
                        c5l.A04 = true;
                        C5L.A00(c5l);
                    }
                }
                return C0Es.A00;
            case 47:
                C23368B5o c23368B5o = (C23368B5o) this.A00;
                Context contextRequireContext3 = c23368B5o.requireContext();
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(c23368B5o);
                FbUserSession fbUserSession3 = c23368B5o.A00;
                if (fbUserSession3 != null) {
                    C4CP c4cp = c23368B5o.A04;
                    if (c4cp == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C0K4 c0k4 = c23368B5o.A0D;
                    Object objA00 = ((C23106AxD) c0k4.getValue()).A03.A00(CLL.A03);
                    C24750yX.A0K(objA00, "null cannot be cast to non-null type com.facebook.messaging.peopletab.segments.usecase.StoryRingTileUpdater");
                    Object objA002 = ((C23106AxD) c0k4.getValue()).A03.A00(CLL.A02);
                    C24750yX.A0K(objA002, "null cannot be cast to non-null type com.facebook.messaging.peopletab.segments.usecase.StoryRingTileUpdater");
                    return new DAH(contextRequireContext3, c0x0A0C, c23368B5o, fbUserSession3, c4cp, (HNP) objA00, (HNP) objA002);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C23368B5o c23368B5o2 = (C23368B5o) this.A00;
                FbUserSession fbUserSession4 = c23368B5o2.A00;
                if (fbUserSession4 != null) {
                    return new C27972DGu(c23368B5o2, fbUserSession4);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 49:
                return this.A00;
        }
    }
}
