package com.facebook.messaging.groups.threadactions;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.dialogs.NonDismissingAlertDialogFragment;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33110Fk6;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C2MG;
import p000X.C30625EYk;
import p000X.C32145Ezl;
import p000X.C32843FdA;
import p000X.C35516Gtf;
import p000X.C35517Gtg;
import p000X.C463822g;
import p000X.C93814aK;
import p000X.ECF;
import p000X.FVm;
import p000X.GDQ;
import p000X.HO2;
import p000X.HPT;
import p000X.HQ1;
import p000X.LL8;
import p000X.OL2;

/* loaded from: classes7.dex */
public final class AdminActionDialogFragment extends NonDismissingAlertDialogFragment {
    public long A00;
    public FbUserSession A01;
    public C0M4 A02;
    public HQ1 A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public HO2 A06;
    public UserKey A07;
    public String A08;
    public String A09;
    public C93814aK A0A;
    public LL8 A0B;
    public final OL2 A0J = new OL2(5);
    public final C273418w A0C = C273318u.A02(this, 100155);
    public final C273418w A0D = C27791Ba.A01(this, 49309);
    public final C273418w A0H = C273318u.A00(477);
    public final C273418w A0G = C273318u.A02(this, 100156);
    public final C273418w A0I = C273318u.A00(65538);
    public final C273418w A0E = C273318u.A00(99931);
    public final C273418w A0F = ECF.A0b();

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (r4.equals("remove_member") != false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(AdminActionDialogFragment adminActionDialogFragment) {
        ThreadKey threadKey;
        HPT c35516Gtf;
        C463822g c463822g;
        Long lValueOf;
        Long lValueOf2;
        C2MG c2mg;
        if (adminActionDialogFragment.A0B == null) {
            ThreadKey threadKey2 = adminActionDialogFragment.A04;
            if (threadKey2 == null || !threadKey2.A11()) {
                if (adminActionDialogFragment.A01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (C18N.A1X(C1CO.A08(), 36326232094366722L)) {
                    String str = adminActionDialogFragment.A09;
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iHashCode = str.hashCode();
                    if (iHashCode != 1161540277) {
                        if (iHashCode != 1358248696) {
                            if (iHashCode == 1888614090 && str.equals("remove_admins_from_group")) {
                                C0M4 c0m4 = adminActionDialogFragment.A02;
                                if (c0m4 != null) {
                                    FVm fVm = (FVm) c0m4.get();
                                    threadKey = adminActionDialogFragment.A04;
                                    if (threadKey == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    UserKey userKey = adminActionDialogFragment.A07;
                                    if (userKey == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    long jA09 = AbstractC93734aB.A09(userKey.f3830id);
                                    long j = adminActionDialogFragment.A00;
                                    c35516Gtf = new C35517Gtg(adminActionDialogFragment);
                                    c463822g = (C463822g) C273418w.A0D(fVm.A01);
                                    lValueOf = Long.valueOf(jA09);
                                    lValueOf2 = Long.valueOf(j);
                                    c2mg = C2MG.A04;
                                    c463822g.A07(threadKey, c2mg, c35516Gtf, lValueOf, lValueOf2);
                                    adminActionDialogFragment.A10();
                                    return;
                                }
                                C24750yX.A0O("threadMutationService");
                                throw C0RU.createAndThrow();
                            }
                        } else if (str.equals("add_admins_to_group")) {
                            C0M4 c0m42 = adminActionDialogFragment.A02;
                            if (c0m42 != null) {
                                FVm fVm2 = (FVm) c0m42.get();
                                threadKey = adminActionDialogFragment.A04;
                                if (threadKey == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                UserKey userKey2 = adminActionDialogFragment.A07;
                                if (userKey2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                long jA092 = AbstractC93734aB.A09(userKey2.f3830id);
                                long j2 = adminActionDialogFragment.A00;
                                c35516Gtf = new C35516Gtf(adminActionDialogFragment);
                                c463822g = (C463822g) C273418w.A0D(fVm2.A01);
                                lValueOf = Long.valueOf(jA092);
                                lValueOf2 = Long.valueOf(j2);
                                c2mg = C2MG.A05;
                                c463822g.A07(threadKey, c2mg, c35516Gtf, lValueOf, lValueOf2);
                                adminActionDialogFragment.A10();
                                return;
                            }
                            C24750yX.A0O("threadMutationService");
                            throw C0RU.createAndThrow();
                        }
                    }
                    throw AnonymousClass001.A0q("AdminActionDialogFragment only supports add / remove admin and remove member for ACT threads");
                }
            }
            ThreadSummary threadSummary = adminActionDialogFragment.A05;
            String str2 = adminActionDialogFragment.A09;
            if ((str2 == null || str2.equals("remove_member")) && threadSummary != null) {
                ThreadKey threadKey3 = threadSummary.A0i;
                if (ThreadKey.A0a(threadKey3)) {
                    C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                    ThreadKey threadKey4 = threadSummary.A0g;
                    if (threadKey4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, C18O.A0g(threadKey4), null, AbstractC22353AkE.A0x(threadKey3), null, "channel_leave", "messenger", null, null, null, null));
                }
            }
            HQ1 hq1 = adminActionDialogFragment.A03;
            if (hq1 != null) {
                hq1.BxL();
            }
            C0X0 c0x0 = adminActionDialogFragment.mFragmentManager;
            if (c0x0 == null || !C0A8.A01(c0x0)) {
                return;
            }
            String str3 = adminActionDialogFragment.A09;
            if (str3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (adminActionDialogFragment.A07 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (adminActionDialogFragment.A04 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            adminActionDialogFragment.A0B = AbstractC33110Fk6.A00(c0x0, str3);
            C32843FdA c32843FdA = (C32843FdA) C273418w.A0D(adminActionDialogFragment.A0G);
            String str4 = adminActionDialogFragment.A09;
            if (str4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ThreadKey threadKey5 = adminActionDialogFragment.A04;
            if (threadKey5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            UserKey userKey3 = adminActionDialogFragment.A07;
            if (userKey3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Bundle bundleA00 = c32843FdA.A00(threadKey5, userKey3, str4);
            LL8 ll8 = adminActionDialogFragment.A0B;
            C24750yX.A0F(ll8);
            ll8.A00 = new C30625EYk(bundleA00, adminActionDialogFragment, 0);
            GDQ gdq = (GDQ) AbstractC165617oR.A0l(adminActionDialogFragment, 82473);
            LL8 ll82 = adminActionDialogFragment.A0B;
            C24750yX.A0F(ll82);
            ll82.A1S(gdq.A03(adminActionDialogFragment.getContext(), adminActionDialogFragment.A08));
            LL8 ll83 = adminActionDialogFragment.A0B;
            C24750yX.A0F(ll83);
            FbUserSession fbUserSession = adminActionDialogFragment.A01;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str5 = adminActionDialogFragment.A09;
            C24750yX.A0F(str5);
            ll83.A1R(bundleA00, fbUserSession, str5);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1926995773);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A01 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-348169792, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A02 = AbstractC29061Hl.A02(fbUserSessionA0L, 98357);
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0I)).A00(getContext());
        this.A0A = c93814aKA00;
        c93814aKA00.A02();
        C0DX.A08(910732242, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-754868681);
        super.onDestroyView();
        C93814aK c93814aK = this.A0A;
        if (c93814aK != null) {
            c93814aK.A05(-1);
        }
        ThreadKey threadKey = this.A04;
        if (threadKey != null && threadKey.A11()) {
            C32145Ezl c32145Ezl = (C32145Ezl) C273418w.A0D(this.A0E);
            c32145Ezl.A03(AbstractC93744aC.A0O(c32145Ezl.A00), CancelReason.USER_CANCELLED);
        }
        C0DX.A08(1664554141, iA02);
    }
}
