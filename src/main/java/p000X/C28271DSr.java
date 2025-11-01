package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DSr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28271DSr implements MailboxCallback {

    /* renamed from: $t */
    public final int f1326$t;
    public final Object A00;
    public final String A01;

    @NeverInline
    public C28271DSr(String str, Object obj, int i) {
        this.f1326$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        D4S d4s;
        String str;
        int i;
        switch (this.f1326$t) {
            case 0:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    BuyerPersistentNavigationCartImplementation buyerPersistentNavigationCartImplementation = (BuyerPersistentNavigationCartImplementation) this.A00;
                    String str2 = this.A01;
                    buyerPersistentNavigationCartImplementation.A07 = C18N.A04(ecsA0e) > 0 ? Long.valueOf(AbstractC22358AkJ.A0A(ecsA0e, 0)) : 0;
                    buyerPersistentNavigationCartImplementation.A09 = true;
                    C183598kV c183598kV = (C183598kV) AbstractC29061Hl.A04(buyerPersistentNavigationCartImplementation.A00, buyerPersistentNavigationCartImplementation.A01, 67361);
                    C183598kV.A01(c183598kV, new C29105DnE(c183598kV, Long.parseLong(str2), 4));
                    C273418w.A07(buyerPersistentNavigationCartImplementation.A02).A06(new RunnableC28586DdE(buyerPersistentNavigationCartImplementation));
                    return;
                }
                return;
            case 1:
                C27361CtQ c27361CtQ = (C27361CtQ) this.A00;
                ((D4S) C273418w.A0D(c27361CtQ.A01)).A00("thread_type_mutation_get_channel");
                Object obj2 = ((MailboxNullable) obj).value;
                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messengercommunitycqljava.GetCommunityJoinedChannel");
                ECS ecs = (ECS) obj2;
                if (C18N.A04(ecs) > 0 && AbstractC22357AkI.A01(ecs, 0) > 0) {
                    C22G c22gA0G = AbstractC22357AkI.A0G(c27361CtQ.A02);
                    MutableLiveData mutableLiveData = c27361CtQ.A00;
                    C27341Ct0 c27341Ct0 = new C27341Ct0();
                    c27341Ct0.A06 = true;
                    c27341Ct0.A05 = false;
                    c27341Ct0.A04 = this.A01;
                    c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
                    C27361CtQ.A00(c27361CtQ);
                    d4s = (D4S) C273418w.A0D(c27361CtQ.A01);
                    str = "thread_type_mutation_success";
                    break;
                } else {
                    d4s = (D4S) C273418w.A0D(c27361CtQ.A01);
                    str = "thread_type_mutation_fail";
                    break;
                }
                break;
            case 2:
                C27361CtQ c27361CtQ2 = (C27361CtQ) this.A00;
                ((D4S) C273418w.A0D(c27361CtQ2.A01)).A00("join_listener_load_community");
                Object obj3 = ((MailboxNullable) obj).value;
                C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.messengercommunitycqljava.GetCommunityFolder");
                ECS ecs2 = (ECS) obj3;
                if (C18N.A04(ecs2) == 0) {
                    d4s = (D4S) C273418w.A0D(c27361CtQ2.A01);
                    str = "join_listener_empty_community";
                    break;
                } else {
                    Integer nullableInteger = ecs2.mResultSet.getNullableInteger(0, 18);
                    if (nullableInteger != null) {
                        Long nullableLong = ecs2.mResultSet.getNullableLong(0, 7);
                        Long lA0h = AbstractC22357AkI.A0h(ecs2, 0);
                        if (nullableLong == null) {
                            String str3 = this.A01;
                            long j = Long.parseLong(str3);
                            if (lA0h == null || j != lA0h.longValue()) {
                                ((D4S) C273418w.A0D(c27361CtQ2.A01)).A00("join_listener_success");
                                C22G c22gA0G2 = AbstractC22357AkI.A0G(c27361CtQ2.A02);
                                MutableLiveData mutableLiveData2 = c27361CtQ2.A00;
                                C27341Ct0 c27341Ct02 = new C27341Ct0();
                                c27341Ct02.A06 = false;
                                c27341Ct02.A05 = false;
                                c27341Ct02.A02 = "server_join_error";
                                c27341Ct02.A00 = nullableInteger;
                                c27341Ct02.A04 = str3;
                                c22gA0G2.A00(mutableLiveData2, new CommunityMessagingThreadSummary(c27341Ct02));
                                C27361CtQ.A00(c27361CtQ2);
                                return;
                            }
                        }
                        d4s = (D4S) C273418w.A0D(c27361CtQ2.A01);
                        str = "join_listener_fail";
                        break;
                    } else {
                        return;
                    }
                }
                break;
            default:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null) {
                    CLJ clj = CLJ.A04;
                    AbstractC22555Ana.A00(AbstractC22358AkJ.A0i(((C27363CtS) this.A00).A07).A00, null, 19L, null, null, 4L, C18O.A0Z(), null, null, this.A01, null, 3L, 32L);
                    C18960nH.A0G("MemoryXmaRepository", clj.message);
                    return;
                }
                long jA06 = AbstractC22353AkE.A06(ecsA0e2);
                int integer = ecsA0e2.mResultSet.getInteger(0, 1);
                boolean z = ecsA0e2.mResultSet.getBoolean(0, 6);
                C27363CtS c27363CtS = (C27363CtS) this.A00;
                EnumC198219Yb enumC198219YbA01 = AbstractC209829yd.A01(ecsA0e2.mResultSet.getString(0, 18));
                if (enumC198219YbA01 != null) {
                    i = enumC198219YbA01.modeId;
                    if (Integer.valueOf(i) == null) {
                        i = EnumC198219Yb.A04.modeId;
                    }
                }
                String str4 = this.A01;
                String strA0p = AbstractC22357AkI.A0p(ecsA0e2, 0);
                if (strA0p == null) {
                    strA0p = "";
                }
                long jA0A = AbstractC93754aD.A0A(ecsA0e2.mResultSet.getNullableLong(0, 5));
                String strA0w = AbstractC22357AkI.A0w(ecsA0e2, 0);
                if (strA0w == null) {
                    strA0w = "";
                }
                int iA02 = AbstractC22361AkM.A02(ecsA0e2.mResultSet, 16);
                int iA022 = AbstractC22361AkM.A02(ecsA0e2.mResultSet, 15);
                C17700kr c17700kr = C17700kr.A00;
                Long nullableLong2 = ecsA0e2.mResultSet.getNullableLong(0, 4);
                AbstractC22357AkI.A0G(c27363CtS.A06).A00(c27363CtS.A04, new MemoryViewModel(null, Integer.valueOf(integer), Long.valueOf(jA06), Long.valueOf(ecsA0e2.mResultSet.getLong(0, 17)), str4, strA0p, null, strA0w, null, "", str4, c17700kr, c17700kr, c17700kr, iA02, iA022, i, jA0A, nullableLong2 != null ? nullableLong2.longValue() : 0L, 3L, false, z, false));
                return;
        }
        d4s.A00(str);
    }
}
