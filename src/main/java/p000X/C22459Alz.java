package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.xapp.messaging.events.common.lifecycle.OnVisible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Alz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22459Alz implements InterfaceC878747m {

    /* renamed from: $t */
    public final int f930$t;
    public final Object A00;

    public C22459Alz(Object obj, int i) {
        this.f930$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878747m
    public void C6m() {
        String str;
        if (this.f930$t != 0) {
            AbstractC140106h3 abstractC140106h3 = (AbstractC140106h3) this.A00;
            abstractC140106h3.A1b();
            C273418w.A0G(abstractC140106h3.A0P);
            if (C34831en.A00()) {
                abstractC140106h3.A1f();
                abstractC140106h3.A1h();
                EM2 em2A1Y = abstractC140106h3.A08;
                if (em2A1Y == null) {
                    em2A1Y = abstractC140106h3.A1Y();
                }
                if (abstractC140106h3.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                EM2.A00(em2A1Y, "menu_tab_closed", (short) 4, false);
                return;
            }
            return;
        }
        FriendsTabFragment friendsTabFragment = (FriendsTabFragment) this.A00;
        FriendsTabFragment.A04(friendsTabFragment);
        try {
            C27307CsN c27307CsN = (C27307CsN) friendsTabFragment.A0E.get();
            C59820TyC c59820TyC = new C59820TyC(64);
            List list = c27307CsN.A03;
            c27307CsN.A03 = AnonymousClass001.A0t();
            Iterator it = c27307CsN.A04.values().iterator();
            while (it.hasNext()) {
                LinkedHashMap linkedHashMapA00 = C27307CsN.A00((C23908BQl) it.next(), c27307CsN, C0RG.A0C);
                if (linkedHashMapA00 != null) {
                    list.add(linkedHashMapA00);
                }
            }
            ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(new C22559Ane(7), list);
            C24750yX.A0F(immutableListSortedCopyOf);
            immutableListSortedCopyOf.size();
            if (C18960nH.A01.BYv(3)) {
                C4GG c4ggA0e = C18N.A0e(immutableListSortedCopyOf);
                while (c4ggA0e.hasNext()) {
                    Map map = (Map) c4ggA0e.next();
                    C24750yX.A0F(map);
                    Object obj = map.get("content_id");
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        Object obj2 = map.get("message_id");
                        AbstractC10760Rg.A0k(str, "::", obj2 instanceof String ? (String) obj2 : null);
                    }
                    map.get("event_timestamp");
                    map.get("impression_duration_ms");
                    map.get("max_visible_percentage");
                    map.get("max_coverage_percentage");
                }
            }
            if (immutableListSortedCopyOf instanceof Collection ? !immutableListSortedCopyOf.isEmpty() : immutableListSortedCopyOf.iterator().hasNext()) {
                C52312Tn c52312Tn = (C52312Tn) AbstractC29061Hl.A06(c27307CsN.A00, 66929);
                PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c27307CsN.A02).A00("1299289207322385");
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52312Tn.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C59033Th6(2, c52312Tn, mailboxFutureImplA042, mailboxFutureImplA04, privacyContextA00, immutableListSortedCopyOf), false);
                mailboxFutureImplA042.addResultCallback(new C22388Ako((Function1) c59820TyC, 78));
            }
        } catch (Exception e) {
            C18960nH.A0H("friends_tab", "Unable to flush HT seen state", e);
        }
        if (friendsTabFragment.A0L == FriendsSubTabTag.A04) {
            C27496Cw8 c27496Cw8 = (C27496Cw8) friendsTabFragment.A08.get();
            if (c27496Cw8.A01.getAndSet(false)) {
                C273418w.A0C(c27496Cw8.A00).markerEnd(91363813, (short) 4);
            }
            C27432Cuz c27432Cuz = (C27432Cuz) friendsTabFragment.A0n.get();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator itA10 = AnonymousClass001.A10(c27432Cuz.A00);
            if (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                entryA13.getKey();
                entryA13.getValue();
                throw AnonymousClass001.A0R("getHasInteractionEnded");
            }
            arrayListA0t.isEmpty();
            Iterator it2 = arrayListA0t.iterator();
            if (it2.hasNext()) {
                it2.next();
                throw AnonymousClass001.A0R("onSurfaceLeft");
            }
            FragmentActivity activity = friendsTabFragment.getActivity();
            if (activity != null) {
                Window window = activity.getWindow();
                Preconditions.checkNotNull(window);
                window.setSoftInputMode(friendsTabFragment.A01);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC878747m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C6q() {
        ViewPager viewPager;
        FriendsSubTabTag friendsSubTabTag;
        String str;
        if (this.f930$t != 0) {
            AbstractC140106h3 abstractC140106h3 = (AbstractC140106h3) this.A00;
            if (abstractC140106h3.A0G) {
                InterfaceC875945w interfaceC875945w = abstractC140106h3.A0C;
                if (interfaceC875945w != null) {
                    interfaceC875945w.Cjl(OnVisible.A00);
                    C273418w.A0G(abstractC140106h3.A0P);
                    if (C34831en.A00()) {
                    }
                } else {
                    str = "publisher";
                }
            } else {
                C273418w.A0G(abstractC140106h3.A0P);
                if (C34831en.A00()) {
                    return;
                }
                abstractC140106h3.A1e();
                abstractC140106h3.A1g();
                EM2 em2A1Y = abstractC140106h3.A1Y();
                if (abstractC140106h3.A00 != null) {
                    em2A1Y.A01();
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        FriendsTabFragment friendsTabFragment = (FriendsTabFragment) this.A00;
        Integer num = friendsTabFragment.A0Y;
        if (num == C0RG.A01 || num == C0RG.A0C) {
            if (((C51432Pj) friendsTabFragment.A0w.get()).A00() && (viewPager = friendsTabFragment.A02) != null && viewPager.A0I() == 0) {
                AnonymousClass647 anonymousClass647 = (AnonymousClass647) friendsTabFragment.A06.get();
                if (AnonymousClass647.A00(anonymousClass647).isMarkerOn(5505216)) {
                    AnonymousClass647.A00(anonymousClass647).markerAnnotate(5505216, "failure_reason", AbstractC93724aA.A00(434));
                    AnonymousClass647.A00(anonymousClass647).markerEnd(5505216, (short) 4);
                }
                anonymousClass647.A00.set(false);
                AnonymousClass647.A00(anonymousClass647).markerStart(5505216);
            }
            if (EnumC40731qI.A03 != friendsTabFragment.A0W && friendsTabFragment.A0L == FriendsSubTabTag.A06) {
                FriendsTabFragment.A05(friendsTabFragment);
            }
        }
        if (friendsTabFragment.A0N != null) {
            AbstractC22363AkO.A1O(friendsTabFragment);
            friendsTabFragment.A0N.start();
        } else {
            GL5 gl5 = friendsTabFragment.A0P;
            if (gl5 != null) {
                gl5.A01();
            }
        }
        friendsTabFragment.A0H.A05(true);
        C21V c21v = (C21V) friendsTabFragment.A0B.get();
        c21v.A00.clear();
        C273418w.A0G(c21v.A01);
        friendsTabFragment.A0Z = AnonymousClass001.A0t();
        FriendsTabFragment.A06(friendsTabFragment);
        Bundle bundle = friendsTabFragment.mArguments;
        if (bundle != null) {
            String string = bundle.getString("friends_focus_subtab");
            if (string != null) {
                if (TextUtils.equals(string, "stories")) {
                    friendsSubTabTag = FriendsSubTabTag.A06;
                } else if (TextUtils.equals(string, "active")) {
                    friendsSubTabTag = FriendsSubTabTag.A02;
                }
                FriendsTabFragment.A07(friendsTabFragment, friendsTabFragment.A0X.indexOf(friendsSubTabTag));
            }
            bundle.remove("friends_focus_subtab");
        }
        FriendsTabFragment.A03(friendsTabFragment);
        FragmentActivity activity = friendsTabFragment.getActivity();
        if (friendsTabFragment.A0L != FriendsSubTabTag.A04 || activity == null) {
            return;
        }
        Window window = activity.getWindow();
        Preconditions.checkNotNull(window);
        friendsTabFragment.A01 = window.getAttributes().softInputMode;
        activity.getWindow().setSoftInputMode(3);
    }
}
