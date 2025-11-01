package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.threadview.calllauncher.transportagnostic.impl.RtcCallHelperImpl$startOrJoinMultiwayGroupCall$1;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.5um */
/* loaded from: classes4.dex */
public final class C125125um {
    public final C273418w A00 = C273518x.A00(131187);
    public final C273418w A05 = C273518x.A00(65718);
    public final C273418w A01 = C273318u.A00(68454);
    public final C273418w A02 = C273318u.A00(100203);
    public final C273418w A06 = C273318u.A00(131336);
    public final C273418w A07 = C273318u.A00(81977);
    public final C273418w A08 = C273318u.A00(83143);
    public final C273418w A04 = C273518x.A00(16644);
    public final C273418w A03 = C273318u.A00(68401);
    public final C273418w A09 = C273518x.A00(16398);

    public static final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, String str, String str2, long j, boolean z) {
        C78343kV.A03.A05("RtcCallHelperImpl", "Starting MESSENGER_THREAD call using Call Context from: %s", str);
        ((C186958qt) AbstractC29061Hl.A06(fbUserSession, 66841)).A0B(threadKey, z);
        ((AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124)).A0F(context, fbUserSession, new C1920293f(threadKey, immutableList, String.valueOf(j), str, str2, C92K.A00(str), null, C18O.A0e(), z, true, true));
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
        C5TV c5tv = (C5TV) AbstractC29061Hl.A06(fbUserSessionA0K, 49281);
        if (c5tv.A0P() && c41321rL.A0G(fbUserSessionA0K)) {
            c5tv.A04();
        }
    }

    public static final void A01(String str, String str2) {
        AbstractC272018e.A05(68463);
        C201419hA c201419hAA01 = C210099zF.A00().A01(AbstractC165597oP.A00(56));
        c201419hAA01.A01("location", "RtcCallHelperImpl");
        c201419hAA01.A01(str, str2);
        c201419hAA01.A00();
    }

    public String A02(FbUserSession fbUserSession, ThreadKey threadKey, String str, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 4);
        A20 a20 = (A20) C273418w.A0D(this.A02);
        if (z) {
            return a20.A02(fbUserSession, threadKey, z2, str != null);
        }
        return a20.A01(fbUserSession, threadKey, z2, str != null);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, Long l, String str, String str2, String str3, boolean z, boolean z2) {
        String str4;
        String str5;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1J(threadKey, immutableList);
        C18O.A1Q(str2, 7, context);
        ((C209379xT) C273418w.A0D(this.A05)).A01(str2, z2, AnonymousClass001.A1S(str));
        if (l == null) {
            str4 = "thread_id_invalid";
            str5 = StrictModeDI.empty;
        } else {
            if (!immutableList.isEmpty()) {
                if (str == null || str.length() == 0) {
                    if (z) {
                        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A03)).A04(context);
                        c23061AwOA04.A0P(context.getResources().getString(z2 ? 2132019649 : 2132019646));
                        c23061AwOA04.A0J(context.getResources().getString(z2 ? 2132019648 : 2132019645));
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A0E(new DialogInterface.OnClickListener() { // from class: X.7bI
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                            }
                        }, context.getResources().getString(2132019644));
                        c23061AwOA04.A0G(new A6n(context, fbUserSession, threadKey, this, immutableList, l, str2, str3, z2), context.getResources().getString(2132019643));
                        c23061AwOA04.A03();
                        return;
                    }
                    if (str != null) {
                        if (str.length() != 0) {
                            C78343kV.A03.A05("RtcCallHelperImpl", "Joining group call using serverInfoData from: %s", str2);
                            ((AnonymousClass463) C1C7.A05(fbUserSession, 66124)).A0H(context, fbUserSession, threadKey, immutableList, l.toString(), str, str2, str3, z2);
                            return;
                        }
                    }
                }
                A00(context, fbUserSession, threadKey, immutableList, str2, str3, l.longValue(), z2);
                return;
            }
            str4 = "participant_ids_invalid";
            str5 = LigerHttpResponseHandler.DEFAULT_REASON;
        }
        A01(str4, str5);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, String str, boolean z, boolean z2) {
        boolean z3;
        String strA02 = str;
        C18P.A1I(fbUserSession, threadKey);
        C24750yX.A0G(immutableList, 3);
        if (ThreadKey.A0h(threadKey)) {
            if (context == null) {
                A01("context_invalid", StrictModeDI.empty);
                return;
            }
            if (!AbstractC31971Xk.A00(context)) {
                z3 = AbstractC40721qH.A00(context);
            }
            if (str == null) {
                strA02 = A02(fbUserSession, threadKey, null, z2, z3);
            }
            ListenableFuture listenableFutureA00 = ((G6t) C273418w.A0D(this.A07)).A00(fbUserSession, threadKey);
            C03G c03g = new C03G();
            c03g.element = AbstractC42681u7.A02(null, null, new RtcCallHelperImpl$startOrJoinMultiwayGroupCall$1(context, fbUserSession, threadKey, this, null, immutableList, listenableFutureA00, strA02, null, null, c03g, z, z2, z3), AbstractC43061un.A01(AbstractC43031uk.A01()), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str, long j, boolean z) {
        boolean z2;
        boolean z3;
        String str2;
        String strA02 = str;
        C24750yX.A0G(fbUserSession, 1);
        if (threadKey == null) {
            str2 = "thread_key_invalid";
        } else {
            if (context != null) {
                if (ThreadKey.A0r(threadKey)) {
                    z2 = true;
                } else if (ThreadKey.A0W(threadKey)) {
                    C273418w.A0G(this.A06);
                    if (!C2W8.A01()) {
                        if (ThreadKey.A0V(threadKey)) {
                            C273418w.A0G(this.A06);
                            if (!C2W8.A00()) {
                                z2 = false;
                                if (ThreadKey.A0X(threadKey)) {
                                }
                            }
                        }
                    }
                }
                if (!z2) {
                    C78343kV.A03.A09("RtcCallHelperImpl", "startDirectCall: Skipping call. Rtc calling is not enabled", new Object[0]);
                    return;
                }
                ((C40371pX) C273418w.A0D(this.A00)).A00(AbstractC10760Rg.A0Z("Click on ", z ? "video call button" : "voip call button"), C0RG.A15);
                if (j <= 0) {
                    A01("peer_id_invalid", String.valueOf(j));
                    return;
                }
                AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A02(null, fbUserSession, 66124);
                if (!AbstractC31971Xk.A00(context)) {
                    z3 = AbstractC40721qH.A00(context);
                }
                if (str == null) {
                    strA02 = A02(fbUserSession, threadKey, null, z, z3);
                }
                anonymousClass463.A0F(context, fbUserSession, new C9UY(threadKey, null, C18O.A0e(), strA02, null, AbstractC165597oP.A00(226), null, j, z, true, false, false));
                ((C1Z9) C273418w.A0D(this.A04)).A09();
                C273418w.A0G(this.A01);
                C8BB.A00(fbUserSession, null, threadKey.A02, false, z);
                C5TV c5tv = (C5TV) C1C7.A02(null, fbUserSession, 49281);
                FbUserSession fbUserSessionA0K = C18P.A0K();
                C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
                if (c5tv.A0P() && c41321rL.A0G(fbUserSessionA0K)) {
                    c5tv.A04();
                    return;
                }
                return;
            }
            str2 = "context_invalid";
        }
        A01(str2, StrictModeDI.empty);
    }
}
