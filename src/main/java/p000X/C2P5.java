package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.2P5 */
/* loaded from: classes2.dex */
public abstract class C2P5 {
    public static final ThreadKey A00(ThreadSummary threadSummary, long j) {
        Long l = threadSummary.A1Z;
        if (l == null) {
            return null;
        }
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        if (threadKey.A1A()) {
            return ThreadKey.A0A(l.longValue());
        }
        if (threadKey.A1B()) {
            return ThreadKey.A0N(l.longValue(), j);
        }
        return null;
    }

    public static final ThreadParticipant A01(InterfaceC89344Er interfaceC89344Er) {
        Object next;
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        Iterator<E> it = threadSummary.A1B.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ThreadParticipant threadParticipant = (ThreadParticipant) next;
            C24750yX.A0F(threadParticipant);
            C2NN.A00(threadParticipant);
            if (!C24750yX.areEqual(threadSummary.A1r, C2NN.A00(threadParticipant).f3830id)) {
                break;
            }
        }
        return (ThreadParticipant) next;
    }

    public static final ThreadParticipant A02(InterfaceC89344Er interfaceC89344Er) {
        C24750yX.A0G(interfaceC89344Er, 0);
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        if (ThreadKey.A0g(threadSummary.A0i) && threadSummary.A1B.size() == 2) {
            return A01(interfaceC89344Er);
        }
        return null;
    }

    public static final ThreadParticipant A03(InterfaceC89344Er interfaceC89344Er, UserKey userKey) {
        ThreadParticipant threadParticipant = null;
        if (userKey == null) {
            return null;
        }
        Iterator<ThreadParticipant> it = A04(interfaceC89344Er).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ThreadParticipant next = it.next();
            if (userKey.equals(C2NN.A00(next))) {
                threadParticipant = next;
                break;
            }
        }
        return threadParticipant;
    }

    public static final C57312hV A04(InterfaceC89344Er interfaceC89344Er) {
        C24750yX.A0G(interfaceC89344Er, 0);
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        return new AbstractList<ThreadParticipant>(threadSummary.A1B, threadSummary.A17) { // from class: X.2hV
            public final ImmutableList A00;
            public final ImmutableList A01;

            public C57312hV(ImmutableList immutableList, ImmutableList immutableList2) {
                C24750yX.A0G(immutableList, 1);
                C24750yX.A0G(immutableList2, 2);
                this.A01 = immutableList;
                this.A00 = immutableList2;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                if (obj == null || (obj instanceof ThreadParticipant)) {
                    return super.contains(obj);
                }
                return false;
            }

            @Override // java.util.AbstractList, java.util.List
            public /* bridge */ /* synthetic */ Object get(int i) {
                ImmutableList immutableList = this.A01;
                Object obj = i < immutableList.size() ? immutableList.get(i) : this.A00.get(i - immutableList.size());
                if (obj != null) {
                    return obj;
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }

            @Override // java.util.AbstractList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (obj == null || (obj instanceof ThreadParticipant)) {
                    return super.indexOf(obj);
                }
                return -1;
            }

            @Override // java.util.AbstractList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (obj == null || (obj instanceof ThreadParticipant)) {
                    return super.lastIndexOf(obj);
                }
                return -1;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean remove(Object obj) {
                if (obj == null || (obj instanceof ThreadParticipant)) {
                    return super.remove(obj);
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ int size() {
                return this.A01.size() + this.A00.size();
            }
        };
    }

    public static final ImmutableList A05(ThreadKey threadKey, InterfaceC89344Er interfaceC89344Er) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (interfaceC89344Er != null) {
            for (ThreadParticipant threadParticipant : A04(interfaceC89344Er)) {
                C2NN.A02(threadParticipant);
                builder.add((Object) C2NN.A02(threadParticipant));
            }
        } else if (threadKey != null) {
            builder.add((Object[]) new String[]{String.valueOf(threadKey.A05), String.valueOf(threadKey.A02)});
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final ImmutableList A06(InterfaceC89344Er interfaceC89344Er, int i) {
        C24750yX.A0G(interfaceC89344Er, 0);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG c4ggA0e = C18N.A0e(((ThreadSummary) interfaceC89344Er).A1B);
        int i2 = 0;
        while (c4ggA0e.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e.next();
            if (1 <= i && i <= i2) {
                break;
            }
            builder.add((Object) threadParticipant.A05.A0G);
            i2++;
        }
        return C1C4.A01(builder);
    }

    public static final String A07(InterfaceC89344Er interfaceC89344Er) {
        String string = StrictModeDI.empty;
        if (interfaceC89344Er == null) {
            return StrictModeDI.empty;
        }
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(ThreadSummary.class);
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        stringHelper.add("threadKey", threadSummary.A0i);
        stringHelper.add("sequenceId", threadSummary.A0L);
        stringHelper.add("folder", threadSummary.A0c);
        stringHelper.add("timestampMs", threadSummary.A0N);
        stringHelper.add("optimisticGroupState", interfaceC89344Er.B3R());
        stringHelper.add("isUnread", A0H(interfaceC89344Er));
        stringHelper.add("lastReadTimestampMs", threadSummary.A0C);
        stringHelper.add(AbstractC93724aA.A00(383), threadSummary.A0A);
        stringHelper.add("isXacThread", threadSummary.A2c);
        stringHelper.add("proactiveWarningDismissTimestamp", threadSummary.A0H);
        stringHelper.add("isPinned", threadSummary.A2X);
        stringHelper.add("isPinnedInCommunity", threadSummary.A2Y);
        stringHelper.add("isWorkroomThread", threadSummary.A2b);
        stringHelper.add("pinnedMessageId", threadSummary.A1w);
        stringHelper.add("pinnedMessageSnippet", threadSummary.A1x);
        ThreadCustomization threadCustomizationBIp = interfaceC89344Er.BIp();
        if (threadCustomizationBIp != null) {
            string = threadCustomizationBIp.toString();
        }
        stringHelper.add("customization", string);
        ImmutableList immutableList = threadSummary.A1B;
        stringHelper.add("participantOne", immutableList.isEmpty() ? "" : C18N.A0p(immutableList));
        stringHelper.add("participantTwo", immutableList.size() >= 2 ? immutableList.get(1) : "");
        stringHelper.add("groupThreadSubType", threadSummary.A0U);
        stringHelper.add("hasNonAdminMessage", threadSummary.A2D);
        stringHelper.add("unboundedUnsendLimitSec", threadSummary.A03);
        stringHelper.add("isPairedThreadUnread", threadSummary.A2U);
        stringHelper.add("pairedThreadSnippet", threadSummary.A1t);
        stringHelper.add("reportedTimestampMs", threadSummary.A0J);
        stringHelper.add("reviewedTimestampMs", threadSummary.A0K);
        stringHelper.add("policyViolationContentVisibility", interfaceC89344Er.B6Y());
        stringHelper.add("disappearingThreadKey", threadSummary.A1l);
        stringHelper.add("rtcCallInfoData", interfaceC89344Er.BJ5());
        stringHelper.add("parentThreadKey", threadSummary.A0g);
        stringHelper.add("secondaryParentThreadKey", threadSummary.A0h);
        stringHelper.add("communityGroupId", threadSummary.A06);
        stringHelper.add("lastMissedCallTimestampMs", threadSummary.A0B);
        stringHelper.add("isLastMissedCallVideo", threadSummary.A2P);
        stringHelper.add("isPendingArmadilloThread", threadSummary.A2V);
        ImmutableList immutableListAvU = interfaceC89344Er.AvU();
        stringHelper.add("lastMissedCallParticipantCount", (immutableListAvU == null || immutableListAvU.isEmpty()) ? 0 : immutableListAvU.size());
        stringHelper.add("communityName", threadSummary.A1j);
        stringHelper.add("contextLine", threadSummary.A1k);
        stringHelper.add("secondaryContextLine", threadSummary.A20);
        stringHelper.add("isVerified", threadSummary.A1M);
        stringHelper.add("takedownState", threadSummary.A1T);
        stringHelper.add("professionalMetadata", threadSummary.A0r);
        String string2 = stringHelper.toString();
        C24750yX.A0F(string2);
        return string2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A08(ThreadSummary threadSummary) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        ThreadKey threadKey = threadSummary.A0i;
        ThreadParticipant threadParticipant = null;
        if (ThreadKey.A0g(threadKey)) {
            Iterator<E> it = threadSummary.A1B.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ThreadParticipant threadParticipant2 = (ThreadParticipant) next;
                C24750yX.A0F(threadParticipant2);
                C2NN.A00(threadParticipant2);
                if (C24750yX.areEqual(threadSummary.A1r, C2NN.A00(threadParticipant2).f3830id)) {
                    threadParticipant = next;
                    break;
                }
            }
            threadParticipant = threadParticipant;
        }
        ThreadParticipant threadParticipantA02 = threadSummary.A1B.size() == 1 ? threadParticipant : A02(threadSummary);
        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(2342159457376021629L) && threadKey.A1F() && threadParticipant != null && threadParticipant.A05.A0I.A00(80) && threadParticipantA02 != null && threadParticipantA02.A05.A0I.A00(83);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A09(InterfaceC89344Er interfaceC89344Er) {
        boolean z;
        C24750yX.A0G(interfaceC89344Er, 0);
        String str = ((ThreadSummary) interfaceC89344Er).A1s;
        if (str != null) {
            z = str.length() == 0;
        }
        return !z;
    }

    public static final boolean A0A(InterfaceC89344Er interfaceC89344Er) {
        C24750yX.A0G(interfaceC89344Er, 0);
        ImmutableList immutableList = ((ThreadSummary) interfaceC89344Er).A1B;
        if (immutableList != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                if (threadParticipant != null && threadParticipant.A05.A08 == C1CR.A09) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0B(InterfaceC89344Er interfaceC89344Er) {
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == null || !threadSummary.A2F) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        return ThreadKey.A0a(threadKey) || (ThreadKey.A0m(threadKey) && enumC28011By == EnumC28011By.A0E);
    }

    public static final boolean A0C(InterfaceC89344Er interfaceC89344Er) {
        MsysThreadTypeMetadata msysThreadTypeMetadata = (MsysThreadTypeMetadata) interfaceC89344Er.B06().A00(MsysThreadTypeMetadata.A01);
        return msysThreadTypeMetadata != null && msysThreadTypeMetadata.A00 == 17;
    }

    public static final boolean A0D(InterfaceC89344Er interfaceC89344Er) {
        ThreadParticipant threadParticipantA02 = A02(interfaceC89344Er);
        return threadParticipantA02 != null && ThreadKey.A0q(((ThreadSummary) interfaceC89344Er).A0i) && threadParticipantA02.A05.A08 == C1CR.A06;
    }

    public static final boolean A0E(InterfaceC89344Er interfaceC89344Er) {
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        if (!threadSummary.A0i.A12()) {
            return false;
        }
        ImmutableList immutableList = threadSummary.A1B;
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            if (((ThreadParticipant) it.next()).A05.A0Q) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A0F(InterfaceC89344Er interfaceC89344Er) {
        ImmutableList immutableList;
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        return ThreadKey.A0v(threadSummary.A0i) && (immutableList = threadSummary.A1B) != null && immutableList.size() > 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0G(InterfaceC89344Er interfaceC89344Er) {
        boolean z;
        C24750yX.A0G(interfaceC89344Er, 0);
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        EnumC28011By enumC28011By = threadSummary.A0c;
        boolean zA03 = enumC28011By != null ? enumC28011By.A03() : false;
        ThreadConnectivityData threadConnectivityData = threadSummary.A0u;
        if (threadConnectivityData == null || !threadConnectivityData.A00().equals("UNCONNECTED")) {
            z = false;
        } else {
            boolean zAreEqual = C24750yX.areEqual(String.valueOf(threadSummary.A0i.A02), threadConnectivityData.A03);
            z = true;
            if (!zAreEqual) {
            }
        }
        Capabilities capabilities = threadSummary.A13;
        return zA03 || z || (capabilities != null ? capabilities.A00(21) : false);
    }

    public static final boolean A0H(InterfaceC89344Er interfaceC89344Er) {
        long jMax;
        C24750yX.A0G(interfaceC89344Er, 0);
        ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == null || enumC28011By != EnumC28011By.A0F) {
            if (ThreadKey.A0u(threadSummary.A0i)) {
                jMax = threadSummary.A0N;
            } else {
                if (A0B(interfaceC89344Er) || threadSummary.A2J) {
                    return false;
                }
                long j = threadSummary.A0A;
                if (j == -1) {
                    j = threadSummary.A0N;
                }
                jMax = Math.max(j, threadSummary.A0D);
            }
            if (threadSummary.A0C >= jMax) {
                return false;
            }
        } else if (threadSummary.A0O <= 0) {
            return false;
        }
        return true;
    }
}
