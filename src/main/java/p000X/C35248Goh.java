package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Goh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35248Goh implements InterfaceC36398HQy {
    public final /* synthetic */ C51S A00;
    public final /* synthetic */ C34959GiC A01;

    public C35248Goh(C51S c51s, C34959GiC c34959GiC) {
        this.A01 = c34959GiC;
        this.A00 = c51s;
    }

    public static String A00(ThreadKey threadKey, String str, List list) {
        if (threadKey != null) {
            if (threadKey.A12() && !list.isEmpty()) {
                return ((User) C18N.A0p(list)).A17;
            }
            if (threadKey.A11()) {
                return C18O.A0g(threadKey);
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    @Override // p000X.InterfaceC36398HQy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BuE(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2, int i3) throws NumberFormatException {
        C51S c51s = this.A00;
        UserKey userKey = user.A0n;
        ThreadKey threadKeyA0S = ECG.A0S(c51s, userKey);
        C34959GiC c34959GiC = this.A01;
        C30607EVz c30607EVz = c34959GiC.A00;
        ImmutableList immutableList = c30607EVz.A0S;
        if (immutableList.size() <= 1 || !((G6u) c30607EVz.A0v.get()).A00(c30607EVz.A07, immutableList) || c30607EVz.A0S.size() < C5QC.A00() - 1) {
            c30607EVz.A0M.A03(false);
            C30607EVz.A0L(c30607EVz, c30607EVz.A0V);
            if (user.A1k) {
                threadKeyA0S = ECG.A0S(c51s, userKey);
                C30607EVz.A0A(threadKeyA0S, c30607EVz, false);
            } else if (((C30391Nn) c30607EVz.A0x.get()).A02(user)) {
                final SettableFuture settableFutureA04 = ((C112695Px) AbstractC272018e.A07(c30607EVz.A04, 82912)).A04(c30607EVz.A07, user, false);
                settableFutureA04.addListener(new Runnable() { // from class: X.HCf
                    public static final String __redex_internal_original_name = "OmniPickerFragment$24$2$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C35248Goh c35248Goh = this.A00;
                        try {
                            final ThreadKey threadKey = (ThreadKey) settableFutureA04.get();
                            AnonymousClass001.A09().post(new Runnable() { // from class: X.HCe
                                public static final String __redex_internal_original_name = "OmniPickerFragment$24$2$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C30607EVz.A0A(threadKey, c35248Goh.A01.A00, false);
                                }
                            });
                        } catch (InterruptedException | ExecutionException unused) {
                        }
                    }
                }, C18N.A14(c30607EVz.A0z));
            } else if (!user.A0C() || C2BO.A01(user)) {
                if (user.A0B()) {
                    User user2 = c30607EVz.A0R;
                    if (user2 != null) {
                        String str = user.A17;
                        long j = Long.parseLong(str);
                        String str2 = user2.A17;
                        Preconditions.checkNotNull(str2);
                        ThreadKey threadKeyA0K = ThreadKey.A0K(j, Long.parseLong(str2));
                        C41321rL c41321rL = c30607EVz.A18;
                        Long lA02 = c41321rL.A02(c30607EVz.A07);
                        if (!(lA02 == null && (lA02 = ((C2KY) C1C7.A04(c30607EVz.A07, 68231)).A01()) == null) && AbstractC29281Ij.A0B(str, lA02.toString()) && c41321rL.A09()) {
                            C22367AkT c22367AkTA0G = C18O.A0G();
                            if (c22367AkTA0G != null) {
                                c22367AkTA0G.A0F(c30607EVz.requireContext(), c30607EVz.mFragmentManager, EnumC28021Bz.A1p.toString());
                                return;
                            }
                            return;
                        }
                        C30607EVz.A0A(threadKeyA0K, c30607EVz, false);
                    }
                } else {
                    AbstractC272018e.A05(68383);
                    FbUserSession fbUserSession = c30607EVz.A07;
                    Preconditions.checkNotNull(fbUserSession);
                    C24750yX.A0G(fbUserSession, 0);
                    if (user.A0g == C2LD.A0H && C18N.A1X(C1CO.A03(), 72339781980785551L)) {
                        GE4 ge4 = (GE4) c30607EVz.A10.get();
                        Context context = c30607EVz.A04;
                        String strA0z = AbstractC22353AkE.A0z(user);
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(strA0z, 1);
                        C23061AwO c23061AwOA0Q = ECJ.A0Q(context, ge4.A00);
                        c23061AwOA0Q.A0P(C18O.A0f(context, strA0z, 2132029510));
                        c23061AwOA0Q.A05(2132029509);
                        c23061AwOA0Q.A0K(true);
                        c23061AwOA0Q.A09(GU7.A00);
                        AbstractC22355AkG.A17(c23061AwOA0Q);
                        return;
                    }
                    if (AbstractC29311Iu.A00(new C35921H7l(user, c30607EVz, 1), c30607EVz.A0S.iterator()) != -1) {
                        C30607EVz.A0G(c30607EVz, interfaceC36423HSd, user, i2, i3);
                        c30607EVz.A0K.A03(user);
                        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = c30607EVz.A0K.A0N;
                        if (tokenizedAutoCompleteTextView != null) {
                            if (!tokenizedAutoCompleteTextView.A0B.A01(tokenizedAutoCompleteTextView.getText()).equals("")) {
                                tokenizedAutoCompleteTextView.A0F("");
                            }
                        }
                    } else {
                        if (user.A06) {
                            c30607EVz.A12.get();
                            return;
                        }
                        ImmutableList immutableList2 = c34959GiC.A01;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG it = immutableList2.iterator();
                        while (it.hasNext()) {
                            builder.addAll(((C31751Eru) it.next()).A01);
                        }
                        builder.build();
                        if (c30607EVz.mFragmentManager != null) {
                            ED8.A03(((C30299EHe) AbstractC272018e.A07(c30607EVz.requireContext(), 66697)).A01(userKey), user, c30607EVz, ECH.A17(), 53);
                            if (!c30607EVz.A0Y) {
                                ((Ffg) c30607EVz.A0A.get()).A00(new C35613Gvo(c30607EVz));
                                c30607EVz.A0Y = true;
                            }
                        }
                    }
                }
            } else if (c30607EVz.A0S.isEmpty()) {
                C30607EVz.A0A(ECG.A0S(c51s, userKey), c30607EVz, true);
            } else {
                G8K g8k = (G8K) AbstractC272018e.A05(99681);
                Preconditions.checkNotNull(c30607EVz.A07);
                Context context2 = c30607EVz.A04;
                g8k.A00(context2, ECH.A0V(context2), user);
            }
        } else if (AbstractC29311Iu.A00(new C35921H7l(user, c30607EVz, 1), c30607EVz.A0S.iterator()) == -1) {
            ((GE4) c30607EVz.A10.get()).A01(c30607EVz.A04);
        }
        C2BJ c2bj = c30607EVz.A0G;
        String str3 = c30607EVz.A0V;
        AbstractC272018e.A05(66955);
        FbUserSession fbUserSession2 = c30607EVz.A07;
        Preconditions.checkNotNull(fbUserSession2);
        if (C18N.A1X(C1CO.A0A(fbUserSession2), 36313403027037332L)) {
            ((EFI) AbstractC272018e.A05(99236)).A00(userKey);
        }
        ECF.A0f(c30607EVz.A0E).A05(ImmutableList.m411of((Object) user));
        ImmutableList immutableList3 = c30607EVz.A0S;
        String str4 = user.A17;
        c2bj.A06(rankingLoggingItem, null, dataSourceIdentifier, ECF.A0t(user), interfaceC36423HSd, Integer.valueOf(i2), Integer.valueOf(i3), null, A00(threadKeyA0S, str4, immutableList3), str3, str4, user.A1S, true);
    }

    @Override // p000X.InterfaceC36398HQy
    public void C0l(String str, Integer num, String str2) {
        int iIntValue = num.intValue();
        if (iIntValue == 2) {
            C30607EVz c30607EVz = this.A01.A00;
            NavigationTrigger navigationTrigger = C30607EVz.A1A;
            ((GE4) c30607EVz.A10.get()).A02(c30607EVz.A04, str);
            return;
        }
        C30607EVz c30607EVz2 = this.A01.A00;
        NavigationTrigger navigationTrigger2 = C30607EVz.A1A;
        GE4 ge4 = (GE4) c30607EVz2.A10.get();
        Context context = c30607EVz2.A04;
        if (iIntValue != 1) {
            ge4.A04(context, str);
        } else {
            ge4.A00(context);
        }
    }

    @Override // p000X.InterfaceC36398HQy
    public void C7F(String str, boolean z) {
        C30607EVz c30607EVz = this.A01.A00;
        NavigationTrigger navigationTrigger = C30607EVz.A1A;
        GE4 ge4 = (GE4) c30607EVz.A10.get();
        Context context = c30607EVz.A04;
        if (z) {
            ge4.A03(context, str);
        } else {
            ge4.A01(context);
        }
    }

    @Override // p000X.InterfaceC36398HQy
    public void CAb(PlatformSearchUserData platformSearchUserData, RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, InterfaceC36423HSd interfaceC36423HSd, int i, int i2) {
        C30607EVz c30607EVz = this.A01.A00;
        NavigationTrigger navigationTrigger = C30607EVz.A1A;
        C2BJ c2bj = c30607EVz.A0G;
        String str = c30607EVz.A0V;
        C51S c51s = this.A00;
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        String str2 = platformSearchUserData.A05;
        c2bj.A06(rankingLoggingItem, null, dataSourceIdentifier, C51b.A0U, interfaceC36423HSd, Integer.valueOf(i), Integer.valueOf(i2), null, A00(ECG.A0S(c51s, new UserKey(enumC27841Bf, str2)), str2, c30607EVz.A0S), str, null, null, true);
        c30607EVz.A0M.A03(false);
        C30607EVz.A0L(c30607EVz, c30607EVz.A0V);
        C30607EVz.A0A(ECG.A0S(c51s, new UserKey(enumC27841Bf, str2)), c30607EVz, false);
    }

    @Override // p000X.InterfaceC36398HQy
    public void CAc(final RankingLoggingItem rankingLoggingItem, final ThreadSummary threadSummary, final DataSourceIdentifier dataSourceIdentifier, final C51b c51b, final InterfaceC36423HSd interfaceC36423HSd, final int i, final int i2) {
        FbUserSession fbUserSession;
        C30607EVz c30607EVz = this.A01.A00;
        Context context = c30607EVz.getContext();
        ((C461721e) C272118f.A01(98532)).A00(threadSummary, 6);
        if (context != null && (fbUserSession = c30607EVz.A07) != null && AbstractC134076Rg.A00(context, fbUserSession, threadSummary)) {
            ((C35509GtY) AbstractC272018e.A05(98533)).A01(context, c30607EVz.mFragmentManager, c30607EVz.A07, threadSummary, 6);
            return;
        }
        C1722582r c1722582r = (C1722582r) AbstractC272018e.A05(67542);
        if (threadSummary == null || !c1722582r.A01(c30607EVz.A07, threadSummary)) {
            if (context != null && threadSummary != null) {
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                C0M4 c0m4 = c30607EVz.A16;
                c0m4.get();
                if (C140996id.A02(c30607EVz.A07)) {
                    C140996id c140996id = (C140996id) c0m4.get();
                    FbUserSession fbUserSession2 = c30607EVz.A07;
                    ThreadKey threadKey = threadSummary.A0i;
                    Function0 function0 = new Function0() { // from class: X.HGv
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            C35248Goh c35248Goh = this;
                            ThreadSummary threadSummary2 = threadSummary;
                            int i3 = i;
                            C51b c51b2 = c51b;
                            InterfaceC36423HSd interfaceC36423HSd2 = interfaceC36423HSd;
                            int i4 = i2;
                            C30607EVz.A07(rankingLoggingItem, threadSummary2, c35248Goh.A01.A00, dataSourceIdentifier, c51b2, interfaceC36423HSd2, i3, i4);
                            return null;
                        }
                    };
                    C18P.A1I(fbUserSession2, threadKey);
                    c140996id.A03(context, fbUserSession2, threadKey, function0, HJS.A00);
                    return;
                }
            }
        } else if (c30607EVz.getContext() != null && c30607EVz.mFragmentManager != null) {
            C35508GtX c35508GtXA16 = ((HTL) AbstractC272018e.A05(631)).A16(c30607EVz.getContext(), c30607EVz.mFragmentManager, c30607EVz.A07, threadSummary, new C32230F6j(rankingLoggingItem, threadSummary, c30607EVz, dataSourceIdentifier, c51b, interfaceC36423HSd, i, i2));
            c30607EVz.A0Q = c35508GtXA16;
            c35508GtXA16.A00(true);
            return;
        }
        C30607EVz.A07(rankingLoggingItem, threadSummary, c30607EVz, dataSourceIdentifier, c51b, interfaceC36423HSd, i, i2);
    }

    @Override // p000X.InterfaceC36398HQy
    public void CAd(RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2, int i3) throws NumberFormatException {
        BuE(rankingLoggingItem, dataSourceIdentifier, c51b, interfaceC36423HSd, user, i, i2, i3);
    }
}
