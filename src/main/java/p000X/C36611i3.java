package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.user.model.User;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1i3 */
/* loaded from: classes2.dex */
public final class C36611i3 {
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05 = new C271918d(67522);
    public final C0M4 A06 = new C271818c(16776);
    public final C0M4 A00 = new C271818c(67424);
    public final C0M4 A07 = new C271918d(68673);
    public final C0M4 A08 = new C271918d(67523);

    public C36611i3(FbUserSession fbUserSession) {
        Integer num = C1C7.A00;
        this.A04 = new C29931Lm(fbUserSession, 16774);
        this.A02 = new C29931Lm(fbUserSession, 16775);
        this.A03 = new C29931Lm(fbUserSession, 65768);
        this.A01 = new C29931Lm(fbUserSession, 98466);
    }

    public static InterfaceC90534Kk A00(C36611i3 c36611i3, ThreadKey threadKey) {
        switch (threadKey.A06.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 7:
            case 8:
            case 23:
                c36611i3.A00.get();
                break;
            case 3:
            case 9:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 24:
            case 25:
            case 26:
            case 27:
                break;
            case 6:
            case 10:
            case 11:
            default:
                throw AnonymousClass002.A05(threadKey, "Thread Key with unexpected type: ", AnonymousClass001.A0k());
        }
        return (InterfaceC90534Kk) c36611i3.A03.get();
    }

    public static String A01(C36611i3 c36611i3, ParticipantInfo participantInfo, ThreadKey threadKey) {
        ThreadSummary threadSummaryA05 = c36611i3.A05(threadKey);
        if (threadSummaryA05 == null) {
            return null;
        }
        return ((C2NJ) c36611i3.A04.get()).A0E(threadSummaryA05, participantInfo.A0G.f3830id);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A02(FbUserSession fbUserSession, C36611i3 c36611i3, EnumC28011By enumC28011By, EnumC28201Db enumC28201Db) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        c36611i3.A00.get();
        C0M4 c0m4 = c36611i3.A03;
        arrayListA0u.add(c0m4.get());
        if (enumC28201Db != EnumC28201Db.A0J && !EnumC28011By.A0Q.equals(enumC28011By) && !enumC28011By.A03() && !arrayListA0u.contains(c0m4.get())) {
            if (!EnumC28011By.A0M.equals(enumC28011By) || !((C30321Nd) c36611i3.A05.get()).A00()) {
                if (EnumC28011By.A09.equals(enumC28011By) && ((C30341Nf) c36611i3.A08.get()).A0E()) {
                    c36611i3.A07.get();
                    if (C18N.A1X(C1CO.A0A(fbUserSession), 36314034387361844L)) {
                        arrayListA0u.add(c0m4.get());
                    }
                }
            }
        }
        return arrayListA0u;
    }

    @NeverInline
    public Message A03(ThreadKey threadKey, String str) {
        if (threadKey == null || str == null) {
            return null;
        }
        return A00(this, threadKey).Az9(threadKey, str);
    }

    public MessagesCollection A04(ThreadKey threadKey) {
        if (threadKey == null) {
            return null;
        }
        return A00(this, threadKey).BJ1(threadKey);
    }

    public ThreadSummary A05(ThreadKey threadKey) {
        if (threadKey == null) {
            return null;
        }
        return A00(this, threadKey).BJ9(threadKey);
    }

    public ThreadsCollection A06(FbUserSession fbUserSession, EnumC28011By enumC28011By, EnumC28201Db enumC28201Db) {
        ArrayList arrayListA02 = A02(fbUserSession, this, enumC28011By, enumC28201Db);
        ArrayList arrayList = new ArrayList(arrayListA02.size());
        Iterator it = arrayListA02.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC90534Kk) it.next()).BIz(enumC28011By));
        }
        return arrayList.isEmpty() ? ThreadsCollection.A03 : arrayList.size() == 1 ? (ThreadsCollection) arrayList.get(0) : C2ND.A00(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A07(ThreadKey threadKey, List list) {
        ImmutableMap immutableMapA00;
        ImmutableList.Builder builder = ImmutableList.builder();
        ThreadSummary threadSummaryA05 = A05(threadKey);
        if (threadSummaryA05 != null) {
            immutableMapA00 = !AnonymousClass001.A1U(C272118f.A01(65719)) ? null : threadSummaryA05.BIp().A00.A00(((C2NJ) this.A04.get()).A00);
            if (immutableMapA00 != null && immutableMapA00.isEmpty()) {
                immutableMapA00 = null;
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ParticipantInfo participantInfo = (ParticipantInfo) it.next();
            String strA01 = immutableMapA00 == null ? null : (String) immutableMapA00.get(participantInfo.A0G.f3830id);
            if (Platform.stringIsNullOrEmpty(strA01)) {
                strA01 = ((C2NK) this.A02.get()).A01(participantInfo);
                if (Platform.stringIsNullOrEmpty(strA01)) {
                    strA01 = null;
                }
            }
            if (!Platform.stringIsNullOrEmpty(strA01)) {
                builder.add((Object) strA01);
            }
        }
        return builder.build();
    }

    public String A08(ParticipantInfo participantInfo, ThreadKey threadKey) {
        String strA01 = A01(this, participantInfo, threadKey);
        return strA01 == null ? ((C2NK) this.A02.get()).A00(participantInfo) : strA01;
    }

    @NeverInline
    public String A09(ParticipantInfo participantInfo, ThreadKey threadKey) {
        String strA01;
        return (threadKey == null || (strA01 = A01(this, participantInfo, threadKey)) == null) ? ((C2NK) this.A02.get()).A01(participantInfo) : strA01;
    }

    public String A0A(ThreadSummary threadSummary, User user) {
        String strA0E = ((C2NJ) this.A04.get()).A0E(threadSummary, user.A0n.f3830id);
        return strA0E == null ? ((C2NL) this.A06.get()).A01(user) : strA0E;
    }

    @Deprecated
    public List A0B(Integer num) {
        if (!num.equals(C0RG.A00)) {
            return AnonymousClass001.A0t();
        }
        this.A00.get();
        return ((InterfaceC90534Kk) this.A03.get()).BIz(EnumC28011By.A0M).A00();
    }
}
