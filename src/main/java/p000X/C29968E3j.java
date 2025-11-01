package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.threadbans.data.ThreadBansModel;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3j */
/* loaded from: classes6.dex */
public final class C29968E3j extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1560$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29968E3j(Object obj, int i) {
        super(1);
        this.f1560$t = i;
        this.A00 = obj;
    }

    public static C29968E3j A00(Object obj, int i) {
        return new C29968E3j(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0048 A[PHI: r1
      0x0048: PHI (r1v68 boolean) = (r1v67 boolean), (r1v69 boolean) binds: [B:328:0x0037, B:330:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x055a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
        C23334B4e c23334B4e;
        C41681s6 c41681s6;
        C52122Sr c52122SrA0W;
        String str;
        Function0 function0;
        Uri uri;
        Window window;
        String str2;
        long jA00;
        D9H d9h;
        boolean z;
        C0X0 parentFragmentManager;
        String str3;
        C23359B5f c23359B5f;
        B65 b65;
        FbUserSession fbUserSession;
        int i;
        GroupThreadData groupThreadDataAqk;
        String str4;
        C1GB c1gbA1c;
        LithoView lithoViewA1d;
        C24344BeH c24344BeH;
        LithoView lithoView;
        RequestToJoinChatInfo requestToJoinChatInfo;
        InterfaceC30151EAl interfaceC30151EAl;
        C23338B4i c23338B4i;
        switch (this.f1560$t) {
            case 0:
                C24831Bm8 c24831Bm8 = (C24831Bm8) this.A00;
                String strA00 = ((C27484Cvt) obj).A00();
                c23334B4e = c24831Bm8.A03.A00;
                c23334B4e.A09 = strA00;
                C23334B4e.A01(c23334B4e.A00, c23334B4e);
                return C0Es.A00;
            case 1:
                C24831Bm8 c24831Bm82 = (C24831Bm8) this.A00;
                String strA002 = ((C27484Cvt) obj).A00();
                c23334B4e = c24831Bm82.A03.A00;
                c23334B4e.A0A = strA002;
                C23334B4e.A01(c23334B4e.A00, c23334B4e);
                return C0Es.A00;
            case 2:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                ((E9I) this.A00).C7X(mediaResource);
                return C0Es.A00;
            case 3:
                ((C24587BiC) this.A00).A01.A09 = ((C27484Cvt) obj).A00();
                return C0Es.A00;
            case 4:
            case 5:
                BTL btl = (BTL) obj;
                EVl eVl = (EVl) this.A00;
                eVl.A04 = btl.A00;
                eVl.A06 = btl.A01;
                BTF btf = (BTF) btl.A02;
                C31747Erm c31747Erm = (C31747Erm) btf.A01;
                eVl.A02 = c31747Erm;
                EVl.A03(eVl, c31747Erm, btf.A00);
                return C0Es.A00;
            case 6:
                C24750yX.A0G(obj, 0);
                C32926FfB c32926FfB = (C32926FfB) this.A00;
                AbstractC22357AkI.A0G(c32926FfB.A02).A00(c32926FfB.A01, obj);
                return C0Es.A00;
            case 7:
                Member member = (Member) obj;
                c41681s6 = (C41681s6) this.A00;
                C24750yX.A0F(member);
                C24750yX.A0G(member, 1);
                C25659C0r c25659C0r = new C25659C0r();
                c25659C0r.A00 = member;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c41681s6.A02 != null) {
                    c52122SrA0W = AbstractC165627oS.A0W(c25659C0r, 1);
                    str = "updateState:CommunityProfileComponent.updateMemberState";
                    c41681s6.A0S(c52122SrA0W, str);
                }
                return C0Es.A00;
            case 8:
                ProfileSheet profileSheet = (ProfileSheet) obj;
                c41681s6 = (C41681s6) this.A00;
                AbstractC22357AkI.A1P(profileSheet);
                C25661C0t c25661C0t = new C25661C0t();
                c25661C0t.A00 = profileSheet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c41681s6.A02 != null) {
                    c52122SrA0W = AbstractC22360AkL.A0S(c25661C0t);
                    str = "updateState:CommunityProfileComponent.updateLoadingState";
                    c41681s6.A0S(c52122SrA0W, str);
                }
                return C0Es.A00;
            case 9:
                function0 = ((C24757Bkw) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 10:
                MediaResource mediaResource2 = (MediaResource) obj;
                if (mediaResource2 != null && (uri = mediaResource2.A0G) != null) {
                    B4I b4i = (B4I) this.A00;
                    CanvasOverlayCropViewFragment canvasOverlayCropViewFragmentA06 = (CanvasOverlayCropViewFragment) b4i.getParentFragmentManager().A0a("montage crop view");
                    b4i.A07 = canvasOverlayCropViewFragmentA06;
                    if (canvasOverlayCropViewFragmentA06 == null) {
                        canvasOverlayCropViewFragmentA06 = CanvasOverlayCropViewFragment.A06(null, uri, null, b4i.A08 ? C0RG.A00 : C0RG.A01);
                        b4i.A07 = canvasOverlayCropViewFragmentA06;
                    }
                    if (canvasOverlayCropViewFragmentA06 != null) {
                        Dialog dialog = canvasOverlayCropViewFragmentA06.mDialog;
                        if (dialog == null || !dialog.isShowing()) {
                            C93814aK c93814aK = b4i.A02;
                            if (c93814aK == null) {
                                str2 = "viewOrientationLockHelper";
                                C24750yX.A0O(str2);
                                throw C0RU.createAndThrow();
                            }
                            c93814aK.A02();
                            FragmentActivity activity = b4i.getActivity();
                            if (activity != null && (window = activity.getWindow()) != null) {
                                window.setFlags(5381, 5381);
                            }
                            canvasOverlayCropViewFragmentA06.A0x(b4i.getParentFragmentManager(), "montage crop view");
                        }
                        b4i.A09 = false;
                        canvasOverlayCropViewFragmentA06.A0A = b4i.A0E;
                    }
                }
                return C0Es.A00;
            case 11:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C48562By c48562By = (C48562By) this.A00;
                C41799Jnm c41799Jnm = (C41799Jnm) c48562By.A09.getValue();
                Context contextRequireContext = c48562By.requireContext();
                if (zA1U) {
                    c41799Jnm.A03(contextRequireContext);
                    C48562By.A01(c48562By);
                } else {
                    c41799Jnm.A02(contextRequireContext);
                    ((C93814aK) c48562By.A0E.getValue()).A05(-1);
                }
                return C0Es.A00;
            case 12:
                EnumC39923Ix6 enumC39923Ix6 = (EnumC39923Ix6) obj;
                C24750yX.A0G(enumC39923Ix6, 0);
                C48562By c48562By2 = (C48562By) this.A00;
                EnumC39923Ix6 enumC39923Ix62 = c48562By2.A01;
                if (enumC39923Ix62 == null) {
                    c48562By2.A01 = enumC39923Ix6;
                    enumC39923Ix62 = enumC39923Ix6;
                }
                int i2 = enumC39923Ix6.degrees;
                if (i2 % 180 != 0) {
                    i2 -= 180;
                }
                double d = enumC39923Ix62.degrees;
                if (d % 180.0d != 0.0d) {
                    d -= 180.0d;
                }
                ((C113475Ty) c48562By2.A0C.getValue()).A07(i2 - d);
                return C0Es.A00;
            case 13:
                File file = (File) obj;
                C24750yX.A0G(file, 0);
                C48562By c48562By3 = (C48562By) this.A00;
                InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(c48562By3);
                Community community = c48562By3.A02;
                if (community == null) {
                    str2 = "community";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                C23347B4s c23347B4s = new C23347B4s();
                AbstractC22362AkN.A1B(c23347B4s, "community", community, C18N.A17("photo_uri", Uri.fromFile(file)), AbstractC22357AkI.A13("from_gallery", false));
                interfaceC875145mA0J.CqG(c23347B4s, C23347B4s.__redex_internal_original_name);
                return C0Es.A00;
            case 14:
                DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = (DirectAddDisclosureBottomSheetFragment) this.A00;
                directAddDisclosureBottomSheetFragment.A0B = false;
                directAddDisclosureBottomSheetFragment.A01 = (BTH) obj;
                lithoViewA1d = directAddDisclosureBottomSheetFragment.A1d();
                c1gbA1c = directAddDisclosureBottomSheetFragment.A1c(AbstractC22352AkD.A0O(directAddDisclosureBottomSheetFragment.A1d()));
                lithoViewA1d.A11(c1gbA1c);
                return C0Es.A00;
            case 15:
                List<Community> list = (List) obj;
                MediatorLiveData mediatorLiveData = ((C27616Cyg) this.A00).A04;
                C24750yX.A0F(list);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (Community community2 : list) {
                    String str5 = community2.A0U;
                    C24750yX.A0C(str5);
                    arrayListA1R.add(new BT0(str5, community2.A0a, 1));
                }
                mediatorLiveData.setValue(arrayListA1R);
                return C0Es.A00;
            case 16:
                C25138Br5 c25138Br5 = (C25138Br5) this.A00;
                C0X0 c0x0 = c25138Br5.A00;
                Calendar calendar = c25138Br5.A0D;
                if (calendar != null) {
                    Date dateA0z = AbstractC22354AkF.A0z(calendar);
                    Date date = c25138Br5.A0F;
                    Date date2 = c25138Br5.A0E;
                    if (D13.A00(dateA0z, date, date2) || !D13.A01(AbstractC22354AkF.A0z(calendar), date, date2)) {
                        Date time = D13.A00(AbstractC22354AkF.A0z(calendar), date, date2) ? calendar.getTime() : c25138Br5.A0B.getTime();
                        C24750yX.A0C(time);
                        jA00 = AbstractC41933Jrz.A00(time);
                        AbstractC41933Jrz.A01(c0x0, c25138Br5.A05, null, null, c25138Br5.A0F, c25138Br5.A0E, jA00).A0t(c0x0, c25138Br5.A06);
                    } else {
                        jA00 = AbstractC41933Jrz.A00(date2);
                        AbstractC41933Jrz.A01(c0x0, c25138Br5.A05, null, null, c25138Br5.A0F, c25138Br5.A0E, jA00).A0t(c0x0, c25138Br5.A06);
                    }
                }
                return C0Es.A00;
            case 17:
                C23360B5g c23360B5g = ((C25207BsK) this.A00).A06.A00;
                D9H d9h2 = c23360B5g.A03;
                str2 = "eventCreationUiModel";
                if (d9h2 != null) {
                    if (d9h2.A02().A0B) {
                        d9h = c23360B5g.A03;
                        if (d9h != null) {
                            z = false;
                            d9h.A07(z);
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 18:
                C23360B5g c23360B5g2 = ((C25207BsK) this.A00).A06.A00;
                D9H d9h3 = c23360B5g2.A03;
                str2 = "eventCreationUiModel";
                if (d9h3 != null) {
                    if (!d9h3.A02().A09) {
                        C93834aM c93834aMA0X = AbstractC22361AkM.A0X(c23360B5g2);
                        LithoView lithoView2 = c23360B5g2.A00;
                        if (lithoView2 != null) {
                            c93834aMA0X.A03(lithoView2, AbstractC165627oS.A0o(c23360B5g2.A08), AbstractC22354AkF.A0x(c23360B5g2, 2132035637));
                        }
                        str2 = "lithoView";
                    }
                    d9h = c23360B5g2.A03;
                    if (d9h != null) {
                        z = d9h.A02().A09;
                        d9h.A07(z);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 19:
                D9H d9h4 = ((C25207BsK) this.A00).A06.A00.A03;
                if (d9h4 != null) {
                    d9h4.A03(EventCreationState.A00(d9h4.A02(), null, C0RG.A0C, null, null, null, null, null, null, null, 4087, false));
                    return C0Es.A00;
                }
                str2 = "eventCreationUiModel";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 20:
                parentFragmentManager = ((C25207BsK) this.A00).A06.A00.getParentFragmentManager();
                str3 = "request_key_location_click";
                parentFragmentManager.A1P(str3, Bundle.EMPTY);
                return C0Es.A00;
            case 21:
                C27484Cvt c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                C26802Cjn c26802Cjn = ((C25207BsK) this.A00).A06;
                String strA003 = c27484CvtA0P.A00();
                D9H d9h5 = c26802Cjn.A00.A03;
                if (d9h5 != null) {
                    d9h5.A05(strA003);
                    return C0Es.A00;
                }
                str2 = "eventCreationUiModel";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 22:
                AbstractC1072652a.A01(((C25207BsK) this.A00).A05);
                return C0Es.A00;
            case 23:
                C24750yX.A0G(obj, 0);
                ((C89744Gn) this.A00).A00(obj);
                return C0Es.A00;
            case 24:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 25:
                C26804Cjp c26804Cjp = ((C24589BiE) this.A00).A01;
                String strA004 = ((C27484Cvt) obj).A00();
                c23359B5f = c26804Cjp.A00;
                c23359B5f.A03 = false;
                c23359B5f.A02 = strA004;
                C23359B5f.A01(c23359B5f);
                return C0Es.A00;
            case 26:
                c23359B5f = ((C24589BiE) this.A00).A01.A00;
                String str6 = c23359B5f.A02;
                str2 = "inputUrl";
                if (str6 != null) {
                    String strA0r = AbstractC93744aC.A0r(str6);
                    if (AbstractC22352AkD.A0y("\\s").A07(str6) || !Patterns.WEB_URL.matcher(strA0r).find()) {
                        c23359B5f.A03 = true;
                        C23359B5f.A01(c23359B5f);
                        return C0Es.A00;
                    }
                    D9H d9h6 = c23359B5f.A01;
                    if (d9h6 == null) {
                        str2 = "eventsCreationLocationViewData";
                    } else {
                        String str7 = c23359B5f.A02;
                        if (str7 != null) {
                            D9H.A01(d9h6, null, str7);
                            parentFragmentManager = c23359B5f.getParentFragmentManager();
                            str3 = "request_key_external_link_submitted";
                            parentFragmentManager.A1P(str3, Bundle.EMPTY);
                            return C0Es.A00;
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 27:
                C26803Cjo c26803Cjo = ((C24343BeG) this.A00).A01.A00.A01;
                if (c26803Cjo == null) {
                    str2 = "stateListener";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                parentFragmentManager = c26803Cjo.A00.getParentFragmentManager();
                str3 = "request_key_external_url_click";
                parentFragmentManager.A1P(str3, Bundle.EMPTY);
                return C0Es.A00;
            case 28:
                List list2 = (List) obj;
                C23340B4k c23340B4k = (C23340B4k) this.A00;
                LithoView lithoView3 = c23340B4k.A01;
                str2 = "lithoView";
                if (lithoView3 != null) {
                    C29969E3k c29969E3k = new C29969E3k(2, AbstractC22352AkD.A0O(lithoView3), c23340B4k);
                    LithoView lithoView4 = c23340B4k.A01;
                    if (lithoView4 != null) {
                        FbUserSession fbUserSession2 = c23340B4k.A00;
                        if (fbUserSession2 != null) {
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23340B4k.A06);
                            C24750yX.A0G(migColorSchemeA0o, 3);
                            C24344BeH c24344BeH2 = new C24344BeH();
                            c24344BeH2.A00 = fbUserSession2;
                            c24344BeH2.A02 = list2;
                            c24344BeH2.A01 = migColorSchemeA0o;
                            c24344BeH2.A03 = c29969E3k;
                            lithoView = lithoView4;
                            c24344BeH = c24344BeH2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoViewA1d = lithoView;
                            c1gbA1c = c24344BeH;
                            lithoViewA1d.A11(c1gbA1c);
                            return C0Es.A00;
                        }
                        str2 = "fbUserSession";
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 29:
                C23364B5k.A01((C23364B5k) this.A00);
                return C0Es.A00;
            case 30:
                b65 = (B65) this.A00;
                b65.A06 = (ThreadSummary) obj;
                Context contextRequireContext2 = b65.requireContext();
                Community community3 = b65.A04;
                C2Mz c2Mz = null;
                CommunityMessagingFbGroupType communityMessagingFbGroupType = community3 == null ? community3.A0L : null;
                C03G c03gA0x = AbstractC22352AkD.A0x();
                GSl gSl = GSl.A00;
                fbUserSession = b65.A00;
                str2 = "fbUserSession";
                if (fbUserSession != null) {
                    String strA05 = gSl.A05(fbUserSession, communityMessagingFbGroupType, b65.A06);
                    c03gA0x.element = strA05;
                    if (strA05 == null) {
                        B65.A01(b65);
                    } else {
                        Object objA00 = GSl.A00(Pj8.A02, strA05);
                        if (objA00 == null) {
                            objA00 = c03gA0x.element;
                        }
                        c03gA0x.element = objA00;
                        Community community4 = b65.A04;
                        if ((community4 != null ? community4.A0T : null) != null) {
                            C1289065j c1289065j = C1289065j.A00;
                            if (community4 == null || (str4 = community4.A0T) == null) {
                                throw AnonymousClass001.A0O();
                            }
                            boolean z2 = c1289065j.A03(Long.parseLong(str4));
                            ThreadSummary threadSummary = b65.A06;
                            if (threadSummary != null && (groupThreadDataAqk = threadSummary.Aqk()) != null) {
                                c2Mz = groupThreadDataAqk.A05;
                            }
                            boolean z3 = c2Mz == C2Mz.A02;
                            if (z2) {
                                i = 2132033375;
                                if (z3) {
                                    i = 2132033376;
                                }
                            } else {
                                i = 2132019882;
                                if (z3) {
                                    i = 2132019881;
                                }
                            }
                            LithoView lithoView5 = b65.A01;
                            if (lithoView5 != null) {
                                FbUserSession fbUserSession3 = b65.A00;
                                if (fbUserSession3 != null) {
                                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b65.A08);
                                    String str8 = (String) c03gA0x.element;
                                    boolean zA02 = B65.A02(b65, z2);
                                    DNZ dnz = new DNZ(contextRequireContext2, b65, c03gA0x, z2);
                                    String string = contextRequireContext2.getResources().getString(i);
                                    if (b65.A00 != null) {
                                        lithoView5.A10(new C25196Bs1(fbUserSession3, dnz, migColorSchemeA0o2, str8, string, C18N.A0v(C1CO.A08(), 36880403134743570L), true, false, zA02, z2, z2));
                                    }
                                }
                            } else {
                                str2 = "lithoView";
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 31:
                b65 = (B65) this.A00;
                b65.A04 = (Community) obj;
                Context contextRequireContext22 = b65.requireContext();
                Community community32 = b65.A04;
                C2Mz c2Mz2 = null;
                if (community32 == null) {
                }
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                GSl gSl2 = GSl.A00;
                fbUserSession = b65.A00;
                str2 = "fbUserSession";
                if (fbUserSession != null) {
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 32:
                ThreadKey threadKey = (ThreadKey) obj;
                E9N e9n = (E9N) C273418w.A0D(((CVG) this.A00).A06);
                C24750yX.A0F(threadKey);
                return e9n.AU7(threadKey);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Community community5 = (Community) obj;
                if (community5 != null) {
                    String str9 = community5.A0T;
                    boolean zA022 = C1289065j.A02(str9);
                    String str10 = community5.A0V;
                    String strA005 = GSl.A00(Pj8.A02, str10);
                    if (strA005 == null) {
                        strA005 = str10;
                    }
                    B4O b4o = (B4O) this.A00;
                    String str11 = community5.A0W;
                    C24750yX.A0C(str11);
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(community5.A0X);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    String str12 = community5.A0U;
                    C24750yX.A0C(str12);
                    C24750yX.A0C(str9);
                    boolean zA1X = AbstractC93744aC.A1X(community5.A0L, CommunityMessagingFbGroupType.A03);
                    LithoView lithoView6 = b4o.A02;
                    if (lithoView6 != null) {
                        FbUserSession fbUserSession4 = b4o.A00;
                        str2 = "fbUserSession";
                        if (fbUserSession4 != null) {
                            MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(b4o.A05);
                            C28261DSh c28261DShA00 = C28261DSh.A00(b4o, 68);
                            boolean zA023 = B4O.A02(b4o, str12, zA022);
                            if (b4o.A00 != null) {
                                String strA0v = C18N.A0v(C1CO.A08(), 36880403134809107L);
                                C28125DNa c28125DNa = new C28125DNa(uriA04, b4o, str11, str12, str9, zA022);
                                C24750yX.A0G(migColorSchemeA0o3, 2);
                                C24783BlM c24783BlM = new C24783BlM();
                                c24783BlM.A00 = fbUserSession4;
                                c24783BlM.A02 = migColorSchemeA0o3;
                                c24783BlM.A03 = c28261DShA00;
                                c24783BlM.A05 = strA005;
                                c24783BlM.A07 = zA1X;
                                c24783BlM.A09 = zA022;
                                c24783BlM.A08 = zA023;
                                c24783BlM.A04 = strA0v;
                                c24783BlM.A06 = zA022;
                                c24783BlM.A01 = c28125DNa;
                                lithoView = lithoView6;
                                c24344BeH = c24783BlM;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoViewA1d = lithoView;
                                c1gbA1c = c24344BeH;
                                lithoViewA1d.A11(c1gbA1c);
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 34:
                function0 = ((C25181Brm) this.A00).A03.A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C25181Brm) this.A00).A03.A06;
                function0.invoke();
                return C0Es.A00;
            case 36:
                function0 = ((C25181Brm) this.A00).A03.A07;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = ((C25173Bre) this.A00).A01.A07;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C1075453g c1075453g = (C1075453g) this.A00;
                if (!AbstractC22360AkL.A1X(c1075453g)) {
                    c1075453g.A00();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                DAS das = (DAS) this.A00;
                C273418w.A07(das.A05).A06(new RunnableC28708DfV(das, (String) obj));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                throw AnonymousClass001.A0R("joinFlowComponentCallback");
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                throw AnonymousClass001.A0R("joinFlowComponentCallback");
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C23338B4i c23338B4i2 = (C23338B4i) this.A00;
                ThreadSummary threadSummary2 = ((ThreadSummaryDataModel) obj).A00;
                c23338B4i2.A0D = threadSummary2;
                if (threadSummary2 != null) {
                    c23338B4i2.A0K = AbstractC52392Tx.A01(threadSummary2);
                    C23338B4i.A04(c23338B4i2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Community community6 = (Community) obj;
                C23338B4i c23338B4i3 = (C23338B4i) this.A00;
                if (c23338B4i3.A09 == null || c23338B4i3.A08 != CommunityMemberListSource.A0L) {
                    String str13 = community6.A0T;
                    C24750yX.A0C(str13);
                    String str14 = community6.A0U;
                    long jA09 = AbstractC93734aB.A09(str14);
                    ThreadKey threadKey2 = c23338B4i3.A0C;
                    str2 = "threadKey";
                    if (threadKey2 != null) {
                        CommunityExtraData communityExtraData = new CommunityExtraData(null, null, C18N.A0g(), null, null, AbstractC165607oQ.A12(threadKey2), str13, null, jA09);
                        ParcelableSecondaryData parcelableSecondaryData = c23338B4i3.A0F;
                        if (parcelableSecondaryData != null) {
                            c23338B4i3.A0F = C27797D4s.A00(communityExtraData, ParcelableSecondaryData.A02(parcelableSecondaryData));
                        }
                        C23338B4i.A06(c23338B4i3, C1289065j.A00(Long.parseLong(str13), C18O.A0c(str14)));
                        AbstractC272018e.A05(164063);
                        FbUserSession fbUserSession5 = c23338B4i3.A02;
                        if (fbUserSession5 == null) {
                            str2 = "fbUserSession";
                        } else {
                            ThreadKey threadKey3 = c23338B4i3.A0C;
                            if (threadKey3 != null) {
                                DGL.A00(c23338B4i3, Transformations.distinctUntilChanged(C5Rs.A00(C22408Al8.A08(fbUserSession5, threadKey3, 42), C29963E3e.A00(AbstractC272018e.A05(164062), 3))), A00(c23338B4i3, 49), 28);
                                C23338B4i.A07(c23338B4i3, C0RG.A0Y);
                                CommunityExtraData communityExtraDataA1X = c23338B4i3.A1X();
                                Long lValueOf = communityExtraDataA1X != null ? Long.valueOf(communityExtraDataA1X.A00) : null;
                                CommunityExtraData communityExtraDataA1X2 = c23338B4i3.A1X();
                                String str15 = communityExtraDataA1X2 != null ? communityExtraDataA1X2.A07 : null;
                                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c23338B4i3.A0V);
                                String strValueOf = String.valueOf(lValueOf);
                                String strValueOf2 = String.valueOf(str15);
                                ThreadKey threadKey4 = c23338B4i3.A0C;
                                if (threadKey4 != null) {
                                    String strA0g = C18O.A0g(threadKey4);
                                    String str16 = c23338B4i3.A0H;
                                    if (str16 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strValueOf2, strA0g, null, "see_chat_members_button", "thread_settings", "render_chat_members", "messenger", null, C18O.A0x("search_session_id", str16)));
                                    if (c23338B4i3.A08 == CommunityMemberListSource.A0L) {
                                        ParcelableSecondaryData parcelableSecondaryData2 = c23338B4i3.A0F;
                                        if (((parcelableSecondaryData2 == null || (requestToJoinChatInfo = (RequestToJoinChatInfo) ParcelableSecondaryData.A01(parcelableSecondaryData2, RequestToJoinChatInfo.class, null)) == null) ? null : requestToJoinChatInfo.A00) == RequestToJoinVersion.A03) {
                                            DAX daxA0b = AbstractC22358AkJ.A0b(c23338B4i3.A0Z);
                                            if (c23338B4i3.A02 != null) {
                                                ThreadKey threadKey5 = c23338B4i3.A0C;
                                                if (threadKey5 != null) {
                                                    AbstractC22357AkI.A0S(daxA0b.A00).A02(new CommunityMessagingLoggerModel(null, null, str14, str13, C18O.A0g(threadKey5), null, null, "member_requests_chat_page", "member_requests_chat_page_rendered", "community_settings", null, null));
                                                }
                                            }
                                        }
                                    }
                                    C23338B4i.A03(c23338B4i3);
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 44:
                Capabilities capabilities = (Capabilities) obj;
                C23338B4i c23338B4i4 = (C23338B4i) this.A00;
                C24750yX.A0F(capabilities);
                if (c23338B4i4.A08 != CommunityMemberListSource.A0L && (interfaceC30151EAl = c23338B4i4.A0E) != null) {
                    interfaceC30151EAl.CrP(new C28219DQr(c23338B4i4, capabilities));
                }
                return C0Es.A00;
            case 45:
                Community community7 = (Community) obj;
                c23338B4i = (C23338B4i) this.A00;
                c23338B4i.A07 = community7;
                if (community7 == null) {
                    throw AnonymousClass001.A0O();
                }
                ParcelableSecondaryData parcelableSecondaryData3 = c23338B4i.A0F;
                if (parcelableSecondaryData3 != null) {
                    c23338B4i.A0F = C27797D4s.A00(community7, ParcelableSecondaryData.A02(parcelableSecondaryData3));
                }
                C23338B4i.A05(c23338B4i);
                return C0Es.A00;
            case 46:
                c23338B4i = (C23338B4i) this.A00;
                c23338B4i.A0J = (List) obj;
                C23338B4i.A05(c23338B4i);
                return C0Es.A00;
            case 47:
                if (!C18O.A1Y(obj, true)) {
                    if (C18O.A1Y(obj, false)) {
                        c23338B4i = (C23338B4i) this.A00;
                        c23338B4i.A0a.remove(1);
                    }
                    return C0Es.A00;
                }
                c23338B4i = (C23338B4i) this.A00;
                c23338B4i.A0a.add(1);
                C23338B4i.A05(c23338B4i);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                CSP csp = (CSP) obj;
                c23338B4i = (C23338B4i) this.A00;
                ImmutableList immutableList = csp.A00;
                if (immutableList == null) {
                    throw AnonymousClass001.A0O();
                }
                c23338B4i.A0G = immutableList;
                int iIntValue = csp.A01.intValue();
                InterfaceC30040E6d interfaceC30040E6dA01 = null;
                boolean z4 = true;
                if (iIntValue != 1) {
                    z4 = false;
                    if (iIntValue == 2) {
                        c23338B4i.A0O = z4;
                    } else {
                        if (iIntValue != 0) {
                            throw C18N.A16();
                        }
                        c23338B4i.A0O = false;
                        interfaceC30040E6dA01 = C23338B4i.A01(c23338B4i);
                    }
                    c23338B4i.A0A = interfaceC30040E6dA01;
                    C23338B4i.A05(c23338B4i);
                }
                return C0Es.A00;
            default:
                ThreadBansModel threadBansModel = (ThreadBansModel) obj;
                c23338B4i = (C23338B4i) this.A00;
                ParcelableSecondaryData parcelableSecondaryData4 = c23338B4i.A0F;
                if (parcelableSecondaryData4 != null) {
                    c23338B4i.A0F = C27797D4s.A00(threadBansModel, ParcelableSecondaryData.A02(parcelableSecondaryData4));
                    C23338B4i.A05(c23338B4i);
                }
                return C0Es.A00;
        }
    }
}
