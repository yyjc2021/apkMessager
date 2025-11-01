package p000X;

import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.DTh */
/* loaded from: classes6.dex */
public final class C28287DTh implements MailboxCallback {

    /* renamed from: $t */
    public final int f1350$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public C28287DTh(int i, long j, long j2, Object obj, Object obj2) {
        this.f1350$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
    }

    public static List A00(Class cls, String str, C5I4 c5i4, C5I8 c5i8) {
        return (List) c5i4.A00(str, AbstractC53813Qbn.A02(AbstractC23840wB.A01(AbstractC21220rI.A00(AbstractC23840wB.A00(cls))), c5i8));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x011f  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i2;
        E9Y e9y;
        List listA00;
        List listA002;
        List listA003;
        List listA004;
        switch (this.f1350$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 20);
                str = "MCAMailboxCommunity";
                str2 = "UpdateCommunityCoverPhoto";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 64);
                str = "MCAMailboxMemories";
                str2 = "GetE2eeMemoryForDetailView";
                i = 0;
                i2 = 1;
                break;
            case 2:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) != 1) {
                    CTP ctp = (CTP) this.A03;
                    long j = this.A01;
                    e9y = (E9Y) this.A02;
                    AbstractC22555Ana.A01(ctp.A02.A00, 2L, null, null, null, j, 32L);
                } else {
                    C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
                    CTP ctp2 = (CTP) this.A03;
                    long j2 = this.A01;
                    e9y = (E9Y) this.A02;
                    long j3 = this.A00;
                    String strA10 = AbstractC22357AkI.A10(ecsA0e, 0);
                    String string = strA10 != null ? c123075qq.A01(C0RG.A0C, strA10, null, j3).toString() : null;
                    long j4 = ecsA0e.mResultSet.getLong(0, 8);
                    C2M9 c2m9 = ecsA0e.mResultSet.getBoolean(0, 7) ? C2M9.A01 : C2M9.A02;
                    ThreadKey threadKeyA01 = AbstractC27695D0e.A01(c2m9, j4, AbstractC76803hP.A01(ctp2.A00));
                    long j5 = ecsA0e.mResultSet.getLong(0, 2);
                    if (string != null && string.length() != 0 && j4 != 0 && threadKeyA01 != null) {
                        String string2 = ecsA0e.mResultSet.getString(0, 13);
                        String strA0y = AbstractC22357AkI.A0y(ecsA0e, 0);
                        String strA0z = AbstractC22357AkI.A0z(ecsA0e, 0);
                        C0C9 c0c9 = (C0C9) C272118f.A01(284);
                        if (string2 != null) {
                            C5I5 c5i5 = C5I4.A03;
                            listA00 = A00(String.class, string2, c5i5, c5i5.A02);
                            if (listA00 == null) {
                                listA00 = C17700kr.A00;
                            }
                        }
                        if (strA0y != null) {
                            C5I5 c5i52 = C5I4.A03;
                            listA002 = A00(String.class, strA0y, c5i52, c5i52.A02);
                            if (listA002 == null) {
                                listA002 = C17700kr.A00;
                            }
                        }
                        if (strA0z != null) {
                            C5I5 c5i53 = C5I4.A03;
                            listA003 = A00(Long.TYPE, strA0z, c5i53, c5i53.A02);
                            if (listA003 == null) {
                                listA003 = C17700kr.A00;
                            }
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = listA00.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            int i4 = i3 + 1;
                            String strA04 = c0c9.A04((Long) AbstractC12100Xa.A0a(listA003, i3), AnonymousClass001.A0h(it), (String) AbstractC12100Xa.A0a(listA002, i3), false);
                            if (strA04 != null) {
                                arrayListA0t.add(strA04);
                            }
                            i3 = i4;
                        }
                        String strA0x = AbstractC22357AkI.A0x(ecsA0e, 0);
                        if (strA0x != null) {
                            C5I5 c5i54 = C5I4.A03;
                            listA004 = A00(String.class, strA0x, c5i54, c5i54.A02);
                            if (listA004 == null) {
                                listA004 = C17700kr.A00;
                            }
                        }
                        String strValueOf = String.valueOf(j5);
                        String strA0s = AbstractC22356AkH.A0s(ecsA0e.mResultSet, 0, 8);
                        int iA02 = AbstractC22361AkM.A02(ecsA0e.mResultSet, 5);
                        int iA022 = AbstractC22361AkM.A02(ecsA0e.mResultSet, 4);
                        Long nullableLong = ecsA0e.mResultSet.getNullableLong(0, 3);
                        long jLongValue = nullableLong != null ? nullableLong.longValue() : 0L;
                        String strA0s2 = AbstractC22357AkI.A0s(ecsA0e, 0);
                        if (strA0s2 == null) {
                            strA0s2 = "";
                        }
                        e9y.C5P(new MemoryViewModel(threadKeyA01, null, null, null, "", strValueOf, strA0s, string, string, strA0s2, null, listA004, arrayListA0t, C17700kr.A00, iA02, iA022, EnumC198219Yb.A04.modeId, 0L, jLongValue, j2, true, false, true));
                        return;
                    }
                    String strValueOf2 = String.valueOf(j5);
                    String strValueOf3 = String.valueOf(j4);
                    C120065lK c120065lK = ctp2.A02;
                    int iA00 = ThreadKey.A00(c2m9);
                    AbstractC22555Ana.A01(c120065lK.A00, 2L, Integer.valueOf(iA00) != null ? C18N.A0l(iA00) : null, strValueOf2, strValueOf3, j2, 32L);
                }
                e9y.C5E();
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                objA0R = new C27177Cq8();
                c22420AlKA01 = C22420AlK.A01(this, 69);
                str = "MCAMailboxMSGPinnedMessages";
                str2 = "MsgFetchIdsForPinning";
                i = 0;
                L7B l7b2 = C46266LvI.A00;
                i2 = 0;
                break;
            default:
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
    }
}
