package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.banner.joinrequest.GroupJoinRequestBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.EFm */
/* loaded from: classes7.dex */
public final class C30259EFm implements MailboxCallback {

    /* renamed from: $t */
    public final int f1637$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C30259EFm(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1637$t = i;
        this.A04 = obj4;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A02 = obj5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Number number;
        Long lA0Y;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        ECV ecvA02;
        String str;
        String str2;
        int i;
        switch (this.f1637$t) {
            case 0:
                if (((C5RU) obj).A00 == 0) {
                    AbstractC22352AkD.A1R(this.A01);
                    return;
                } else {
                    AbstractC22358AkJ.A12(((C26189CXi) this.A00).A00, (Function1) this.A04, 2132023306);
                    return;
                }
            case 1:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C0BN c0bn = (C0BN) this.A00;
                if (c0bn.element) {
                    return;
                }
                c0bn.element = true;
                ((InterfaceC880948m) this.A03).ADv(null);
                if (!zA1U) {
                    ((InterfaceC36339HOo) this.A01).CCQ();
                    return;
                }
                Fh7 fh7 = (Fh7) this.A04;
                ThreadKey threadKey = (ThreadKey) this.A02;
                Object obj2 = this.A01;
                C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(fh7.A04)).A02(threadKey);
                c113085RyA02.A02 = true;
                c113085RyA02.A03(new C35073Gk5(obj2, 0));
                return;
            case 2:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) > 0) {
                    GroupJoinRequestBanner groupJoinRequestBanner = (GroupJoinRequestBanner) this.A04;
                    ThreadSummary threadSummary = (ThreadSummary) this.A02;
                    if (GroupJoinRequestBanner.A01(groupJoinRequestBanner, threadSummary)) {
                        ((LC1) this.A03).A01(GroupJoinRequestBanner.A00((Context) this.A00, groupJoinRequestBanner, threadSummary, (InterfaceC165037nE) this.A01, C18N.A04(ecsA0e)));
                        return;
                    }
                }
                ((LC1) this.A03).A00();
                return;
            case 3:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (number = (Number) mailboxNullable.value) == null || (lA0Y = AbstractC93744aC.A0Y(number)) == null) {
                    C18960nH.A0N("MsysMagicWordsRepository", "got null threadFBID for %d", C18N.A1a(((ThreadKey) this.A03).A01));
                    return;
                } else {
                    ((F80) AbstractC165617oR.A0o(this.A02)).A00(new EDN(21, this.A01, this.A00, this.A04), lA0Y.longValue());
                    return;
                }
            case 4:
                ((C22G) AbstractC165617oR.A0o(this.A02)).A00((MutableLiveData) this.A01, obj);
                C34591Gc2 c34591Gc2 = (C34591Gc2) AbstractC165617oR.A0o(this.A00);
                ThreadKey threadKey2 = (ThreadKey) this.A04;
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadKey2);
                int size = immutableListM411of.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ThreadKey threadKey3 = (ThreadKey) immutableListM411of.get(i2);
                    if (ThreadKey.A0s(threadKey3)) {
                        C34591Gc2.A00(c34591Gc2, threadKey3.A03);
                    }
                }
                ((C5QQ) AbstractC165617oR.A0o(this.A03)).A0S(threadKey2);
                return;
            case 5:
                ECS ecs = (ECS) obj;
                C209889yj.A00((FbUserSession) this.A02, (ThreadKey) this.A03, (C4H5) this.A00, String.valueOf(ecs.mResultSet.getNullableLong(0, 11)), AbstractC22357AkI.A0x(ecs, 0));
                return;
            case 6:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 == null || !C18O.A1Y(mailboxNullable2.value, false)) {
                    return;
                }
                GKX gkx = (GKX) this.A04;
                InterfaceC76223ei interfaceC76223ei = gkx.A01;
                if (interfaceC76223ei != null) {
                    ((C23K) AbstractC165617oR.A0o(this.A03)).A01(interfaceC76223ei);
                }
                Handler handler = gkx.A00;
                if (handler != null) {
                    handler.removeCallbacks((Runnable) this.A02);
                }
                C273418w.A0C(((C33931FyK) C273418w.A0D(gkx.A04)).A00).markerPoint(276892616, "loaded_from_network");
                ((AbstractC63092tJ) C273418w.A0D(gkx.A08)).A0I("rtr_sp_end");
                if (gkx.A0D) {
                    ((GLP) C273418w.A0D(gkx.A07)).A03(GKX.A0E);
                }
                C273418w.A0G(gkx.A0C);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (C18N.A1X(C1CO.A08(), 36321507630728851L)) {
                    ((GLI) C273418w.A0D(gkx.A0B)).A01(fbUserSession);
                }
                C34053G2c c34053G2c = (C34053G2c) this.A00;
                if (c34053G2c != null) {
                    C34407GPx.A00(EnumC32514FNq.FETCH_FROM_SERVER, c34053G2c.A00.A05, c34053G2c.A01, c34053G2c.A02);
                    return;
                }
                return;
            case 7:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable3, 0);
                int iA03 = C18P.A03((Number) mailboxNullable3.value);
                C82J c82j = (C82J) this.A04;
                FbUserSession fbUserSession2 = c82j.A00;
                C273418w c273418w = AbstractC53212Yw.A04;
                if (iA03 >= C18N.A08(C1CO.A0B(fbUserSession2, 0), 36601668346976130L)) {
                    C82J.A00(null, (Context) this.A00, (DialogInterface.OnClickListener) this.A01, C82J.A03(c82j) ? 2132025322 : 2132025327, C82J.A03(c82j) ? 2132025321 : 2132025326);
                    ThreadSummary threadSummary2 = (ThreadSummary) this.A03;
                    if (C2TH.A07(threadSummary2)) {
                        C82J.A02(c82j);
                        ECI.A1A(AbstractC33393Fom.A00(threadSummary2), 3);
                        return;
                    }
                    return;
                }
                ThreadSummary threadSummary3 = (ThreadSummary) this.A03;
                Object obj3 = this.A02;
                long jA07 = AbstractC93734aB.A07(C273418w.A00(c82j.A02));
                long jA00 = AbstractC33393Fom.A00(threadSummary3);
                if (!threadSummary3.A0i.A17()) {
                    ((F89) C273418w.A0D(c82j.A05)).A01(GyV.A00, new GxE(3, jA00, fbUserSession2, threadSummary3, c82j, ((GBu) C273418w.A0D(c82j.A03)).A00(fbUserSession2, C0RG.A0C)), jA00, jA07);
                    return;
                }
                if (obj3 == EnumC35341fo.A06) {
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c82j.A05);
                    GyT gyT = GyT.A00;
                    GyU gyU = GyU.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, gyU);
                    mailboxFutureImplA04.D4A(gyT);
                    if (interfaceExecutorC879147rA0P.CtE(new DTF(2, jA07, jA00, mailboxFeatureA0Z, mailboxFutureImplA04, mailboxFutureImplA06))) {
                        return;
                    }
                    mailboxFutureImplA04.cancel(false);
                    mailboxFutureImplA06.cancel(false);
                    return;
                }
                return;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                ecvA02 = ECV.A02(this, 124);
                str = "MCAMailboxMessengerSafetyInterventionPlatform";
                str2 = "EvaluateSafetyInterventionsForThread";
                i = 0;
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                ecvA02 = ECV.A02(this, 126);
                str = "MCAMailboxMessengerSafetyInterventionPlatform";
                str2 = "UpdateSafetyInterventionsForThread";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, ecvA02);
    }
}
