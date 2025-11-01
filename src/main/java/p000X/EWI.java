package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadJoinRequest;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EWI extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "GroupRequestsFragment";
    public ProgressBar A00;
    public FbUserSession A01;
    public C4EB A02;
    public C49Y A03;
    public C0M4 A04;
    public LithoView A05;
    public DAX A06;
    public C113355Tl A07;
    public GKW A08;
    public C58334TAi A09;
    public G0J A0A;
    public ThreadKey A0B;
    public ThreadSummary A0C;
    public C30185ECc A0D;
    public InterfaceC30151EAl A0E;
    public C140426hd A0F;
    public MigColorScheme A0G;
    public List A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public C0M4 A0L;
    public C33772FvT A0M;
    public final C0M4 A0Q = ECF.A0V(this, 99293);
    public final C0M4 A0Y = C271918d.A00(66870);
    public final C0M4 A0N = ECG.A0C();
    public final C0M4 A0U = ECK.A0N();
    public final C0M4 A0P = ECF.A0V(this, 100130);
    public final C0M4 A0R = ECF.A0V(this, 100157);
    public final C0M4 A0T = ECF.A0V(this, 100106);
    public final C0M4 A0Z = ECF.A0V(this, 66697);
    public final C0M4 A0S = ECF.A0V(this, 99300);
    public final C0M4 A0O = C271818c.A00(67425);
    public final Map A0W = AnonymousClass001.A0w();
    public final C4KZ A0b = new GwQ(this, 4);
    public final Set A0X = AnonymousClass001.A0x();
    public final InterfaceC76223ei A0V = new C30260EFn(this, 7);
    public final C33774FvV A0a = new C33774FvV(this);

    public static ImmutableList A01(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            builder.add((Object) ((ThreadJoinRequest) it.next()).A03);
        }
        return builder.build().subList(0, Math.min(10, immutableList.size()));
    }

    public static void A02(View view, EWI ewi, String str, int i) {
        Context context = ewi.getContext();
        if (context != null) {
            int color = context.getColor(C01872._name_removed__res_0x7f18025b);
            Context context2 = ewi.getContext();
            Preconditions.checkNotNull(context2);
            A04(view, ewi, AbstractC93744aC.A0l(context2.getResources(), str, i), color);
        }
    }

    public static void A03(View view, EWI ewi, String str, int i) {
        Context context = ewi.getContext();
        if (context != null) {
            C126735xu c126735xu = (C126735xu) ewi.A0T.get();
            FbUserSession fbUserSession = ewi.A01;
            AnonymousClass066.A00(fbUserSession);
            int iA01 = c126735xu.A01(context, fbUserSession, ewi.A0C);
            Context context2 = ewi.getContext();
            Preconditions.checkNotNull(context2);
            A04(view, ewi, AbstractC93744aC.A0l(context2.getResources(), str, i), iA01);
        }
    }

    public static void A04(View view, EWI ewi, String str, int i) {
        C24750yX.A0I(view, str);
        C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(null, view, str, -1);
        Context context = ewi.getContext();
        Preconditions.checkNotNull(context);
        c40986JaGA00.A04(context.getColor(R.color.white));
        c40986JaGA00.A02(i);
        c40986JaGA00.A01();
    }

    @NeverInline
    public static void A05(EWI ewi) {
        ECr.A01(((C140206hE) ewi.A0Y.get()).A00(null, AbstractC22356AkH.A0k(ewi.A0B)), ewi, 32);
    }

    public static void A06(EWI ewi) {
        int i;
        if (ewi.A0C != null) {
            if (ECJ.A1T(ewi)) {
                C18N.A14(ewi.A0U).execute(new RunnableC35976H9w(ewi));
                return;
            }
            Lifecycle lifecycle = ewi.getLifecycle();
            C30299EHe c30299EHe = (C30299EHe) ewi.A0Z.get();
            ThreadSummary threadSummary = ewi.A0C;
            ImmutableList immutableList = threadSummary.Aqk().A06.A02.A00;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadJoinRequest threadJoinRequest = (ThreadJoinRequest) it.next();
                UserKey userKey = threadJoinRequest.A02;
                if (userKey != null && ((i = threadJoinRequest.A00) == 0 || i == 1)) {
                    hashSetA0x.add(userKey);
                }
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) hashSetA0x);
            FbUserSession fbUserSession = ewi.A01;
            Preconditions.checkNotNull(fbUserSession);
            AbstractC33075FjX.A00(lifecycle, new C35065Gjw(ewi, AbstractC93754aD.A04(immutableListCopyOf, fbUserSession, 1)), c30299EHe.A01.ATt(fbUserSession, threadSummary, immutableListCopyOf));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(EWI ewi) {
        boolean z;
        ImmutableList immutableListBuild;
        Object objA0r;
        AnonymousClass273 anonymousClass273;
        C58G c58gA2N;
        C2H9 c2h9A2N;
        C26T c26t;
        C1GB c1gbA2N;
        InterfaceC30151EAl interfaceC30151EAl;
        Resources resources;
        int i;
        String string;
        GroupThreadData groupThreadDataAqk;
        ThreadKey threadKey;
        C113355Tl c113355Tl = ewi.A07;
        if (c113355Tl != null) {
            ThreadSummary threadSummary = ewi.A0C;
            z = true;
            if ((threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A17() || threadSummary.Aqk().A05 != C2Mz.A02) && !c113355Tl.A06(threadSummary)) {
                z = false;
            }
        }
        LithoView lithoView = ewi.A05;
        C33772FvT c33772FvT = ewi.A0M;
        Preconditions.checkNotNull(c33772FvT);
        FbUserSession fbUserSession = ewi.A01;
        AnonymousClass066.A00(fbUserSession);
        C41681s6 c41681s6 = ewi.A05.A0A;
        boolean z2 = ewi.A0K;
        List<HT4> list = ewi.A0H;
        Map map = ewi.A0W;
        C140426hd c140426hd = ewi.A0F;
        Set set = ewi.A0X;
        ThreadSummary threadSummary2 = ewi.A0C;
        boolean z3 = false;
        if (threadSummary2 != null && (groupThreadDataAqk = threadSummary2.Aqk()) != null && groupThreadDataAqk.A03 == MessengerJoinRequestApprovalSetting.A03) {
            z3 = true;
        }
        C33774FvV c33774FvV = ewi.A0a;
        MigColorScheme migColorScheme = ewi.A0G;
        boolean zA08 = C2TH.A08(threadSummary2);
        boolean zA17 = ewi.A0B.A17();
        boolean z4 = ewi.A0I;
        C34296GHa c34296GHa = c33772FvT.A00;
        if (list == null && c140426hd == null) {
            immutableListBuild = AbstractC93734aB.A0x().build();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            if (z) {
                if (c140426hd != null) {
                    for (int i2 = 0; i2 < C18N.A04(c140426hd); i2++) {
                        UserKey userKeyA0P = AbstractC93744aC.A0P(c140426hd.mResultSet.getLong(i2, 1));
                        String strA0s = AbstractC22356AkH.A0s(c140426hd.mResultSet, i2, 1);
                        String strA0p = AbstractC22357AkI.A0p(c140426hd, i2);
                        if (TextUtils.isEmpty(strA0p)) {
                            strA0p = AbstractC22357AkI.A0q(c140426hd, i2);
                        }
                        if (TextUtils.isEmpty(strA0p)) {
                            strA0p = c34296GHa.A00.getResources().getString(2132026132);
                        }
                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                        c1083656wA0c.A00 = AbstractC22358AkJ.A0A(c140426hd, i2);
                        ECJ.A1A(c1083656wA0c, migColorScheme, userKeyA0P, C1C7.A04(fbUserSession, 16670));
                        c1083656wA0c.A08(strA0p);
                        c1083656wA0c.A07(c140426hd.mResultSet.getString(i2, 2));
                        c1083656wA0c.A06(C34296GHa.A00(c34296GHa, c33774FvV, migColorScheme, strA0s, strA0p, set));
                        c1083656wA0c.A04 = new Gv4(c33774FvV, c34296GHa, strA0s, 2);
                        c1083656wA0c.A05(migColorScheme);
                        AbstractC22354AkF.A1V(c1083656wA0c, builder);
                    }
                } else if (list != null) {
                    for (HT4 ht4 : list) {
                        if (ht4.A0m() != null) {
                            String strA0m = ht4.A0m();
                            Preconditions.checkNotNull(strA0m);
                            String strA0l = ht4.A0l();
                            Preconditions.checkNotNull(strA0l);
                            UserKey userKeyA0a = C18N.A0a(strA0m);
                            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
                            c1083656wA0c2.A00 = Long.parseLong(strA0m);
                            ECJ.A1A(c1083656wA0c2, migColorScheme, userKeyA0a, C1C7.A04(fbUserSession, 16670));
                            C1083956z c1083956zA00 = AbstractC1083856y.A00(strA0l);
                            Preconditions.checkNotNull(c1083956zA00);
                            c1083656wA0c2.A03(c1083956zA00);
                            TreeJNI treeJNIA0L = ht4.A0L(1003689066, C58462jc.class, -2033648256);
                            String strA0t = ht4.A0t(1357418199);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            if (!AbstractC29281Ij.A09(strA0t) && !strA0t.equals(strA0l)) {
                                arrayListA0t.add(strA0t);
                            }
                            int iA01 = treeJNIA0L == null ? 0 : AbstractC22354AkF.A01(treeJNIA0L);
                            if (map.containsKey(userKeyA0a)) {
                                objA0r = map.get(userKeyA0a);
                            } else {
                                if (iA01 > 0) {
                                    objA0r = AbstractC22360AkL.A0r(c34296GHa.A00.getResources(), iA01, com.facebook.orca.R.plurals._name_removed__res_0x7f120059);
                                }
                                c1083656wA0c2.A02 = AnonymousClass570.A00(AbstractC29281Ij.A06(" \u2022 ", arrayListA0t));
                                c1083656wA0c2.A06(C34296GHa.A00(c34296GHa, c33774FvV, migColorScheme, strA0m, strA0l, set));
                                c1083656wA0c2.A04 = new Gv4(c33774FvV, c34296GHa, strA0m, 1);
                                c1083656wA0c2.A05(migColorScheme);
                                AbstractC22354AkF.A1V(c1083656wA0c2, builder);
                            }
                            arrayListA0t.add(objA0r);
                            c1083656wA0c2.A02 = AnonymousClass570.A00(AbstractC29281Ij.A06(" \u2022 ", arrayListA0t));
                            c1083656wA0c2.A06(C34296GHa.A00(c34296GHa, c33774FvV, migColorScheme, strA0m, strA0l, set));
                            c1083656wA0c2.A04 = new Gv4(c33774FvV, c34296GHa, strA0m, 1);
                            c1083656wA0c2.A05(migColorScheme);
                            AbstractC22354AkF.A1V(c1083656wA0c2, builder);
                        }
                    }
                }
            }
            immutableListBuild = builder.build();
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (z2) {
            C58H c58hA05 = C58G.A05(c41681s6);
            C1083656w c1083656wA0c3 = AbstractC22352AkD.A0c();
            c1083656wA0c3.A00 = -1874408150L;
            Context context = c34296GHa.A00;
            c1083656wA0c3.A08(context.getResources().getString(zA17 ? 2132020345 : 2132023405));
            if (!zA17) {
                resources = context.getResources();
                i = 2132023404;
                if (zA08) {
                    i = 2132019927;
                }
            } else if (z) {
                string = null;
                c1083656wA0c3.A02 = AbstractC22743Aqr.A00(string);
                AbstractC22355AkG.A1S(c1083656wA0c3, D12.A00(migColorScheme, "messenger_group_member_approval_list_item_key", "", z));
                c1083656wA0c3.A05(migColorScheme);
                c1083656wA0c3.A04 = new C35579Gug(0, c34296GHa, c33774FvV, z);
                AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c3);
                c58hA05.A0x(10.0f);
                anonymousClass273 = c58hA05;
            } else {
                resources = context.getResources();
                i = 2132020346;
            }
            string = resources.getString(i);
            c1083656wA0c3.A02 = AbstractC22743Aqr.A00(string);
            AbstractC22355AkG.A1S(c1083656wA0c3, D12.A00(migColorScheme, "messenger_group_member_approval_list_item_key", "", z));
            c1083656wA0c3.A05(migColorScheme);
            c1083656wA0c3.A04 = new C35579Gug(0, c34296GHa, c33774FvV, z);
            AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c3);
            c58hA05.A0x(10.0f);
            anonymousClass273 = c58hA05;
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0a(1.0f);
            anonymousClass273 = anonymousClass273A01;
        }
        AbstractC22353AkE.A1G(anonymousClass273, migColorScheme);
        anonymousClass273.A0l(4.0f);
        AbstractC1283062i.A00(anonymousClass273);
        c26uA01.A2P(anonymousClass273.A2N());
        if (z2 && z && zA17) {
            C58H c58hA052 = C58G.A05(c41681s6);
            C1083656w c1083656wA0c4 = AbstractC22352AkD.A0c();
            c1083656wA0c4.A00 = -1041572380L;
            Context context2 = c34296GHa.A00;
            c1083656wA0c4.A08(context2.getResources().getString(2132023396));
            c1083656wA0c4.A02 = AbstractC22743Aqr.A00(context2.getResources().getString(z3 ? 2132023395 : 2132023394));
            AbstractC22355AkG.A1S(c1083656wA0c4, D12.A00(migColorScheme, "messenger_group_approval_list_item_key", "", z3));
            c1083656wA0c4.A05(migColorScheme);
            c1083656wA0c4.A04 = new C35579Gug(1, c34296GHa, c33774FvV, z3);
            AbstractC22354AkF.A1Q(c58hA052, c1083656wA0c4);
            c58hA052.A0x(10.0f);
            AbstractC22353AkE.A1G(c58hA052, migColorScheme);
            c58hA052.A0l(4.0f);
            AbstractC1283062i.A00(c58hA052);
            c58gA2N = c58hA052.A2N();
        } else {
            c58gA2N = null;
        }
        c26uA01.A2P(c58gA2N);
        if (zA17 && z && !z4) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            AbstractC93744aC.A1D(c2heA05, enumC45451zD);
            AbstractC165617oR.A1D(c2heA05, enumC45451zD);
            c2heA05.A0x(EnumC45451zD.A06.A00() + AbstractC22353AkE.A00());
            c2heA05.A2p(migColorScheme);
            c2heA05.A2v(false);
            c2heA05.A2h(z3 ? 2132023395 : 2132023394);
            c2heA05.A2b();
            c2heA05.A2V();
            c2h9A2N = c2heA05.A2N();
        } else {
            c2h9A2N = null;
        }
        c26uA01.A2P(c2h9A2N);
        if (zA17 && z && !immutableListBuild.isEmpty() && (z4 || z3)) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A2U();
            anonymousClass273A012.A1t(AnonymousClass277.LEFT, 16.0f);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            c2heA0n.A2v(false);
            c2heA0n.A2h(2132024539);
            c2heA0n.A2b();
            c2heA0n.A2V();
            AbstractC22355AkG.A1O(anonymousClass273A012, c2heA0n);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A013.A0a(1.0f);
            anonymousClass273A013.A0Y(1.0f);
            anonymousClass273A012.A2O(anonymousClass273A013);
            if (z4) {
                C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s6);
                c22934Au6A05.A2R(migColorScheme);
                c22934Au6A05.A2P(2132024540);
                c22934Au6A05.A2Q(new ViewOnClickListenerC34486GaJ(3, c33772FvT, c41681s6, fbUserSession, migColorScheme, c33774FvV));
                anonymousClass273A012.A2P(c22934Au6A05.A2N());
            }
            AbstractC165607oQ.A1K(c26uA012, anonymousClass273A012);
            c26t = c26uA012.A00;
        } else {
            c26t = null;
        }
        c26uA01.A2P(c26t);
        if (!z || (zA17 && !z4 && !z3)) {
            c1gbA2N = null;
        } else if (immutableListBuild.isEmpty()) {
            AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A014.A0K();
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            C28u c28u = C28u.CENTER;
            c2heA0o.A1o(c28u);
            c2heA0o.A2h(2132023402);
            c2heA0o.A2Z();
            c2heA0o.A2V();
            c2heA0o.A2p(migColorScheme);
            AbstractC22355AkG.A1O(anonymousClass273A014, c2heA0o);
            anonymousClass273A014.A2Q(c28u);
            anonymousClass273A014.A1o(c28u);
            c1gbA2N = anonymousClass273A014.A00;
        } else {
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            c2SdA05.A0K();
            AbstractC22353AkE.A1G(c2SdA05, migColorScheme);
            AbstractC22352AkD.A1I(c41681s6);
            C22600AoJ c22600AoJ = new C22600AoJ();
            c22600AoJ.A00 = fbUserSession;
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) immutableListBuild);
            if (immutableListM411of != null) {
                if (c22600AoJ.A01.isEmpty()) {
                    c22600AoJ.A01 = immutableListM411of;
                } else {
                    c22600AoJ.A01.addAll(immutableListM411of);
                }
            }
            c2SdA05.A2W(c22600AoJ);
            C2SV c2sv = c2SdA05.A01;
            C41731sB c41731sB = ((AbstractC88894Cm) c2SdA05).A02;
            c2sv.A07 = c41731sB.A01(6.0f);
            c2SdA05.A2a(true);
            c2sv.A07 = c41731sB.A01(6.0f);
            c1gbA2N = c2SdA05.A2N();
        }
        c26uA01.A2P(c1gbA2N);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        c26uA01.A2F(false);
        lithoView.A11(c26uA01.A00);
        if (ECJ.A1T(ewi)) {
            C140426hd c140426hd2 = ewi.A0F;
            if (c140426hd2 == null) {
                return;
            }
            if (C18N.A04(c140426hd2) > 0) {
                if (z) {
                    if (!ewi.A0J || ewi.A0B.A17() || (interfaceC30151EAl = ewi.A0E) == null) {
                        return;
                    }
                    interfaceC30151EAl.CrP(new C28220DQs(ewi, 1));
                    return;
                }
            }
        } else {
            List list2 = ewi.A0H;
            if (list2 == null) {
                return;
            } else {
                if (!list2.isEmpty()) {
                }
            }
        }
        InterfaceC30151EAl interfaceC30151EAl2 = ewi.A0E;
        if (interfaceC30151EAl2 != null) {
            interfaceC30151EAl2.CrP(null);
        }
    }

    public static void A08(EWI ewi, Integer num) {
        C140426hd c140426hd;
        if (ewi.A0B.A17()) {
            boolean z = num == C0RG.A00;
            ImmutableList.Builder builder = ImmutableList.builder();
            if (ewi.A0F != null) {
                int i = 0;
                while (true) {
                    int iA04 = C18N.A04(ewi.A0F);
                    c140426hd = ewi.A0F;
                    if (i >= iA04) {
                        break;
                    }
                    builder.add((Object) Long.valueOf(AbstractC22358AkJ.A0A(c140426hd, i)));
                    i++;
                }
                A09(ewi, C18N.A04(c140426hd) == 1 ? AbstractC22357AkI.A0p(ewi.A0F, 0) : null, builder.build(), z);
                return;
            }
            return;
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        if (!ECJ.A1T(ewi)) {
            List list = ewi.A0H;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA12 = ECI.A12(it);
                if (strA12 != null) {
                    builder2.add((Object) strA12);
                }
            }
        } else {
            if (ewi.A0F == null) {
                return;
            }
            for (int i2 = 0; i2 < C18N.A04(ewi.A0F); i2++) {
                builder2.add((Object) String.valueOf(AbstractC22358AkJ.A0A(ewi.A0F, i2)));
            }
        }
        ImmutableList immutableListBuild = builder2.build();
        if (ewi.A0D != null && C2TH.A08(ewi.A0C) && num == C0RG.A00) {
            FbUserSession fbUserSession = ewi.A01;
            AnonymousClass066.A00(fbUserSession);
            C30185ECc.A0B(fbUserSession, AbstractC165607oQ.A12(ewi.A0C.A0i), immutableListBuild, 37, AbstractC93754aD.A04(fbUserSession, immutableListBuild, 0));
        }
        Context context = ewi.getContext();
        Preconditions.checkNotNull(context);
        C34820Gfu c34820Gfu = new C34820Gfu(context, 2132023201);
        c34820Gfu.ABM();
        Integer num2 = C0RG.A00;
        Preconditions.checkNotNull(ewi.A0A);
        FbUserSession fbUserSession2 = ewi.A01;
        AnonymousClass066.A00(fbUserSession2);
        long j = ewi.A0B.A04;
        C24750yX.A0G(fbUserSession2, 0);
        if (num == num2) {
            C24750yX.A0G(immutableListBuild, 2);
        } else {
            C24750yX.A0G(immutableListBuild, 2);
            num2 = C0RG.A01;
        }
        EZI ezi = new EZI(37);
        ezi.A0A("actor_id", ((FbUserSessionImpl) fbUserSession2).A00);
        ezi.A0A("thread_fbid", String.valueOf(j));
        ezi.A0B("user_ids", immutableListBuild);
        ezi.A0A("response", num2.intValue() != 0 ? "DENY" : "ACCEPT");
        ezi.A0A("surface", "THREAD_DETAILS");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C1E6.A0C(ewi.A0U, new EWn(6, immutableListBuild, c34820Gfu, ewi), ECI.A0p(C1O9.A02(fbUserSession2), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30991EfI.class, "MessengerGroupInviteApprovalsMutation", null, "input", "fbandroid", -2083971635, 384, 1008461339L, 1008461339L, false, true)), 303646520704038L));
    }

    public static void A09(EWI ewi, String str, List list, boolean z) {
        DAX dax;
        ThreadSummary threadSummary;
        FbUserSession fbUserSession;
        C35649Gwy c35649Gwy = new C35649Gwy(ewi, list, str, 1, z);
        MailboxFeature mailboxFeature = (MailboxFeature) ewi.A0Y.get();
        long j = ewi.A0B.A04;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new GxD(0, j, mailboxFeature, list, mailboxFutureImplA04, z), false);
        mailboxFutureImplA04.addResultCallback(c35649Gwy);
        if (!ewi.A0B.A17() || (dax = ewi.A06) == null || (threadSummary = ewi.A0C) == null || (fbUserSession = ewi.A01) == null) {
            return;
        }
        dax.A07(fbUserSession, threadSummary, z);
    }

    public static void A0A(EWI ewi, boolean z) {
        Context context = ewi.getContext();
        if (context != null) {
            AbstractC272018e.A05(68401);
            MigColorScheme migColorScheme = ewi.A0G;
            C24750yX.A0I(context, migColorScheme);
            C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
            c23061AwO.A0M(2132018699);
            c23061AwO.A05(2132018698);
            c23061AwO.A04();
            c23061AwO.A07(null);
            c23061AwO.A0D(new GTQ(0, ewi, z), 2132018697);
            AbstractC22355AkG.A17(c23061AwO);
        }
    }

    public static void A0B(EWI ewi, boolean z) {
        ThreadParticipant threadParticipantA03;
        C34678GdW c34678GdW = (C34678GdW) ewi.A0R.get();
        FbUserSession fbUserSession = ewi.A01;
        AnonymousClass066.A00(fbUserSession);
        ThreadSummary threadSummary = ewi.A0C;
        Preconditions.checkNotNull(threadSummary);
        Context context = ewi.getContext();
        Preconditions.checkNotNull(context);
        C33773FvU c33773FvU = new C33773FvU(ewi);
        C24750yX.A0I(fbUserSession, threadSummary);
        C24750yX.A0G(context, 3);
        C113355Tl c113355Tl = c34678GdW.A09;
        C34178GAz c34178GAz = new C34178GAz(context, fbUserSession, c33773FvU, c34678GdW, threadSummary, z);
        if (!c113355Tl.A04(threadSummary)) {
            C18P.A0O().DBR("GroupAdminController_adminActionOnUnsupportedThread", StringFormatUtil.formatStrLocaleSafe("Trying to run an admin action on a thread (%s) that does not support admins.", threadSummary.A0i.A0z()));
        } else if (!c113355Tl.A05(threadSummary)) {
            AbstractC272018e.A05(100162);
            C37893Hzj c37893Hzj = new C37893Hzj(context);
            c37893Hzj.A0C(false);
            c37893Hzj.A03(2132018107);
            c37893Hzj.A02(2132018108);
            c37893Hzj.A05(GUS.A00(c34178GAz, 25), 2132018106);
            c37893Hzj.A04(GUS.A00(c34178GAz, 26), R.string.cancel);
            c37893Hzj.A01();
        } else if (c113355Tl.A09(threadSummary) || (threadSummary.A0i.A17() && (threadParticipantA03 = C2P5.A03(threadSummary, (UserKey) ECF.A1B())) != null && threadParticipantA03.A0G)) {
            c34178GAz.A00();
        } else {
            ((G6R) C273418w.A0D(c34178GAz.A03.A02)).A00(c34178GAz.A00, c34178GAz.A04.Aqk().A00()).A01();
            A07(c34178GAz.A02.A00);
        }
        A07(ewi);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = ECJ.A09(this);
        this.A07 = (C113355Tl) AbstractC272018e.A05(100163);
        this.A0A = (G0J) AbstractC165617oR.A0l(this, 99524);
        this.A03 = (C49Y) AbstractC22356AkH.A0l(this, 65619);
        this.A0D = (C30185ECc) C272118f.A01(100340);
        this.A06 = (DAX) C272118f.A01(83060);
        this.A0M = (C33772FvT) AbstractC272018e.A05(100161);
        FbUserSession fbUserSession = this.A01;
        this.A04 = AbstractC93734aB.A0L(fbUserSession, 66145);
        this.A08 = (GKW) C1C7.A04(fbUserSession, 100512);
        this.A0L = ECF.A0J(this.A01, 68397);
        Bundle bundle2 = this.mArguments;
        Preconditions.checkNotNull(bundle2);
        Parcelable parcelable = bundle2.getParcelable("arg_thread_key");
        Preconditions.checkNotNull(parcelable);
        this.A0B = (ThreadKey) parcelable;
        FbUserSession fbUserSession2 = this.A01;
        AnonymousClass066.A00(fbUserSession2);
        ((E9N) C272118f.A01(65894)).AU7(this.A0B).observe(this, new C34559GbW(this, fbUserSession2, 5));
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A0E = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(944993393);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0274);
        C0DX.A08(1138609540, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-24609245);
        super.onDestroy();
        ((C5LB) ((C32901FeO) this.A0Q.get()).A00.get()).A02();
        C4EB c4eb = this.A02;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C0M4 c0m4 = this.A0L;
        if (c0m4 != null) {
            ((C35301fk) c0m4.get()).A01(this.A0b);
        }
        C0M4 c0m42 = this.A04;
        if (c0m42 != null) {
            ((C23K) c0m42.get()).A01(this.A0V);
        }
        C0DX.A08(244061567, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelableArrayList("disabled_key", AnonymousClass001.A0v(this.A0X));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(589594989);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A0E;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(this.A0B.A17() ? 2132024538 : 2132024537);
        }
        C0DX.A08(1486108110, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-944298159);
        super.onStop();
        C0DX.A08(1530152842, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        this.A0G = migColorScheme;
        C18P.A11(view, migColorScheme);
        this.A05 = AbstractC22357AkI.A0J(this, com.facebook.orca.R.id._name_removed__res_0x7f0b099b);
        ((C35301fk) ECG.A0t(this.A0L)).A00(this.A0b);
        A07(this);
        this.A00 = (ProgressBar) AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1226);
        if (bundle != null) {
            Set set = this.A0X;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("disabled_key");
            Preconditions.checkNotNull(parcelableArrayList);
            set.addAll(parcelableArrayList);
        }
        if (this.A0F != null || this.A0H != null) {
            A06(this);
        }
        InterfaceC30151EAl interfaceC30151EAl = this.A0E;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.D4c(false);
        }
    }
}
