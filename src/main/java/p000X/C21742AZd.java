package p000X;

import android.app.Service;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.preference.PreferenceCategory;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.inbox.jewel.data.fetch.MSGRJewelNotificationsGraphqlUtil;
import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator;
import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelGenerator;
import com.facebook.messaging.integrity.frx.messagepicker.MessagePickerFragment;
import com.facebook.messaging.interop.plugins.banner.xacsunset.XacSunsetImplementation;
import com.facebook.messaging.interop.plugins.hintcard.xacreadonly.XacReadOnlyImplementation;
import com.facebook.messaging.marketplace.banner.plugins.msys.thread.actionhandler.MarketplaceMsysBannerActionHandler;
import com.facebook.messaging.media.mediapicker.standalone.composer.event.StandaloneMediaPickerStateChangeEvent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.sticker.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.AZd */
/* loaded from: classes5.dex */
public final class C21742AZd extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f843$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C21742AZd(Object obj, int i) {
        super(0);
        this.f843$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C21742AZd(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws JSONException, NumberFormatException {
        Parcelable parcelable;
        MentionJewelGenerator mentionJewelGenerator;
        switch (this.f843$t) {
            case 0:
                AbstractC272018e.A05(147822);
                FbUserSession fbUserSession = ((B4V) this.A00).A01;
                if (fbUserSession != null) {
                    DGQ dgq = new DGQ();
                    dgq.A00 = fbUserSession;
                    mentionJewelGenerator = dgq;
                    break;
                } else {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
            case 1:
                AbstractC272018e.A05(164083);
                MentionJewelClientNotificationGenerator mentionJewelClientNotificationGenerator = (MentionJewelClientNotificationGenerator) this.A00;
                Context context = mentionJewelClientNotificationGenerator.A00;
                FbUserSession fbUserSession2 = mentionJewelClientNotificationGenerator.A01;
                C28061Ce c28061Ce = MentionJewelGenerator.A08;
                int iA04 = AbstractC93754aD.A04(context, fbUserSession2, 1);
                MentionJewelGenerator mentionJewelGenerator2 = new MentionJewelGenerator();
                mentionJewelGenerator2.A00 = context;
                mentionJewelGenerator2.A01 = fbUserSession2;
                mentionJewelGenerator2.A03 = C18N.A0L();
                mentionJewelGenerator2.A02 = AbstractC93734aB.A0d();
                mentionJewelGenerator2.A04 = AbstractC29061Hl.A02(fbUserSession2, 82744);
                mentionJewelGenerator2.A05 = C273318u.A00(164084);
                mentionJewelGenerator2.A06 = A00(C0RG.A01, mentionJewelGenerator2, iA04);
                mentionJewelGenerator = mentionJewelGenerator2;
                break;
            case 2:
                AbstractC272018e.A05(68713);
                MentionJewelGenerator mentionJewelGenerator3 = (MentionJewelGenerator) this.A00;
                C28061Ce c28061Ce2 = MentionJewelGenerator.A08;
                return new MSGRJewelNotificationsGraphqlUtil(mentionJewelGenerator3.A00);
            case 3:
                ((C4AO) this.A00).cancel();
                return C0Es.A00;
            case 4:
                return this.A00;
            case 5:
                MessagePickerFragment messagePickerFragment = (MessagePickerFragment) this.A00;
                Parcelable parcelable2 = messagePickerFragment.requireArguments().getParcelable(C18M.A00(589));
                if (parcelable2 != null) {
                    return new MailboxThreadSourceKey((ThreadKey) messagePickerFragment.A0E.getValue(), (SurfaceKey) parcelable2);
                }
                throw AnonymousClass001.A0O();
            case 6:
                Fragment fragment = (Fragment) this.A00;
                String string = fragment.requireArguments().getString("thread_id");
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                Bundle bundleRequireArguments = fragment.requireArguments();
                String strA00 = C18M.A00(129);
                String string2 = bundleRequireArguments.getString("thread_type", strA00);
                C24750yX.A0F(string2);
                boolean zEqualsIgnoreCase = strA00.equalsIgnoreCase(string2);
                long j = Long.parseLong(string);
                ThreadKey threadKeyA05 = zEqualsIgnoreCase ? ThreadKey.A05(j) : ThreadKey.A0A(j);
                C24750yX.A0F(threadKeyA05);
                return threadKeyA05;
            case 7:
                C208279uh c208279uh = (C208279uh) this.A00;
                int i = C208279uh.A0R;
                InterfaceC22279Aiz interfaceC22279Aiz = (InterfaceC22279Aiz) c208279uh.A0K.getValue();
                C24750yX.A0G(interfaceC22279Aiz, 0);
                return new C7sP(interfaceC22279Aiz);
            case 8:
                C208279uh c208279uh2 = (C208279uh) this.A00;
                int i2 = C208279uh.A0R;
                MigColorScheme migColorScheme = c208279uh2.A05.A0E;
                C24750yX.A0C(migColorScheme);
                C61Y c61y = (C61Y) c208279uh2.A0L.getValue();
                InterfaceC22072Af8 interfaceC22072Af8 = c208279uh2.A09;
                C24750yX.A0G(c61y, 2);
                AMP amp = new AMP();
                amp.A00 = migColorScheme;
                amp.A02 = c61y;
                amp.A01 = interfaceC22072Af8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C167277s4(c208279uh2.A02, C0RG.A00, C24750yX.A07(amp));
            case 9:
                C208279uh c208279uh3 = (C208279uh) this.A00;
                int i3 = C208279uh.A0R;
                return new C86L(null, new C147956v6(c208279uh3.A05, c208279uh3.A0B), new C166467qJ(c208279uh3.A00, c208279uh3.A02, c208279uh3.A04, c208279uh3.A0A, true), false);
            case 10:
                C208279uh c208279uh4 = (C208279uh) this.A00;
                int i4 = C208279uh.A0R;
                return new C169387vr(c208279uh4.A08, (InterfaceC22279Aiz) c208279uh4.A0K.getValue());
            case 11:
                C208279uh c208279uh5 = (C208279uh) this.A00;
                int i5 = C208279uh.A0R;
                return new C167377sO(c208279uh5.A00);
            case 12:
                C208279uh c208279uh6 = (C208279uh) this.A00;
                int i6 = C208279uh.A0R;
                return ((C1279961d) AbstractC29061Hl.A06(c208279uh6.A02, 69468)).Aid(c208279uh6.A04).A01;
            case 13:
                C208279uh c208279uh7 = (C208279uh) this.A00;
                int i7 = C208279uh.A0R;
                return AbstractC16250gj.A1H((InterfaceC165467o1) c208279uh7.A0N.getValue(), (InterfaceC165467o1) c208279uh7.A0F.getValue(), (InterfaceC165467o1) c208279uh7.A0H.getValue(), (InterfaceC165467o1) c208279uh7.A0E.getValue(), (InterfaceC165467o1) c208279uh7.A0J.getValue(), (InterfaceC165467o1) c208279uh7.A0O.getValue(), C1508970i.A02);
            case 14:
                C208279uh c208279uh8 = (C208279uh) this.A00;
                int i8 = C208279uh.A0R;
                LifecycleOwner lifecycleOwner = c208279uh8.A01;
                Context context2 = c208279uh8.A00;
                ThreadKey threadKey = c208279uh8.A04;
                MailboxThreadSourceKey mailboxThreadSourceKey = c208279uh8.A07;
                FbUserSession fbUserSession3 = c208279uh8.A02;
                ThreadThemeInfo threadThemeInfo = c208279uh8.A0B;
                ThreadViewColorScheme threadViewColorScheme = c208279uh8.A05;
                return new C86J(C86I.A01, new C86H(new C86F(context2, lifecycleOwner, fbUserSession3, threadKey, threadViewColorScheme, C96P.A00, new C148026vD(), mailboxThreadSourceKey, (InterfaceC22278Aiy) c208279uh8.A0I.getValue(), new C147956v6(threadViewColorScheme, threadThemeInfo), c208279uh8.A0C, c208279uh8.A0P, c208279uh8.A0Q), false), false);
            case 15:
                C208279uh c208279uh9 = (C208279uh) this.A00;
                int i9 = C208279uh.A0R;
                return new C167307sE(c208279uh9.A08, C7sB.A00);
            case 16:
                C208279uh c208279uh10 = (C208279uh) this.A00;
                int i10 = C208279uh.A0R;
                FbUserSession fbUserSession4 = c208279uh10.A02;
                MigColorScheme migColorScheme2 = c208279uh10.A05.A0E;
                C24750yX.A0C(migColorScheme2);
                return new C166177pb(fbUserSession4, migColorScheme2, c208279uh10.A06, c208279uh10.A0C, null, false);
            case 17:
                ((C9MG) this.A00).A02.A01 = null;
                return C0Es.A00;
            case 18:
                C208279uh c208279uh11 = ((C9MG) this.A00).A04;
                C168337u4 c168337u4 = C168337u4.A03;
                AnonymousClass706 anonymousClass706 = new AnonymousClass706();
                C5W3 c5w3 = C5W3.A04;
                FbUserSession fbUserSession5 = c208279uh11.A02;
                InterfaceC22290AjA interfaceC22290AjA = c208279uh11.A08;
                AnonymousClass713 anonymousClass713 = (AnonymousClass713) C273418w.A0D(c208279uh11.A03);
                C24750yX.A0H(fbUserSession5, 1, interfaceC22290AjA);
                C21423AMd c21423AMd = new C21423AMd();
                c21423AMd.A00 = fbUserSession5;
                c21423AMd.A02 = interfaceC22290AjA;
                c21423AMd.A01 = anonymousClass713;
                c21423AMd.A03 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass706.A02(c5w3, c21423AMd, new InterfaceC22152Agc[0]);
                C5W3 c5w32 = C5W3.A0I;
                InterfaceC147926v3 interfaceC147926v3 = c208279uh11.A0C;
                boolean z = c208279uh11.A0Q;
                anonymousClass706.A02(c5w32, new C1728185f(fbUserSession5, null, null, null, null, AbstractC148466w3.A00, new C148026vD(), null, interfaceC22290AjA, null, null, null, null, null, interfaceC147926v3, null, null, null, z, true), new AN8(fbUserSession5, new C148026vD(), null, interfaceC22290AjA, null, interfaceC147926v3, z));
                C5W3 c5w33 = C5W3.A0K;
                C96P c96p = C96P.A00;
                ThreadKey threadKey2 = c208279uh11.A04;
                anonymousClass706.A02(c5w33, new C188058tb(threadKey2, c96p, interfaceC22290AjA, false), new InterfaceC22152Agc[0]);
                C5W3 c5w34 = C5W3.A0O;
                AnonymousClass713 anonymousClass7132 = (AnonymousClass713) C273418w.A0D(c208279uh11.A03);
                InterfaceC22278Aiy interfaceC22278Aiy = (InterfaceC22278Aiy) c208279uh11.A0I.getValue();
                AnonymousClass853 anonymousClass853 = new AnonymousClass853();
                Function1 function1 = AbstractC144746pK.A01;
                anonymousClass706.A02(c5w34, new AnonymousClass854(null, anonymousClass7132, interfaceC22278Aiy, interfaceC22290AjA, null, null, null, anonymousClass853, interfaceC147926v3, null, function1, null), new InterfaceC22152Agc[0]);
                anonymousClass706.A02(C5W3.A0U, new C169287vh(null, new C169277vg(), interfaceC22290AjA, null, AnonymousClass277.VERTICAL, true, false, false, false, false, false, false, false, false, false, false), new InterfaceC22152Agc[0]);
                C5W3 c5w35 = C5W3.A0W;
                C24750yX.A0G(threadKey2, 0);
                anonymousClass706.A02(c5w35, new C173908Ab(threadKey2, interfaceC22290AjA), new InterfaceC22152Agc[0]);
                C5W3 c5w36 = C5W3.A0Y;
                C53F c53f = C188108ti.A0a;
                anonymousClass706.A02(c5w36, new C188108ti(c208279uh11.A00, null, ((C131646Hq) AbstractC272018e.A05(66050)).A00(fbUserSession5, threadKey2), null, null, null, null, null, null, (AnonymousClass713) C273418w.A0D(c208279uh11.A03), null, interfaceC147926v3, threadKey2.A15(), threadKey2.A1L() || threadKey2.A11(), z, false), new InterfaceC22152Agc[0]);
                C5W3 c5w37 = C5W3.A0Z;
                MigColorScheme migColorScheme3 = c208279uh11.A05.A0E;
                C24750yX.A0C(migColorScheme3);
                C168367u7 c168367u7A00 = C168367u7.A00(c5w37, anonymousClass706, new C84O(null, migColorScheme3, C83N.A02, c96p, null, (InterfaceC22278Aiy) c208279uh11.A0I.getValue(), interfaceC22290AjA, null, null, C21458ANm.A00, (C166177pb) c208279uh11.A0P.getValue(), interfaceC147926v3, null, null, null, AbstractC165607oQ.A11(), z, false, false, false));
                C1508770g c1508770g = new C1508770g();
                ArrayList arrayListA0e = AbstractC12100Xa.A0e((Iterable) c208279uh11.A0M.getValue(), C24750yX.A07(c208279uh11.A0D.getValue()));
                ArrayList arrayListA0e2 = AbstractC12100Xa.A0e((Iterable) c208279uh11.A0M.getValue(), C24750yX.A07(c208279uh11.A0D.getValue()));
                c1508770g.A00(AnonymousClass709.A03, arrayListA0e);
                c1508770g.A00(AnonymousClass709.A0q, arrayListA0e);
                AnonymousClass709 anonymousClass709 = AnonymousClass709.A0e;
                InterfaceC22290AjA interfaceC22290AjA2 = c208279uh11.A08;
                C24750yX.A0G(interfaceC22290AjA2, 1);
                ANP anp = new ANP();
                anp.A01 = interfaceC22290AjA2;
                anp.A00 = EnumC149266xR.A14;
                anp.A02 = new C7s2();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1508770g.A00(anonymousClass709, AbstractC12100Xa.A0e(arrayListA0e2, AbstractC16250gj.A1H(anp, new C168137tj((InterfaceC22278Aiy) c208279uh11.A0I.getValue(), interfaceC22290AjA2, function1, 255))));
                c1508770g.A00(AnonymousClass709.A0l, arrayListA0e2);
                c1508770g.A00(AnonymousClass709.A0T, arrayListA0e2);
                c1508770g.A00(AnonymousClass709.A0M, arrayListA0e2);
                c1508770g.A00(AnonymousClass709.A0i, AbstractC12100Xa.A0e((Iterable) c208279uh11.A0M.getValue(), AbstractC16250gj.A1H((InterfaceC165467o1) c208279uh11.A0D.getValue(), (InterfaceC165467o1) c208279uh11.A0G.getValue())));
                c1508770g.A01.put(AnonymousClass709.A0k, AbstractC16250gj.A1F(C168297tz.A01));
                return C168377u8.A00(c168367u7A00, c1508770g, (List) c208279uh11.A0M.getValue());
            case 19:
                return C18N.A1X(AbstractC165637oT.A0f(((C124655tu) this.A00).A00), 36317461771727381L) ? C272118f.A01(16494) : new AnonymousClass053();
            case 20:
                PreferenceCategory preferenceCategory = new PreferenceCategory((Context) this.A00);
                preferenceCategory.setTitle("\u1f4cc Pinned Preferences");
                preferenceCategory.setKey("pinned_category");
                return preferenceCategory;
            case 21:
                return ((Context) this.A00).getSharedPreferences("pinned_preferences", 0);
            case 22:
                Kq6 kq6 = (Kq6) this.A00;
                String str = AbstractC37439Hqf.__redex_internal_original_name;
                C21486AOo c21486AOo = new C21486AOo(kq6);
                Bundle bundleA00 = AbstractC204489n7.A00.A00("MESSENGER_INTERNAL_SETTINGS");
                C37754Hwu c37754Hwu = new C37754Hwu();
                c37754Hwu.setArguments(bundleA00);
                c37754Hwu.A01 = c21486AOo;
                AbstractC165637oT.A15(c37754Hwu, kq6.requireActivity());
                return C0Es.A00;
            case 23:
                Fragment fragment2 = (Fragment) this.A00;
                String str2 = AbstractC37439Hqf.__redex_internal_original_name;
                Bundle bundleA002 = AbstractC204479n6.A00.A00();
                C37754Hwu c37754Hwu2 = new C37754Hwu();
                c37754Hwu2.setArguments(bundleA002);
                AbstractC165637oT.A15(c37754Hwu2, fragment2.requireActivity());
                return C0Es.A00;
            case 24:
                Fragment fragment3 = (Fragment) this.A00;
                String str3 = AbstractC37439Hqf.__redex_internal_original_name;
                C18O.A0M().A0B(fragment3.requireActivity(), AbstractC47193Me1.A00(fragment3.requireActivity(), "app_settings", null, null));
                return C0Es.A00;
            case 25:
                return ((FbFragmentActivity) this.A00).A2e(R.id._name_removed__res_0x7f0b11ef);
            case 26:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle == null || (parcelable = bundle.getParcelable("user")) == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelable;
            case 27:
                return ((XacSunsetImplementation) this.A00).A01.getResources().getString(2132035593);
            case 28:
                return ((XacSunsetImplementation) this.A00).A01.getResources().getString(2132035595);
            case 29:
                return ((XacSunsetImplementation) this.A00).A01.getResources().getString(2132035594);
            case 30:
                return ((XacReadOnlyImplementation) this.A00).A00.getResources().getString(2132035596);
            case 31:
                return ((XacReadOnlyImplementation) this.A00).A00.getResources().getString(2132035597);
            case 32:
                return C18P.A0b((C4A5) this.A00, 72340434814964749L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((Service) this.A00).stopSelf();
                return C0Es.A00;
            case 34:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C39588Ire) this.A00).A03.invoke();
                return C0Es.A00;
            case 36:
                MarketplaceMsysBannerActionHandler marketplaceMsysBannerActionHandler = (MarketplaceMsysBannerActionHandler) this.A00;
                return S1Z.A00(marketplaceMsysBannerActionHandler.A00, marketplaceMsysBannerActionHandler.A01, marketplaceMsysBannerActionHandler.A03, null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return C1CO.A03();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return C1CO.A03();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((Context) this.A00).getCacheDir();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25131Bqy c25131Bqy = (C25131Bqy) this.A00;
                C137236bs c137236bs = c25131Bqy.A05;
                BWI bwi = c25131Bqy.A03;
                boolean z2 = !bwi.A00.isEmpty();
                StandaloneMediaPickerStateChangeEvent standaloneMediaPickerStateChangeEvent = new StandaloneMediaPickerStateChangeEvent();
                standaloneMediaPickerStateChangeEvent.A00 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, standaloneMediaPickerStateChangeEvent);
                if (!bwi.A00.isEmpty()) {
                    return null;
                }
                AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24862Bmd c24862Bmd = (C24862Bmd) this.A00;
                C0X0 c0x0 = c24862Bmd.A01;
                if (c0x0 != null) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    AbstractC26587CgC.A00(c0x0, new DYS(c24862Bmd, 0));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 45:
            default:
                return AbstractC272018e.A07(AbstractC165617oR.A09(this.A00), 66203);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C137236bs c137236bs2 = ((C24835BmC) this.A00).A05;
                C24750yX.A0G(c137236bs2, 1);
                return AbstractC165607oQ.A0b(new C22611AoV(c137236bs2, 41));
            case 44:
                return new C71K(((C479229a) this.A00).A06);
            case 46:
                DXI dxi = (DXI) this.A00;
                return new C147856uv((C147836ut) C1Y5.A00("com_facebook_messaging_msys_thread_plugins_interfaces_composer_configuration_ComposerConfigurationInterfaceSpec", "AdvancedCrypto", new Object[]{dxi.A02, dxi.A00, dxi.A01, dxi.A0N, RegularImmutableSet.A05, DXI.A0A(dxi), C147226ts.A00(DXI.A0B(dxi))}));
            case 47:
                AbstractC272018e.A05(68992);
                DXI dxi2 = (DXI) this.A00;
                return new C147276ty(dxi2.A02, dxi2.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC147176tm.A00(DXI.A06((DXI) this.A00));
            case 49:
                DXI dxi3 = (DXI) this.A00;
                return DXI.A0G(dxi3, dxi3.A0N);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mentionJewelGenerator;
    }
}
