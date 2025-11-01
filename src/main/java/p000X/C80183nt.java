package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.3nt */
/* loaded from: classes3.dex */
public final class C80183nt {
    public UserKey A00;
    public final C273418w A06 = C273318u.A00(67060);
    public final C273418w A02 = C273518x.A00(67605);
    public final C273418w A08 = C273318u.A00(67550);
    public final C273418w A01 = C273518x.A00(67365);
    public final C273418w A03 = C273318u.A00(99184);
    public final C273418w A05 = C273318u.A00(131336);
    public final C273418w A04 = C273318u.A00(98352);
    public final C273418w A07 = C273318u.A00(101073);

    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        User userA00;
        C24750yX.A0G(fbUserSession, 0);
        UserKey userKeyA0R = ThreadKey.A0R(threadKey);
        if (userKeyA0R == null || (userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(userKeyA0R)) == null) {
            return false;
        }
        return userA00.A1k;
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary, C80183nt c80183nt, boolean z) {
        c80183nt.A06.A00.get();
        return ((Boolean) AbstractC272018e.A05(z ? 66158 : 66157)).booleanValue() && threadSummary.A0i.A1C() && !c80183nt.A02(fbUserSession, threadSummary, null, z, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0247  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(FbUserSession fbUserSession, ThreadSummary threadSummary, User user, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        Capabilities capabilities;
        boolean zA00;
        boolean zEquals;
        Capabilities capabilities2;
        C2MO c2moAdv;
        C2LD c2ld;
        C24750yX.A0G(fbUserSession, 0);
        ThreadKey threadKey = threadSummary.A0i;
        boolean z7 = true;
        if (ThreadKey.A0g(threadKey)) {
            UserKey userKeyA0R = ThreadKey.A0R(threadKey);
            UserKey userKey = this.A00;
            if (userKey == null) {
                userKey = (UserKey) AbstractC272018e.A05(66272);
                this.A00 = userKey;
            }
            if (!C24750yX.areEqual(userKeyA0R, userKey)) {
                if (ThreadKey.A0m(threadKey) && threadSummary.A1B.size() == 1) {
                    Object objA0V = AbstractC12100Xa.A0V(C2P5.A06(threadSummary, -1));
                    UserKey userKey2 = this.A00;
                    if (userKey2 == null) {
                        userKey2 = (UserKey) AbstractC272018e.A05(66272);
                        this.A00 = userKey2;
                    }
                    if (!C24750yX.areEqual(objA0V, userKey2)) {
                    }
                } else if (ThreadKey.A0W(threadKey) && threadSummary.A1B.size() == 1) {
                    Object objA0V2 = AbstractC12100Xa.A0V(C2P5.A06(threadSummary, -1));
                    UserKey userKey3 = this.A00;
                    if (userKey3 == null) {
                        userKey3 = (UserKey) AbstractC272018e.A05(66272);
                        this.A00 = userKey3;
                    }
                    if (!C24750yX.areEqual(objA0V2, userKey3)) {
                    }
                } else {
                    z7 = false;
                }
            }
        }
        boolean z8 = (z2 || A00(fbUserSession, threadKey) || (!threadKey.A12() || user == null ? threadSummary.A29 || (user != null && user.A1m && user.A02() == C2MA.NOT_BLOCKED && (!((C180958fI) C273418w.A0D(this.A07)).A03() ? (c2moAdv = threadSummary.Adv()) == C2MO.A0A || c2moAdv == C2MO.A02 : !user.A0r.A00(1)) && (c2ld = user.A0g) != C2LD.A0K && c2ld != C2LD.A09) : user.A02() == C2MA.NOT_BLOCKED)) ? false : true;
        boolean z9 = threadSummary.A0l != null;
        boolean zA03 = ((C4IH) this.A02.A00.get()).A03(C5T5.A02(threadSummary));
        if (ThreadKey.A0W(threadKey)) {
            C273418w.A0G(this.A05);
            if (C2W8.A01()) {
                if (ThreadKey.A0V(threadKey)) {
                    C273418w.A0G(this.A05);
                    z4 = C2W8.A00() ? false : true;
                }
            }
        }
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By != null) {
            z5 = enumC28011By == EnumC28011By.A0E;
        }
        if (C5S5.A00(user)) {
            z6 = ((C34152G9p) C273418w.A0D(this.A04)).A00(threadSummary, user);
        }
        boolean zA04 = C2TH.A04(threadSummary);
        boolean zA032 = ((C34331dm) this.A01.A00.get()).A03(fbUserSession, 58);
        boolean z10 = true;
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324750330910585L);
        if (z3) {
            if (zAc4 && (capabilities2 = threadSummary.A13) != null) {
                if (!capabilities2.A00(z ? 24 : 25)) {
                    zA00 = capabilities2.A00(200);
                    if (zA00) {
                    }
                }
            }
            z10 = false;
        } else {
            if (zAc4 && (capabilities = threadSummary.A13) != null) {
                zA00 = capabilities.A00(z ? 24 : 25);
                if (zA00) {
                }
            }
            z10 = false;
        }
        boolean zA15 = AbstractC12100Xa.A15(AbstractC16250gj.A1H(C2LD.A01, C2LD.A02, C2LD.A03, C2LD.A04), user != null ? user.A0g : null);
        boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(66155)).booleanValue();
        if (zA032 && !z7 && !z8) {
            this.A08.A00.get();
            if (!C2P5.A0G(threadSummary) && !z9 && zBooleanValue && !zA03) {
                if (C5T5.A03(threadSummary) || (user != null && user.A0C())) {
                    if (!threadKey.A1L()) {
                        C0M4 c0m4 = this.A03.A00;
                        if (((C30403ELm) c0m4.get()).A00(fbUserSession, AbstractC92324Ti.A00)) {
                            ThreadConnectivityData threadConnectivityData = threadSummary.A0u;
                            if (C18N.A1X(C1CO.A08(), 36319746693545519L)) {
                                zEquals = C2P5.A0G(threadSummary);
                            } else {
                                if (threadConnectivityData != null) {
                                    zEquals = "UNCONNECTED".equals(threadConnectivityData.A00());
                                }
                                if (((C30403ELm) c0m4.get()).A00(fbUserSession, AbstractC92324Ti.A01)) {
                                    if (!z4 && !z5 && !z6 && !zA04 && !z10 && !zA15) {
                                        return false;
                                    }
                                }
                            }
                            if (zEquals) {
                                if (((C30403ELm) c0m4.get()).A00(fbUserSession, AbstractC92324Ti.A01)) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
