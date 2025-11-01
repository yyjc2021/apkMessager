package p000X;

import android.R;
import android.content.Context;
import android.preference.Preference;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fury.context.ReqContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwz */
/* loaded from: classes6.dex */
public final class C29706Dwz extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1529$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29706Dwz(int i, Object obj, Object obj2) {
        super(1);
        this.f1529$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:507:0x01e0. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0055 A[Catch: CancellationException -> 0x00a7, TryCatch #2 {CancellationException -> 0x00a7, blocks: (B:445:0x004f, B:448:0x0059, B:451:0x0067, B:453:0x006b, B:454:0x0078, B:455:0x0080, B:457:0x0086, B:459:0x0090, B:460:0x009f, B:447:0x0055), top: B:773:0x004f }] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Preference preferenceA0A;
        C27382Cty c27382Cty;
        Context context;
        int i;
        Preference.OnPreferenceClickListener dem;
        Context context2;
        C27382Cty c27382Cty2;
        int i2;
        ViewGroup viewGroup;
        C27792D4l c27792D4lA03;
        String strA0m;
        long j;
        String strA0r;
        ArrayList arrayListA0E;
        C0NH c0nhA06;
        String str;
        String str2;
        CKU cku;
        ImmutableList immutableListA01;
        HT4 ht4A0O;
        HT4 ht4A0J;
        HT4 ht4;
        String strA0m2;
        HT4 ht4A0N;
        List<EL3> listM410of;
        switch (this.f1529$t) {
            case 0:
                C136926bK c136926bK = ((C22809As3) this.A01).A00;
                ReqContext reqContextA04 = C03H.A04("ComponentPlatformMenuController", 0);
                try {
                    C136916bJ c136916bJ = c136926bK.A00;
                    C152547Bn c152547Bn = c136916bJ.A05;
                    if (c152547Bn == null) {
                        ((C0NH) c136916bJ.A0E.get()).DBI("ComponentPlatformMenuController", "PlatformMenuCallback is null");
                    } else {
                        C136646ar c136646ar = c152547Bn.A00;
                        c136646ar.A1M.get();
                        FbUserSession fbUserSession = c136646ar.A00;
                        Preconditions.checkNotNull(fbUserSession);
                        C180208df c180208df = c136646ar.A0I;
                        ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
                        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC22354AkF.A04(fbUserSession, 0), C18M.A00(1051)), 17);
                        if (C0JZ.A00(c56332fO)) {
                            if (threadKey == null || (strA0r = AbstractC165617oR.A0r(threadKey.A02)) == null) {
                                strA0r = "";
                            }
                            c56332fO.A0C("page_id", strA0r);
                            c56332fO.Beo();
                        }
                        C136646ar.A0K(c136646ar);
                        OneLineComposerView oneLineComposerView = (OneLineComposerView) c136646ar.A0B;
                        if (oneLineComposerView.A0r != C0RG.A0j) {
                            OneLineComposerView.A0C(oneLineComposerView);
                        }
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    return C0Es.A00;
                } catch (Throwable th) {
                    if (reqContextA04 != null) {
                        try {
                            reqContextA04.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                    throw th;
                }
            case 1:
                ((C25101BqU) this.A01).A09.invoke(((AnonymousClass700) this.A00).A03);
                return C0Es.A00;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            default:
                ImmutableList immutableList = (ImmutableList) obj;
                C24750yX.A0G(immutableList, 0);
                return C36051h5.A02(immutableList, (Map) this.A00);
            case 9:
                ImmutableList immutableListSubList = (ImmutableList) obj;
                if (immutableListSubList == null) {
                    immutableListSubList = C18N.A0c();
                } else {
                    C36041h4 c36041h4 = ((C36051h5) this.A01).A02;
                    int i3 = 20;
                    if ((c36041h4 == null || c36041h4.A00 != -1) && c36041h4 != null) {
                        i3 = c36041h4.A00;
                    }
                    if (immutableListSubList.size() > i3) {
                        immutableListSubList = immutableListSubList.subList(0, i3);
                    }
                }
                return C36051h5.A02(C18N.A0d(immutableListSubList), (Map) this.A00);
            case 13:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null) {
                    try {
                        listM410of = (List) abstractC1519679d.A03;
                        if (listM410of == null) {
                            listM410of = ImmutableList.m410of();
                        }
                    } catch (CancellationException unused) {
                        return C18N.A0c();
                    }
                }
                if (AbstractC22352AkD.A02(this.A00) != listM410of.size()) {
                    C22491AmV c22491AmV = (C22491AmV) this.A01;
                    CallerContext callerContext = C22491AmV.A06;
                    C273418w.A06(c22491AmV.A02).DBI("ContactPickerUserFetcher_fetchUserFailure", "The GraphQL fetch returned a different number of users.");
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                for (EL3 el3 : listM410of) {
                    C22491AmV c22491AmV2 = (C22491AmV) this.A01;
                    CallerContext callerContext2 = C22491AmV.A06;
                    C273418w.A0G(c22491AmV2.A03);
                    builderA0x.add((Object) EL7.A02(el3));
                }
                ImmutableList immutableListBuild = builderA0x.build();
                C24750yX.A0F(immutableListBuild);
                return immutableListBuild;
            case 14:
                FriendsTabFragment friendsTabFragment = ((C24189Bbm) this.A01).A01.A00;
                if (!((C46M) friendsTabFragment.A13.get()).BZJ()) {
                    ((C31951Xi) friendsTabFragment.A14.get()).A06(true);
                    ((GC7) friendsTabFragment.A0D.get()).A01("is_presence_enabled", false, true);
                    C26124CSv c26124CSv = (C26124CSv) friendsTabFragment.A0h.get();
                    FbUserSession fbUserSession2 = friendsTabFragment.A03;
                    Preconditions.checkNotNull(fbUserSession2);
                    C24750yX.A0G(fbUserSession2, 0);
                    String str3 = ((FbUserSessionImpl) fbUserSession2).A00;
                    C23387B6i c23387B6i = new C23387B6i();
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, true, "active_now_on");
                    C06T.A00(c06tA0Q, str3, "actor_id");
                    GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c23387B6i).A00, "data");
                    C99824lL c99824lL = new C99824lL(c23387B6i);
                    C273418w.A0G(c26124CSv.A01);
                    C1O9.A02(fbUserSession2).A04(c99824lL);
                }
                return C0Es.A00;
            case 15:
                FbUserSession fbUserSession3 = ((C31977Ewh) this.A01).A00;
                Object objA06 = AbstractC29061Hl.A06(fbUserSession3, 99908);
                GRX grx = (GRX) objA06;
                synchronized (objA06) {
                    if (AbstractC50342Jp.A01(grx.A04)) {
                        AnonymousClass033 anonymousClass033 = grx.A02;
                        int iA01 = anonymousClass033.A01();
                        for (int i4 = 0; i4 < iA01; i4++) {
                            C56332fO c56332fO2 = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "ls_inbox2_vpv"), 74);
                            if (C0JZ.A00(c56332fO2)) {
                                GRX.A02(c56332fO2, FOR.A02, (C31730ErV) anonymousClass033.A05(i4));
                            }
                        }
                        anonymousClass033.A08();
                    }
                }
                synchronized (objA06) {
                    C24750yX.A0G(fbUserSession3, 0);
                    if (C18N.A1X(C1CO.A0B(grx.A04, 0), 36319269952568488L)) {
                        AnonymousClass033 anonymousClass0332 = grx.A00;
                        int iA012 = anonymousClass0332.A01();
                        for (int i5 = 0; i5 < iA012; i5++) {
                            C56332fO c56332fO3 = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "ls_inbox2_vpv"), 74);
                            if (C0JZ.A00(c56332fO3)) {
                                GRX.A01(c56332fO3, FOR.A01, (C31729ErU) anonymousClass0332.A05(i5));
                            }
                        }
                        anonymousClass0332.A08();
                    }
                }
                return C0Es.A00;
            case 16:
                String str4 = (String) obj;
                Context context3 = (Context) this.A00;
                C24750yX.A0F(str4);
                View view = (View) this.A01;
                if (view != null) {
                    ((C93834aM) C273318u.A05(context3, 67082)).A04(view, (MigColorScheme) C273318u.A05(context3, 66203), str4);
                }
                return C0Es.A00;
            case 17:
                ((C24190Bbn) this.A01).A01.Bwp(null);
                return C0Es.A00;
            case 18:
                HT4 ht42 = (HT4) ((AbstractC1519679d) obj).A03;
                HT4 ht4A0O2 = null;
                if (ht42 != null && (ht4A0N = AbstractC22353AkE.A0N(ht42, C23517BBi.class, -504847496)) != null) {
                    HT4 ht4A0O3 = AbstractC22353AkE.A0O(ht4A0N, BBY.class, -598859096, 1923144317, -581260947);
                    if (ht4A0O3 != null) {
                        C273418w.A0G(((DHW) this.A01).A03.A01);
                        if (ht4A0O3.A0L(1843542814, BBX.class, -1025789543) != null) {
                            ht4A0O3.getBooleanValue(-756277092);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    ht4A0O2 = AbstractC22353AkE.A0O(ht4A0N, C23516BBh.class, 828663674, 2645995, 492284580);
                }
                C27227Cqw c27227Cqw = ((DHW) this.A01).A03;
                if (ht4A0O2 == null) {
                    c0nhA06 = C273418w.A06(c27227Cqw.A00);
                    str = "profile_context_query_result";
                    str2 = "Graphql ProfileContextQuery result is null";
                } else {
                    if (ht4A0O2.A0L(-1032753587, C23515BBg.class, 1745261925) == null && ht4A0O2.A0L(-982254365, C23514BBf.class, -1580986163) == null) {
                        return null;
                    }
                    if (ht4A0O2.A0L(-1032753587, C23515BBg.class, 1745261925) != null && ht4A0O2.A0L(-982254365, C23514BBf.class, -1580986163) != null) {
                        C273418w.A0G(c27227Cqw.A01);
                        C26353Cc5 c26353Cc5 = c27227Cqw.A02;
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        HT4 ht4A0J2 = C18N.A0J(ht4A0O2, C23515BBg.class, -1032753587, 1745261925);
                        if (ht4A0J2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        builderA0x2.addAll(AbstractC22353AkE.A0p(AbstractC165647oU.A0K(ht4A0J2, BBR.class, -1637396561, 1739646070), BBQ.class, 1437265851));
                        HT4 ht4A0J3 = C18N.A0J(ht4A0O2, C23514BBf.class, -982254365, -1580986163);
                        if (ht4A0J3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        builderA0x2.addAll(AbstractC22353AkE.A0p(AbstractC165647oU.A0K(ht4A0J3, BBR.class, -1637396561, 1739646070), BBQ.class, 1437265851));
                        ImmutableList immutableListA012 = C1C4.A01(builderA0x2);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableListA012);
                        boolean z = false;
                        while (c4ggA0e.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                            HT4 ht43 = (HT4) ht4A0V.A0Q(BBP.class, -1380535147);
                            String strA0k = ht43 != null ? ht43.A0k() : null;
                            GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                            String strA00 = AbstractC93724aA.A00(256);
                            if (ht4A0V.A0v(graphQLStringDefUtilA00, strA00, 1572852947) != null && strA0k != null && strA0k.length() != 0) {
                                String strA0v = ht4A0V.A0v(GraphQLStringDefUtil.A00(), strA00, 1572852947);
                                if (strA0v != null) {
                                    switch (strA0v.hashCode()) {
                                        case -1799129208:
                                            if (strA0v.equals("EDUCATION")) {
                                                cku = CKU.A08;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS = new C200169dS();
                                                c200169dS.A00 = cku;
                                                c200169dS.A02 = strA0k;
                                                c200169dS.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -1794476113:
                                            if (strA0v.equals("MESSENGER_ONLY_COUNTRY")) {
                                                cku = CKU.A0B;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS2 = new C200169dS();
                                                c200169dS2.A00 = cku;
                                                c200169dS2.A02 = strA0k;
                                                c200169dS2.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS2);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -1478116467:
                                            if (strA0v.equals("AT_WORK_EMOJI_STATUS")) {
                                                cku = CKU.A04;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS22 = new C200169dS();
                                                c200169dS22.A00 = cku;
                                                c200169dS22.A02 = strA0k;
                                                c200169dS22.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS22);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -1274580051:
                                            if (strA0v.equals("ACCOUNT_AGE")) {
                                                cku = CKU.A02;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS222 = new C200169dS();
                                                c200169dS222.A00 = cku;
                                                c200169dS222.A02 = strA0k;
                                                c200169dS222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -1241672630:
                                            if (strA0v.equals("MUTUAL_FRIENDS")) {
                                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                                HT4 ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, BBO.class, -725911727);
                                                if (ht4A0N2 != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0N2, BBW.class, 1643884272, -1476137794, -991838738)) != null && (ht4A0J = C18N.A0J(ht4A0O, BBV.class, 100526016, -1907524551)) != null) {
                                                    C4GG c4ggA0e2 = C18N.A0e(AbstractC22353AkE.A0p(ht4A0J, BBU.class, 517488780));
                                                    while (c4ggA0e2.hasNext()) {
                                                        HT4 ht4A0N3 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(c4ggA0e2), BBT.class, 1751147865);
                                                        if (ht4A0N3 != null && (ht4 = (HT4) ht4A0N3.A0N(BBS.class, -623914779)) != null && (strA0m2 = ht4.A0m()) != null) {
                                                            builder2.add((Object) strA0m2);
                                                        }
                                                    }
                                                }
                                                cku = CKU.A0C;
                                                immutableListA01 = C1C4.A01(builder2);
                                                C200169dS c200169dS2222 = new C200169dS();
                                                c200169dS2222.A00 = cku;
                                                c200169dS2222.A02 = strA0k;
                                                c200169dS2222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS2222);
                                                break;
                                            } else {
                                                break;
                                            }
                                            break;
                                        case -675661437:
                                            if (strA0v.equals("GROUP_ADMIN_OF_COMMON_GROUP")) {
                                                cku = CKU.A0A;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS22222 = new C200169dS();
                                                c200169dS22222.A00 = cku;
                                                c200169dS22222.A02 = strA0k;
                                                c200169dS22222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS22222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -479727471:
                                            if (strA0v.equals("CURRENT_CITY")) {
                                                cku = CKU.A06;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS222222 = new C200169dS();
                                                c200169dS222222.A00 = cku;
                                                c200169dS222222.A02 = strA0k;
                                                c200169dS222222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS222222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -403975967:
                                            if (strA0v.equals("SUNSTONE_MATCHED_FOR_THREAD")) {
                                                cku = CKU.A0E;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS2222222 = new C200169dS();
                                                c200169dS2222222.A00 = cku;
                                                c200169dS2222222.A02 = strA0k;
                                                c200169dS2222222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS2222222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case -163013102:
                                            if (strA0v.equals("DIFFERENT_FROM_FB_FRIEND")) {
                                                cku = CKU.A07;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS22222222 = new C200169dS();
                                                c200169dS22222222.A00 = cku;
                                                c200169dS22222222.A02 = strA0k;
                                                c200169dS22222222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS22222222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 2670353:
                                            if (strA0v.equals("WORK")) {
                                                cku = CKU.A0F;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS222222222 = new C200169dS();
                                                c200169dS222222222.A00 = cku;
                                                c200169dS222222222.A02 = strA0k;
                                                c200169dS222222222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS222222222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 117888373:
                                            if (strA0v.equals("FRIENDS")) {
                                                cku = CKU.A09;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS2222222222 = new C200169dS();
                                                c200169dS2222222222.A00 = cku;
                                                c200169dS2222222222.A02 = strA0k;
                                                c200169dS2222222222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS2222222222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 635450612:
                                            if (strA0v.equals("AT_WORK_JOB_TITLE")) {
                                                cku = CKU.A05;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS22222222222 = new C200169dS();
                                                c200169dS22222222222.A00 = cku;
                                                c200169dS22222222222.A02 = strA0k;
                                                c200169dS22222222222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS22222222222);
                                                break;
                                            } else {
                                                break;
                                            }
                                        case 914386717:
                                            if (strA0v.equals("ACCOUNT_RECENCY")) {
                                                cku = CKU.A03;
                                                immutableListA01 = ImmutableList.m410of();
                                                C24750yX.A0G(immutableListA01, 3);
                                                C200169dS c200169dS222222222222 = new C200169dS();
                                                c200169dS222222222222.A00 = cku;
                                                c200169dS222222222222.A02 = strA0k;
                                                c200169dS222222222222.A01 = immutableListA01;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c200169dS222222222222);
                                                break;
                                            } else {
                                                break;
                                            }
                                    }
                                }
                                if (!z) {
                                    CKU cku2 = CKU.A0D;
                                    ImmutableList immutableListM410of = ImmutableList.m410of();
                                    C24750yX.A0G(immutableListM410of, 3);
                                    C200169dS c200169dS3 = new C200169dS();
                                    c200169dS3.A00 = cku2;
                                    c200169dS3.A02 = strA0k;
                                    c200169dS3.A01 = immutableListM410of;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) c200169dS3);
                                    z = true;
                                }
                            }
                        }
                        ImmutableList immutableListA013 = C1C4.A01(builder);
                        C24750yX.A0G(c26353Cc5, 1);
                        boolean booleanValue = ht4A0O2.getBooleanValue(1565553213);
                        ImmutableList immutableList2 = C8V8.A06;
                        ImmutableList immutableListM421of = ImmutableList.m421of(CKU.A09, CKU.A0E, CKU.A0C, CKU.A02, CKU.A0F, CKU.A08, CKU.A06, CKU.A0A, CKU.A0B, CKU.A07, CKU.A03);
                        C24750yX.A0C(immutableListM421of);
                        boolean booleanValue2 = ht4A0O2.getBooleanValue(241172942);
                        C8V8 c8v8 = new C8V8();
                        c8v8.A01 = immutableListA013;
                        C200169dS c200169dSA00 = c8v8.A00(CKU.A0D);
                        if (c200169dSA00 == null) {
                            ImmutableList immutableList3 = c8v8.A01;
                            if (!immutableList3.isEmpty()) {
                                c200169dSA00 = (C200169dS) C18N.A0p(immutableList3);
                            }
                        }
                        c8v8.A00 = c200169dSA00;
                        c8v8.A02 = immutableListM421of;
                        c8v8.A03 = booleanValue;
                        c8v8.A04 = booleanValue2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c8v8;
                    }
                    c0nhA06 = C273418w.A06(c27227Cqw.A00);
                    str = "profile_context_query_result_fields";
                    str2 = "Graphql ProfileContextQuery has unexpected null fields";
                }
                c0nhA06.DBI(str, str2);
                return null;
            case 19:
                C25074Bq3 c25074Bq3 = (C25074Bq3) this.A01;
                String strA0m3 = c25074Bq3.A05.A0m();
                j = c25074Bq3.A00;
                c27792D4lA03 = ((C22539AnJ) AbstractC165617oR.A0o(this.A00)).A03(c25074Bq3.A04);
                c27792D4lA03.A01 = EnumC26023CNx.A05;
                c27792D4lA03.A00 = CO3.A0H;
                c27792D4lA03.A03 = strA0m3;
                c27792D4lA03.A02 = Long.valueOf(j);
                c27792D4lA03.A01();
                return C0Es.A00;
            case 20:
                C25074Bq3 c25074Bq32 = (C25074Bq3) this.A01;
                int i6 = c25074Bq32.A00;
                C22539AnJ c22539AnJA0c = AbstractC22358AkJ.A0c();
                FbUserSession fbUserSession4 = c25074Bq32.A04;
                C8II c8ii = (C8II) AbstractC29061Hl.A06(fbUserSession4, 65974);
                BOE boe = c25074Bq32.A05;
                c8ii.A03(c25074Bq32.A03, boe, c25074Bq32.A06, c25074Bq32.A07, c25074Bq32.A02, c25074Bq32.A01);
                c27792D4lA03 = c22539AnJA0c.A02(CO6.A01, fbUserSession4);
                c27792D4lA03.A01 = EnumC26023CNx.A05;
                c27792D4lA03.A00 = CO3.A0H;
                c27792D4lA03.A03 = boe != null ? boe.A0m() : null;
                j = i6;
                c27792D4lA03.A02 = Long.valueOf(j);
                c27792D4lA03.A01();
                return C0Es.A00;
            case 21:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C24191Bbo c24191Bbo = (C24191Bbo) this.A01;
                C52082Sn c52082Sn = c24191Bbo.A02;
                if (c52082Sn != null) {
                    FbUserSession fbUserSession5 = c24191Bbo.A00;
                    c4b5.A00();
                    C27792D4l c27792D4lA02 = AbstractC22358AkJ.A0c().A02(CO6.A01, fbUserSession5);
                    c27792D4lA02.A01 = EnumC26023CNx.A05;
                    c27792D4lA02.A00 = CO3.A01;
                    c27792D4lA02.A01();
                    c52082Sn.A07(false);
                }
                return C0Es.A00;
            case 22:
                C24885Bn0.A05(((C24885Bn0) this.A01).A00, (C2H4) this.A00);
                return C0Es.A00;
            case 23:
                C24724BkP c24724BkP = (C24724BkP) this.A01;
                C22539AnJ c22539AnJA0c2 = AbstractC22358AkJ.A0c();
                FbUserSession fbUserSession6 = c24724BkP.A02;
                C8II c8ii2 = (C8II) AbstractC29061Hl.A06(fbUserSession6, 65974);
                C27792D4l c27792D4lA022 = c22539AnJA0c2.A02(CO6.A01, fbUserSession6);
                c27792D4lA022.A01 = EnumC26023CNx.A0B;
                c27792D4lA022.A00 = CO3.A0O;
                C27792D4l.A00(c24724BkP.A04, c27792D4lA022);
                c8ii2.A05(CLC.A03);
                return C0Es.A00;
            case 24:
                C24724BkP c24724BkP2 = (C24724BkP) this.A01;
                C22539AnJ c22539AnJA0c3 = AbstractC22358AkJ.A0c();
                FbUserSession fbUserSession7 = c24724BkP2.A02;
                AbstractC29061Hl.A06(fbUserSession7, 67894);
                C22709Aq9 c22709Aq9 = (C22709Aq9) AbstractC29061Hl.A06(fbUserSession7, 69040);
                C27792D4l c27792D4lA032 = c22539AnJA0c3.A03(fbUserSession7);
                EnumC26023CNx enumC26023CNx = EnumC26023CNx.A0B;
                c27792D4lA032.A01 = enumC26023CNx;
                BOE boe2 = c24724BkP2.A04;
                C27792D4l.A00(boe2, c27792D4lA032);
                if (c22709Aq9.A03(boe2)) {
                    C27792D4l c27792D4lA033 = c22539AnJA0c3.A03(fbUserSession7);
                    c27792D4lA033.A01 = enumC26023CNx;
                    c27792D4lA033.A00 = CO3.A0A;
                    C27792D4l.A00(boe2, c27792D4lA033);
                }
                if (AbstractC22361AkM.A1S()) {
                    c27792D4lA03 = c22539AnJA0c3.A03(fbUserSession7);
                    c27792D4lA03.A01 = enumC26023CNx;
                    c27792D4lA03.A00 = CO3.A0F;
                    strA0m = boe2.A0m();
                    c27792D4lA03.A03 = strA0m;
                    c27792D4lA03.A01();
                }
                return C0Es.A00;
            case 25:
                C24724BkP c24724BkP3 = (C24724BkP) this.A01;
                C22539AnJ c22539AnJA0c4 = AbstractC22358AkJ.A0c();
                FbUserSession fbUserSession8 = c24724BkP3.A02;
                C22709Aq9 c22709Aq92 = (C22709Aq9) AbstractC29061Hl.A06(fbUserSession8, 69040);
                C27792D4l c27792D4lA023 = c22539AnJA0c4.A02(CO6.A0O, fbUserSession8);
                EnumC26023CNx enumC26023CNx2 = EnumC26023CNx.A0B;
                c27792D4lA023.A01 = enumC26023CNx2;
                BOE boe3 = c24724BkP3.A04;
                C27792D4l.A00(boe3, c27792D4lA023);
                if (c22709Aq92.A03(boe3)) {
                    c27792D4lA03 = c22539AnJA0c4.A02(CO6.A0R, fbUserSession8);
                    c27792D4lA03.A01 = enumC26023CNx2;
                    c27792D4lA03.A00 = CO3.A0A;
                    strA0m = boe3.A0m();
                    c27792D4lA03.A03 = strA0m;
                    c27792D4lA03.A01();
                }
                return C0Es.A00;
            case 26:
                ((C8II) AbstractC29061Hl.A06(((C24724BkP) this.A01).A02, 65974)).A02();
                return C0Es.A00;
            case 27:
                C24595BiK c24595BiK = (C24595BiK) this.A01;
                FbUserSession fbUserSession9 = c24595BiK.A01;
                EnumC26023CNx enumC26023CNx3 = c24595BiK.A00;
                c27792D4lA03 = AbstractC22358AkJ.A0c().A03(fbUserSession9);
                c27792D4lA03.A01 = enumC26023CNx3;
                c27792D4lA03.A00 = CO3.A02;
                c27792D4lA03.A01();
                return C0Es.A00;
            case 28:
                C25503Bxf.A07(AbstractC22353AkE.A0R(this.A01), (C57162hE) this.A00, "");
                return C0Es.A00;
            case 29:
                C2JG c2jg = (C2JG) this.A00;
                if (!AbstractC165627oS.A1Y(c2jg)) {
                    View viewA04 = ((C479229a) this.A01).A06.A04("AppsPickerComponent_View_Tag");
                    if (viewA04 != null) {
                        viewA04.requestFocus();
                    }
                    c2jg.A01();
                }
                return C0Es.A00;
            case 30:
                C149866yP c149866yP = (C149866yP) obj;
                C149526xr c149526xr = (C149526xr) this.A00;
                C149526xr c149526xr2 = c149526xr;
                if (c149526xr != null) {
                    c149866yP.A04 = c149526xr;
                    C25695C4q c25695C4q = (C25695C4q) this.A01;
                    ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                    FbUserSession fbUserSession10 = c25695C4q.A06;
                    c149526xr2 = fbUserSession10;
                    if (fbUserSession10 != 0) {
                        c149866yP.A01 = fbUserSession10;
                        ThreadKey threadKey2 = c25695C4q.A0a;
                        c149526xr2 = threadKey2;
                        if (threadKey2 != 0) {
                            c149866yP.A02 = threadKey2;
                            c149866yP.A03 = c25695C4q.A0K();
                            c149866yP.A05 = Long.valueOf(c25695C4q.A00);
                            return new C6yQ(c149866yP);
                        }
                    }
                }
                Preconditions.checkNotNull(c149526xr2);
                throw C0RU.createAndThrow();
            case 31:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d2, 0);
                return C27277Crq.A00((C27277Crq) this.A01, abstractC1519679d2.A03);
            case 32:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                return C27277Crq.A00((C27277Crq) this.A01, abstractC1519679d3 != null ? abstractC1519679d3.A03 : null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                E6U e6u = (E6U) obj;
                if (e6u instanceof BVK) {
                    BVK bvk = (BVK) e6u;
                    if (bvk.f1122$t == 1) {
                        LiveData liveData = (LiveData) this.A01;
                        List list = (List) bvk.A00;
                        Object obj2 = this.A00;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj3 : list) {
                            if (((Community) obj3).A0J == obj2) {
                                arrayListA0t.add(obj3);
                            }
                        }
                        liveData.setValue(arrayListA0t);
                    }
                }
                return C0Es.A00;
            case 34:
                C27229Cqy c27229Cqy = new C27229Cqy();
                c27229Cqy.A00 = R.string.cancel;
                c27229Cqy.A01 = 2132034698;
                c27229Cqy.A02 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context context4 = ((C37741k8) this.A01).A00;
                Fz3 fz3 = (Fz3) this.A00;
                CTI cti = new CTI();
                cti.A00 = context4;
                cti.A01 = c27229Cqy;
                cti.A02 = fz3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((CWS) obj).A00(cti);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (((C32877Fdr) this.A01).A02.compareAndSet(false, true)) {
                    ((Observer) this.A00).onChanged(obj);
                }
                return C0Es.A00;
            case 36:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null || (arrayListA0E = operationResult.A0E()) == null) {
                    throw AnonymousClass001.A0T("!");
                }
                if (arrayListA0E.size() < AbstractC22352AkD.A02(this.A01)) {
                    C18960nH.A0E("OpFetchThreadSummariesImpl", "Failed to fetch all requested threads");
                }
                Collection collectionValues = ((Map) this.A00).values();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it = arrayListA0E.iterator();
                while (it.hasNext()) {
                    ThreadSummary threadSummary = ((FetchThreadResult) it.next()).A05;
                    if (threadSummary != null) {
                        arrayListA0t2.add(threadSummary);
                    }
                }
                return ImmutableList.copyOf((Collection) AbstractC12100Xa.A0e(arrayListA0t2, collectionValues));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                boolean zA1U = AnonymousClass001.A1U(obj);
                GRi gRi = (GRi) this.A01;
                gRi.A0d = zA1U;
                C34446GSu c34446GSu = (C34446GSu) this.A00;
                c34446GSu.A0C(zA1U);
                if (gRi.A0d) {
                    ((C34158G9v) C272118f.A01(82811)).A00(gRi.A07, new C35888H6a(c34446GSu, gRi));
                } else {
                    c34446GSu.A0B(true);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C27859DAp.A05((C27859DAp) this.A01, (Function1) this.A00, AbstractC22356AkH.A0V(obj).A0w());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C26992Cmu c26992Cmu = ((C24596BiL) this.A01).A01;
                if (c26992Cmu != null) {
                    DHY dhy = c26992Cmu.A00;
                    CJ3 cj3 = CJ3.A02;
                    CallerContext callerContext3 = DHY.A0e;
                    dhy.A0I = cj3;
                    LithoView lithoView = dhy.A0D;
                    C209289xI c209289xI = dhy.A0G;
                    if (lithoView != null && c209289xI != null) {
                        dhy.A04(lithoView, c209289xI, dhy.A01);
                    }
                    LithoView lithoView2 = dhy.A0C;
                    if (lithoView2 != null) {
                        lithoView2.setVisibility(0);
                    }
                    dhy.A0N.A00(dhy.A0H, null, dhy.A0V, "reaction_tray_overreact", AbstractC165597oP.A00(520), null, null, DHY.A01(dhy), null);
                    if (!dhy.A0Z && (viewGroup = dhy.A03) != null) {
                        ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            viewTreeObserver.addOnGlobalLayoutListener(dhy.A04);
                        }
                        dhy.A0Z = true;
                    }
                    dhy.A0Y = false;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Show Web EOTR NUX");
                preferenceA0A.setSummary("Launches the NUX activity to start the mobile flow of the Web EOTR chat history reset");
                context2 = (Context) this.A00;
                c27382Cty2 = (C27382Cty) this.A01;
                i2 = 1;
                dem = new DEM(context2, c27382Cty2, i2);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Show Storage Settings EB Upsell NUX");
                preferenceA0A.setSummary("Launches the NUX activity to start the EB Upsell flow in Device Storage Settings");
                context2 = (Context) this.A00;
                c27382Cty2 = (C27382Cty) this.A01;
                i2 = 2;
                dem = new DEM(context2, c27382Cty2, i2);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CL2 cl2 = (CL2) obj;
                C24750yX.A0G(cl2, 0);
                C27382Cty c27382Cty3 = (C27382Cty) this.A01;
                C22A.A03(AbstractC22358AkJ.A0M(c27382Cty3.A07), cl2).A04(new C27984DHg(2, this.A00, cl2, c27382Cty3));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(obj, 0);
                CL2[] cl2ArrValues = CL2.values();
                ArrayList arrayListA0u = AnonymousClass001.A0u(cl2ArrValues.length);
                for (CL2 cl22 : cl2ArrValues) {
                    C18N.A1L(cl22, arrayListA0u);
                }
                String[] strArrA1b = C18N.A1b(arrayListA0u, 0);
                AtomicInteger atomicInteger = new AtomicInteger(1);
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(((C27382Cty) this.A01).A0A)).A04((Context) this.A00);
                c23061AwOA04.A0P("Choose decision");
                c23061AwOA04.A0O(new DDF(atomicInteger, 59), strArrA1b, atomicInteger.get());
                DDE.A00(c23061AwOA04, "Continue", atomicInteger, obj, 13);
                c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27895DCj.A00, "Cancel");
                return c23061AwOA04.A03();
            case 44:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                Object obj4 = this.A01;
                Object obj5 = this.A00;
                C29706Dwz c29706Dwz = new C29706Dwz(43, obj5, obj4);
                preferenceA0A.setTitle("Change the Onboarding Decision");
                preferenceA0A.setSummary("This will set the onboarding decision");
                dem = new DEO(2, obj5, c29706Dwz, obj4);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 45:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Trigger remote open epoch");
                preferenceA0A.setSummary("This will send a task to LS server to open an epoch");
                c27382Cty = (C27382Cty) this.A01;
                context = (Context) this.A00;
                i = 3;
                dem = new DEM(context, c27382Cty, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 46:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Trigger remote close epoch");
                preferenceA0A.setSummary("This will send a task to LS server to close an epoch");
                c27382Cty = (C27382Cty) this.A01;
                context = (Context) this.A00;
                i = 4;
                dem = new DEM(context, c27382Cty, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 47:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Create a Block Store VD");
                preferenceA0A.setSummary("Create a virtual device for Block Store, and create a backup if it does not exist already");
                c27382Cty = (C27382Cty) this.A01;
                context = (Context) this.A00;
                i = 5;
                dem = new DEM(context, c27382Cty, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Restore backup with Block Store key");
                preferenceA0A.setSummary("Fetch the code from Block Store, and try restoring the backup with it");
                c27382Cty = (C27382Cty) this.A01;
                context = (Context) this.A00;
                i = 6;
                dem = new DEM(context, c27382Cty, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 49:
                Preference preferenceA0A2 = AbstractC22355AkG.A0A(obj);
                preferenceA0A2.setTitle("Delete Recovery code from Block Store");
                preferenceA0A2.setSummary("This will delete the recovery code from Block store for current login user");
                preferenceA0A2.setOnPreferenceClickListener(new DEM((Context) this.A00, (C27382Cty) this.A01, 7));
                return C0Es.A00;
        }
    }
}
