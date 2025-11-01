package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.util.TriState;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder.C0141xa74357aa;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.2QR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2QR implements InterfaceC881948z {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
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
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C44751xt A0L;
    public InterfaceC88804Cb A0M;
    public C35751gX A0N;
    public C2QS A0O;
    public C31481Sx A0P;
    public Map A0Q;

    public static final EnumC131656Hr A00(EnumC81683qh enumC81683qh) {
        int iOrdinal = enumC81683qh.ordinal();
        return iOrdinal != 0 ? iOrdinal != 6 ? EnumC131656Hr.A0v : EnumC131656Hr.A0Y : EnumC131656Hr.A0D;
    }

    public static final C1CI A01(C2QR c2qr) {
        return C273418w.A07(c2qr.A05);
    }

    @NeverInline
    public static final ThreadKey A02(C2QR c2qr, C78453ki c78453ki) {
        UserKey userKey;
        User userA04 = c78453ki.A04();
        if (userA04 == null || (userKey = userA04.A0n) == null) {
            return null;
        }
        return C51S.A00((C51S) C273418w.A0D(c2qr.A0K), userKey);
    }

    private final SettableFuture A03(C78453ki c78453ki) {
        GroupPresenceInfo groupPresenceInfo;
        ThreadSummary threadSummary;
        Entity entity = c78453ki.A03;
        ThreadKey threadKeyA02 = (entity.A00 != EnumC82923sw.GROUP || (groupPresenceInfo = entity.A01) == null || (threadSummary = groupPresenceInfo.A00) == null) ? null : threadSummary.A0i;
        SettableFuture settableFutureA0f = C18N.A0f();
        User userA04 = c78453ki.A04();
        if (userA04 != null && userA04.A0B()) {
            C51S c51s = (C51S) C273418w.A0D(this.A0K);
            String str = userA04.A17;
            C24750yX.A0C(str);
            threadKeyA02 = c51s.A01(Long.parseLong(str));
        } else {
            if (!C31481Sx.A00() && userA04 != null) {
                C273418w.A0J(this.A0G, new C64082vJ(0, this, c78453ki, settableFutureA0f), ((C112695Px) C273418w.A0D(this.A0J)).A04(this.A03, userA04, false));
                return settableFutureA0f;
            }
            if (threadKeyA02 == null) {
                threadKeyA02 = A02(this, c78453ki);
            }
        }
        settableFutureA0f.set(threadKeyA02);
        return settableFutureA0f;
    }

    private final SettableFuture A04(C56512ft c56512ft) {
        User user;
        SettableFuture settableFutureA0f = C18N.A0f();
        if (C31481Sx.A00() || (user = c56512ft.A03) == null) {
            settableFutureA0f.set(C51S.A00((C51S) C273418w.A0D(this.A0K), c56512ft.A03.A0n));
            return settableFutureA0f;
        }
        C273418w.A0J(this.A0G, new C64082vJ(1, this, c56512ft, settableFutureA0f), ((C112695Px) C273418w.A0D(this.A0J)).A04(this.A03, user, false));
        return settableFutureA0f;
    }

    public static final void A05(EnumC56827SXp enumC56827SXp, EnumC81683qh enumC81683qh, C2QR c2qr, C56512ft c56512ft) {
        c2qr.A0L.A04(c56512ft.AxD(), "tray_note:top_tap", c2qr.A0Q);
        C273418w c273418wA02 = AbstractC29061Hl.A02(c2qr.A03, 83211);
        SettableFuture settableFutureA04 = c2qr.A04(c56512ft);
        C273418w.A0J(c2qr.A0G, new C22444Alk(1, c56512ft, c273418wA02, enumC56827SXp, c2qr, enumC81683qh), settableFutureA04);
    }

    private final void A06(EnumC56827SXp enumC56827SXp, EnumC81683qh enumC81683qh, C78453ki c78453ki) throws NumberFormatException {
        SettableFuture settableFutureA03 = A03(c78453ki);
        this.A0L.A04(c78453ki.AxD(), "tray_note:top_tap", this.A0Q);
        C273418w.A0J(this.A0G, new C22444Alk(2, c78453ki, AbstractC29061Hl.A02(this.A03, 83211), enumC56827SXp, this, enumC81683qh), settableFutureA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(EnumC56827SXp enumC56827SXp, final C2QR c2qr, C35801gd c35801gd, C81433qH c81433qH, String str) {
        Long lValueOf;
        Long lA0c;
        NoteWithUserInfo noteWithUserInfo = c35801gd.A02;
        if (noteWithUserInfo == null) {
            return;
        }
        Note note = noteWithUserInfo.A00;
        long j = note.A05;
        NoteTypeEnum noteTypeEnum = note.A0C;
        MontageBucketPreview montageBucketPreview = c35801gd.A01;
        boolean zA1S = AnonymousClass001.A1S(montageBucketPreview);
        EnumC81683qh enumC81683qh = EnumC81683qh.AN_TRAY;
        Long lValueOf2 = Long.valueOf(j);
        C81433qH.A03(enumC81683qh, noteTypeEnum, c81433qH, lValueOf2, 1, false, true);
        FbUserSession fbUserSession = c2qr.A03;
        C81443qI c81443qI = (C81443qI) AbstractC29061Hl.A06(fbUserSession, 83213);
        C2KN c2kn = C2KN.A0C;
        C2KO c2ko = C2KO.A0Z;
        EnumC131656Hr enumC131656Hr = EnumC131656Hr.A0C;
        C2KS c2ks = C2KS.A0X;
        Long lA0c2 = C18O.A0c(((FbUserSessionImpl) fbUserSession).A00);
        if (montageBucketPreview != null) {
            lValueOf = Long.valueOf(montageBucketPreview.A03.A00);
            String str2 = montageBucketPreview.A04.A0G;
            if (str2 != null) {
                lA0c = C18O.A0c(str2);
            }
            C81443qI.A01(null, null, null, null, enumC131656Hr, c2kn, c2ko, c2ks, c81443qI, lA0c2, lValueOf2, null, null, lValueOf, lA0c, null, null);
            if (c2qr.A04.Baj()) {
                return;
            }
            final C23331B4a c23331B4a = new C23331B4a();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("user", AbstractC08260Ek.A00(noteWithUserInfo.A01));
            bundleA0G.putParcelable("note", new OpaqueParcelable(note));
            bundleA0G.putString("audience_text", str);
            bundleA0G.putBoolean(AbstractC22351AkC.A00(153), zA1S);
            bundleA0G.putSerializable(AbstractC76793hO.A00(81), enumC56827SXp);
            c23331B4a.setArguments(bundleA0G);
            C273418w.A07(c2qr.A05).A06(new Runnable() { // from class: X.3Xy
                public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$launchNoteSelfConsumptionFragment$1";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A04.DA6(c23331B4a, C0RG.A0j, AbstractC22351AkC.A00(371));
                }
            });
            return;
        }
        lValueOf = null;
        lA0c = null;
        C81443qI.A01(null, null, null, null, enumC131656Hr, c2kn, c2ko, c2ks, c81443qI, lA0c2, lValueOf2, null, null, lValueOf, lA0c, null, null);
        if (c2qr.A04.Baj()) {
        }
    }

    public static final void A08(C2QR c2qr) {
        C273418w.A0G(c2qr.A0H);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(C2QR c2qr, ThreadKey threadKey, C78453ki c78453ki) {
        String str;
        boolean z;
        C273418w.A0G(c2qr.A0I);
        FbUserSession fbUserSession = c2qr.A03;
        if (C140996id.A02(fbUserSession)) {
            ((C140996id) C273418w.A0D(c2qr.A0I)).A03(c2qr.A00, fbUserSession, threadKey, HJR.A00, new C22496Ama(28, threadKey, c2qr, c78453ki));
            return;
        }
        ((AuthLockChatState) C273418w.A0D(c2qr.A06)).A00.set(false);
        ((C1SJ) C273418w.A0D(c2qr.A0E)).A0C(fbUserSession, "active_now_inbox");
        ((C35221fa) C273418w.A0D(c2qr.A0F)).A07("click_point", "active_now_inbox");
        NavigationTrigger navigationTriggerA02 = C84p.A02(c78453ki, AbstractC70513Li.A00(fbUserSession, c78453ki), "thread_list");
        InterfaceC88804Cb interfaceC88804Cb = c2qr.A0M;
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKey);
        c141006ie.A09 = navigationTriggerA02;
        c141006ie.A02(EnumC28021Bz.A04);
        interfaceC88804Cb.Cg9(null, new ThreadViewParams(c141006ie));
        C68453Ac c68453Ac = (C68453Ac) AbstractC29061Hl.A06(fbUserSession, 99071);
        C21O c21o = (C21O) AbstractC29061Hl.A04(c2qr.A00, fbUserSession, 66002);
        int i = c78453ki.AxD().A02;
        String strA00 = c21o.A00(threadKey);
        C18O.A1L(fbUserSession, 0, strA00);
        C24750yX.A0G(threadKey, 4);
        synchronized (c68453Ac) {
            if (c68453Ac.A00 == null) {
                c68453Ac.A00 = C18O.A0e();
            }
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "android_messenger_inbox_open_thread");
        if (!c62112rgA0A.isSampled() || (str = c68453Ac.A00) == null) {
            return;
        }
        c62112rgA0A.A6X("relative_position", C18N.A0l(i));
        c62112rgA0A.A7f("unit_name", "ACTIVE_NOW_INBOX");
        c62112rgA0A.A7f("prefetched_status", strA00);
        boolean zA1L = threadKey.A1L();
        c62112rgA0A.A6X("target_id", Long.valueOf((zA1L || threadKey.A1P() || threadKey.A18()) ? threadKey.A04 : threadKey.A02));
        if (zA1L || threadKey.A1P()) {
            z = true;
        } else {
            z = false;
            if (threadKey.A18()) {
            }
        }
        c62112rgA0A.A5N(AbstractC93724aA.A00(157), Boolean.valueOf(z));
        c62112rgA0A.A7f(AnonymousClass000.A00(26), str);
        c62112rgA0A.A7f("section", null);
        c62112rgA0A.A6X("section_position", -1L);
        c62112rgA0A.Beo();
    }

    public static final void A0A(C2QR c2qr, ThreadKey threadKey, C56512ft c56512ft) {
        NavigationTrigger navigationTriggerA02 = C84p.A02(c56512ft, AbstractC70513Li.A01(c2qr.A03, c56512ft), "thread_list");
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKey);
        c141006ie.A09 = navigationTriggerA02;
        c141006ie.A02(EnumC28021Bz.A04);
        ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
        C273418w.A0G(c2qr.A0I);
        FbUserSession fbUserSession = c2qr.A03;
        if (!C140996id.A02(fbUserSession)) {
            c2qr.A0M.Cg9(null, threadViewParams);
            return;
        }
        ((C140996id) C273418w.A0D(c2qr.A0I)).A03(c2qr.A00, fbUserSession, threadKey, HJR.A00, new C29678DwX(33, c2qr, threadViewParams));
    }

    public void A0B(C56512ft c56512ft) throws NumberFormatException {
        C24750yX.A0G(c56512ft, 0);
        A08(this);
        FbUserSession fbUserSession = this.A03;
        this.A0L.A04(c56512ft.AxD(), (!C35791gc.A04(fbUserSession) || c56512ft.A02 == null) ? null : "tray_note:bottom_tap", this.A0Q);
        Note note = c56512ft.A02;
        A08(this);
        if (C35791gc.A04(fbUserSession) && note != null) {
            ((C81433qH) AbstractC29061Hl.A06(fbUserSession, 83211)).A0J(note.A0C, Long.valueOf(note.A05));
        }
        C273418w.A0J(this.A0G, new C63772uk(this, c56512ft, 0), A04(c56512ft));
    }

    @Override // p000X.InterfaceC881948z
    public void Bnl(final C78453ki c78453ki) {
        C24750yX.A0G(c78453ki, 0);
        Note noteA03 = c78453ki.A03();
        A08(this);
        FbUserSession fbUserSession = this.A03;
        final String str = (!C35791gc.A04(fbUserSession) || noteA03 == null) ? null : "tray_note:bottom_tap";
        A08(this);
        if (C35791gc.A04(fbUserSession) && noteA03 != null) {
            ((C81433qH) AbstractC29061Hl.A06(fbUserSession, 83211)).A0J(noteA03.A0C, Long.valueOf(noteA03.A05));
        }
        ((G9T) AbstractC29061Hl.A06(fbUserSession, 99911)).A01(c78453ki.AxD());
        C273418w.A0J(this.A0G, new C4LW() { // from class: X.3VA
            @Override // p000X.C4LW
            public void onFailure(Throwable th) throws NumberFormatException {
                C24750yX.A0G(th, 0);
                C2QR c2qr = this.A00;
                c2qr.A0L.A04(c78453ki.AxD(), str, c2qr.A0Q);
                C18960nH.A0R("FriendsInboxUnitItemListener", th, "Failed to fetch the thread key.");
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
                final C78453ki c78453ki2;
                final ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey == null) {
                    C2QR c2qr = this.A00;
                    c2qr.A0L.A04(c78453ki.AxD(), str, c2qr.A0Q);
                    return;
                }
                final C2QR c2qr2 = this.A00;
                if (C18N.A1X(C1CO.A08(), 36322766055558511L)) {
                    EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
                    LinkedHashMap linkedHashMapA04 = C05A.A04(c2qr2.A0Q);
                    linkedHashMapA04.put("thread_type", enumC77263iLA00.toString());
                    C44751xt c44751xt = c2qr2.A0L;
                    c78453ki2 = c78453ki;
                    c44751xt.A04(c78453ki2.AxD(), str, linkedHashMapA04);
                } else {
                    C44751xt c44751xt2 = c2qr2.A0L;
                    c78453ki2 = c78453ki;
                    c44751xt2.A04(c78453ki2.AxD(), str, c2qr2.A0Q);
                }
                C273418w.A07(c2qr2.A05).A06(new Runnable() { // from class: X.3Z3
                    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onActiveNowHorizontalTileItemClicked$1$onSuccess$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2QR c2qr3 = c2qr2;
                        ThreadKey threadKey2 = threadKey;
                        C78453ki c78453ki3 = c78453ki2;
                        C2QR.A09(c2qr3, threadKey2, c78453ki3);
                        C81393qD c81393qD = (C81393qD) C273418w.A0D(c2qr3.A07);
                        long j = c78453ki3.AxD().A04;
                        RankingLoggingItem rankingLoggingItem = c78453ki3.A02;
                        String str2 = rankingLoggingItem != null ? rankingLoggingItem.A03 : null;
                        FbUserSession fbUserSession2 = c2qr3.A03;
                        C24750yX.A0G(fbUserSession2, 2);
                        if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                            C81393qD.A02(fbUserSession2, c81393qD, "inbox", "an", str2, 4, -1, 3, j);
                        }
                    }
                });
            }
        }, A03(c78453ki));
    }

    @Override // p000X.InterfaceC881948z
    public boolean Bnm(View view, C78453ki c78453ki, Function0 function0) {
        User userA04;
        C3BJ c3bj = (C3BJ) C273418w.A0D(this.A08);
        C0X0 c0x0 = this.A01;
        Context context = this.A00;
        FbUserSession fbUserSession = this.A03;
        C24750yX.A0G(c0x0, 0);
        C18O.A1M(context, 1, fbUserSession);
        MontageBucketPreview montageBucketPreview = c78453ki.A06;
        if (montageBucketPreview == null || c78453ki.A03() != null) {
            userA04 = c78453ki.A04();
        } else {
            C48332Ba c48332Ba = (C48332Ba) C1C7.A01(null, c3bj.A00.A00.A00, fbUserSession, 65744);
            User userA042 = c78453ki.A04();
            userA04 = c48332Ba.A00(userA042 != null ? userA042.A0n : null);
        }
        if (userA04 == null) {
            return false;
        }
        G7Y g7y = (G7Y) C28231Dh.A01(context, 99564);
        C273418w.A0G(c3bj.A01);
        C34662GdG c34662GdGA00 = C34244GEn.A00(context, c0x0, null);
        C2w4 c2w4 = c78453ki.A09 ? C2w4.ACTIVE_NOW : c78453ki.A0A ? C2w4.RECENTLY_ACTIVE : C2w4.NONE;
        String str = userA04.A17;
        C24750yX.A0C(str);
        Integer numValueOf = Integer.valueOf(c78453ki.AxD().A00);
        String strA00 = ECE.A00(168);
        g7y.A01(c2w4, numValueOf, str, strA00);
        C34662GdG.A00(view, c2w4, fbUserSession, c34662GdGA00, c78453ki, montageBucketPreview, null, null, (MigColorScheme) C273418w.A0D(c3bj.A02), c78453ki.A03(), userA04, strA00, function0, c78453ki.AxD().A00);
        return true;
    }

    @Override // p000X.InterfaceC881948z
    public void C75(EnumC56827SXp enumC56827SXp, C78453ki c78453ki) throws NumberFormatException {
        A06(enumC56827SXp, EnumC81683qh.NOTE_UPDATE_NOTIFICATION, c78453ki);
    }

    @Override // p000X.InterfaceC881948z
    public void C76(C78453ki c78453ki) throws NumberFormatException {
        A06(null, EnumC81683qh.AN_TRAY, c78453ki);
    }

    @Override // p000X.InterfaceC881948z
    public boolean CEa(View view, C78063jw c78063jw, Function0 function0) {
        C24750yX.A0G(c78063jw, 0);
        C3BJ c3bj = (C3BJ) C273418w.A0D(this.A08);
        C0X0 c0x0 = this.A01;
        Context context = this.A00;
        FbUserSession fbUserSession = this.A03;
        C24750yX.A0G(c0x0, 0);
        C18O.A1M(context, 1, fbUserSession);
        User userA00 = ((C48332Ba) C1C7.A01(null, c3bj.A00.A00.A00, fbUserSession, 65744)).A00(C18N.A0a(((FbUserSessionImpl) fbUserSession).A00));
        if (userA00 == null) {
            return false;
        }
        C273418w.A0G(c3bj.A01);
        C34662GdG.A00(view, C2w4.NONE, fbUserSession, C34244GEn.A00(context, c0x0, null), c78063jw, null, null, null, (MigColorScheme) C273418w.A0D(c3bj.A02), null, userA00, "memories_an_tray_long_click", function0, -1);
        return true;
    }

    @Override // p000X.InterfaceC881948z
    public void CHp(C78483kl c78483kl) {
        C24750yX.A0G(c78483kl, 0);
        if (this.A04.Baj()) {
            C273418w.A07(this.A05).A06(new RunnableC28728Dfp(this, c78483kl));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fd, code lost:
    
        if (r9.equals("") == false) goto L46;
     */
    @Override // p000X.InterfaceC881948z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CWQ(EnumC56827SXp enumC56827SXp, C35801gd c35801gd) throws Resources.NotFoundException, NumberFormatException {
        Note note;
        Resources resources;
        int i;
        LinkedHashMap linkedHashMapA04 = C05A.A04(this.A0Q);
        linkedHashMapA04.put("item_type", "25");
        this.A0L.A04(c35801gd.AxD(), "note_self", linkedHashMapA04);
        ((G9T) AbstractC29061Hl.A06(this.A03, 99911)).A01(c35801gd.AxD());
        A08(this);
        FbUserSession fbUserSession = this.A03;
        if (C35791gc.A04(fbUserSession)) {
            C81433qH c81433qH = (C81433qH) AbstractC29061Hl.A06(fbUserSession, 83211);
            InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
            NoteWithUserInfo noteWithUserInfo = c35801gd.A02;
            if (noteWithUserInfo == null || (note = noteWithUserInfo.A00) == null || note.A04 <= interfaceC17960lNA0P.now()) {
                EnumC81683qh enumC81683qh = EnumC81683qh.AN_TRAY;
                C81433qH.A03(enumC81683qh, null, c81433qH, null, 0, true, true);
                NotesCreationFragment.A0f.A00(null, EnumC131656Hr.A0D, enumC81683qh, this.A04, null, false);
                return;
            }
            A08(this);
            FbUserSession fbUserSession2 = this.A03;
            if (!C35791gc.A04(fbUserSession2)) {
                A07(enumC56827SXp, this, c35801gd, c81433qH, null);
                return;
            }
            Note noteB2P = ((EB7) AbstractC29061Hl.A06(fbUserSession2, 65623)).B2P(AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession2).A02));
            String str = noteB2P != null ? noteB2P.A0I : null;
            String string = "";
            if (str == null) {
                str = "";
            }
            int iHashCode = str.hashCode();
            if (iHashCode == -1893556599) {
                if (str.equals("Public")) {
                    resources = this.A00.getResources();
                    i = 2132029279;
                    string = resources.getString(i);
                    C24750yX.A0C(string);
                }
                AbstractC42681u7.A02(null, new C0141xa74357aa(CoroutineExceptionHandler.Key), new C29050DmC(c35801gd, c81433qH, enumC56827SXp, this, str, null, 6), LifecycleOwnerKt.getLifecycleScope(this.A02), 2);
                return;
            }
            if (iHashCode == -502807437) {
                if (str.equals("Contacts")) {
                    resources = this.A00.getResources();
                    i = 2132029266;
                    string = resources.getString(i);
                    C24750yX.A0C(string);
                }
                AbstractC42681u7.A02(null, new C0141xa74357aa(CoroutineExceptionHandler.Key), new C29050DmC(c35801gd, c81433qH, enumC56827SXp, this, str, null, 6), LifecycleOwnerKt.getLifecycleScope(this.A02), 2);
                return;
            }
            if (iHashCode != 0) {
                if (iHashCode != 635054813) {
                    if (iHashCode == 1064558965 && str.equals("Friends")) {
                        resources = this.A00.getResources();
                        i = 2132029273;
                        string = resources.getString(i);
                        C24750yX.A0C(string);
                    }
                } else if (str.equals(ECE.A00(110))) {
                    resources = this.A00.getResources();
                    i = 2132029277;
                    string = resources.getString(i);
                    C24750yX.A0C(string);
                }
            }
            AbstractC42681u7.A02(null, new C0141xa74357aa(CoroutineExceptionHandler.Key), new C29050DmC(c35801gd, c81433qH, enumC56827SXp, this, str, null, 6), LifecycleOwnerKt.getLifecycleScope(this.A02), 2);
            return;
            A07(enumC56827SXp, this, c35801gd, c81433qH, string);
        }
    }

    @Override // p000X.InterfaceC881948z
    public void CWR(C35801gd c35801gd) throws NumberFormatException {
        LinkedHashMap linkedHashMapA04 = C05A.A04(this.A0Q);
        linkedHashMapA04.put("item_type", "39");
        this.A0L.A04(c35801gd.AxD(), "create_story", linkedHashMapA04);
        ((G9T) AbstractC29061Hl.A06(this.A03, 99911)).A01(c35801gd.AxD());
        Context context = this.A00;
        C6HV c6hv = C6HV.A0G;
        String strA00 = AbstractC93724aA.A00(1379);
        ((AbstractC186918qp) C273418w.A0D(this.A0A)).A03(true, true);
        C273418w.A0G(this.A0C);
        ((C27499CwC) C272118f.A01(81958)).A00(context, this.A03, AbstractC147896v0.A02(context, (C81463qK) C273418w.A0D(this.A0B), C34301GHf.A00(c6hv), c6hv), NavigationTrigger.A03(strA00));
    }

    @Override // p000X.InterfaceC881948z
    public boolean CWS() {
        if (AbstractC272018e.A05(66263) != TriState.YES) {
            return false;
        }
        Context context = this.A00;
        return AbstractC10200Or.A09(context, C18N.A0E(context, MessengerInternalPresenceDebugActivity.class));
    }

    @Override // p000X.InterfaceC881948z
    public void Cc7(C78073jx c78073jx) {
        if (this.A04.Baj()) {
            UnreadReelsViewerModel unreadReelsViewerModel = c78073jx.A00;
            C24750yX.A0G(unreadReelsViewerModel, 0);
            final B4X b4x = new B4X();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("unread_reels_viewer_model", new OpaqueParcelable(unreadReelsViewerModel));
            b4x.setArguments(bundleA0G);
            C273418w.A07(this.A05).A06(new Runnable() { // from class: X.3Xz
                public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onUnreadReelsTileItemClicked$1";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A04.DA6(b4x, C0RG.A0j, AbstractC22351AkC.A00(423));
                }
            });
        }
    }
}
