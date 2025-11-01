package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class F3B extends AbstractC34557GbU implements HR4 {
    public final MutableLiveData A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C34195GBy A0J;
    public final C34195GBy A0K;
    public final Context A0L;
    public final C4BO A0M;
    public final AbstractC89654Ge A0N;
    public final AbstractC191298zS A0O;
    public final C4H8 A0P;

    public F3B(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A0L = context;
        this.A0H = C273318u.A01(context, 68627);
        this.A04 = C273318u.A01(context, 147984);
        this.A07 = AbstractC165607oQ.A0N();
        this.A0E = C273518x.A00(16776);
        this.A0B = C273318u.A00(82050);
        this.A05 = C273318u.A00(100205);
        this.A06 = C273318u.A01(context, 69531);
        this.A0D = C273518x.A00(16426);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 68125);
        this.A0I = AbstractC29061Hl.A00(context, fbUserSession, 68187);
        this.A03 = C273518x.A00(82056);
        this.A0C = C273518x.A00(82055);
        this.A00 = AbstractC22352AkD.A0A();
        this.A0K = new C34195GBy();
        this.A0J = new C34195GBy();
        this.A0N = new F35(this, 6);
        this.A0M = new C35269GpC(this);
        this.A0P = new FDJ(this, 3);
        this.A0O = new C1917191o(this, 3);
    }

    public static final C31773Et8 A00(F3B f3b) {
        MutableLiveData mutableLiveData = f3b.A00;
        if (mutableLiveData.getValue() == null) {
            User userA0Y = C18P.A0Y();
            return new C31773Et8(null, null, null, null, null, null, null, userA0Y != null ? AbstractC22353AkE.A0z(userA0Y) : null, null, null, null, null, null, C05A.A0E(), 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, false);
        }
        Object value = mutableLiveData.getValue();
        C24750yX.A0F(value);
        return (C31773Et8) value;
    }

    public static final C40611px A01(F3B f3b) {
        return AbstractC165627oS.A0j(f3b.A0G);
    }

    public static VideoChatLink A02(F3B f3b) {
        return A01(f3b).A01;
    }

    public static final void A03(F3B f3b, String str, String str2, String str3) {
        ((C8JM) C273418w.A0D(f3b.A0I)).A0E("room_enter_failure", AbstractC10760Rg.A0Z(AbstractC44809L6o.A00(15), str), str2, str3);
        AbstractC165627oS.A0v(f3b.A02).A0e(1, AbstractC10760Rg.A0Z("meetup_failed_to_join ", str));
    }

    public C31773Et8 A04() {
        VideoChatLink videoChatLink;
        User user;
        WorkUserForeignEntityInfo workUserForeignEntityInfo;
        EnumC28091Ch enumC28091Ch;
        User user2;
        WorkUserForeignEntityInfo workUserForeignEntityInfo2;
        EnumC28091Ch enumC28091Ch2;
        User user3;
        C0M4 c0m4 = this.A08.A00;
        C8QN.A01(((C40561pr) c0m4.get()).A01());
        C31773Et8 c31773Et8A00 = A00(this);
        A01(this);
        C40611px c40611pxA0j = AbstractC165627oS.A0j(this.A0G);
        VideoChatLink videoChatLink2 = c40611pxA0j.A01;
        boolean z = true;
        if (videoChatLink2 != null) {
            EnumC32488FMg enumC32488FMg = videoChatLink2.A04;
            if (!c40611pxA0j.A0F() ? enumC32488FMg == EnumC32488FMg.OPEN : enumC32488FMg != EnumC32488FMg.LOCKED_BY_OWNER) {
                z = false;
            }
        }
        A01(this);
        C273418w.A0G(this.A0B);
        VideoChatLink videoChatLinkA02 = A02(this);
        String str = videoChatLinkA02 != null ? videoChatLinkA02.A0E : null;
        VideoChatLink videoChatLinkA022 = A02(this);
        UserKey userKey = (videoChatLinkA022 == null || (user3 = videoChatLinkA022.A06) == null) ? null : user3.A0n;
        String strA05 = A05();
        ImmutableList immutableListAdH = ((C4FH) C273418w.A0D(this.A09)).AdH();
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(immutableListAdH));
        Iterator<E> it = immutableListAdH.iterator();
        while (it.hasNext()) {
            C8MA c8ma = ((C8MC) it.next()).A03;
            linkedHashMap.put(c8ma.A03, c8ma.A00());
        }
        Map mapA0A = C05A.A0A(linkedHashMap);
        VideoChatLink videoChatLinkA023 = A02(this);
        ImmutableList immutableList = videoChatLinkA023 != null ? videoChatLinkA023.A07 : null;
        VideoChatLink videoChatLinkA024 = A02(this);
        int i = videoChatLinkA024 != null ? (int) videoChatLinkA024.A02 : 0;
        boolean zA0G = AbstractC165627oS.A0j(this.A0G).A0G();
        A01(this);
        boolean z2 = AbstractC165637oT.A0m(this.A0A).A0R;
        VideoChatLink videoChatLinkA025 = A02(this);
        boolean z3 = videoChatLinkA025 != null ? videoChatLinkA025.A0S : false;
        VideoChatLink videoChatLinkA026 = A02(this);
        boolean z4 = videoChatLinkA026 != null ? videoChatLinkA026.A0W : false;
        A01(this);
        A01(this);
        VideoChatLink videoChatLinkA027 = A02(this);
        boolean zEquals = (videoChatLinkA027 == null || (user2 = videoChatLinkA027.A06) == null || (workUserForeignEntityInfo2 = user2.A0p) == null || (enumC28091Ch2 = workUserForeignEntityInfo2.A00) == null) ? false : enumC28091Ch2.equals(EnumC28091Ch.FOREIGN);
        VideoChatLink videoChatLinkA028 = A02(this);
        boolean zEquals2 = (videoChatLinkA028 == null || (user = videoChatLinkA028.A06) == null || (workUserForeignEntityInfo = user.A0p) == null || (enumC28091Ch = workUserForeignEntityInfo.A00) == null) ? false : enumC28091Ch.equals(EnumC28091Ch.LIMITED);
        ImmutableList immutableList2 = AbstractC165627oS.A0j(this.A0G).A02;
        C40611px c40611pxA0j2 = AbstractC165627oS.A0j(this.A0G);
        ImmutableList immutableList3 = (c40611pxA0j2 == null || (videoChatLink = c40611pxA0j2.A01) == null) ? null : videoChatLink.A09;
        boolean zA0G2 = C8R2.A0G(C8QN.A01(((C40561pr) c0m4.get()).A01()));
        VideoChatLink videoChatLinkA029 = A02(this);
        boolean z5 = videoChatLinkA029 != null ? videoChatLinkA029.A0i : false;
        VideoChatLink videoChatLinkA0210 = A02(this);
        String str2 = videoChatLinkA0210 != null ? videoChatLinkA0210.A0K : null;
        VideoChatLink videoChatLinkA0211 = A02(this);
        String str3 = videoChatLinkA0211 != null ? videoChatLinkA0211.A0L : null;
        VideoChatLink videoChatLinkA0212 = A02(this);
        return new C31773Et8(c31773Et8A00.A03, userKey, immutableList, immutableList2, immutableList3, str, strA05, c31773Et8A00.A09, c31773Et8A00.A0C, c31773Et8A00.A0B, videoChatLinkA0212 != null ? videoChatLinkA0212.A0N : null, str2, str3, mapA0A, 2132032044, i, c31773Et8A00.A02, false, z, z2, false, zA0G, c31773Et8A00.A0R, z3, z4, zEquals, zEquals2, zA0G2, false, z5);
    }

    public final String A05() {
        C2NL c2nl = (C2NL) C273418w.A0D(this.A0E);
        VideoChatLink videoChatLinkA02 = A02(this);
        return c2nl.A01(videoChatLinkA02 != null ? videoChatLinkA02.A06 : null);
    }

    public final String A06() {
        C34309GHn c34309GHn = (C34309GHn) C273418w.A0D(this.A05);
        Resources resourcesA06 = AbstractC93744aC.A06(this.A07);
        VideoChatLink videoChatLinkA02 = A02(this);
        String str = videoChatLinkA02 != null ? videoChatLinkA02.A0M : null;
        String strA05 = A05();
        C24750yX.A0G(resourcesA06, 0);
        return C34309GHn.A00(resourcesA06, c34309GHn, str, strA05);
    }

    public final ArrayList A07() {
        ImmutableList immutableListAdH = ((C4FH) C273418w.A0D(this.A09)).AdH();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListAdH.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C8MC c8mc = (C8MC) next;
            C1q6 c1q6A00 = c8mc.A03.A00();
            if (c1q6A00 == C1q6.CONNECTING || c1q6A00 == C1q6.RINGING) {
                if (c8mc.A08 != null) {
                    arrayListA0t.add(next);
                }
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            String str = ((C8MC) it2.next()).A08;
            if (str != null) {
                arrayListA0t2.add(str);
            }
        }
        A01(this);
        return arrayListA0t2;
    }

    @Override // p000X.HR4
    public C34195GBy B7v() {
        return this.A0J;
    }

    @Override // p000X.HR4
    public C34195GBy B7w() {
        return this.A0K;
    }

    @Override // p000X.HR4
    public void BPg() {
        ((C201479hG) C273418w.A0D(this.A06)).A00();
    }

    @Override // p000X.HR4
    public void BQR() {
        ((C8JM) C273418w.A0D(this.A0I)).A0E("media_permission_error", "user_denied_permission", AbstractC165627oS.A0j(this.A0G).A09(), "messenger_lobby");
    }

    @Override // p000X.HR4
    public void Bct() {
        VideoChatLink videoChatLinkA02;
        C31275Ejv c31275Ejv;
        if (A02(this) != null) {
            C273418w.A0G(this.A0H);
            if (!GS8.A01(this.A01).isEmpty()) {
                C34195GBy c34195GBy = this.A0J;
                C23962BSz c23962BSz = new C23962BSz("messenger_lobby", 7);
                Iterator itA0v = C18O.A0v(c34195GBy.A00);
                while (itA0v.hasNext()) {
                    AbstractC22352AkD.A1V(itA0v.next(), c23962BSz);
                }
                return;
            }
        }
        VideoChatLink videoChatLinkA022 = A02(this);
        if (videoChatLinkA022 != null) {
            A01(this);
            C8JM c8jm = (C8JM) C273418w.A0D(this.A0I);
            String str = videoChatLinkA022.A0P;
            C0M4 c0m4 = this.A0A.A00;
            boolean zBYq = ((C49W) c0m4.get()).BYq();
            String str2 = zBYq ? "link_join_with_video_clicked" : "link_join_without_video_clicked";
            C8JM.A09(c8jm, str2, str, "messenger_lobby");
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. url: %s. video: %s", str2, str, Boolean.valueOf(zBYq));
            C273418w.A0G(this.A03);
            C273418w.A0G(this.A04);
            c0m4.get();
            if (AbstractC165627oS.A0j(this.A0G).A0G() && (videoChatLinkA02 = A02(this)) != null && (c31275Ejv = videoChatLinkA02.A05) != null) {
                c31275Ejv.A0t(1485983433);
            }
            c0m4.get();
            C24750yX.A0G(C17700kr.A00, 3);
            C1FJ c1fj = new C1FJ(new CallStartOutcome(C8BI.A02, null));
            C0M4 c0m42 = this.A0D.A00;
            AbstractRunnableC48392Bg.A00(ECW.A01(new HK8(videoChatLinkA022, this, "messenger_lobby", 16), 30), C2AA.A02(ECW.A01(new HK8(videoChatLinkA022, this, "messenger_lobby", 17), 30), c1fj, (Executor) c0m42.get()), Throwable.class, (Executor) c0m42.get());
            A01(this);
        }
    }

    @Override // p000X.HR4
    public void Bdd() {
        if (((GS8) C273418w.A0D(this.A0H)).A05(this.A01)) {
            C34195GBy c34195GBy = this.A0K;
            BT0 bt0 = new BT0("User leave call from confirmation dialog after clicked end call", true, 7);
            Iterator itA0v = C18O.A0v(c34195GBy.A00);
            while (itA0v.hasNext()) {
                AbstractC22352AkD.A1V(itA0v.next(), bt0);
            }
            return;
        }
        A01(this);
        C8JM c8jm = (C8JM) C273418w.A0D(this.A0I);
        VideoChatLink videoChatLinkA02 = A02(this);
        C8JM.A07(c8jm, "user_exited_lobby", videoChatLinkA02 != null ? videoChatLinkA02.A0P : null);
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s", "user_exited_lobby");
        ((C176318La) C273418w.A0D(this.A0F)).A05("meetup_left_lobby", true);
    }

    @Override // p000X.HR4
    public void Csu(String str) {
        C8JM c8jm = (C8JM) C273418w.A0D(this.A0I);
        String strA09 = AbstractC165627oS.A0j(this.A0G).A09();
        C8JM.A07(c8jm, "button_ring_invitee_clicked", strA09);
        AbstractC165627oS.A1P(C78343kV.A03, "button_ring_invitee_clicked", strA09);
        AbstractC165627oS.A0v(this.A02).A0l(str);
    }

    @Override // p000X.HR4
    public ListenableFuture DFK() {
        return AbstractC165627oS.A0v(this.A02).A07.A02(!A00(this).A0Q);
    }

    @Override // p000X.AbstractC34557GbU
    public void onAttach() {
        ((InterfaceC89804Gu) C273418w.A0D(this.A09)).A6Q(this.A0P);
        AbstractC165627oS.A0j(this.A0G).A0C(this.A0N);
        ((C49W) C273418w.A0D(this.A0A)).A7U(this.A0O);
        AbstractC165617oR.A0M(this.A08).A03(this.A0M, C18170lm.A00);
        if (A02(this) != null) {
            ((C176318La) C273418w.A0D(this.A0F)).A03();
        }
        this.A00.postValue(A04());
    }

    @Override // p000X.AbstractC34557GbU
    public void onDetach() {
        AbstractC165627oS.A0j(this.A0G).A0D(this.A0N);
        ((InterfaceC89804Gu) C273418w.A0D(this.A09)).Coy(this.A0P);
        AbstractC165617oR.A0M(this.A08).A02(this.A0M);
        A01(this);
    }
}
