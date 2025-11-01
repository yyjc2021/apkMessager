package p000X;

import android.os.Bundle;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.plugins.contextualsuggestions.threadviewlifecycle.InThreadContextualSuggestionsLifeCycleController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.oxygen.preloads.integration.install.layout.LayoutFeatures;
import com.facebook.oxygen.preloads.integration.install.layout.OpenAppConfig;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionModel;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardResult;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.musicpicker.fetcher.MusicListGraphQLOptimalFetcher;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifClickEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3s */
/* loaded from: classes6.dex */
public final class C29977E3s extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1569$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29977E3s(Object obj, int i) {
        super(1);
        this.f1569$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C29977E3s c29977E3s) {
        C24750yX.A0G(obj, 0);
        return c29977E3s.A00;
    }

    public static void A01(C62112rg c62112rg, C27181CqC c27181CqC, Object obj, String str, String str2) {
        C24750yX.A0C(obj);
        c62112rg.A7f(AbstractC36434HSp.A00(49), str);
        c62112rg.A7f("thread_id", str2);
        c62112rg.A5q(((C48269MyM) c27181CqC.A00.A00.get()).A00(), "logged_in_user_type");
        c62112rg.Beo();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:418:0x017c A[LOOP:2: B:417:0x017a->B:418:0x017c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x07f9  */
    /* JADX WARN: Type inference failed for: r1v119, types: [X.0Kg] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zA03;
        String strA0w;
        P13 p13;
        C53881Qhs c53881Qhs;
        C273418w c273418w;
        Function1 function1;
        Object obj2;
        C26085CRd c26085CRd;
        Object obj3;
        EnumC52251Piw enumC52251Piw;
        EnumC52251Piw enumC52251Piw2;
        C26775CjM c26775CjM;
        C26775CjM c26775CjM2;
        EnumC52251Piw enumC52251Piw3;
        C41681s6 c41681s6;
        Object[] objArr;
        C1GE c1ge;
        Class<ISQ> cls;
        String str;
        int i;
        GifClickEvent gifClickEvent;
        MessengerExternalMediaResource messengerExternalMediaResource;
        ImmutableList immutableList;
        MediaResource mediaResource;
        int readHoldCount;
        Object next;
        NotePrompt notePrompt;
        C3JI c3ji;
        User user;
        String str2;
        String str3;
        C09Z c09z;
        Function0 function0;
        InterfaceC89104Dm interfaceC89104Dm;
        switch (this.f1569$t) {
            case 0:
                ((N1f) this.A00).A01(AbstractC10760Rg.A0O(AbstractC22356AkH.A0v(obj), ' ', ' '));
                return C0Es.A00;
            case 1:
                P13 p132 = (P13) obj;
                C53881Qhs.A00.A01(C273418w.A03(((B3a) A00(p132, this)).A01), p132);
                return C0Es.A00;
            case 2:
                ((C2JG) this.A00).A05(C29918E1l.A00);
                return C0Es.A00;
            case 3:
                p13 = (P13) obj;
                C24750yX.A0G(p13, 0);
                c53881Qhs = C53881Qhs.A00;
                CD4 cd4 = (CD4) this.A00;
                c273418w = cd4.A00;
                obj2 = cd4;
                c53881Qhs.A01(C273418w.A03(c273418w), p13);
                ((QOE) (!(obj2 instanceof CDA) ? ((CDA) obj2).A07 : ((CD4) obj2).A05).getValue()).A00(p13);
                return C0Es.A00;
            case 4:
            case 5:
                CHM chm = (CHM) this.A00;
                function1 = chm instanceof CDA ? ((CDA) chm).A08 : ((CD4) chm).A06;
                C24750yX.A0F(obj);
                function1.invoke(obj);
                return C0Es.A00;
            case 6:
                InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) obj;
                try {
                    if (interfaceC30055E6s instanceof EC6) {
                        CHM chm2 = (CHM) this.A00;
                        EC6 ec6 = (EC6) interfaceC30055E6s;
                        EAN eanA13 = chm2.A13();
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Error Type = ");
                        eanA13.DBI("OxygenInstallSDK_ErrorState", AnonymousClass001.A0b(ec6.Amm(), sbA0k));
                        ErrorType errorTypeAmm = ec6.Amm();
                        if (errorTypeAmm == ErrorType.NETWORK_CONNECTION || !((ec6 instanceof EC4) || (ec6 instanceof C25808CDu))) {
                            C24750yX.A0C(errorTypeAmm);
                            CHM.A0A(chm2, errorTypeAmm);
                        } else {
                            CHM.A0B(chm2, ((C23911BQo) chm2.A11().A06).A05);
                            new C23067AwY().A0x(AbstractC22355AkG.A0C(chm2), C23066AwX.__redex_internal_original_name);
                        }
                    } else if (interfaceC30055E6s instanceof EC4) {
                        CHM chm3 = (CHM) this.A00;
                        CHM.A0B(chm3, ((C23911BQo) chm3.A11().A06).A05);
                    } else if (interfaceC30055E6s instanceof EC5) {
                        CHM chm4 = (CHM) this.A00;
                        CHM.A0B(chm4, ((C23913BQq) chm4.A11().A07).A09);
                    } else if (interfaceC30055E6s instanceof C25806CDs) {
                        CHM.A09((CHM) this.A00);
                    } else {
                        CHM chm5 = (CHM) this.A00;
                        EAN eanA132 = chm5.A13();
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(interfaceC30055E6s, "state isn't supported = ", sbA0k2);
                        eanA132.DBI("OxygenInstallSDK_UnknownState", sbA0k2.toString());
                        chm5.A0z();
                    }
                } catch (Throwable th) {
                    CHM chm6 = (CHM) this.A00;
                    chm6.A13().softReport("OxygenInstallSDK_UnexpectedException", th);
                    CHM.A0A(chm6, ErrorType.INTERNAL_UNRECOVERABLE);
                }
                return C0Es.A00;
            case 7:
                Map map = (Map) obj;
                C24750yX.A0F(map);
                List listA0J = AbstractC20990qt.A0J(map);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0J);
                Iterator it = listA0J.iterator();
                while (it.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(it);
                    AbstractC22356AkH.A1V(String.valueOf(AbstractC22357AkI.A04(c03rA12)), Long.valueOf(AnonymousClass001.A07(c03rA12.second)), arrayListA1R);
                }
                C03R[] c03rArr = (C03R[]) arrayListA1R.toArray(new C03R[0]);
                Bundle bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(c03rArr, c03rArr.length));
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle != null) {
                    bundle.putBundle("flow_ids", bundleA00);
                }
                return C0Es.A00;
            case 8:
                BSZ bsz = (BSZ) this.A00;
                C24750yX.A0G(bsz, 1);
                C23133Axk c23133Axk = new C23133Axk();
                c23133Axk.A00 = bsz;
                c23133Axk.A03 = LayoutFeatures.A04.A01;
                C06q c06q = C06q.A08;
                long jA02 = AbstractC065506r.A02(c06q, 1);
                long jA022 = AbstractC065506r.A02(c06q, 1);
                OpenAppConfig openAppConfig = new OpenAppConfig();
                openAppConfig.A01 = jA02;
                openAppConfig.A02 = jA022;
                openAppConfig.A00 = 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c23133Axk.A01 = openAppConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23133Axk;
            case 9:
                p13 = (P13) obj;
                C24750yX.A0G(p13, 0);
                c53881Qhs = C53881Qhs.A00;
                CDA cda = (CDA) this.A00;
                c273418w = cda.A00;
                obj2 = cda;
                c53881Qhs.A01(C273418w.A03(c273418w), p13);
                ((QOE) (!(obj2 instanceof CDA) ? ((CDA) obj2).A07 : ((CD4) obj2).A05).getValue()).A00(p13);
                return C0Es.A00;
            case 10:
                IMG img = (IMG) this.A00;
                C27181CqC c27181CqC = (C27181CqC) AbstractC272018e.A05(83319);
                FbUserSession fbUserSession = img.A01;
                ContextualSuggestionModel contextualSuggestionModel = img.A03;
                String str4 = contextualSuggestionModel.A05;
                String str5 = contextualSuggestionModel.A0A;
                String str6 = contextualSuggestionModel.A04;
                MII miiA00 = contextualSuggestionModel.A00();
                C24750yX.A0C(miiA00);
                long j = img.A00;
                C24750yX.A0G(fbUserSession, 0);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "business_inbox_suggestion_bar_accept");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "android_client");
                    c62112rgA0A.A5q(Q6V.A00(str4), "inbox_platform");
                    C23240AzY c23240AzY = new C23240AzY();
                    if (str6 == null) {
                        str6 = "";
                    }
                    c23240AzY.A07("suggestion_name", str6);
                    AbstractC22356AkH.A19(c23240AzY, c62112rgA0A, "suggestion_type", miiA00.toString());
                    AbstractC93744aC.A1A(c62112rgA0A, j);
                    C27253CrR c27253CrR = (C27253CrR) C273418w.A0D(c27181CqC.A01);
                    Set setUnmodifiableSet = Collections.unmodifiableSet(AnonymousClass001.A0x());
                    ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) C273418w.A0D(c27253CrR.A00)).Ax1();
                    C273418w.A0G(c27253CrR.A02);
                    String str7 = !C24750yX.areEqual(viewerContextAx1, ViewerContext.A01) ? viewerContextAx1.mUserId : "";
                    C24750yX.A0F(str7);
                    C273418w.A0H(c27253CrR.A01);
                    C24750yX.A0G(str7, 4);
                    if (setUnmodifiableSet.contains("platform")) {
                        enumC52251Piw = null;
                    } else {
                        if (J1Q.A00 == null && J1Q.A00 == null) {
                            J1Q.A00 = EnumC52251Piw.UNKNOWN;
                        }
                        enumC52251Piw = J1Q.A00;
                    }
                    A01(c62112rgA0A, c27181CqC, enumC52251Piw, str7, str5);
                }
                c26085CRd = img.A02;
                obj3 = C26544CfS.class;
                c26775CjM2 = (C26775CjM) c26085CRd.A00.get(obj3);
                if (c26775CjM2 == null) {
                    InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController = c26775CjM2.A00;
                    C43961wV c43961wV = inThreadContextualSuggestionsLifeCycleController.A03;
                    if (c43961wV != null) {
                        c43961wV.A03();
                        inThreadContextualSuggestionsLifeCycleController.A01.DHp(0);
                    }
                    C24750yX.A0G(C0RG.A00, 0);
                } else {
                    C18960nH.A0N("CommsHubEventHandler", "No listener found for event: %s", obj3.toString());
                }
                c26775CjM = (C26775CjM) c26085CRd.A00.get(C26543CfR.class);
                if (c26775CjM != null) {
                    InThreadContextualSuggestionsLifeCycleController inThreadContextualSuggestionsLifeCycleController2 = c26775CjM.A00;
                    C43961wV c43961wV2 = inThreadContextualSuggestionsLifeCycleController2.A03;
                    if (c43961wV2 != null) {
                        c43961wV2.A03();
                        inThreadContextualSuggestionsLifeCycleController2.A01.DHp(0);
                    }
                    C24750yX.A0G(C0RG.A00, 0);
                } else {
                    C18960nH.A0N("CommsHubEventHandler", "No listener found for event: %s", C26543CfR.class.toString());
                }
                return C0Es.A00;
            case 11:
                IMG img2 = (IMG) this.A00;
                C27181CqC c27181CqC2 = (C27181CqC) AbstractC272018e.A05(83319);
                FbUserSession fbUserSession2 = img2.A01;
                ContextualSuggestionModel contextualSuggestionModel2 = img2.A03;
                String str8 = contextualSuggestionModel2.A05;
                String str9 = contextualSuggestionModel2.A0A;
                String str10 = contextualSuggestionModel2.A04;
                MII miiA002 = contextualSuggestionModel2.A00();
                C24750yX.A0C(miiA002);
                long j2 = img2.A00;
                C24750yX.A0G(fbUserSession2, 0);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "business_inbox_suggestion_bar_dismiss");
                if (c62112rgA0A2.isSampled()) {
                    C62112rg.A06(c62112rgA0A2, "android_client");
                    c62112rgA0A2.A5q(Q6V.A00(str8), "inbox_platform");
                    C23241AzZ c23241AzZ = new C23241AzZ();
                    if (str10 == null) {
                        str10 = "";
                    }
                    c23241AzZ.A07("suggestion_name", str10);
                    c23241AzZ.A07("suggestion_type", miiA002.toString());
                    c23241AzZ.A06("num_dismissals", C18O.A0Z());
                    c62112rgA0A2.A7h(c23241AzZ, "event_data");
                    AbstractC93744aC.A1A(c62112rgA0A2, j2);
                    C27253CrR c27253CrR2 = (C27253CrR) C273418w.A0D(c27181CqC2.A01);
                    Set setUnmodifiableSet2 = Collections.unmodifiableSet(AnonymousClass001.A0x());
                    ViewerContext viewerContextAx12 = ((InterfaceC89084Dk) C273418w.A0D(c27253CrR2.A00)).Ax1();
                    C273418w.A0G(c27253CrR2.A02);
                    String str11 = !C24750yX.areEqual(viewerContextAx12, ViewerContext.A01) ? viewerContextAx12.mUserId : "";
                    C24750yX.A0F(str11);
                    C273418w.A0H(c27253CrR2.A01);
                    C24750yX.A0G(str11, 4);
                    if (setUnmodifiableSet2.contains("platform")) {
                        enumC52251Piw2 = null;
                    } else {
                        if (J1Q.A00 == null && J1Q.A00 == null) {
                            J1Q.A00 = EnumC52251Piw.UNKNOWN;
                        }
                        enumC52251Piw2 = J1Q.A00;
                    }
                    A01(c62112rgA0A2, c27181CqC2, enumC52251Piw2, str11, str9);
                }
                c26085CRd = img2.A02;
                c26775CjM = (C26775CjM) c26085CRd.A00.get(C26543CfR.class);
                if (c26775CjM != null) {
                }
                return C0Es.A00;
            case 12:
                c26085CRd = ((IMG) this.A00).A02;
                obj3 = C26545CfT.class;
                c26775CjM2 = (C26775CjM) c26085CRd.A00.get(obj3);
                if (c26775CjM2 == null) {
                }
                c26775CjM = (C26775CjM) c26085CRd.A00.get(C26543CfR.class);
                if (c26775CjM != null) {
                }
                return C0Es.A00;
            case 13:
                IMG img3 = (IMG) this.A00;
                C27181CqC c27181CqC3 = (C27181CqC) AbstractC272018e.A05(83319);
                FbUserSession fbUserSession3 = img3.A01;
                ContextualSuggestionModel contextualSuggestionModel3 = img3.A03;
                String str12 = contextualSuggestionModel3.A05;
                String str13 = contextualSuggestionModel3.A0A;
                String str14 = contextualSuggestionModel3.A04;
                MII miiA003 = contextualSuggestionModel3.A00();
                C24750yX.A0C(miiA003);
                String str15 = contextualSuggestionModel3.A0B;
                long j3 = img3.A00;
                C24750yX.A0G(fbUserSession3, 0);
                C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), "business_inbox_suggestion_bar_impression");
                if (c62112rgA0A3.isSampled()) {
                    C62112rg.A06(c62112rgA0A3, "android_client");
                    c62112rgA0A3.A5q(Q6V.A00(str12), "inbox_platform");
                    C23242Aza c23242Aza = new C23242Aza();
                    if (str14 == null) {
                        str14 = "";
                    }
                    c23242Aza.A07("suggestion_name", str14);
                    c23242Aza.A07("suggestion_type", miiA003.toString());
                    if (str15 == null) {
                        str15 = "";
                    }
                    AbstractC22356AkH.A19(c23242Aza, c62112rgA0A3, "trigger", str15);
                    AbstractC93744aC.A1A(c62112rgA0A3, j3);
                    C27253CrR c27253CrR3 = (C27253CrR) C273418w.A0D(c27181CqC3.A01);
                    Set setUnmodifiableSet3 = Collections.unmodifiableSet(AnonymousClass001.A0x());
                    ViewerContext viewerContextAx13 = ((InterfaceC89084Dk) C273418w.A0D(c27253CrR3.A00)).Ax1();
                    C273418w.A0G(c27253CrR3.A02);
                    String str16 = C24750yX.areEqual(viewerContextAx13, ViewerContext.A01) ? "" : viewerContextAx13.mUserId;
                    C24750yX.A0F(str16);
                    C273418w.A0H(c27253CrR3.A01);
                    C24750yX.A0G(str16, 4);
                    if (setUnmodifiableSet3.contains("platform")) {
                        enumC52251Piw3 = null;
                    } else {
                        if (J1Q.A00 == null && J1Q.A00 == null) {
                            J1Q.A00 = EnumC52251Piw.UNKNOWN;
                        }
                        enumC52251Piw3 = J1Q.A00;
                    }
                    A01(c62112rgA0A3, c27181CqC3, enumC52251Piw3, str16, str13);
                }
                return C0Es.A00;
            case 14:
                c41681s6 = (C41681s6) A00(obj, this);
                objArr = null;
                c1ge = C1GE.A03;
                cls = ISQ.class;
                str = "AppointmentDetailContactInfoComponent";
                i = 1387443700;
                c41681s6.A06(c1ge, cls, str, objArr, i).A00(obj);
                return C0Es.A00;
            case 15:
                c41681s6 = (C41681s6) A00(obj, this);
                objArr = null;
                c1ge = C1GE.A03;
                cls = ISQ.class;
                str = "AppointmentDetailContactInfoComponent";
                i = -1075851065;
                c41681s6.A06(c1ge, cls, str, objArr, i).A00(obj);
                return C0Es.A00;
            case 16:
                AbstractC22354AkF.A15(((C38464IMj) this.A00).A01, AbstractC165617oR.A0F(obj));
                return C0Es.A00;
            case 17:
                return ((Class) A00(obj, this)).getConstructor(L7K.class).newInstance(obj);
            case 18:
                InterfaceC50431OSk interfaceC50431OSk = (InterfaceC50431OSk) obj;
                interfaceC50431OSk.BnP((NEj) A00(interfaceC50431OSk, this));
                return C0Es.A00;
            case 19:
                E8V e8v = (E8V) obj;
                e8v.CBS((InterfaceC50513OWf) A00(e8v, this));
                return C0Es.A00;
            case 20:
            case 21:
                InterfaceC50498OVp interfaceC50498OVp = (InterfaceC50498OVp) obj;
                interfaceC50498OVp.Brj((NEj) A00(interfaceC50498OVp, this));
                return C0Es.A00;
            case 22:
            case 24:
            case 26:
                interfaceC89104Dm = (InterfaceC09350Kg) A00(obj, this);
                interfaceC89104Dm.resumeWith(obj);
                return C0Es.A00;
            case 23:
                function1 = (Function1) A00(obj, this);
                function1.invoke(obj);
                return C0Es.A00;
            case 25:
                InterfaceC89104Dm interfaceC89104Dm2 = (InterfaceC89104Dm) A00(obj, this);
                boolean zBV1 = interfaceC89104Dm2.BV1();
                interfaceC89104Dm = interfaceC89104Dm2;
                if (zBV1) {
                    interfaceC89104Dm.resumeWith(obj);
                }
                return C0Es.A00;
            case 27:
                C26123CSu c26123CSu = (C26123CSu) obj;
                C24750yX.A0G(c26123CSu, 0);
                C03R c03r = c26123CSu.A00;
                InterfaceC50513OWf interfaceC50513OWf = (InterfaceC50513OWf) c03r.first;
                Collection collection = (Collection) c03r.second;
                C03R c03r2 = c26123CSu.A01;
                InterfaceC50513OWf nv1 = (InterfaceC50513OWf) c03r2.first;
                List list = (List) c03r2.second;
                C104694vM c104694vM = (C104694vM) this.A00;
                C104634vF c104634vF = ((AbstractC22714AqG) c104694vM).A00;
                c104634vF.A08.AW6().A00(AbstractC165607oQ.A1b(list));
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj4 : list) {
                    if (!((C7TU) obj4).A0C()) {
                        arrayListA0t.add(obj4);
                    }
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0t, collection);
                C104524v2 c104524v2 = c104694vM.A02;
                List list2 = (List) AbstractC156277Un.A00(arrayListA0e).get(MJX.A0B.value);
                if (list2 == null) {
                    list2 = C17700kr.A00;
                }
                String str17 = c104524v2.A01;
                if (str17 == null) {
                    str17 = c104524v2.A04;
                }
                B2I b2i = new B2I();
                b2i.A07(TraceFieldType.RequestID, str17);
                b2i.A08(AbstractC44809L6o.A00(119), list2);
                C62112rg c62112rgA0A4 = C18O.A0A(c104524v2.A03, C18M.A00(1099));
                if (c62112rgA0A4.isSampled()) {
                    String str18 = c104524v2.A01;
                    if (str18 == null) {
                        str18 = c104524v2.A04;
                    }
                    AbstractC93734aB.A1L(c62112rgA0A4, str18);
                    c62112rgA0A4.A5q(EnumC56835SXy.A04, "product_type");
                    c62112rgA0A4.A7h(b2i, "event_payload");
                    AbstractC22352AkD.A1E(c62112rgA0A4, c104524v2.A0H());
                    AbstractC93764aE.A0t(c62112rgA0A4);
                }
                MGn mGnBAn = interfaceC50513OWf.BAn();
                MGn mGn = MGn.A0A;
                if (mGnBAn != mGn) {
                    nv1 = interfaceC50513OWf;
                } else if (nv1.BAn() == mGn) {
                    nv1 = new Nv1(2);
                }
                if (nv1.BAn() != mGn) {
                    c104694vM.A06(MI9.A0E, arrayListA0e, null);
                } else {
                    AbstractC26547CfV.A00(c104524v2, C0RG.A01, C104524v2.A04(interfaceC50513OWf, arrayListA0e));
                    if (arrayListA0e.isEmpty()) {
                        c104694vM.A06(MI9.A0P, null, null);
                    } else {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it2 = arrayListA0e.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (((C7TU) next2).A06() != null) {
                                arrayListA0t2.add(next2);
                            }
                        }
                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t2));
                        Iterator it3 = arrayListA0t2.iterator();
                        while (it3.hasNext()) {
                            Object next3 = it3.next();
                            C104614vC c104614vC = c104634vF.A07;
                            String strA0A = ((C7TU) next3).A0A();
                            C24750yX.A0G(strA0A, 0);
                            linkedHashMapA0s.put(next3, c104614vC.A00.get(strA0A));
                        }
                        LinkedHashMap linkedHashMapA0I = c104524v2.A0I(c104694vM.A05(), linkedHashMapA0s, true);
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA0s);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            ((C7TU) entryA13.getKey()).A0B((OYk) entryA13.getValue());
                        }
                        c104524v2.A0S(C0RG.A0C, c104694vM.A05(), AbstractC12100Xa.A0m(linkedHashMapA0I.values()));
                        EAO eao = c104694vM.A04;
                        String strA05 = c104694vM.A05();
                        String str19 = c104524v2.A01;
                        if (str19 == null) {
                            str19 = c104524v2.A04;
                        }
                        eao.Cjp(new DUB(c104694vM, arrayListA0t2, arrayListA0e, linkedHashMapA0I), strA05, str19, arrayListA0t2);
                    }
                }
                return C0Es.A00;
            case 28:
                C7TU c7tu = (C7TU) obj;
                C24750yX.A0G(c7tu, 0);
                zA03 = C24750yX.areEqual(c7tu.A0A(), ((BRR) this.A00).A07) && c7tu.A04() == C0RG.A01 && !c7tu.A0C();
                return Boolean.valueOf(zA03);
            case 29:
                return C0Es.A00;
            case 30:
                AddPaymentCardResult addPaymentCardResult = (AddPaymentCardResult) obj;
                C48643NDz c48643NDz = ((MZJ) this.A00).A00;
                if (c48643NDz == null) {
                    throw AnonymousClass001.A0O();
                }
                C24750yX.A0F(addPaymentCardResult);
                boolean zA1W = AbstractC93744aC.A1W(addPaymentCardResult);
                ImmutableList<String> immutableList2 = addPaymentCardResult.authTicketsWithPttKidFilteringIds;
                if (immutableList2 == null || (strA0w = C18N.A0w(immutableList2, zA1W ? 1 : 0)) == null || strA0w.length() == 0) {
                    return null;
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                String str20 = c48643NDz.A04;
                Map mapUnmodifiableMap = Collections.unmodifiableMap(c48643NDz.A0A);
                C06D.A02(mapUnmodifiableMap);
                mapA0w.putAll(mapUnmodifiableMap);
                String str21 = c48643NDz.A06;
                int i2 = c48643NDz.A00;
                C06D.A02(str20);
                C06D.A02(str21);
                Map mapUnmodifiableMap2 = Collections.unmodifiableMap(mapA0w);
                CUv cUv = new CUv();
                cUv.A03 = strA0w;
                cUv.A01 = str20;
                cUv.A02 = str21;
                cUv.A00 = i2;
                cUv.A04 = mapUnmodifiableMap2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cUv;
            case 31:
                Map.Entry entry = (Map.Entry) obj;
                zA03 = ((C30741Pk) C273418w.A0D(((C19F) A00(entry, this)).A04)).A03(entry.getValue());
                return Boolean.valueOf(zA03);
            case 32:
                ComposerEvent composerEvent = (ComposerEvent) obj;
                C24750yX.A0G(composerEvent, 0);
                if ((composerEvent instanceof GifClickEvent) && (gifClickEvent = (GifClickEvent) composerEvent) != null && (messengerExternalMediaResource = gifClickEvent.A01) != null && (immutableList = messengerExternalMediaResource.A03) != null && (mediaResource = (MediaResource) AbstractC12100Xa.A0V(immutableList)) != null) {
                    C09Z c09z2 = (C09Z) this.A00;
                    C0X0 c0x0 = c09z2.mHost.A03;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("result_gif", new OpaqueParcelable(new GIFMetadata(mediaResource.A0G, mediaResource.A04, mediaResource.A00)));
                    c0x0.A1P("NotesGIFSearchFragment", bundleA0G);
                    c09z = c09z2;
                    c09z.A0z();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                long jA07 = AnonymousClass001.A07(obj);
                NotePromptsLoader notePromptsLoader = (NotePromptsLoader) this.A00;
                C27184CqF c27184CqF = notePromptsLoader.A07;
                ReentrantReadWriteLock reentrantReadWriteLock = c27184CqF.A01;
                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                int i3 = 0;
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                    for (int i4 = 0; i4 < readHoldCount; i4++) {
                        lock.unlock();
                    }
                } else {
                    readHoldCount = 0;
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    Map map2 = c27184CqF.A00;
                    Iterator it4 = map2.values().iterator();
                    do {
                        next = null;
                        if (it4.hasNext()) {
                            next = it4.next();
                        }
                        notePrompt = (NotePrompt) next;
                        if (notePrompt != null && (user = notePrompt.A06) != null && (str2 = user.A17) != null) {
                            map2.remove(str2);
                        }
                        while (i3 < readHoldCount) {
                            lock.lock();
                            i3++;
                        }
                        writeLock.unlock();
                        c3ji = notePromptsLoader.A06;
                        if (c3ji != null) {
                            ReentrantReadWriteLock.ReadLock lock2 = c27184CqF.A01.readLock();
                            lock2.lock();
                            try {
                                List listA0m = AbstractC12100Xa.A0m(map2.values());
                                lock2.unlock();
                                c3ji.A00(AbstractC07670Bu.A00(listA0m));
                            } catch (Throwable th2) {
                                lock2.unlock();
                                throw th2;
                            }
                        }
                        return C0Es.A00;
                    } while (((NotePrompt) next).A03 != jA07);
                    notePrompt = (NotePrompt) next;
                    if (notePrompt != null) {
                        map2.remove(str2);
                    }
                    while (i3 < readHoldCount) {
                    }
                    writeLock.unlock();
                    c3ji = notePromptsLoader.A06;
                    if (c3ji != null) {
                    }
                    return C0Es.A00;
                } catch (Throwable th3) {
                    while (i3 < readHoldCount) {
                        lock.lock();
                        i3++;
                    }
                    writeLock.unlock();
                    throw th3;
                }
            case 34:
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = (MusicPickerBottomSheetFragment) this.A00;
                C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
                MusicListGraphQLOptimalFetcher musicListGraphQLOptimalFetcher = musicPickerBottomSheetFragment.A05;
                if (musicListGraphQLOptimalFetcher == null) {
                    str3 = "musicListGraphQLOptimalFetcher";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                musicListGraphQLOptimalFetcher.A01();
                MusicPickerBottomSheetFragment.A0B(musicPickerBottomSheetFragment, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment2 = ((C25114Bqh) this.A00).A07.A00;
                C27421Cun c27421Cun2 = MusicPickerBottomSheetFragment.A0K;
                C273418w.A0C(((C27185CqG) C273418w.A0D(musicPickerBottomSheetFragment2.A0E)).A01).markerEnd(913384463, (short) 4);
                c09z = musicPickerBottomSheetFragment2;
                c09z.A0z();
                return C0Es.A00;
            case 36:
                LyricsEntry lyricsEntry = (LyricsEntry) ((C25176Brh) this.A00).A03.get(AnonymousClass001.A01(obj));
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append(lyricsEntry.A01);
                sbA0k3.append('-');
                return AnonymousClass001.A0e(lyricsEntry.A02, sbA0k3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((C1075453g) this.A00).A01(C18N.A0g());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                function0 = ((C25224Bsb) this.A00).A0D;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((C25224Bsb) this.A00).A0C;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C81433qH.A05(C81443qI.A00((C81443qI) this.A00), 23);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC22352AkD.A1T(this.A00);
                return C0Es.A00;
            case 44:
                ((C25105BqY) this.A00).A07.CKM();
                return C0Es.A00;
            case 45:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                C25105BqY c25105BqY = (C25105BqY) this.A00;
                int action = c112665Pu.A00().getAction();
                C27547CxE c27547CxE = c25105BqY.A06;
                float x = c112665Pu.A00().getX();
                if (x < 0.0f) {
                    x = 0.0f;
                }
                float f = c27547CxE.A03 - c27547CxE.A02;
                if (x > f) {
                    x = f;
                }
                long eventTime = c112665Pu.A00().getEventTime() - c112665Pu.A00().getDownTime();
                if (action != 0) {
                    if (action == 1) {
                        ViewParent parent = c112665Pu.A01().getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                        if (eventTime < 100) {
                            c25105BqY.A07.CVD(x);
                        }
                    } else if (action != 2) {
                        ViewParent parent2 = c112665Pu.A01().getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if (eventTime >= 100) {
                        if (!c27547CxE.A00) {
                            c27547CxE.A00 = true;
                            c25105BqY.A07.CVE();
                        }
                        c25105BqY.A07.CVG(x);
                    }
                    if (c27547CxE.A00) {
                        c27547CxE.A00 = false;
                        c25105BqY.A07.CVF();
                    }
                } else {
                    ViewParent parent3 = c112665Pu.A01().getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(true);
                    }
                }
                return Boolean.valueOf(zA03);
            case 46:
                Boolean bool = (Boolean) obj;
                C23353B4z c23353B4z = (C23353B4z) this.A00;
                int i5 = C23353B4z.A0H;
                LithoView lithoView = c23353B4z.A03;
                if (lithoView != null) {
                    long j4 = C24976BoT.A04;
                    MigColorScheme migColorScheme = c23353B4z.A05;
                    if (migColorScheme == null) {
                        str3 = "userColorScheme";
                    } else {
                        FbUserSession fbUserSession4 = c23353B4z.A02;
                        if (fbUserSession4 == null) {
                            str3 = "fbUserSession";
                        } else {
                            C27044Cnv c27044Cnv = c23353B4z.A0E;
                            C24750yX.A0F(bool);
                            boolean zBooleanValue = bool.booleanValue();
                            C24750yX.A0G(c27044Cnv, 3);
                            C24976BoT c24976BoT = new C24976BoT();
                            c24976BoT.A01 = migColorScheme;
                            c24976BoT.A00 = fbUserSession4;
                            c24976BoT.A02 = c27044Cnv;
                            c24976BoT.A03 = zBooleanValue;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24976BoT);
                        }
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 47:
                C26741Cio c26741Cio = (C26741Cio) obj;
                C24976BoT c24976BoT2 = (C24976BoT) A00(c26741Cio, this);
                long j5 = C24976BoT.A04;
                C27044Cnv c27044Cnv2 = c24976BoT2.A02;
                String str22 = c26741Cio.A00;
                C24750yX.A0B(str22);
                C23353B4z c23353B4z2 = c27044Cnv2.A00;
                int i6 = C23353B4z.A0H;
                C30601EVp c30601EVp = c23353B4z2.A04;
                if (c30601EVp != null) {
                    c30601EVp.A1Y(str22);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                B52 b52 = ((C25121Bqo) A00(abstractCollection, this)).A09.A00;
                if (b52.A0C != null) {
                    b52.A0E = !abstractCollection.equals(AbstractC12100Xa.A0x(r0));
                    B52.A02(b52, abstractCollection.size());
                }
                return C0Es.A00;
            case 49:
                ImmutableList immutableList3 = (ImmutableList) obj;
                B52 b522 = ((C25121Bqo) A00(immutableList3, this)).A09.A00;
                if (b522.A0C == null) {
                    b522.A0C = immutableList3;
                }
                return C0Es.A00;
        }
    }
}
