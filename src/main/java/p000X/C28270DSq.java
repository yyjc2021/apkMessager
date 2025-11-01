package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.DSq */
/* loaded from: classes6.dex */
public final class C28270DSq implements MailboxCallback {

    /* renamed from: $t */
    public final int f1325$t;
    public final long A00;
    public final Object A01;

    @NeverInline
    public C28270DSq(Object obj, long j, int i) {
        this.f1325$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0145  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        short s;
        switch (this.f1325$t) {
            case 0:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0) {
                    CommunityCreationStatus communityCreationStatus = (CommunityCreationStatus) AbstractC93744aC.A0h(CommunityCreationStatus.A00, ecsA0e.mResultSet.getInteger(0, 13));
                    if (communityCreationStatus == null) {
                        communityCreationStatus = CommunityCreationStatus.A03;
                    }
                    int iOrdinal = communityCreationStatus.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                D55 d55 = (D55) this.A01;
                                AbstractC22357AkI.A0G(d55.A06).A00(d55.A03, C0m.A00);
                                Integer nullableInteger = ecsA0e.mResultSet.getNullableInteger(0, 6);
                                if (nullableInteger != null) {
                                    s = nullableInteger.intValue() != 3370072 ? (short) 3 : (short) 4;
                                }
                                C273418w.A0C(((Cxj) AbstractC272018e.A05(83049)).A00).markerEnd(231282666, s);
                                break;
                            }
                        } else {
                            Long nullableLong = ecsA0e.mResultSet.getNullableLong(0, 1);
                            Long nullableLong2 = ecsA0e.mResultSet.getNullableLong(0, 3);
                            String strA0r = AbstractC22357AkI.A0r(ecsA0e, 0);
                            if (nullableLong != null) {
                                D55 d552 = (D55) this.A01;
                                C22G c22gA0G = AbstractC22357AkI.A0G(d552.A06);
                                MutableLiveData mutableLiveData = d552.A03;
                                long jLongValue = nullableLong.longValue();
                                C0l c0l = new C0l();
                                c0l.A00 = jLongValue;
                                c0l.A01 = nullableLong2;
                                c0l.A02 = strA0r;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c22gA0G.A00(mutableLiveData, c0l);
                            }
                            C273418w.A0C(((Cxj) AbstractC93744aC.A0a(83049)).A00).markerEnd(231282666, (short) 2);
                            break;
                        }
                    } else {
                        D55 d553 = (D55) this.A01;
                        C22G c22gA0G2 = AbstractC22357AkI.A0G(d553.A06);
                        MutableLiveData mutableLiveData2 = d553.A03;
                        long j = this.A00;
                        C25655C0k c25655C0k = new C25655C0k();
                        c25655C0k.A00 = j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c22gA0G2.A00(mutableLiveData2, c25655C0k);
                        break;
                    }
                }
                break;
            case 1:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                C2WD c2wd = (C2WD) this.A01;
                HashMap map = c2wd.A05;
                long j2 = this.A00;
                Long lValueOf = Long.valueOf(j2);
                Iterable iterable = (Iterable) map.remove(lValueOf);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                if (ecsA0e2 != null && C18N.A04(ecsA0e2) > 0) {
                    int iA04 = C18N.A04(ecsA0e2);
                    for (int i = 0; i < iA04; i++) {
                        hashSetA0x.add(String.valueOf(AbstractC22358AkJ.A0A(ecsA0e2, i)));
                    }
                }
                map.put(lValueOf, hashSetA0x);
                if (iterable != null) {
                    for (String str : AbstractC12100Xa.A0z(iterable, hashSetA0x)) {
                        C0M4 c0m4 = c2wd.A03.A00;
                        String str2 = ((C125295v3) c0m4.get()).A01;
                        Integer num = C0RG.A00;
                        c0m4.get();
                        C2WD.A00(c2wd, num);
                        C125295v3.A01(c2wd.A00, (C125295v3) c0m4.get(), str2, str, 0);
                    }
                }
                if (!hashSetA0x.isEmpty()) {
                    Iterator itA0z = C18N.A0z(hashSetA0x);
                    while (itA0z.hasNext()) {
                        String str3 = (String) C18N.A0o(itA0z);
                        String strValueOf = String.valueOf(j2);
                        Integer num2 = C0RG.A01;
                        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c2wd.A03);
                        C2WD.A00(c2wd, num2);
                        C125295v3.A01(c2wd.A00, (C125295v3) c0m4A0I.get(), strValueOf, str3, 1);
                    }
                    break;
                }
                break;
            case 2:
                CW8 cw8 = (CW8) this.A01;
                if (cw8.A0B && cw8.A0A) {
                    long j3 = this.A00;
                    CBE cbe = (CBE) C273418w.A0D(cw8.A03);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbe.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DT2(10, j3, new C25750CBo(interfaceExecutorC879147rARm, cbe), cbe, mailboxFutureImplA04), false);
                    C22388Ako.A04(mailboxFutureImplA04, cw8, 126);
                    break;
                }
                break;
            default:
                boolean zA1U = AnonymousClass001.A1U(obj);
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(((C25724C6v) this.A01).A09);
                long j4 = this.A00;
                if (zA1U) {
                    userFlowLoggerA0O.flowEndSuccess(j4);
                    break;
                } else {
                    userFlowLoggerA0O.flowEndFail(j4, "Failed to update typing indicator thread setting", null);
                    break;
                }
        }
    }
}
