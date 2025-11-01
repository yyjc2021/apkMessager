package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.data.communitymessaging.DirectInvitePresetModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.GbV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34558GbV implements LifecycleObserver {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Context A04;
    public LifecycleOwner A05;
    public Pj8 A06;
    public FbUserSession A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public CLR A0I;
    public CommunityMessagingFbGroupType A0J;
    public FSY A0K;
    public F0C A0L;
    public C30458EOg A0M;
    public C23116AxS A0N;
    public ThreadKey A0O;
    public ThreadSummary A0P;
    public C35454GsY A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public ImmutableList A0T;
    public Integer A0U;
    public Integer A0V;
    public Integer A0W;
    public Long A0X;
    public Runnable A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public String A0f;
    public String A0g;
    public String A0h;
    public Map A0i;
    public Map A0j;
    public Map A0k;
    public Map A0l;
    public Map A0m;
    public Map A0n;
    public C0K4 A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;

    public static final User A00(Member member) {
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A0S = new Name(member.A0B);
        c1cpA0g.A0w = member.A0A;
        c1cpA0g.A1T = member.A0D;
        String str = member.A0C;
        if (str != null && str.length() != 0) {
            c1cpA0g.A1H = str;
        }
        return AbstractC22355AkG.A0i(c1cpA0g, String.valueOf(member.A03));
    }

    public static final ImmutableList A01(ImmutableList immutableList) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (immutableList != null) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Member member = (Member) it.next();
                long j = member.A03;
                if (j == 0) {
                    builderA0x.add((Object) new BTS(member, A00(member)));
                } else {
                    Long lValueOf = Long.valueOf(j);
                    if (!hashSetA0x.contains(lValueOf)) {
                        builderA0x.add((Object) new BTS(member, A00(member)));
                        hashSetA0x.add(lValueOf);
                    }
                }
            }
        }
        return C1C4.A01(builderA0x);
    }

    public static HashMap A02(Object obj, List list, C03R c03r, int i) {
        return C05A.A03(c03r, new C03R("preset_list", obj), new C03R("preset_list_length", String.valueOf(list.size())), new C03R("suggested_members_length", String.valueOf(i)));
    }

    private final void A03() {
        boolean z = this.A0p;
        boolean z2 = true;
        boolean zIsEmpty = this.A0m.isEmpty();
        if (!z) {
            boolean z3 = !zIsEmpty;
            this.A0t = z3;
            this.A0j.put("SUGGESTED_GROUP", AbstractC22353AkE.A0q(z3));
        } else {
            if (zIsEmpty && this.A0l.isEmpty()) {
                z2 = false;
            }
            this.A0t = z2;
        }
    }

    public static final void A04(C34558GbV c34558GbV, Community community) {
        String strValueOf;
        String str;
        String str2;
        String string;
        JoinableInfo joinableInfo;
        Uri uri;
        if (c34558GbV.A0p) {
            int i = c34558GbV.A01;
            if (i == AbstractC33026Fie.A00(C0RG.A00)) {
                ThreadSummary threadSummary = c34558GbV.A0P;
                if (threadSummary == null) {
                    return;
                }
                string = null;
                GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
                if (groupThreadDataAqk == null || (joinableInfo = groupThreadDataAqk.A06) == null || joinableInfo.A00 == null) {
                    return;
                }
                strValueOf = String.valueOf(threadSummary.A0S);
                ThreadSummary threadSummary2 = c34558GbV.A0P;
                if (threadSummary2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                str = threadSummary2.A1s;
                GroupThreadData groupThreadDataAqk2 = threadSummary2.Aqk();
                if (groupThreadDataAqk2 != null) {
                    str2 = groupThreadDataAqk2.A0A;
                    JoinableInfo joinableInfo2 = groupThreadDataAqk2.A06;
                    if (joinableInfo2 != null && (uri = joinableInfo2.A00) != null) {
                        string = uri.toString();
                    }
                } else {
                    str2 = null;
                }
            } else {
                if (i != AbstractC33026Fie.A00(C0RG.A01) || community == null || c34558GbV.A0e == null) {
                    return;
                }
                strValueOf = c34558GbV.A0Z;
                if (strValueOf == null) {
                    strValueOf = community.A0X;
                    C24750yX.A0C(strValueOf);
                }
                str = community.A0W;
                str2 = community.A0R;
                string = c34558GbV.A0e;
                if (string == null) {
                    string = "";
                }
            }
            c34558GbV.A0Q = new C35454GsY(strValueOf, str, str2, string, null, null, true);
        }
    }

    public final CLR A05() {
        CLR clr = this.A0I;
        if (clr != null) {
            return clr;
        }
        C24750yX.A0O("entryPoint");
        throw C0RU.createAndThrow();
    }

    public final ImmutableList A06(ImmutableList immutableList) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            Member member = (Member) c4ggA0e.next();
            linkedHashMapA10.put(Long.valueOf(member.A03), member);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e2 = C18N.A0e(this.A0T);
        while (c4ggA0e2.hasNext()) {
            BTS bts = (BTS) c4ggA0e2.next();
            Long lValueOf = Long.valueOf(((Member) bts.A00).A03);
            hashSetA0x.add(lValueOf);
            if (linkedHashMapA10.remove(lValueOf) != null) {
                arrayListA0t.add(bts);
            }
        }
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Member member2 = (Member) C18P.A0g(itA10);
            C24750yX.A0G(member2, 0);
            arrayListA0t.add(new BTS(member2, A00(member2)));
        }
        if (this.A0W == C0RG.A01) {
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                BTS bts2 = (BTS) it.next();
                if (!hashSetA0x.contains(Long.valueOf(((Member) bts2.A00).A03))) {
                    User user = (User) bts2.A01;
                    this.A0m.put(user.A17, user);
                }
            }
        }
        A03();
        return C18N.A0d(arrayListA0t);
    }

    public final String A07() {
        String str = this.A0h;
        if (str != null) {
            return str;
        }
        C24750yX.A0O("sessionId");
        throw C0RU.createAndThrow();
    }

    public final ArrayList A08() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(this.A0T);
        while (c4ggA0e.hasNext()) {
            BTS bts = (BTS) c4ggA0e.next();
            Map map = this.A0m;
            String str = ((User) bts.A01).A17;
            if (!map.containsKey(str)) {
                C18N.A1R(arrayListA0t, AbstractC93734aB.A09(str));
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    public final void A09() {
        String str;
        String str2;
        String strA00;
        ?? A1R;
        Integer num = this.A0V;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            if (this.A01 != AbstractC33026Fie.A00(C0RG.A0C)) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                boolean zA1N = AnonymousClass001.A1N(arrayListA0t.size());
                if (this.A0V == num2) {
                    long j = this.A03;
                    str = j > 10 ? zA1N ? "suggested, community_members" : "community_members" : j == 1 ? zA1N ? "suggested, suggested_friends" : "suggested_friends" : zA1N ? "suggested, more_friends" : "more_friends";
                } else {
                    str = "";
                }
                int i = this.A01;
                boolean zA1P = AnonymousClass001.A1P(i, AbstractC33026Fie.A00(num2));
                String strValueOf = null;
                if (i != AbstractC33026Fie.A00(C0RG.A01)) {
                    ThreadKey threadKey = this.A0O;
                    strValueOf = String.valueOf(threadKey != null ? AbstractC165607oQ.A12(threadKey) : null);
                }
                if (zA1P) {
                    str2 = "direct_invite_sheet";
                    strA00 = AbstractC76793hO.A00(447);
                } else {
                    str2 = "community_direct_invite_sheet";
                    strA00 = "community_direct_invite_sheet_rendered";
                }
                ImmutableList immutableList = this.A0R;
                if (immutableList != null) {
                    Iterator it = immutableList.iterator();
                    while (it.hasNext()) {
                        arrayListA0t.add(((DirectInvitePresetModel) it.next()).A06);
                    }
                }
                C4GG c4ggA0e = C18N.A0e(this.A0T);
                int i2 = 0;
                while (c4ggA0e.hasNext()) {
                    if (!((Member) ((BTS) c4ggA0e.next()).A00).A0O) {
                        i2++;
                    }
                }
                AbstractC22357AkI.A0S(this.A0A).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(this.A02), this.A0b, strValueOf, null, null, str2, strA00, A05().parentSurface, null, C05A.A0D(C18N.A17("search_session_id", A07()), C18N.A17("preset_list", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t, null)), C18N.A17("preset_list_length", String.valueOf(arrayListA0t.size())), C18N.A17("suggested_members_length", String.valueOf(this.A0T.size())), C18N.A17("ineligible_users_count", String.valueOf(i2)), C18N.A17("invite_options", str))));
                return;
            }
            ThreadKey threadKey2 = this.A0O;
            if (threadKey2 != null) {
                Context context = this.A04;
                C273318u.A05(context, 67335);
                C2B8 c2b8 = C2B8.A0M;
                FbUserSession fbUserSession = this.A07;
                C2BJ c2bjA00 = C2B3.A00(context, fbUserSession, c2b8);
                if (this.A0g == null) {
                    C0M4 c0m4 = c2bjA00.A03;
                    if (((C2BP) c0m4.get()).A04 == null) {
                        EnumC32536FOm enumC32536FOm = EnumC32536FOm.A03;
                        String.valueOf(ECI.A0t(this.A0O));
                        c2bjA00.A0D(enumC32536FOm);
                    }
                    this.A0g = ((C2BP) c0m4.get()).A04;
                }
                ImmutableList immutableList2 = this.A0R;
                if (immutableList2 != null) {
                    A1R = AnonymousClass177.A1R(immutableList2);
                    Iterator it2 = immutableList2.iterator();
                    while (it2.hasNext()) {
                        A1R.add(((DirectInvitePresetModel) it2.next()).A06);
                    }
                } else {
                    A1R = C17700kr.A00;
                }
                if (C2TH.A08(this.A0P)) {
                    C273418w.A0G(this.A0G);
                    long j2 = threadKey2.A04;
                    String str3 = A05().parentSurface;
                    String strA07 = A07();
                    int size = this.A0T.size();
                    String str4 = this.A0g;
                    AbstractC165637oT.A11(0, fbUserSession, str3, A1R);
                    C30185ECc.A0A(fbUserSession, Long.valueOf(j2), strA07, null, A02(C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, A1R, null), A1R, C18N.A17("search_session_id", str4), size), 171, 1, 93, C30185ECc.A01(str3), 1);
                    return;
                }
                if (C2TH.A07(this.A0P)) {
                    C273418w.A0G(this.A08);
                    long j3 = threadKey2.A04;
                    String str5 = A05().parentSurface;
                    String strA072 = A07();
                    int size2 = this.A0T.size();
                    String str6 = this.A0g;
                    C24750yX.A0G(fbUserSession, 0);
                    C18O.A1M(str5, 2, A1R);
                    C22369AkV.A04(C118315hS.A04(str5), Long.valueOf(j3), strA072, null, A02(C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, A1R, null), A1R, C18N.A17("search_session_id", str6), size2), 106, 2, str5.equals("chat_creation_sheet") ? 8 : 61, C22369AkV.A00());
                }
            }
        }
    }

    public final void A0A(C0X0 c0x0, MigColorScheme migColorScheme) {
        ThreadKey threadKey;
        if (this.A0r) {
            ThreadSummary threadSummary = this.A0P;
            String str = (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1J()) ? "StandaloneMessengerCommunitiesDynamicOptions" : "PublicChannels";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str2 = this.A0e;
            String str3 = this.A0a;
            String str4 = A05().parentSurface;
            String str5 = this.A0b;
            FbUserSession fbUserSession = this.A07;
            Pj8 pj8 = this.A06;
            if (pj8 == null) {
                C24750yX.A0O("creationFlowEntrypoint");
                throw C0RU.createAndThrow();
            }
            C26713CiM c26713CiM = (C26713CiM) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_externalsharehscrollbutton_ExternalShareHscrollButtonInterfaceSpec", str, new Object[]{migColorScheme, c0x0, threadSummary, str2, str3, str4, str5, fbUserSession, pj8});
            FSY fsy = new FSY();
            fsy.A00 = c26713CiM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0K = fsy;
        }
    }

    public final void A0B(C33724FuZ c33724FuZ) {
        LiveData liveDataA00;
        LifecycleOwner lifecycleOwner;
        int i;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        Uri uri;
        C24750yX.A0G(c33724FuZ, 0);
        int i2 = this.A01;
        if (i2 == AbstractC33026Fie.A00(C0RG.A0C)) {
            if (C2TH.A04(this.A0P)) {
                String string = this.A0e;
                if (string == null) {
                    ThreadSummary threadSummary = this.A0P;
                    string = (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null || (uri = joinableInfo.A00) == null) ? null : uri.toString();
                }
                this.A0e = string;
                C30604EVu.A0C(c33724FuZ.A00);
                return;
            }
            return;
        }
        if (i2 == AbstractC33026Fie.A00(C0RG.A00)) {
            ThreadKey threadKey = this.A0O;
            if (threadKey == null) {
                return;
            }
            liveDataA00 = ((E9N) C272118f.A01(65894)).AU7(threadKey);
            if (liveDataA00 == null) {
                return;
            }
            lifecycleOwner = this.A05;
            i = 29;
        } else {
            if (i2 != AbstractC33026Fie.A00(C0RG.A01)) {
                return;
            }
            liveDataA00 = ((C30392ELa) AbstractC29061Hl.A04(this.A04, this.A07, 100309)).A00(this.A02);
            lifecycleOwner = this.A05;
            i = 30;
        }
        ECG.A1C(lifecycleOwner, liveDataA00, new C29971E3m(i, c33724FuZ, this), 9);
    }

    public final void A0C(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        Map map = this.A0l;
        ThreadKey threadKey = threadSummary.A0i;
        if (map.containsKey(threadKey)) {
            map.remove(threadKey);
        } else {
            map.put(threadKey, threadSummary);
        }
        A03();
    }

    public final boolean A0D() {
        if (A0E()) {
            return !this.A0n.isEmpty() || this.A0V == C0RG.A01;
        }
        return false;
    }

    public final boolean A0E() {
        Long lA0g;
        String str = this.A0b;
        return C1289065j.A01(Long.valueOf(this.A02), (str == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? 0L : lA0g.longValue()) && this.A01 == AbstractC33026Fie.A00(C0RG.A00);
    }

    public final boolean A0F() {
        Long lA0g;
        String str = this.A0b;
        return C1289065j.A01(Long.valueOf(this.A02), (str == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? 0L : lA0g.longValue()) && this.A01 == AbstractC33026Fie.A00(C0RG.A01);
    }

    public final boolean A0G() {
        boolean z = this.A0p;
        boolean zIsEmpty = this.A0m.isEmpty();
        return z ? zIsEmpty && this.A0l.isEmpty() : zIsEmpty;
    }

    public final boolean A0H(ChannelMember channelMember, User user) {
        boolean z;
        Object next;
        Member member;
        Member member2;
        Member member3;
        C24750yX.A0G(user, 0);
        Map map = this.A0m;
        Object objValueOf = user.A17;
        boolean zContainsKey = map.containsKey(objValueOf);
        Map map2 = this.A0m;
        if (zContainsKey) {
            map2.remove(objValueOf);
            z = false;
        } else {
            map2.put(objValueOf, user);
            z = true;
        }
        A03();
        if (A0E()) {
            Object objValueOf2 = (channelMember == null || (member3 = channelMember.A05) == null) ? objValueOf : Long.valueOf(member3.A03);
            Map map3 = this.A0n;
            if (map3.containsKey(objValueOf2.toString())) {
                map3.remove(objValueOf2.toString());
            } else if (channelMember != null && AbstractC22359AkK.A1Y(channelMember.A00)) {
                map3.put(objValueOf2.toString(), channelMember);
            }
        }
        C273418w.A0G(this.A0F);
        if (C18N.A1X(AbstractC93734aB.A0o(this.A07, 0), 72341006044895528L) && C18N.A1X(C1CO.A03(), 72341006045026602L)) {
            if (channelMember != null && (member2 = channelMember.A05) != null) {
                objValueOf = Long.valueOf(member2.A03);
            }
            Map map4 = this.A0k;
            if (map4.containsKey(objValueOf.toString())) {
                map4.remove(objValueOf.toString());
            } else {
                if (channelMember != null) {
                    member = channelMember.A05;
                } else {
                    Iterator<E> it = this.A0T.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                    } while (!C24750yX.areEqual(((User) ((BTS) next).A01).A17, objValueOf));
                    BTS bts = (BTS) next;
                    if (bts != null) {
                        member = (Member) bts.A00;
                    }
                }
                if (member != null && member.A0I) {
                    map4.put(objValueOf.toString(), A00(member));
                    return z;
                }
            }
        }
        return z;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void clearSearchTables() {
        C273418w.A0E(this.A0C).execute(this.A0Y);
    }
}
