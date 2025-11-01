package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pages.app.clicktomessengerads.reportedoutcomes.permissions.p084ui.fragments.ReportedOutcomesPermissionsFragment;
import com.facebook.pando.PandoBuildConfigFlatbufferAssetReaderJNI;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.musicpicker.fetcher.MusicListGraphQLOptimalFetcher;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwa */
/* loaded from: classes6.dex */
public final class C29681Dwa extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1511$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29681Dwa(Object obj, int i) {
        super(0);
        this.f1511$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29681Dwa(obj, i));
    }

    public static C29681Dwa A01(Object obj, int i) {
        return new C29681Dwa(obj, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:315:0x03dc, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A05(r4.fbUserSession), 72340576552883729L) != false) goto L316;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        ArrayList arrayListA1R;
        C1075453g c1075453g;
        Boolean boolA0K;
        List list;
        C0X0 c0x0;
        Bundle bundleA0G;
        C09Z c09z;
        C09Z c09z2;
        ReportedOutcomesPermissionsFragment reportedOutcomesPermissionsFragment;
        boolean z;
        String str;
        C2MQ c2mq;
        User user;
        C28298DTs c28298DTs;
        String str2;
        String str3;
        String strValueOf;
        C26177CWd c26177CWd;
        switch (this.f1511$t) {
            case 0:
            case 2:
            case 8:
                return AbstractC22353AkE.A0t(this.A00);
            case 1:
            case 3:
            case 9:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 4:
                Fragment fragment = (Fragment) this.A00;
                return C1g4.A01(fragment, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(fragment, 65552));
            case 5:
                CDA cda = (CDA) this.A00;
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(cda.A05);
                int iA0A = C18P.A0A(((CHM) cda).A02);
                C24750yX.A0G(fbUserSessionA0C, 1);
                C28304DTy c28304DTy = new C28304DTy();
                c28304DTy.A01 = fbUserSessionA0C;
                c28304DTy.A00 = iA0A;
                c26177CWd = c28304DTy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26177CWd;
            case 6:
                CDA cda2 = (CDA) this.A00;
                C0K4 c0k4 = cda2.A05;
                c0k4.getValue();
                if (C18N.A1X(C1CO.A08(), 36325544899402333L)) {
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k4);
                    String strA15 = cda2.A15();
                    if (strA15 == null) {
                        strA15 = "M4A";
                    }
                    C24750yX.A0G(fbUserSessionA0C2, 1);
                    C28297DTr c28297DTr = new C28297DTr();
                    c28297DTr.A00 = fbUserSessionA0C2;
                    c28297DTr.A02 = strA15;
                    c28297DTr.A01 = AbstractC22354AkF.A0B();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c28298DTs = c28297DTr;
                } else {
                    c28298DTs = new C28298DTs();
                }
                C28298DTs c28298DTs2 = c28298DTs;
                Bundle bundle = cda2.mArguments;
                C34415GQg c34415GQgA00 = C34415GQg.A00(bundle != null ? bundle.getBundle("utm") : null);
                C0GK c0gk = new C0GK();
                AbstractC26202CYj abstractC26202CYjA12 = cda2.A12();
                C24750yX.A0G(abstractC26202CYjA12, 0);
                c0gk.putAll(AbstractC93754aD.A0y("app_name_to_install", abstractC26202CYjA12.A01(), C18N.A17("package_name_to_install", abstractC26202CYjA12.A00())));
                c0gk.putAll(AbstractC33460Fpz.A00(c34415GQgA00));
                FragmentActivity fragmentActivityRequireActivity = cda2.requireActivity();
                Configuration configuration = Resources.getSystem().getConfiguration();
                C24750yX.A0C(configuration);
                String strA03 = D9R.A03(configuration);
                Configuration configuration2 = Resources.getSystem().getConfiguration();
                C24750yX.A0C(configuration2);
                String strA02 = D9R.A02(configuration2);
                Configuration configurationA0A = AbstractC165617oR.A0A(fragmentActivityRequireActivity);
                C24750yX.A0C(configurationA0A);
                String strA032 = D9R.A03(configurationA0A);
                Configuration configurationA0A2 = AbstractC165617oR.A0A(fragmentActivityRequireActivity);
                C24750yX.A0C(configurationA0A2);
                String strA022 = D9R.A02(configurationA0A2);
                try {
                    int i = AbstractC165617oR.A0A(fragmentActivityRequireActivity).uiMode & 48;
                    str2 = i != 16 ? i != 32 ? "system" : "dark" : "light";
                } catch (Exception unused) {
                    str2 = XplatRemoteAsset.UNKNOWN;
                }
                try {
                    int i2 = Resources.getSystem().getConfiguration().uiMode & 48;
                    str3 = i2 != 16 ? i2 != 32 ? "system" : "dark" : "light";
                } catch (Exception unused2) {
                    str3 = XplatRemoteAsset.UNKNOWN;
                }
                String strA01 = D9R.A01(fragmentActivityRequireActivity);
                String strA00 = D9R.A00(fragmentActivityRequireActivity);
                try {
                    int layoutDirection = AbstractC165617oR.A0A(fragmentActivityRequireActivity).getLayoutDirection();
                    strValueOf = layoutDirection != 0 ? layoutDirection != 1 ? layoutDirection != 2 ? layoutDirection != 3 ? String.valueOf(layoutDirection) : "locale" : "inherit" : "rtl" : "ltr";
                } catch (Exception unused3) {
                    strValueOf = XplatRemoteAsset.UNKNOWN;
                }
                C24750yX.A0G(strA01, 7);
                C0GK c0gk2 = new C0GK();
                c0gk2.put("system_language_locale", strA03);
                c0gk2.put("system_country_locale", strA02);
                c0gk2.put("application_language_locale", strA032);
                c0gk2.put("application_country_locale", strA022);
                c0gk2.put("application_theme", str2);
                c0gk2.put("system_theme", str3);
                c0gk2.put("application_resolution", strA01);
                c0gk2.put("application_density_qualifier", strA00);
                c0gk2.put("application_layout_direction", strValueOf);
                c0gk.putAll(c0gk2.A06());
                c0gk.put("application_theme", AbstractC41929Jru.A03(cda2.requireContext()) ? "dark" : "light");
                return new QOE(c28298DTs2, cda2.A04, cda2.A16(), c0gk.A06());
            case 7:
                return this.A00;
            case 10:
            case 12:
                reportedOutcomesPermissionsFragment = (ReportedOutcomesPermissionsFragment) this.A00;
                z = true;
                ReportedOutcomesPermissionsFragment.A02(reportedOutcomesPermissionsFragment, z);
                return C0Es.A00;
            case 11:
            case 13:
                reportedOutcomesPermissionsFragment = (ReportedOutcomesPermissionsFragment) this.A00;
                z = false;
                ReportedOutcomesPermissionsFragment.A02(reportedOutcomesPermissionsFragment, z);
                return C0Es.A00;
            case 14:
                C27254CrS c27254CrS = (C27254CrS) this.A00;
                return PandoBuildConfigFlatbufferAssetReaderJNI.createFromAssetManager(c27254CrS.A01, c27254CrS.A00);
            case 15:
                AssetManager assets = ((Context) this.A00).getAssets();
                C24750yX.A0C(assets);
                C26177CWd c26177CWd2 = new C26177CWd();
                c26177CWd2.A00 = assets;
                c26177CWd2.A01 = C18N.A10();
                c26177CWd = c26177CWd2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26177CWd;
            case 16:
                return C00F.A00(((C27183CqE) this.A00).A00);
            case 17:
                return C18P.A0b(C1CO.A03(), 72340211477123562L);
            case 18:
                NotePromptsLoader notePromptsLoader = (NotePromptsLoader) this.A00;
                C273418w.A0G(notePromptsLoader.A05);
                return Double.valueOf(((MobileConfigUnsafeContext) C1CO.A05(notePromptsLoader.A01)).AkV(C1DO.A0A, 73185001487007936L) * 1000.0d);
            case 19:
                NotePromptsLoader notePromptsLoader2 = (NotePromptsLoader) this.A00;
                C273418w.A0G(notePromptsLoader2.A05);
                return Integer.valueOf((int) C18N.A0A(C1DO.A0A, C1CO.A05(notePromptsLoader2.A01), 72622051533652926L));
            case 20:
                BS3 bs3 = (BS3) this.A00;
                ThreadKey threadKey = bs3.A05;
                if (threadKey == null) {
                    return null;
                }
                c2mq = new C2MQ();
                c2mq.A0i = threadKey;
                c2mq.A0c = EnumC28011By.A0M;
                user = bs3.A07;
                C24750yX.A0G(user, 0);
                ParticipantInfo participantInfo = new ParticipantInfo(user);
                C2ME c2me = new C2ME();
                c2me.A05 = participantInfo;
                c2mq.A0D(ImmutableList.m411of((Object) new ThreadParticipant(c2me)));
                return new ThreadSummary(c2mq);
            case 21:
                BRQ brq = (BRQ) this.A00;
                ThreadKey threadKey2 = brq.A03;
                if (threadKey2 == null) {
                    return null;
                }
                c2mq = new C2MQ();
                c2mq.A0i = threadKey2;
                c2mq.A0c = EnumC28011By.A0M;
                user = brq.A06;
                C24750yX.A0G(user, 0);
                ParticipantInfo participantInfo2 = new ParticipantInfo(user);
                C2ME c2me2 = new C2ME();
                c2me2.A05 = participantInfo2;
                c2mq.A0D(ImmutableList.m411of((Object) new ThreadParticipant(c2me2)));
                return new ThreadSummary(c2mq);
            case 22:
                return new C27541Cwy(AnonymousClass001.A09(), new C29977E3s(this.A00, 34), 300L);
            case 23:
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = ((C25114Bqh) this.A00).A07.A00;
                C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
                if (!musicPickerBottomSheetFragment.A0C && !((C34631eO) musicPickerBottomSheetFragment.A0I.getValue()).A00()) {
                    MusicListGraphQLOptimalFetcher musicListGraphQLOptimalFetcher = musicPickerBottomSheetFragment.A05;
                    if (musicListGraphQLOptimalFetcher == null) {
                        str = "musicListGraphQLOptimalFetcher";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (musicListGraphQLOptimalFetcher.A06) {
                        MusicPickerBottomSheetFragment.A06(musicPickerBottomSheetFragment, EnumC25902CJa.A04);
                        MusicPickerBottomSheetFragment.A0B(musicPickerBottomSheetFragment, true);
                    }
                }
                return C0Es.A00;
            case 24:
                c1075453g = (C1075453g) this.A00;
                boolA0K = AnonymousClass001.A0K();
                c1075453g.A01(boolA0K);
                return C0Es.A00;
            case 25:
                return ((C25114Bqh) this.A00).A08;
            case 26:
                ((C1075453g) this.A00).A00();
                return null;
            case 27:
                return new C27541Cwy(AbstractC22358AkJ.A0H(), new C29977E3s(this.A00, 37), 500L);
            case 28:
                C25176Brh c25176Brh = (C25176Brh) this.A00;
                List list2 = c25176Brh.A03;
                arrayListA1R = AnonymousClass177.A1R(list2);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    it.next();
                    arrayListA1R.add(new C45441zC(Integer.valueOf(c25176Brh.A01.BCT())));
                }
                return arrayListA1R;
            case 29:
                NotesMusicGrootComponent$Companion.A02(((C25224Bsb) this.A00).A06);
                return C0Es.A00;
            case 30:
                return AbstractC22352AkD.A0K(A01(this.A00, 29));
            case 31:
                return Boolean.valueOf(AnonymousClass001.A1S(((C25224Bsb) this.A00).A05));
            case 32:
                return ((C25224Bsb) this.A00).A05;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
                C25224Bsb c25224Bsb = (C25224Bsb) this.A00;
                Long l = c25224Bsb.A09;
                return Long.valueOf((l == null && (l = c25224Bsb.A06.A02) == null) ? 0L : l.longValue());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment = (MusicNotesSnippetEditorFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                if (musicNotesSnippetEditorFragment.A03 == C0RG.A01) {
                    AbstractC272018e.A05(68418);
                    break;
                }
                c0x0 = musicNotesSnippetEditorFragment.mHost.A03;
                bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("result_launch_picker", true);
                c09z2 = musicNotesSnippetEditorFragment;
                c0x0.A1P("music_notes_snippet_editor_result_key", bundleA0G);
                c09z = c09z2;
                c09z.A0z();
                return C0Es.A00;
            case 36:
                C09Z c09z3 = (C09Z) this.A00;
                c0x0 = c09z3.mHost.A03;
                bundleA0G = C18N.A0G();
                c09z2 = c09z3;
                c0x0.A1P("music_notes_snippet_editor_result_key", bundleA0G);
                c09z = c09z2;
                c09z.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 45:
                c09z = (C09Z) this.A00;
                c09z.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC22359AkK.A1N((C1075453g) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new C22796Aro(this.A00, 1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                RecyclerView recyclerView = (RecyclerView) AbstractC22354AkF.A0w(this.A00);
                if (recyclerView != null && (list = recyclerView.A0S) != null) {
                    list.clear();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new DJY(this.A00, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                View view = (View) this.A00;
                C24750yX.A0G(view, 0);
                view.resetPivot();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c1075453g = (C1075453g) this.A00;
                AbstractC22361AkM.A1K(c1075453g);
                boolA0K = null;
                c1075453g.A01(boolA0K);
                return C0Es.A00;
            case 44:
                c1075453g = (C1075453g) this.A00;
                boolA0K = null;
                c1075453g.A01(boolA0K);
                return C0Es.A00;
            case 46:
                AbstractC272018e.A05(68418);
                arrayListA1R = null;
                if (((B55) this.A00).A05 != null) {
                    if (C18N.A1X(C1CO.A03(), 72340576552424975L)) {
                        return AbstractC272018e.A05(82797);
                    }
                    return arrayListA1R;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 47:
                FbUserSession fbUserSession = ((B55) this.A00).A05;
                if (fbUserSession != null) {
                    return C1C7.A05(fbUserSession, 65623);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((B55) this.A00).A1X();
                return C0Es.A00;
            case 49:
                Function0 function0 = ((B55) this.A00).A0I;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
        }
    }
}
