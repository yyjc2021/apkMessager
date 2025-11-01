package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllRowItem;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxEventsConfigProviderImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AkW */
/* loaded from: classes6.dex */
public final class C22370AkW extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f854$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22370AkW(Object obj, int i) {
        super(1);
        this.f854$t = i;
        this.A00 = obj;
    }

    public static Object A00(FbUserSession fbUserSession, Iterable iterable) {
        List listA0f = C17700kr.A00;
        for (ThreadSummary threadSummary : AbstractC12100Xa.A0p(iterable, 40)) {
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                UserKey userKey = AbstractC93734aB.A0j(it).A05.A0G;
                if (!AbstractC22355AkG.A1Z(fbUserSession, userKey.f3830id) && !C24750yX.areEqual(userKey.f3830id, C18M.A00(665))) {
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(118);
                    String str = userKey.f3830id;
                    C24750yX.A0G(str, 0);
                    c58472jeA0H.A0A("thread_id", str);
                    String strValueOf = String.valueOf(threadSummary.A1p);
                    String strA00 = AbstractC93724aA.A00(384);
                    C24750yX.A0G(strValueOf, 0);
                    c58472jeA0H.A0A(strA00, strValueOf);
                    listA0f = AbstractC12100Xa.A0f(c58472jeA0H, listA0f);
                }
            }
        }
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(117);
        c58472jeA0H2.A09(AbstractC165597oP.A00(225), 1);
        c58472jeA0H2.A0B("thread_ids", listA0f);
        C06T c06tA02 = anonymousClass067.A02();
        c06tA02.A0I(c58472jeA0H2.A03(), "biim");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", ((FbUserSessionImpl) fbUserSession).A00);
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0U, ECE.A00(198));
        C1O9.A02(fbUserSession).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAC.class, "BiiMMessageValidationMutation", null, null, "fbandroid", 1143368337, 0, 1366828651L, 1366828651L, false, true)));
        return C0Es.A00;
    }

    @NeverInline
    public static Object A01(Object obj, C22370AkW c22370AkW) {
        C24750yX.A0G(obj, 0);
        return c22370AkW.A00;
    }

    public static Object A02(Object obj, C22370AkW c22370AkW) {
        C113085Ry c113085RyA02;
        InterfaceC36287HMn gk8;
        GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = (GroupMemberSeeAllRowItem) obj;
        C24750yX.A0G(groupMemberSeeAllRowItem, 0);
        B3j b3j = (B3j) c22370AkW.A00;
        View view = b3j.mView;
        ThreadKey threadKey = b3j.A02;
        C5Rw c5Rw = (C5Rw) AbstractC165617oR.A0l(b3j, 99300);
        C2BR c2br = (C2BR) AbstractC165617oR.A0l(b3j, 66826);
        EnumC25897CIv enumC25897CIv = b3j.A01;
        if (enumC25897CIv == null) {
            C24750yX.A0O("groupMemberChatType");
            throw C0RU.createAndThrow();
        }
        int iOrdinal = enumC25897CIv.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            if (groupMemberSeeAllRowItem.A03 != null && view != null && threadKey != null && groupMemberSeeAllRowItem.A01 != null) {
                String strA0i = C18P.A0i();
                c113085RyA02 = c5Rw.A02(threadKey);
                c113085RyA02.A02 = true;
                gk8 = new C28102DLy(view, c2br, b3j, groupMemberSeeAllRowItem, threadKey, strA0i);
                c113085RyA02.A03(gk8);
            }
        } else if (groupMemberSeeAllRowItem.A03 != null && view != null && threadKey != null) {
            c113085RyA02 = c5Rw.A02(threadKey);
            c113085RyA02.A02 = true;
            gk8 = new Gk8(0, view, groupMemberSeeAllRowItem, b3j, c2br);
            c113085RyA02.A03(gk8);
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22370AkW c22370AkW) {
        C2KK c2kk = (C2KK) obj;
        C9ML c9ml = (C9ML) A01(c2kk, c22370AkW);
        if (c9ml.A09 && c2kk.A00 >= 100.0f && c2kk.A01 >= 85.0f) {
            C167327sI c167327sIA06 = AbstractC165627oS.A0z().A06(DB4.A01, c9ml.A05);
            if (c167327sIA06 != null) {
                c167327sIA06.ChJ(EnumC105054wK.A2g);
            }
        } else if (c2kk.A00 <= 0.0f && c2kk.A01 <= 0.0f) {
            C167327sI c167327sIA062 = AbstractC165627oS.A0z().A06(DB4.A01, c9ml.A05);
            if (c167327sIA062 != null) {
                c167327sIA062.Cgd(EnumC105054wK.A2g);
            }
        }
        return C0Es.A00;
    }

    public static Object A04(C22370AkW c22370AkW) {
        C27569Cxn c27569Cxn = (C27569Cxn) C272118f.A01(83304);
        C22675Apb c22675Apb = (C22675Apb) c22370AkW.A00;
        boolean z = c22675Apb.A05;
        String str = c22675Apb.A04;
        int i = c22675Apb.A00;
        long j = c22675Apb.A01;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27569Cxn.A00), C18M.A00(1706));
        if (c62112rgA0A.isSampled()) {
            C23283B0p c23283B0p = new C23283B0p();
            AbstractC22360AkL.A14(C2KN.A06, c23283B0p);
            EnumC81693qi enumC81693qi = z ? EnumC81693qi.A02 : EnumC81693qi.A03;
            C23284B0q c23284B0q = new C23284B0q();
            c23284B0q.A01(enumC81693qi, "type");
            C23287B0t c23287B0t = new C23287B0t();
            AbstractC22358AkJ.A16(c23287B0t, j);
            C23286B0s c23286B0s = new C23286B0s();
            c23286B0s.A07(TraceFieldType.RequestID, str);
            C23285B0r c23285B0r = new C23285B0r();
            c23285B0r.A01(C2KS.A06, "type");
            c23285B0r.A02(c23287B0t, "user");
            c23285B0r.A02(c23286B0s, "ranking");
            c23285B0r.A06("num_items", C18N.A0l(i));
            c23285B0r.A02(c23284B0q, "button");
            AbstractC22362AkN.A1F(c23283B0p, c23285B0r, c62112rgA0A);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x029b  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C56332fO c56332fOA0F;
        CO2 co2;
        Function1 function1;
        Boolean bool;
        C30501Oc c30501Oc;
        InterfaceC90574Ko c39961oi;
        String str;
        Function1 function12;
        Function0 function0;
        Object next;
        C27569Cxn c27569Cxn;
        ImmutableList immutableListA0c;
        long j;
        boolean z;
        switch (this.f854$t) {
            case 0:
                AbstractC22359AkK.A0c().A01(((C24910BnP) this.A00).A00, C0RG.A0C, C0RG.A01);
                return C0Es.A00;
            case 1:
                ComposerEvent composerEvent = (ComposerEvent) obj;
                ((C4H5) A01(composerEvent, this)).ARf(composerEvent);
                return C0Es.A00;
            case 2:
                C30246EEu c30246EEu = (C30246EEu) obj;
                return Boolean.valueOf((c30246EEu == null || (bool = (Boolean) c30246EEu.A08(((C32944Ffe) this.A00).A06)) == null) ? false : bool.booleanValue());
            case 3:
                View view = (View) obj;
                C25196Bs1 c25196Bs1 = (C25196Bs1) A01(view, this);
                c25196Bs1.A00.ByR(view, c25196Bs1.A04);
                return C0Es.A00;
            case 4:
                C25196Bs1 c25196Bs12 = (C25196Bs1) this.A00;
                c25196Bs12.A00.CNY(c25196Bs12.A04);
                return C0Es.A00;
            case 5:
                ((C25196Bs1) this.A00).A00.CPw();
                return C0Es.A00;
            case 6:
                C25196Bs1 c25196Bs13 = (C25196Bs1) this.A00;
                c25196Bs13.A00.CTL(c25196Bs13.A04);
                return C0Es.A00;
            case 7:
                C25196Bs1 c25196Bs14 = (C25196Bs1) this.A00;
                c25196Bs14.A00.CUB(c25196Bs14.A04);
                return C0Es.A00;
            case 8:
                GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = ((C31898EvP) this.A00).A01.A00;
                GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
                C34386GLc.A00(groupInviteLinkJoinFragment.fbUserSession);
                groupInviteLinkJoinFragment.A10();
                return C0Es.A00;
            case 9:
                return A02(obj, this);
            case 10:
                CSR csr = (CSR) obj;
                B6A b6a = (B6A) A01(csr, this);
                ThreadSummary threadSummary = csr.A00;
                ImmutableList immutableList = B6A.A0Z;
                C273418w.A0G(b6a.A0P);
                if (b6a.A08 == null && C2TH.A08(threadSummary)) {
                    C272118f.A01(100340);
                    C113355Tl c113355Tl = (C113355Tl) AbstractC272018e.A05(100163);
                    FbUserSession fbUserSession = b6a.A02;
                    if (fbUserSession != null) {
                        C30185ECc.A0A(fbUserSession, AbstractC165617oR.A0j(threadSummary.A0i), null, null, C18O.A0x("is_admin", String.valueOf(c113355Tl.A09(threadSummary))), 66, 1, 38, 9, 1);
                        b6a.A08 = threadSummary;
                        if (B6A.A07(b6a)) {
                        }
                    }
                    str = "fbUserSession";
                } else {
                    b6a.A08 = threadSummary;
                    if (B6A.A07(b6a)) {
                        C34224GDh c34224GDh = b6a.A0C;
                        if (c34224GDh == null) {
                            str = "groupThreadPresenceSnippetHandler";
                        } else {
                            c34224GDh.A00(threadSummary);
                            if (!b6a.A0G) {
                                if (b6a.getContext() != null) {
                                }
                                B6A.A04(b6a);
                                B6A.A03(b6a);
                                return C0Es.A00;
                            }
                        }
                    } else {
                        if (!b6a.A0G || threadSummary.Aqk().A05 != C2Mz.A02 || !C18N.A1X((C4A5) C273418w.A0D(((G9S) C273418w.A0D(b6a.A0O)).A00), 72341431246658450L)) {
                            if (b6a.getContext() != null) {
                                C28224DQw c28224DQw = new C28224DQw(b6a, threadSummary);
                                C0M4 c0m4 = b6a.A0V.A00;
                                C134876Uj c134876Uj = (C134876Uj) c0m4.get();
                                if (b6a.A02 != null) {
                                    C125865w9 c125865w9 = (C125865w9) C273418w.A0D(b6a.A0L);
                                    Resources resourcesA05 = AbstractC93744aC.A05(b6a);
                                    C24750yX.A0C(resourcesA05);
                                    C24750yX.A0G(c125865w9, 1);
                                    c134876Uj.A00 = new C134886Uk(resourcesA05, c125865w9);
                                    C0M4 c0m42 = b6a.A0S.A00;
                                    C134896Ul c134896Ul = (C134896Ul) c0m42.get();
                                    C134876Uj c134876Uj2 = (C134876Uj) c0m4.get();
                                    C0X0 parentFragmentManager = b6a.getParentFragmentManager();
                                    C35538Gu1 c35538Gu1 = new C35538Gu1(b6a, 0);
                                    c134896Ul.A04 = c134876Uj2;
                                    c134896Ul.A03 = c28224DQw;
                                    c134896Ul.A00 = parentFragmentManager;
                                    c134896Ul.A05 = c35538Gu1;
                                    ((C134896Ul) c0m42.get()).A04(threadSummary);
                                    CZR czr = b6a.A06;
                                    if (czr == null) {
                                        str = "groupMembersViewData";
                                    } else if (czr.A00() != null) {
                                        C273418w.A0G(b6a.A0K);
                                        c0m42.get();
                                    }
                                } else {
                                    str = "fbUserSession";
                                }
                            }
                            B6A.A04(b6a);
                            B6A.A03(b6a);
                            return C0Es.A00;
                        }
                        CZR czr2 = b6a.A06;
                        str = "groupMembersViewData";
                        if (czr2 != null) {
                            DGL.A00(b6a, czr2.A04, new C22370AkW(b6a, 11), 84);
                            CZR czr3 = b6a.A06;
                            if (czr3 != null) {
                                ((C23K) AbstractC29061Hl.A04(czr3.A00, czr3.A06, 66145)).A00(czr3.A0E);
                                C22388Ako.A04(((C140206hE) C273418w.A0D(czr3.A0B)).A00(null, AbstractC22356AkH.A0k(czr3.A01())), czr3, 68);
                                b6a.A0G = true;
                                if (b6a.getContext() != null) {
                                }
                                B6A.A04(b6a);
                                B6A.A03(b6a);
                                return C0Es.A00;
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 11:
                B6A b6a2 = (B6A) this.A00;
                b6a2.A0E = (List) obj;
                B6A.A04(b6a2);
                return C0Es.A00;
            case 12:
                c27569Cxn = (C27569Cxn) C272118f.A01(83304);
                C31957EwN c31957EwN = (C31957EwN) this.A00;
                long j2 = C31957EwN.A03;
                immutableListA0c = C18N.A0c();
                j = c31957EwN.A00;
                z = false;
                c27569Cxn.A01(immutableListA0c, j, z);
                return C0Es.A00;
            case 13:
                c27569Cxn = (C27569Cxn) C272118f.A01(83304);
                C24970BoN c24970BoN = (C24970BoN) this.A00;
                long j3 = C24970BoN.A04;
                immutableListA0c = C18N.A0c();
                j = c24970BoN.A00;
                z = true;
                c27569Cxn.A01(immutableListA0c, j, z);
                return C0Es.A00;
            case 14:
                return A04(this);
            case 15:
                ((C24239Bca) this.A00).A01.A00.getContext();
                return C0Es.A00;
            case 16:
                C24761Bl0 c24761Bl0 = (C24761Bl0) this.A00;
                HighlightsFeedContent highlightsFeedContent = c24761Bl0.A05;
                UserKey userKeyA00 = UserKey.A00(highlightsFeedContent.A0I);
                C22487AmR c22487AmR = c24761Bl0.A06;
                C24750yX.A0G(c22487AmR, 1);
                Iterator<E> it = c22487AmR.A02.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (C24750yX.areEqual(userKeyA00, ((MontageBucketPreview) next).A06)) {
                        }
                    } else {
                        next = null;
                    }
                }
                MontageBucketPreview montageBucketPreview = (MontageBucketPreview) next;
                C22485AmP c22485AmP = c24761Bl0.A02;
                if (montageBucketPreview != null) {
                    c22485AmP.A00.A1Y(EnumC143056mU.A0B, montageBucketPreview.A03.A00);
                } else {
                    AbstractC27692D0b.A01(c22485AmP, highlightsFeedContent, highlightsFeedContent.A0V, true);
                }
                return C0Es.A00;
            case 17:
                function1 = ((C24610BiZ) A01(obj, this)).A05;
                return function1.invoke(obj);
            case 18:
                function0 = ((C9ML) this.A00).A06;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 19:
                function1 = ((C9ML) this.A00).A07;
                if (function1 == null) {
                    return null;
                }
                C24750yX.A0F(obj);
                return function1.invoke(obj);
            case 20:
                return A03(obj, this);
            case 21:
                C24763Bl2 c24763Bl2 = (C24763Bl2) this.A00;
                DB4.A04(c24763Bl2.A02, c24763Bl2.A04);
                return C0Es.A00;
            case 22:
                function1 = ((C25222BsZ) this.A00).A07;
                C24750yX.A0F(obj);
                return function1.invoke(obj);
            case 23:
            case 25:
            default:
                C25079Bq8 c25079Bq8 = (C25079Bq8) this.A00;
                int i = C25079Bq8.A08;
                function0 = c25079Bq8.A06;
                function0.invoke();
                return C0Es.A00;
            case 24:
                C25079Bq8 c25079Bq82 = (C25079Bq8) A01(obj, this);
                int i2 = C25079Bq8.A08;
                function1 = c25079Bq82.A07;
                return function1.invoke(obj);
            case 26:
                function12 = ((C25149BrG) A01(obj, this)).A01;
                if (function12 != null) {
                    function12.invoke(obj);
                }
                return C0Es.A00;
            case 27:
            case 28:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case 29:
                function12 = ((C24788BlR) A01(obj, this)).A07;
                if (function12 != null) {
                }
                return C0Es.A00;
            case 30:
                function1 = (Function1) A01(obj, this);
                return function1.invoke(obj);
            case 31:
                throw AnonymousClass001.A0R("highlightsContentListener");
            case 32:
                ((InterfaceC89104Dm) this.A00).CsY(obj, C30004E4t.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                int iA01 = AnonymousClass001.A01(obj);
                BTS bts = (BTS) this.A00;
                ((C1075453g) bts.A00).A01(Integer.valueOf(iA01));
                AbstractC22352AkD.A1T(bts.A01);
                return C0Es.A00;
            case 34:
                ((InterfaceC09350Kg) this.A00).resumeWith(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c56332fOA0F = AbstractC22356AkH.A0F(obj);
                co2 = CO2.A05;
                C22710AqA.A02(c56332fOA0F, co2, null, null, null);
                return c56332fOA0F;
            case 36:
                c56332fOA0F = AbstractC22356AkH.A0F(obj);
                co2 = CO2.A0H;
                C22710AqA.A02(c56332fOA0F, co2, null, null, null);
                return c56332fOA0F;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C56332fO c56332fOA0F2 = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F2, CO2.A02, null, null, null);
                C22710AqA.A01(c56332fOA0F2, CO4.A03, null, null, null);
                return c56332fOA0F2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c56332fOA0F = AbstractC22356AkH.A0F(obj);
                co2 = CO2.A0J;
                C22710AqA.A02(c56332fOA0F, co2, null, null, null);
                return c56332fOA0F;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C56332fO c56332fO = (C56332fO) obj;
                C24750yX.A0G(c56332fO, 0);
                C22710AqA.A05(c56332fO, 0, "", 0, 0, true);
                return c56332fO;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC167517se.A02(((C27373Ctm) this.A00).A00, AbstractC22360AkL.A0j(obj));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC167517se.A02(((C196439Nm) this.A00).A04, FocusTextEvent.A03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C35581gE c35581gE = (C35581gE) obj;
                C34871er c34871er = (C34871er) this.A00;
                CallerContext callerContext = C34871er.A1R;
                C35331fn c35331fn = c34871er.A0E;
                if (c35331fn == null) {
                    str = "inboxFilterStatusManager";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (C24750yX.areEqual(c35331fn.A00.name(), "ALL")) {
                    ImmutableList immutableListA00 = c35581gE.A00();
                    FbUserSession fbUserSession2 = c34871er.A09;
                    if (fbUserSession2 != null) {
                        c34871er.requireContext();
                        C24750yX.A0G(immutableListA00, 2);
                        if (C1CL.A02(fbUserSession2).mIsPageContext) {
                            return A00(fbUserSession2, immutableListA00);
                        }
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c30501Oc = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc, 0);
                InboxEventsConfigProviderImpl inboxEventsConfigProviderImpl = (InboxEventsConfigProviderImpl) this.A00;
                FbUserSession fbUserSession3 = inboxEventsConfigProviderImpl.A01;
                c30501Oc.A00(new InterfaceC90574Ko(fbUserSession3) { // from class: X.1oH
                    public final FbUserSession A00;

                    public C39711oH(FbUserSession fbUserSession32) {
                        this.A00 = fbUserSession32;
                    }

                    @Override // p000X.InterfaceC90574Ko
                    public boolean isEnabled() {
                        return AbstractC119615kT.A00();
                    }
                });
                Context context = inboxEventsConfigProviderImpl.A00;
                c30501Oc.A00(new C39721oI(fbUserSession32, context));
                c30501Oc.A00(new C39731oJ(fbUserSession32, context));
                c30501Oc.A00(new C39741oK(fbUserSession32));
                c30501Oc.A00(new C39751oL());
                c30501Oc.A00(new C39761oM(fbUserSession32));
                c30501Oc.A00(new C39771oN(fbUserSession32));
                c30501Oc.A00(C30511Od.A00);
                c30501Oc.A00(new C39781oO(fbUserSession32, context));
                c30501Oc.A00(new C39791oP(fbUserSession32));
                c30501Oc.A00(new C39801oQ(fbUserSession32));
                c30501Oc.A00(new C39811oR(fbUserSession32));
                c39961oi = new C39831oT(fbUserSession32);
                c30501Oc.A00(c39961oi);
                return C0Es.A00;
            case 44:
                c30501Oc = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc, 0);
                FbUserSession fbUserSession4 = ((InboxEventsConfigProviderImpl) this.A00).A01;
                c30501Oc.A00(new InterfaceC90574Ko(fbUserSession4) { // from class: X.1oV
                    public final FbUserSession A00;

                    public C39851oV(FbUserSession fbUserSession42) {
                        this.A00 = fbUserSession42;
                    }

                    @Override // p000X.InterfaceC90574Ko
                    public boolean isEnabled() {
                        return false;
                    }
                });
                c30501Oc.A00(new C39861oX(fbUserSession42));
                C30511Od c30511Od = C30511Od.A00;
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(new InterfaceC90574Ko(fbUserSession42) { // from class: X.1oZ
                    public final FbUserSession A00;
                    public final C35791gc A01 = (C35791gc) AbstractC272018e.A05(68418);

                    public C39881oZ(FbUserSession fbUserSession42) {
                        this.A00 = fbUserSession42;
                    }

                    @Override // p000X.InterfaceC90574Ko
                    public boolean isEnabled() {
                        return C35791gc.A00(false) != 0;
                    }
                });
                c30501Oc.A00(new C39891oa(fbUserSession42));
                c30501Oc.A00(new C39901ob(fbUserSession42));
                c30501Oc.A00(new C39911oc(fbUserSession42));
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(new C39921oe(fbUserSession42));
                c30501Oc.A00(new C39931of(fbUserSession42));
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(new C39941og(fbUserSession42));
                c30501Oc.A00(new C39951oh(fbUserSession42));
                c39961oi = new C39961oi(fbUserSession42);
                c30501Oc.A00(c39961oi);
                return C0Es.A00;
            case 45:
                c30501Oc = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc, 0);
                c30501Oc.A00((C39601o4) this.A00);
                c39961oi = C30511Od.A00;
                c30501Oc.A00(c39961oi);
                return C0Es.A00;
            case 46:
                C24750yX.A0G(obj, 0);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(obj);
                sbA0k.append('=');
                return AnonymousClass001.A0b(((Map) this.A00).get(obj), sbA0k);
            case 47:
                return this.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0G(((C120615mJ) this.A00).A01, 0);
                B0O b0o = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A0k, b0o);
                GS7.A01(b0o);
                return C0Es.A00;
            case 49:
                C24750yX.A0G(((C120615mJ) this.A00).A01, 0);
                B0O b0o2 = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A1F, b0o2);
                GS7.A01(b0o2);
                return C0Es.A00;
        }
    }
}
