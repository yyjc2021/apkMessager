package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerFragment;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerSettingsFragment;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.messaging.msys.thread.aibot.citations.contextmenu.AiSearchCitationContextMenuArgs;
import com.facebook.messaging.msys.thread.aibot.citations.contextmenu.AiSearchCitationContextMenuFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEndCallClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerMicrophoneIconTappedEvent;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akn */
/* loaded from: classes6.dex */
public final class C22387Akn extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f867$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22387Akn(Object obj, int i) {
        super(0);
        this.f867$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22387Akn(obj, i));
    }

    @NeverInline
    private final void A01() {
        C196029Lx c196029Lx = (C196029Lx) this.A00;
        InterfaceC30163EAx interfaceC30163EAx = c196029Lx.A03;
        if (interfaceC30163EAx != null) {
            interfaceC30163EAx.CFV();
        }
        C137236bs c137236bs = c196029Lx.A04;
        boolean z = c196029Lx.A06;
        AiVoiceComposerMicrophoneIconTappedEvent aiVoiceComposerMicrophoneIconTappedEvent = new AiVoiceComposerMicrophoneIconTappedEvent();
        aiVoiceComposerMicrophoneIconTappedEvent.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, aiVoiceComposerMicrophoneIconTappedEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C6QO c6qoA07;
        String str;
        AddYoursParticipationViewerFragment addYoursParticipationViewerFragment;
        switch (this.f867$t) {
            case 0:
            case 1:
            case 2:
                AbstractC22352AkD.A1S(this.A00);
                return C0Es.A00;
            case 3:
                AddYoursParticipationViewerFragment addYoursParticipationViewerFragment2 = (AddYoursParticipationViewerFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                addYoursParticipationViewerFragment2.A00 = true;
                addYoursParticipationViewerFragment = addYoursParticipationViewerFragment2;
                addYoursParticipationViewerFragment.A0z();
                return C0Es.A00;
            case 4:
                AddYoursParticipationViewerFragment addYoursParticipationViewerFragment3 = (AddYoursParticipationViewerFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) addYoursParticipationViewerFragment3.A02.getValue();
                addYoursParticipationViewerFragment = addYoursParticipationViewerFragment3;
                if (messengerStoryViewerLoggerData != null) {
                    D8M.A00(addYoursParticipationViewerFragment3.A01).A01(EnumC81693qi.A0O, C2KN.A05, C2KO.A08, C2KS.A06, messengerStoryViewerLoggerData);
                    addYoursParticipationViewerFragment = addYoursParticipationViewerFragment3;
                }
                addYoursParticipationViewerFragment.A0z();
                return C0Es.A00;
            case 5:
                AddYoursParticipationViewerFragment addYoursParticipationViewerFragment4 = (AddYoursParticipationViewerFragment) this.A00;
                C33331bj c33331bj3 = BaseMigBottomSheetDialogFragment.A00;
                C0K4 c0k4 = addYoursParticipationViewerFragment4.A02;
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData2 = (MessengerStoryViewerLoggerData) c0k4.getValue();
                if (messengerStoryViewerLoggerData2 != null) {
                    D8M.A00(addYoursParticipationViewerFragment4.A01).A01(EnumC81693qi.A1g, C2KN.A05, C2KO.A0o, C2KS.A06, messengerStoryViewerLoggerData2);
                }
                C0K4 c0k42 = addYoursParticipationViewerFragment4.A03;
                String str2 = ((C23097Ax3) c0k42.getValue()).A02;
                if (str2 == null) {
                    str = "promptId";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                boolean z = ((BSk) ((C23097Ax3) c0k42.getValue()).A0F.getValue()).A02;
                boolean z2 = ((BSk) ((C23097Ax3) c0k42.getValue()).A0F.getValue()).A01;
                Object value = c0k4.getValue();
                AddYoursParticipationViewerSettingsFragment addYoursParticipationViewerSettingsFragment = new AddYoursParticipationViewerSettingsFragment();
                addYoursParticipationViewerSettingsFragment.setArguments(AbstractC22361AkM.A05("REQUEST_LOGGER_DATA", value, C18N.A17("sticker_id", str2), AbstractC22357AkI.A13(AbstractC93724aA.A00(426), z), AbstractC22357AkI.A13("attribution_disabled", z2)));
                addYoursParticipationViewerSettingsFragment.overrideColorScheme = addYoursParticipationViewerFragment4.overrideColorScheme;
                AbstractC26430CdL.A00(addYoursParticipationViewerSettingsFragment, addYoursParticipationViewerFragment4.getParentFragmentManager());
                return C0Es.A00;
            case 6:
                AddYoursParticipationViewerFragment addYoursParticipationViewerFragment5 = (AddYoursParticipationViewerFragment) this.A00;
                C33331bj c33331bj4 = BaseMigBottomSheetDialogFragment.A00;
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(addYoursParticipationViewerFragment5.A03);
                C22589Ao8.A09(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 1);
                return C0Es.A00;
            case 7:
            case 10:
            case 14:
            case 31:
                return this.A00;
            case 8:
            case 11:
            case 15:
            case 32:
                return AbstractC22353AkE.A0t(this.A00);
            case 9:
            case 12:
            case 16:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 13:
                ((InterfaceC44551KyX) this.A00).cancel();
                return C0Es.A00;
            case 17:
                ((C4d) this.A00).A03.A0v(false);
                return C0Es.A00;
            case 18:
                AbstractC22359AkK.A1N((C1075453g) this.A00);
                return C0Es.A00;
            case 19:
                MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) this.A00;
                return Boolean.valueOf(musicStickerPickerUiState != null ? musicStickerPickerUiState.A05 : false);
            case 20:
                MusicStickerPickerUiState musicStickerPickerUiState2 = (MusicStickerPickerUiState) this.A00;
                if (musicStickerPickerUiState2 != null) {
                    return Long.valueOf(musicStickerPickerUiState2.A01);
                }
                return null;
            case 21:
                C56369S3o c56369S3o = (C56369S3o) this.A00;
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c56369S3o.getContext());
                synchronized (C273418w.A0D(c56369S3o.A00)) {
                    C24750yX.A0G(fbUserSessionA0G, 0);
                    JYK jyk = (JYK) AbstractC272018e.A05(115206);
                    jyk.A03 = "messaging_reactions";
                    jyk.A01 = "ic_lwr_reactions_burst";
                    jyk.A01(R.raw.ic_lwr_reactions_burst);
                    jyk.A04 = true;
                    C55J c55jA00 = jyk.A00();
                    c6qoA07 = null;
                    try {
                        try {
                            c55jA00.A08(fbUserSessionA0G);
                            c6qoA07 = c55jA00.A07();
                        } catch (C79373mT e) {
                            C18960nH.A0I("BurstLwrKeyframesDocumentCache", "Couldn't load wave keyframe drawable", e);
                        }
                    } catch (IOException e2) {
                        C18960nH.A0I("BurstLwrKeyframesDocumentCache", "Couldn't load wave keyframe drawable", e2);
                    }
                }
                return c6qoA07;
            case 22:
                return new C28921Diw(this.A00, 4);
            case 23:
                return InterfaceC22548AnS.A00(new C1282762f(), ((C24850BmR) this.A00).A0E.A03, C0RG.A0b);
            case 24:
                return new AtomicBoolean(((C24850BmR) this.A00).A0C.A04);
            case 25:
                return InterfaceC22548AnS.A00(new C1282762f(), ((C24850BmR) this.A00).A0E.A03, C0RG.A0c);
            case 26:
                FbUserSession fbUserSession = C19p.A07;
                return C273418w.A04(((C22618Aod) this.A00).A05);
            case 27:
                return Boolean.valueOf(((C25693C4o) this.A00).A0I);
            case 28:
                return ((C22661ApN) this.A00).A01;
            case 29:
                C27339Csy c27339Csy = (C27339Csy) this.A00;
                C273418w.A0G(c27339Csy.A01);
                return C27698D0i.A00(c27339Csy.A00, (C2DT) C273418w.A0D(c27339Csy.A02), c27339Csy.A05);
            case 30:
                B49 b49 = (B49) this.A00;
                InterfaceC875145m interfaceC875145m = b49.A01;
                str = "contentViewManager";
                if (interfaceC875145m != null) {
                    if (interfaceC875145m.Baj()) {
                        InterfaceC875145m interfaceC875145m2 = b49.A01;
                        if (interfaceC875145m2 != null) {
                            interfaceC875145m2.Coh("disappearing_message_nux_fragment");
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 34:
                C72 c72 = (C72) this.A00;
                FbUserSession fbUserSession2 = c72.A01;
                if (fbUserSession2 == null) {
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                long j = c72.A00;
                ThreadKey threadKeyA01 = j < 0 ? null : c72.A03 ? ThreadKey.A01(j) : ThreadKey.A02(j);
                if (threadKeyA01 != null) {
                    return AbstractC22362AkN.A08(C23147Axz.class, C18N.A10(), C22660ApM.A00(fbUserSession2, threadKeyA01, 25));
                }
                throw AnonymousClass001.A0O();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC29061Hl.A06(C1BN.A08(AbstractC165627oS.A12(((LBl) this.A00).A03, 66268)), 69307);
            case 36:
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325690928290532L));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C26154CUj c26154CUj = (C26154CUj) this.A00;
                C100474md c100474md = (C100474md) C273418w.A0D(c26154CUj.A03);
                FbUserSession fbUserSession3 = c26154CUj.A00;
                Context context = FbInjector.A02;
                C24750yX.A0C(context);
                return c100474md.A00(context, fbUserSession3, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Parcelable parcelable = AbstractC22353AkE.A0E(this.A00).getParcelable(AbstractC93724aA.A00(583));
                if (parcelable == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC165627oS.A0L().A04(((Fragment) this.A00).mArguments);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AiSearchCitationContextMenuFragment aiSearchCitationContextMenuFragment = (AiSearchCitationContextMenuFragment) this.A00;
                C0K4 c0k43 = aiSearchCitationContextMenuFragment.A03;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) AbstractC22353AkE.A0j(c0k43);
                if (mobileConfigUnsafeContext.Ac4(72341104829798929L)) {
                    A0Z a0z = (A0Z) C273418w.A0D(aiSearchCitationContextMenuFragment.A00);
                    c0k43.getValue();
                    C0K4 c0k44 = aiSearchCitationContextMenuFragment.A02;
                    ThreadKey threadKey = ((AiSearchCitationContextMenuArgs) c0k44.getValue()).A00;
                    String str3 = ((AiSearchCitationContextMenuArgs) c0k44.getValue()).A02;
                    String str4 = ((AiSearchCitationContextMenuArgs) c0k44.getValue()).A03;
                    C24750yX.A0G(threadKey, 1);
                    A0Z.A00(threadKey, a0z, "COPY_META_AI_LINK", str4, str3, "NULL", "xma", null, 0L);
                }
                Object systemService = aiSearchCitationContextMenuFragment.requireContext().getApplicationContext().getSystemService("clipboard");
                C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                ClipboardManager clipboardManager = (ClipboardManager) systemService;
                C0K4 c0k45 = aiSearchCitationContextMenuFragment.A04;
                clipboardManager.setPrimaryClip(ClipData.newPlainText(AbstractC165597oP.A00(39), (((AISearchSource) c0k45.getValue()).A00 == null || !mobileConfigUnsafeContext.Ac4(72339824939502694L)) ? ((AISearchSource) c0k45.getValue()).A02 : ((AISearchSource) c0k45.getValue()).A00));
                AbstractC165617oR.A1T((C133746Pz) AbstractC22356AkH.A0l(aiSearchCitationContextMenuFragment, 49494), 2132020958);
                addYoursParticipationViewerFragment = aiSearchCitationContextMenuFragment;
                addYoursParticipationViewerFragment.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AiSearchCitationContextMenuFragment aiSearchCitationContextMenuFragment2 = (AiSearchCitationContextMenuFragment) this.A00;
                C0K4 c0k46 = aiSearchCitationContextMenuFragment2.A03;
                if (C18N.A1X(AbstractC22353AkE.A0j(c0k46), 72341104829798929L)) {
                    A0Z a0z2 = (A0Z) C273418w.A0D(aiSearchCitationContextMenuFragment2.A00);
                    c0k46.getValue();
                    C0K4 c0k47 = aiSearchCitationContextMenuFragment2.A02;
                    ThreadKey threadKey2 = ((AiSearchCitationContextMenuArgs) c0k47.getValue()).A00;
                    String str5 = ((AiSearchCitationContextMenuArgs) c0k47.getValue()).A02;
                    String str6 = ((AiSearchCitationContextMenuArgs) c0k47.getValue()).A03;
                    C24750yX.A0G(threadKey2, 1);
                    A0Z.A00(threadKey2, a0z2, "OPEN_META_AI_LINK", str6, str5, "NULL", "xma", null, 0L);
                }
                AbstractC165627oS.A0c().A02(aiSearchCitationContextMenuFragment2.requireContext(), AbstractC93734aB.A0F(((AISearchSource) aiSearchCitationContextMenuFragment2.A04.getValue()).A02), AbstractC165607oQ.A0C(c0k46));
                addYoursParticipationViewerFragment = aiSearchCitationContextMenuFragment2;
                addYoursParticipationViewerFragment.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((AiSearchCitationContextMenuArgs) ((AiSearchCitationContextMenuFragment) this.A00).A02.getValue()).A01;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C9MQ c9mq = (C9MQ) this.A00;
                InterfaceC30163EAx interfaceC30163EAx = c9mq.A08;
                if (interfaceC30163EAx != null) {
                    interfaceC30163EAx.Bfb();
                }
                AbstractC167517se.A02(c9mq.A09, new AiVoiceComposerEndCallClickEvent());
                return C0Es.A00;
            case 44:
                return AbstractC93754aD.A0O().A0A(EnumC34131dQ.A42, ((C9MQ) this.A00).A00);
            case 45:
                A01();
                return C0Es.A00;
            case 46:
                Integer num = ((C24949Bo2) this.A00).A00;
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                GradientDrawable gradientDrawable = new GradientDrawable();
                float[] fArr = new float[8];
                int i = 0;
                do {
                    fArr[i] = 100.0f;
                    i++;
                } while (i < 8);
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setColor(ColorStateList.valueOf(iIntValue));
                return gradientDrawable;
            case 47:
                return AbstractC22356AkH.A13(((C27793D4m) this.A00).A05);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C25694C4p c25694C4p = (C25694C4p) this.A00;
                Context contextA08 = AbstractC22353AkE.A08(c25694C4p.A00);
                FbUserSession fbUserSession4 = c25694C4p.A01;
                C24750yX.A0G(fbUserSession4, 0);
                return AbstractC40520JHn.A00(contextA08, fbUserSession4);
            case 49:
                return AbstractC22356AkH.A13(((AbstractC142366lK) this.A00).A02);
        }
    }
}
