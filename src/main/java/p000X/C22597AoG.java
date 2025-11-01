package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.GestureDetector;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerFragment;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messenger.neue.availability.MessengerAvailabilityPreferenceActivity;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoG */
/* loaded from: classes6.dex */
public final class C22597AoG extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f982$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22597AoG(Object obj, int i) {
        super(1);
        this.f982$t = i;
        this.A00 = obj;
    }

    public static C22597AoG A00(Object obj, int i) {
        return new C22597AoG(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:259:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0768  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zA15;
        boolean zEquals;
        String str;
        FbUserSession fbUserSession;
        Fragment c56483S9v;
        Bundle bundleA0G;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        Function1 function1;
        Function1 function12;
        Object obj2;
        C27501CwE c27501CwE;
        Function1 function13;
        boolean z;
        C27802D5c c27802D5c;
        C2KO c2ko;
        C2KS c2ks;
        C62112rg c62112rgA0A;
        C30501Oc c30501Oc;
        C28399DZk c28399DZk;
        Object obj3 = obj;
        switch (this.f982$t) {
            case 0:
                C30501Oc c30501OcA0f = AbstractC22356AkH.A0f(obj3);
                FbUserSession fbUserSession2 = ((C28408DZt) this.A00).A01;
                C24750yX.A0G(fbUserSession2, 1);
                C28400DZl c28400DZl = new C28400DZl();
                c28400DZl.A00 = fbUserSession2;
                c28399DZk = c28400DZl;
                c30501Oc = c30501OcA0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c30501Oc.A00(c28399DZk);
                return C0Es.A00;
            case 1:
                C30501Oc c30501OcA0f2 = AbstractC22356AkH.A0f(obj3);
                FbUserSession fbUserSession3 = ((C28408DZt) this.A00).A01;
                C24750yX.A0G(fbUserSession3, 1);
                C28399DZk c28399DZk2 = new C28399DZk();
                c28399DZk2.A00 = fbUserSession3;
                c28399DZk = c28399DZk2;
                c30501Oc = c30501OcA0f2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c30501Oc.A00(c28399DZk);
                return C0Es.A00;
            case 2:
                C1OX c1ox = (C1OX) obj3;
                C24750yX.A0G(c1ox, 0);
                C28408DZt c28408DZt = (C28408DZt) this.A00;
                FbUserSession fbUserSession4 = c28408DZt.A01;
                Context context = c28408DZt.A00;
                c1ox.A00(new C3UE(fbUserSession4, context), A00(c28408DZt, 0));
                c1ox.A00(new C3UE(fbUserSession4, context), A00(c28408DZt, 1));
                return C0Es.A00;
            case 3:
                boolean zA1U = AnonymousClass001.A1U(obj3);
                C22560Anf c22560Anf = (C22560Anf) this.A00;
                FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
                c22560Anf.A03 = zA1U;
                return C0Es.A00;
            case 4:
                ((GestureDetector) this.A00).onTouchEvent(AbstractC22355AkG.A0M(obj3).A00());
                return AnonymousClass001.A0K();
            case 5:
            case 6:
                AbstractC22354AkF.A15(((C195819Lc) this.A00).A02, AbstractC165617oR.A0F(obj3));
                return C0Es.A00;
            case 7:
                FSz fSz = (FSz) obj3;
                C24750yX.A0G(fSz, 0);
                zA15 = true;
                if (fSz instanceof F2s) {
                    zEquals = ((GRa) this.A00).A09.contains(((F2s) fSz).A05.A0n);
                    if (zEquals) {
                        zA15 = false;
                    }
                }
                return Boolean.valueOf(zA15);
            case 8:
                FSz fSz2 = (FSz) obj3;
                C24750yX.A0G(fSz2, 0);
                zA15 = true;
                if (fSz2 instanceof F2s) {
                    F2s f2s = (F2s) fSz2;
                    User user = f2s.A05;
                    if (f2s.A02 == ClientDataSourceIdentifier.A0r) {
                        try {
                            C30299EHe c30299EHe = (C30299EHe) C273418w.A0D(((GRa) this.A00).A05);
                            UserKey userKey = user.A0n;
                            C24750yX.A0C(userKey);
                            user = (User) c30299EHe.A01(userKey).get();
                        } catch (Exception unused) {
                        }
                    }
                    if (C5S5.A00(user)) {
                    }
                }
                return Boolean.valueOf(zA15);
            case 9:
                FSz fSz3 = (FSz) obj3;
                C24750yX.A0G(fSz3, 0);
                if (fSz3 instanceof F2q) {
                    ThreadSummary threadSummary2 = ((F2q) fSz3).A01;
                    C2P5.A05(threadSummary2.A0i, threadSummary2).containsAll(((GRa) this.A00).A0A);
                }
                return AnonymousClass001.A0K();
            case 10:
                C24750yX.A0G(obj3, 0);
                return AnonymousClass001.A0K();
            case 11:
                FSz fSz4 = (FSz) obj3;
                C24750yX.A0G(fSz4, 0);
                zA15 = true;
                if (!(fSz4 instanceof F2r)) {
                    if (fSz4 instanceof F2q) {
                        zA15 = ((F2q) fSz4).A01.A0i.A15();
                        return Boolean.valueOf(zA15);
                    }
                    if (fSz4 instanceof F2s) {
                        User user2 = ((F2s) fSz4).A05;
                        if (!user2.A0C()) {
                            zEquals = user2.A0n.equals(((User) C273418w.A0D(((GRa) this.A00).A03)).A0n);
                        }
                    }
                    zA15 = false;
                    return Boolean.valueOf(zA15);
                }
                InterfaceC36423HSd interfaceC36423HSd = ((F2r) fSz4).A01;
                String strAxF = interfaceC36423HSd != null ? interfaceC36423HSd.AxF() : null;
                zEquals = false;
                if (strAxF != null) {
                    zEquals = AbstractC18130li.A0V(strAxF, "ig", false);
                }
                if (zEquals) {
                }
                return Boolean.valueOf(zA15);
            case 12:
                C24994Bol c24994Bol = (C24994Bol) this.A00;
                function12 = c24994Bol.A03;
                obj2 = c24994Bol.A01;
                function12.invoke(obj2);
                return C0Es.A00;
            case 13:
                return Integer.valueOf(Bs5.A05((InterfaceC30048E6l) AbstractC22358AkJ.A0v(obj3), ((CLL) ((Bs5) this.A00).A02.A00).f1142id));
            case 14:
            case 15:
            case 16:
                Bs5 bs5 = (Bs5) this.A00;
                ((C27802D5c) C273418w.A0D(bs5.A01)).A03(null, C2KS.A0n, (CLL) bs5.A02.A00);
                return C0Es.A00;
            case 17:
                AbstractC22355AkG.A1P((C2JG) this.A00, !AnonymousClass001.A1U(obj3));
                return C0Es.A00;
            case 18:
                InterfaceC30048E6l interfaceC30048E6l = (InterfaceC30048E6l) AbstractC22358AkJ.A0v(obj3);
                return Integer.valueOf(interfaceC30048E6l instanceof BVv ? ((BVv) interfaceC30048E6l).A01.hashCode() : interfaceC30048E6l instanceof C23976BVw ? ((C23976BVw) interfaceC30048E6l).A02.hashCode() + ((CLL) ((C24822Blz) this.A00).A01.A00).f1142id : interfaceC30048E6l.hashCode());
            case 19:
                int iA01 = AnonymousClass001.A01(obj3);
                C24394Bf5 c24394Bf5 = (C24394Bf5) this.A00;
                obj3 = ((BTJ) AbstractC22352AkD.A0o(c24394Bf5.A00.A00, iA01)).A00;
                function1 = c24394Bf5.A02;
                function1.invoke(obj3);
                return C0Es.A00;
            case 20:
                c27802D5c = (C27802D5c) C273418w.A0D(((C24515Bh2) this.A00).A00);
                c2ko = C2KO.A0s;
                c2ks = C2KS.A0n;
                c62112rgA0A = C18O.A0A(C273418w.A03(c27802D5c.A00), "messenger_pymm_impression_event");
                if (c62112rgA0A.isSampled()) {
                    B1L b1l = new B1L();
                    AbstractC22358AkJ.A15(C2KN.A0O, c2ko, b1l);
                    B1O b1o = new B1O();
                    AbstractC22352AkD.A1A(c2ks, b1o);
                    AbstractC22362AkN.A1F(b1l, b1o, c62112rgA0A);
                }
                return C0Es.A00;
            case 21:
            case 24:
            case 25:
            default:
                return C0Es.A00;
            case 22:
                c27802D5c = (C27802D5c) C273418w.A0D(((C24516Bh3) this.A00).A00);
                c2ko = C2KO.A0B;
                c2ks = C2KS.A0E;
                c62112rgA0A = C18O.A0A(C273418w.A03(c27802D5c.A00), "messenger_pymm_impression_event");
                if (c62112rgA0A.isSampled()) {
                }
                return C0Es.A00;
            case 23:
                ((C24954Bo7) this.A00).A00.invoke();
                return C0Es.A00;
            case 26:
                c27802D5c = (C27802D5c) C273418w.A0D(((C24517Bh4) this.A00).A00);
                c2ko = C2KO.A0x;
                c2ks = C2KS.A0l;
                c62112rgA0A = C18O.A0A(C273418w.A03(c27802D5c.A00), "messenger_pymm_impression_event");
                if (c62112rgA0A.isSampled()) {
                }
                return C0Es.A00;
            case 27:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj3);
                C24794BlX c24794BlX = (C24794BlX) this.A00;
                EAX eax = c24794BlX.A04;
                c4b5A0F.A00();
                String str2 = c24794BlX.A07.f3830id;
                C24750yX.A0C(str2);
                eax.CMo(str2);
                return C0Es.A00;
            case 28:
                C23368B5o c23368B5o = (C23368B5o) this.A00;
                Intent intentA0E = C18N.A0E(c23368B5o.requireContext(), MessengerAvailabilityPreferenceActivity.class);
                intentA0E.putExtra(UserFlowLoggerImpl.SOURCE_ANNOTATION, AbstractC50862Ofx.A00(33));
                AbstractC22353AkE.A18(intentA0E, c23368B5o, C18O.A0M());
                ((C27802D5c) C273418w.A0D(c23368B5o.A0B)).A01(null, EnumC81693qi.A1t, null, C2KS.A06, null, CLL.A02, null, null, null);
                return C0Es.A00;
            case 29:
                CLL cll = (CLL) obj3;
                C24750yX.A0G(cll, 0);
                C23368B5o c23368B5o2 = (C23368B5o) this.A00;
                ((C23106AxD) c23368B5o2.A0D.getValue()).A03(cll);
                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(((C27802D5c) C273418w.A0D(c23368B5o2.A0B)).A00), "messenger_pymm_click_event");
                if (c62112rgA0A2.isSampled()) {
                    C2KO c2koA00 = C27802D5c.A00(cll);
                    B1C b1c = new B1C();
                    AbstractC22358AkJ.A15(C2KN.A0O, c2koA00, b1c);
                    B1G b1g = new B1G();
                    AbstractC22352AkD.A1A(C2KS.A0b, b1g);
                    c62112rgA0A2.A0C();
                    C62112rg.A01(b1c, b1g, c62112rgA0A2);
                    c62112rgA0A2.Beo();
                }
                C27286Cs0 c27286Cs0 = c23368B5o2.A05;
                if (c27286Cs0 == null) {
                    str = "peopleTabTTRCLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                InterfaceC140006gt interfaceC140006gt = c27286Cs0.A00;
                if (interfaceC140006gt != null) {
                    interfaceC140006gt.Bdj("changed_segment");
                    c27286Cs0.A01 = false;
                } else {
                    C18960nH.A0F("PeopleTabTTRCLogger", "Cannot mark left surface: No active trace");
                }
                return C0Es.A00;
            case 30:
                ((C23106AxD) ((C23368B5o) this.A00).A0D.getValue()).A02();
                return C0Es.A00;
            case 31:
                CLL cll2 = (CLL) obj3;
                C24750yX.A0G(cll2, 0);
                C23368B5o c23368B5o3 = (C23368B5o) this.A00;
                ((C27802D5c) AbstractC165607oQ.A0I(c23368B5o3.A0B).get()).A02(EnumC81693qi.A0l, C27802D5c.A00(cll2), C2KS.A06);
                C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
                FbUserSession fbUserSession5 = c23368B5o3.A00;
                str = "fbUserSession";
                if (fbUserSession5 != null) {
                    Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/profile.php?id=%s", ((FbUserSessionImpl) fbUserSession5).A00));
                    FbUserSession fbUserSession6 = c23368B5o3.A00;
                    if (fbUserSession6 != null) {
                        c45611zVA0f.A0C(c23368B5o3.requireContext(), uriA0G, null, fbUserSession6, C0RG.A0X);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 32:
                function13 = ((C24624Bin) this.A00).A05;
                z = true;
                AbstractC165617oR.A1Z(function13, z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function13 = ((C24624Bin) this.A00).A05;
                z = false;
                AbstractC165617oR.A1Z(function13, z);
                return C0Es.A00;
            case 34:
                AbstractC22352AkD.A1P(obj3);
                return Integer.valueOf((int) ((float[]) this.A00)[0]);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC22352AkD.A1P(obj3);
                return Integer.valueOf((int) ((float[]) this.A00)[1]);
            case 36:
                return Integer.valueOf((AnonymousClass001.A01(obj3) + 1) % AbstractC22352AkD.A02(this.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24397Bf8 c24397Bf8 = (C24397Bf8) this.A00;
                IFB ifb = c24397Bf8.A03;
                String str3 = ifb.A04;
                if (str3 != null && (c27501CwE = c24397Bf8.A02) != null) {
                    String str4 = ifb.A03;
                    String str5 = ifb.A05;
                    MontageViewerFragment montageViewerFragment = c27501CwE.A01;
                    MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A = MontageViewerFragment.A0A(null, montageViewerFragment);
                    if (messengerStoryViewerLoggerDataA0A != null) {
                        D8M d8m = (D8M) montageViewerFragment.A1A.get();
                        Preconditions.checkNotNull(montageViewerFragment.A06);
                        D8M.A01(d8m).A01(null, C2KN.A05, C2KO.A04, C2KS.A0B, messengerStoryViewerLoggerDataA0A);
                    }
                    MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A2 = MontageViewerFragment.A0A(null, montageViewerFragment);
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    C24750yX.A0G(str5, 2);
                    Bundle bundleA05 = AbstractC22361AkM.A05("REQUEST_LOGGER_DATA", messengerStoryViewerLoggerDataA0A2, C18N.A17("REQUEST_PROMPT_ID", str3), C18N.A17("REQUEST_STORY_ID", str4), C18N.A17("REQUEST_PROMPT_TEXT", str5));
                    AddYoursParticipationViewerFragment addYoursParticipationViewerFragment = new AddYoursParticipationViewerFragment();
                    addYoursParticipationViewerFragment.setArguments(bundleA05);
                    montageViewerFragment.A0F = addYoursParticipationViewerFragment;
                    AbstractC26430CdL.A00(montageViewerFragment.A0F, montageViewerFragment.getChildFragmentManager());
                    EGJ egjA0B = MontageViewerFragment.A0B(montageViewerFragment);
                    if (egjA0B != null) {
                        egjA0B.A1b();
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24397Bf8 c24397Bf82 = (C24397Bf8) this.A00;
                C27501CwE c27501CwE2 = c24397Bf82.A02;
                if (c27501CwE2 != null) {
                    String str6 = c24397Bf82.A03.A03;
                    MontageViewerFragment montageViewerFragment2 = c27501CwE2.A01;
                    montageViewerFragment2.A1S(str6);
                    MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A3 = MontageViewerFragment.A0A(null, montageViewerFragment2);
                    if (messengerStoryViewerLoggerDataA0A3 != null) {
                        D8M d8m2 = (D8M) montageViewerFragment2.A1A.get();
                        Preconditions.checkNotNull(montageViewerFragment2.A06);
                        D8M.A01(d8m2).A01(null, C2KN.A05, C2KO.A04, C2KS.A02, messengerStoryViewerLoggerDataA0A3);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) obj3;
                C24750yX.A0G(interfaceC21908AcS, 0);
                C09Z c09z = (C09Z) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                if (c09z.isAdded()) {
                    C0X0 parentFragmentManager = c09z.getParentFragmentManager();
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putString(TraceFieldType.AdhocEventName, AbstractC93724aA.A00(748));
                    bundleA0G2.putString("MESSAGE_ID", ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A08);
                    parentFragmentManager.A1P(C18M.A00(407), bundleA0G2);
                }
                c09z.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C9MA c9ma = (C9MA) this.A00;
                function12 = c9ma.A06;
                obj2 = c9ma.A04;
                function12.invoke(obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C133776Qc c133776Qc = (C133776Qc) obj3;
                C24750yX.A0G(c133776Qc, 0);
                C9MA c9ma2 = (C9MA) this.A00;
                C181488gO c181488gO = c9ma2.A04;
                if (!C2A7.A0u(c181488gO.A03) || c133776Qc.A00().getAction() != 12) {
                    zA15 = true;
                    return Boolean.valueOf(zA15);
                }
                c9ma2.A06.invoke(c181488gO);
                zA15 = false;
                return Boolean.valueOf(zA15);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0G(obj3, 0);
                function1 = (Function1) this.A00;
                function1.invoke(obj3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C9OU c9ou = (C9OU) this.A00;
                C9OU.A05(c9ou.A04, c9ou, (C181488gO) obj3);
                return C0Es.A00;
            case 44:
                C27237CrB c27237CrB = ((C9LI) this.A00).A03;
                C179438c3 c179438c3 = c27237CrB.A01;
                C0M4 c0m4 = c179438c3.A02.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd = C1DM.A0C;
                C0M4 c0m42 = c179438c3.A03.A00;
                String str7 = (String) c0m42.get();
                C24750yX.A0G(str7, 0);
                C28051Cd c28051Cd2 = C1DM.A0f;
                int iAtr = fbSharedPreferencesA0R.Atr(C18O.A0K(c28051Cd2, str7), 0);
                C48c c48cA0U = C18P.A0U(c0m4);
                String str8 = (String) c0m42.get();
                C24750yX.A0G(str8, 0);
                C18O.A1H(c48cA0U, C18O.A0K(c28051Cd2, str8), iAtr);
                ThreadSummary threadSummary3 = c27237CrB.A02.A05;
                if (threadSummary3 != null && (threadKey = threadSummary3.A0i) != null && ThreadKey.A0a(threadKey)) {
                    AbstractC22357AkI.A0S(c179438c3.A01).A02(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary3), AbstractC22353AkE.A0y(threadSummary3), C18O.A0g(threadKey), null, null, "thread_view", "pin_message_nux_eyebrow_text_rendered", null, null, null));
                }
                return C0Es.A00;
            case 45:
                ((LiveData) this.A00).setValue(obj3);
                return C0Es.A00;
            case 46:
                AbstractC26047CPq abstractC26047CPq = (AbstractC26047CPq) obj3;
                if (abstractC26047CPq instanceof C5M) {
                    C27374Ctn c27374Ctn = (C27374Ctn) this.A00;
                    ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) c27374Ctn.A03.getValue();
                    if (threadSummaryDataModel == null || (threadSummary = threadSummaryDataModel.A00) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    AbstractC22357AkI.A0G(c27374Ctn.A07).A00(c27374Ctn.A04, new BTQ(threadSummary, A1O.A00.A00(c27374Ctn.A01, c27374Ctn.A05, ((C5M) abstractC26047CPq).A00, threadSummary), C0RG.A0C));
                } else if (!(abstractC26047CPq instanceof C5N)) {
                    throw C18N.A16();
                }
                return C0Es.A00;
            case 47:
                ThreadKey threadKey2 = (ThreadKey) obj3;
                E9N e9n = (E9N) C273418w.A0D(((C27374Ctn) this.A00).A0A);
                C24750yX.A0F(threadKey2);
                return e9n.AU7(threadKey2);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ThreadSummary threadSummary4 = ((ThreadSummaryDataModel) obj3).A00;
                if (threadSummary4 != null) {
                    C23362B5i c23362B5i = (C23362B5i) this.A00;
                    c23362B5i.A01 = threadSummary4;
                    if (!c23362B5i.A04) {
                        PollingInputParams pollingInputParams = c23362B5i.A02;
                        if (pollingInputParams == null) {
                            str = "pollingInputParams";
                        } else {
                            String str9 = pollingInputParams.A04;
                            String str10 = (str9 == null || str9.length() == 0) ? "creation" : "voting";
                            if (!str10.equals(c23362B5i.A03)) {
                                c23362B5i.A03 = str10;
                                str = "pollingInputParams";
                                if ("creation".equals(str10)) {
                                    ThreadKey threadKey3 = pollingInputParams.A01;
                                    if (threadKey3 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    ImmutableList immutableListA0c = threadSummary4.A1B;
                                    if (immutableListA0c == null) {
                                        immutableListA0c = C18N.A0c();
                                    }
                                    C273418w.A0G(c23362B5i.A07);
                                    boolean zA0a = C2TH.A07(threadSummary4) ? true : ThreadKey.A0a(threadSummary4.A0i);
                                    PollingInputParams pollingInputParams2 = c23362B5i.A02;
                                    if (pollingInputParams2 != null) {
                                        String str11 = pollingInputParams2.A05;
                                        EnumC198449Za enumC198449Za = pollingInputParams2.A00;
                                        ImmutableList immutableList = pollingInputParams2.A02;
                                        c56483S9v = new C56482S9u();
                                        bundleA0G = AbstractC22359AkK.A0A(threadKey3);
                                        bundleA0G.putParcelableArrayList(AbstractC76793hO.A00(95), AnonymousClass001.A0v(immutableListA0c));
                                        bundleA0G.putBoolean("is_msys_mutation_enabled", zA0a);
                                        if (str11 != null) {
                                            bundleA0G.putString(AbstractC56223RyW.A00(14), str11);
                                        }
                                        if (enumC198449Za == null) {
                                            enumC198449Za = EnumC198449Za.POLL_COMPOSER_ENTRY_POINT;
                                        }
                                        bundleA0G.putLong("poll_entry_point", enumC198449Za.mValue);
                                        if (immutableList != null) {
                                            ArrayList<? extends Parcelable> arrayListA0t = AnonymousClass001.A0t();
                                            C4GG c4ggA0e = C18N.A0e(immutableList);
                                            while (c4ggA0e.hasNext()) {
                                                String strA0h = AnonymousClass001.A0h(c4ggA0e);
                                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                                String strA0e = C18O.A0e();
                                                C2N6.A07(strA0e, "id");
                                                C2N6.A07(strA0h, "text");
                                                arrayListA0t.add(new PollingDraftOption(null, strA0e, strA0h, hashSetA0x, 0, 0, 0L, false, false, false));
                                            }
                                            bundleA0G.putParcelableArrayList(AbstractC56223RyW.A00(194), arrayListA0t);
                                        }
                                        c56483S9v.setArguments(bundleA0G);
                                        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c23362B5i);
                                        c0a7A0L.A0T(c56483S9v, str10, R.id._name_removed__res_0x7f0b11cf);
                                        c0a7A0L.A0X(null);
                                        c0a7A0L.A06();
                                        c23362B5i.A04 = true;
                                    }
                                } else {
                                    ImmutableList immutableListA0c2 = threadSummary4.A1B;
                                    if (immutableListA0c2 == null) {
                                        immutableListA0c2 = C18N.A0c();
                                    }
                                    ThreadKey threadKey4 = threadSummary4.A0i;
                                    boolean zA0a2 = ThreadKey.A0a(threadKey4);
                                    boolean zA1N = AnonymousClass001.A1N(zA0a2 ? 1 : 0);
                                    boolean z2 = false;
                                    Capabilities capabilities = threadSummary4.A13;
                                    if (capabilities != null && capabilities.A00(223)) {
                                        if (c23362B5i.A00 != null) {
                                            if (!C18N.A1X(C1CO.A08(), 36318990785657663L)) {
                                            }
                                            C0M4 c0m43 = c23362B5i.A07.A00;
                                            C27439Cv8 c27439Cv8 = (C27439Cv8) c0m43.get();
                                            fbUserSession = c23362B5i.A00;
                                            if (fbUserSession != null) {
                                                boolean zA00 = c27439Cv8.A00(c23362B5i.requireContext(), fbUserSession, threadSummary4);
                                                c0m43.get();
                                                boolean z3 = C2TH.A07(threadSummary4) ? true : zA0a2 ? 1 : 0;
                                                c56483S9v = new C56483S9v();
                                                bundleA0G = C18N.A0G();
                                                bundleA0G.putParcelable("polling_params", pollingInputParams);
                                                bundleA0G.putParcelableArrayList(AbstractC76793hO.A00(95), AnonymousClass001.A0v(immutableListA0c2));
                                                bundleA0G.putBoolean(AbstractC56223RyW.A00(164), zA1N);
                                                bundleA0G.putBoolean(AbstractC56223RyW.A00(135), z2);
                                                bundleA0G.putBoolean(AbstractC56223RyW.A00(165), zA00);
                                                bundleA0G.putBoolean("is_msys_mutation_enabled", z3);
                                                bundleA0G.putParcelable("thread_key", threadKey4);
                                                bundleA0G.putParcelable("capabilities", capabilities);
                                                c56483S9v.setArguments(bundleA0G);
                                                C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(c23362B5i);
                                                c0a7A0L2.A0T(c56483S9v, str10, R.id._name_removed__res_0x7f0b11cf);
                                                c0a7A0L2.A0X(null);
                                                c0a7A0L2.A06();
                                                c23362B5i.A04 = true;
                                            }
                                        }
                                        str = "fbUserSession";
                                    }
                                    C271918d c271918dA00 = C271918d.A00(100163);
                                    if (C2TH.A07(threadSummary4) && !((C113355Tl) c271918dA00.get()).A09(threadSummary4)) {
                                        z2 = true;
                                    }
                                    C0M4 c0m432 = c23362B5i.A07.A00;
                                    C27439Cv8 c27439Cv82 = (C27439Cv8) c0m432.get();
                                    fbUserSession = c23362B5i.A00;
                                    if (fbUserSession != null) {
                                    }
                                    str = "fbUserSession";
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                return C0Es.A00;
            case 49:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj3);
                if (ecsA0e == null) {
                    return C17700kr.A00;
                }
                C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecsA0e));
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    ImmutableList immutableListM410of2 = ImmutableList.m410of();
                    ImmutableList immutableListM410of3 = ImmutableList.m410of();
                    long jA0A = AbstractC22358AkJ.A0A(ecsA0e, iA03);
                    long jA07 = AbstractC22353AkE.A07(ecsA0e, iA03, 0);
                    String strA0o = AbstractC22357AkI.A0o(ecsA0e, iA03);
                    C2N6.A07(strA0o, "optionText");
                    arrayListA1R.add(new PollDetails(immutableListM410of, immutableListM410of2, immutableListM410of3, ecsA0e.mResultSet.getNullableLong(iA03, 6), strA0o, AbstractC22357AkI.A0u(ecsA0e, iA03), C18P.A03(ecsA0e.mResultSet.getNullableInteger(iA03, 11)), AbstractC22357AkI.A02(ecsA0e, iA03), jA07, jA0A, ecsA0e.mResultSet.getBoolean(iA03, 13), AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 7)));
                }
                return arrayListA1R;
        }
    }
}
