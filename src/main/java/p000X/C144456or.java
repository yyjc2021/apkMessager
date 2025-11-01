package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.ondevicenudity.banners.bottomsheet.ODNCBottomSheetFragment;
import com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.userconsent.view.ScamDetectionUpsellNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.p119ui.bottomsheet.SafetyInterventionBottomSheetFragment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.6or */
/* loaded from: classes4.dex */
public final class C144456or implements C2YB {
    public boolean A00;
    public final Fragment A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final C273418w A04 = C273318u.A00(132719);
    public final ThreadKey A05;
    public final InterfaceC22212Ahp A06;

    public C144456or(Fragment fragment, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22212Ahp interfaceC22212Ahp) {
        this.A06 = interfaceC22212Ahp;
        this.A05 = threadKey;
        this.A03 = fbUserSession;
        this.A01 = fragment;
        this.A02 = c0x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0216  */
    @Override // p000X.C2YB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C0X0 c0x0;
        ImmutableList immutableList;
        Object next;
        String str;
        SafetyInterventionBottomSheetFragment safetyInterventionBottomSheetFragment;
        Capabilities capabilities;
        AbstractC159287dO abstractC159287dO = (AbstractC159287dO) obj;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, abstractC159287dO);
        if (AnonymousClass001.A1P(abstractC159287dO.A01.A00, 2) && (c0x0 = this.A02) != null) {
            Fragment fragment = this.A01;
            if (fragment.isVisible() && !this.A00) {
                C34396GPh c34396GPh = (C34396GPh) AbstractC272018e.A05(101188);
                C142566lf c142566lf = abstractC159287dO.A01;
                InterfaceC22212Ahp interfaceC22212Ahp = this.A06;
                int i = c142566lf.A01;
                if (i == 12 || i == 13) {
                    C24750yX.A0G(c0x0, 2);
                    if (c0x0.A0a("ODNCBottomSheetFragment") != null || c0x0.A0a("SafetyInterventionBottomSheet") != null) {
                        ThreadKey threadKey = this.A05;
                        C29046Dm8 c29046Dm8 = new C29046Dm8(c41681s6, this, null, 20);
                        C0AR c0ar = C0AR.A00;
                        ThreadSummary threadSummary = (ThreadSummary) AbstractC102924rJ.A00(c0ar, c29046Dm8);
                        C272118f.A01(68360);
                        FbUserSession fbUserSession = this.A03;
                        if (C18N.A1X(C1CO.A03(), 72343368277305236L)) {
                            C273418w.A0G(this.A04);
                            if (threadSummary != null && (capabilities = threadSummary.A13) != null && capabilities.A00(285) == zA0Q) {
                            }
                            C272118f.A01(68360);
                            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36324642956400418L)) {
                                str = null;
                            } else {
                                Context contextA00 = C41681s6.A00(c41681s6);
                                str = (String) AbstractC102924rJ.A00(c0ar, new C29049DmB(contextA00, AbstractC272018e.A07(contextA00, 66215), fbUserSession, threadKey, null, 21));
                            }
                            Context contextA002 = C41681s6.A00(c41681s6);
                            C24750yX.A0G(c0x0, 6);
                            if (c0x0.A0a("SafetyInterventionBottomSheet") == null) {
                                C273418w.A0G(c34396GPh.A03);
                                if (threadKey.A1B() && (C24750yX.areEqual(str, AbstractC47202MeB.A00(C0RG.A01)) || C24750yX.areEqual(str, AbstractC47202MeB.A00(C0RG.A00)))) {
                                    C272118f.A01(68360);
                                    if (C118595iC.A00(fbUserSession)) {
                                        ((C5Rw) AbstractC272018e.A07(contextA002, 99300)).A02(threadKey).A03(new GkA(contextA002, fragment, c0x0, fbUserSession, threadKey, interfaceC22212Ahp, c34396GPh, c142566lf, str));
                                        this.A00 = zA0Q;
                                        Fragment fragmentA0a = c0x0.A0a("SafetyInterventionBottomSheet");
                                        if (fragmentA0a != null && (fragmentA0a instanceof SafetyInterventionBottomSheetFragment) && (safetyInterventionBottomSheetFragment = (SafetyInterventionBottomSheetFragment) fragmentA0a) != null) {
                                            return safetyInterventionBottomSheetFragment.A1c(c41681s6);
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                        String str2 = c142566lf.A0U;
                        Integer num = C0RG.A0u;
                        if (AbstractC93744aC.A1V(num, str2)) {
                            C168547uP c168547uP = (C168547uP) C273418w.A0D(this.A04);
                            Integer numA01 = c168547uP.A01(fbUserSession);
                            Integer num2 = C0RG.A0C;
                            if (numA01 == num2 && c168547uP.A03(fbUserSession, threadKey, zA0Q)) {
                                Context contextA003 = C41681s6.A00(c41681s6);
                                C24750yX.A0G(c0x0, 5);
                                if (c0x0.A0a("SafetyInterventionBottomSheet") == null) {
                                    CHG chg = MigBottomSheetDialogFragment.A00;
                                    String strValueOf = String.valueOf(c142566lf.A01());
                                    String strValueOf2 = String.valueOf(c142566lf.A0B);
                                    String str3 = c142566lf.A0I;
                                    C24750yX.A0C(str3);
                                    A7j a7j = new A7j(c142566lf, interfaceC22212Ahp, 11);
                                    String str4 = c142566lf.A0K;
                                    C24750yX.A0C(str4);
                                    A7s a7s = new A7s(zA0Q ? 1 : 0, contextA003, fbUserSession, threadKey);
                                    A7j a7j2 = new A7j(c142566lf, interfaceC22212Ahp, 12);
                                    BTI bti = new BTI(FQ3.A04, num2);
                                    String string = contextA003.getString(2132029543);
                                    Integer num3 = C0RG.A01;
                                    String strA00 = AbstractC47202MeB.A00(num);
                                    Integer num4 = C0RG.A00;
                                    AbstractC33492FqV.A00(a7j, a7s, a7j2, c0x0, bti, null, num4, num4, num3, strValueOf, strValueOf2, str3, str4, null, null, string, strA00, zA0Q, false);
                                }
                            }
                        }
                        if (AbstractC93744aC.A1V(num, str2)) {
                            C168547uP c168547uP2 = (C168547uP) C273418w.A0D(this.A04);
                            if (c168547uP2.A01(fbUserSession) == C0RG.A01 && c168547uP2.A03(fbUserSession, threadKey, zA0Q)) {
                                UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A00);
                                if (threadSummary == null || (immutableList = threadSummary.A1B) == null) {
                                    String str5 = "";
                                    C24750yX.A0G(str5, zA0Q ? 1 : 0);
                                    ScamDetectionUpsellNuxFragment scamDetectionUpsellNuxFragment = new ScamDetectionUpsellNuxFragment();
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putParcelable("thread_key", threadKey);
                                    bundleA0G.putString("other_user_id", str5);
                                    scamDetectionUpsellNuxFragment.setArguments(bundleA0G);
                                    scamDetectionUpsellNuxFragment.A0x(c0x0, "ScamDetectionNux");
                                } else {
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                                    Iterator<E> it = immutableList.iterator();
                                    while (it.hasNext()) {
                                        arrayListA1R.add(AbstractC93734aB.A0j(it).A05.A0G);
                                    }
                                    Iterator it2 = arrayListA1R.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it2.next();
                                        if (!next.equals(userKeyA0a)) {
                                            break;
                                        }
                                    }
                                    UserKey userKey = (UserKey) next;
                                    if (userKey == null || (str5 = userKey.f3830id) == null) {
                                    }
                                    C24750yX.A0G(str5, zA0Q ? 1 : 0);
                                    ScamDetectionUpsellNuxFragment scamDetectionUpsellNuxFragment2 = new ScamDetectionUpsellNuxFragment();
                                    Bundle bundleA0G2 = C18N.A0G();
                                    bundleA0G2.putParcelable("thread_key", threadKey);
                                    bundleA0G2.putString("other_user_id", str5);
                                    scamDetectionUpsellNuxFragment2.setArguments(bundleA0G2);
                                    scamDetectionUpsellNuxFragment2.A0x(c0x0, "ScamDetectionNux");
                                }
                            }
                        }
                        C272118f.A01(68360);
                        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36324642956400418L)) {
                        }
                        Context contextA0022 = C41681s6.A00(c41681s6);
                        C24750yX.A0G(c0x0, 6);
                        if (c0x0.A0a("SafetyInterventionBottomSheet") == null) {
                        }
                        return null;
                    }
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    if (C0A8.A01(c0x0)) {
                        ODNCBottomSheetFragment oDNCBottomSheetFragment = new ODNCBottomSheetFragment();
                        oDNCBottomSheetFragment.A01 = c142566lf;
                        oDNCBottomSheetFragment.A00 = interfaceC22212Ahp;
                        oDNCBottomSheetFragment.A0x(c0x0, "ODNCBottomSheetFragment");
                        InterfaceC162937jd interfaceC162937jd = c142566lf.A08;
                        if (interfaceC162937jd != null) {
                            interfaceC162937jd.Ca2();
                        }
                    }
                }
                this.A00 = zA0Q;
                return null;
            }
        }
        return null;
    }
}
