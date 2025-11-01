package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.dma.messagerequestnux.DMAMessageRequestNuxFragment;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class DLx implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f1245$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DLx(int i, Object obj, Object obj2, Object obj3) {
        this.f1245$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) throws NumberFormatException {
        String str;
        Object objA0j;
        Capabilities capabilities;
        String str2;
        ThreadSummary threadSummary2 = threadSummary;
        switch (this.f1245$t) {
            case 0:
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary2.A0i;
                    if (threadKey.A12()) {
                        UserKey userKeyA00 = C5T5.A00(threadSummary2, C18N.A0a(((FbUserSessionImpl) ((C28427DaK) this.A02).A01).A00));
                        objA0j = userKeyA00 != null ? userKeyA00.f3830id : null;
                    } else {
                        objA0j = AbstractC165617oR.A0j(threadKey);
                    }
                    C28051Cd c28051CdA0K = C18O.A0K(C1DM.A1O, String.valueOf(objA0j));
                    C0M4 c0m4 = ((C273418w) this.A00).A00;
                    long jAxM = C18N.A0R(c0m4).AxM(c28051CdA0K, 0L);
                    if (jAxM <= 0) {
                        ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
                        C4GG c4ggA0e = C18N.A0e(threadSummary2.A1B);
                        while (c4ggA0e.hasNext()) {
                            ParticipantInfo participantInfo = ((ThreadParticipant) C18N.A0o(c4ggA0e)).A05;
                            if (participantInfo.A0O) {
                                String str3 = threadSummary2.A1r;
                                UserKey userKey = participantInfo.A0G;
                                C24750yX.A0B(userKey);
                                if (!C24750yX.areEqual(str3, userKey.f3830id) && (str2 = participantInfo.A0A.A00) != null) {
                                    arrayListA0t.add(str2);
                                }
                            }
                        }
                        C0X0 c0x0 = (C0X0) this.A01;
                        if (c0x0 == null || (capabilities = threadSummary2.A13) == null || !capabilities.A00(21) || arrayListA0t.isEmpty()) {
                            return;
                        }
                        DMAMessageRequestNuxFragment dMAMessageRequestNuxFragment = new DMAMessageRequestNuxFragment();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putStringArrayList("msplit_participant_names", arrayListA0t);
                        dMAMessageRequestNuxFragment.setArguments(bundleA0G);
                        dMAMessageRequestNuxFragment.A0x(c0x0, "DMAMessageRequestNuxFragment");
                        C48c c48cA0U = C18P.A0U(c0m4);
                        c48cA0U.CkB(c28051CdA0K, jAxM + 1);
                        c48cA0U.commit();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                C34424GQq c34424GQq = (C34424GQq) this.A00;
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
                CHG chg = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession = immersiveProfileBottomSheetFragment.fbUserSession;
                User user = immersiveProfileBottomSheetFragment.A03;
                if (user != null) {
                    c34424GQq.A05(immersiveProfileBottomSheetFragment.getParentFragmentManager(), fbUserSession, threadSummary2, FNA.A0R, null, new C35600Gvb(immersiveProfileBottomSheetFragment, 0), null, null, (C4H4) this.A01, user, false);
                    return;
                } else {
                    str = "user";
                    break;
                }
            case 2:
                if (threadSummary == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment2 = (ImmersiveProfileBottomSheetFragment) this.A02;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                User user2 = immersiveProfileBottomSheetFragment2.A03;
                if (user2 == null) {
                    return;
                }
                str = "user";
                UserKey userKeyA0a = C18N.A0a(user2.A17);
                C34678GdW c34678GdW = (C34678GdW) this.A01;
                FbUserSession fbUserSession2 = immersiveProfileBottomSheetFragment2.fbUserSession;
                C24750yX.A0F(userKeyA0a);
                User user3 = immersiveProfileBottomSheetFragment2.A03;
                if (user3 != null) {
                    c34678GdW.A04(immersiveProfileBottomSheetFragment2.getParentFragmentManager(), fbUserSession2, (HQ1) this.A00, threadSummary2, userKeyA0a, user3.A0a.displayName);
                    return;
                }
                break;
            case 3:
                if (threadSummary == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment3 = (ImmersiveProfileBottomSheetFragment) this.A02;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                User user4 = immersiveProfileBottomSheetFragment3.A03;
                if (user4 == null) {
                    return;
                }
                str = "user";
                UserKey userKeyA0a2 = C18N.A0a(user4.A17);
                C34678GdW c34678GdW2 = (C34678GdW) this.A01;
                C24750yX.A0F(userKeyA0a2);
                User user5 = immersiveProfileBottomSheetFragment3.A03;
                if (user5 != null) {
                    c34678GdW2.A05(immersiveProfileBottomSheetFragment3.getParentFragmentManager(), (HQ1) this.A00, threadSummary2, userKeyA0a2, user5.A0a.displayName);
                    return;
                }
                break;
            case 4:
                if (threadSummary == null) {
                    threadSummary2 = (ThreadSummary) this.A02;
                }
                Object objA06 = AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 82943);
                Object obj = this.A00;
                ImmutableList immutableList = threadSummary2.A1B;
                C24750yX.A0C(immutableList);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    ParticipantInfo participantInfo2 = AbstractC93734aB.A0j(it).A05;
                    String str4 = participantInfo2.A0G.f3830id;
                    if (str4 == null) {
                        throw AnonymousClass001.A0P("userFbid must not be null");
                    }
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    c1cpA0g.A04(str4);
                    c1cpA0g.A0v = participantInfo2.A0A.A00;
                    arrayListA1R.add(new User(c1cpA0g));
                }
                ImmutableList immutableListA0d = C18N.A0d(arrayListA1R);
                String str5 = threadSummary2.A1s;
                if (Platform.stringIsNullOrEmpty(str5)) {
                    str5 = null;
                }
                AbstractC42681u7.A02(null, null, new C29050DmC(obj, EnumC28021Bz.A2T, immutableListA0d, objA06, str5, null, 9), AbstractC93754aD.A10(), 3);
                ((HPU) this.A01).CBZ();
                return;
            case 5:
                AbstractC27701D0l.A01((Context) this.A00, (View) this.A02, (FbUserSession) this.A01, threadSummary2);
                return;
            default:
                GFI.A01((Context) this.A00, (C0X0) this.A02, (FbUserSession) this.A01, threadSummary2);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
