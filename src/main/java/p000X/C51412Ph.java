package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ComparatorOrdering;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2Ph */
/* loaded from: classes2.dex */
public final class C51412Ph {
    public final FbUserSession A03;
    public final C0M4 A05;
    public final AbstractC40221pF A02 = new ComparatorOrdering(new C62702se(5));
    public final C0M4 A01 = new C271818c(68310);
    public final C0M4 A00 = new C271918d(66272);
    public final C0M4 A04 = new C271818c(284);

    public C51412Ph(FbUserSession fbUserSession) {
        this.A03 = fbUserSession;
        Integer num = C1C7.A00;
        this.A05 = new C29931Lm(fbUserSession, 65584);
    }

    public C5TN A00(ThreadSummary threadSummary) {
        C5TM c5tm = (C5TM) this.A05.get();
        C02M.A05("MessengerThreadNameViewDataFactory.getThreadNameViewData", -477193704);
        try {
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            C5TN c5tnA01 = C5TM.A01(C5TM.A00(threadKey, threadSummary, c5tm), threadSummary, c5tm);
            C02M.A00(-1580819318);
            return c5tnA01;
        } catch (Throwable th) {
            C02M.A00(-1371644784);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableList A01(ThreadSummary threadSummary) throws NumberFormatException {
        ImmutableList immutableList;
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164748772067443L) || (immutableList = threadSummary.A1F) == null) {
            return null;
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableList immutableList2 = threadSummary.A1D;
        ImmutableList immutableList3 = threadSummary.A1E;
        int i = 0;
        while (i < immutableList.size()) {
            String str = (immutableList2 == null || i >= immutableList2.size()) ? null : (String) immutableList2.get(i);
            String str2 = (immutableList3 == null || i >= immutableList3.size()) ? null : (String) immutableList3.get(i);
            C0C9 c0c9 = (C0C9) this.A04.get();
            String str3 = (String) immutableList.get(i);
            Long lValueOf = null;
            if (str2 != null) {
                long j = Long.parseLong(str2);
                if (j >= 0) {
                    lValueOf = Long.valueOf(j);
                }
            }
            String strA04 = c0c9.A04(lValueOf, str3, str, false);
            Preconditions.checkNotNull(strA04);
            builder.add((Object) strA04);
            i++;
        }
        return builder.build();
    }

    public boolean A02(ThreadSummary threadSummary) {
        if (!threadSummary.A0i.A1U()) {
            ParticipantInfo participantInfo = threadSummary.A0e;
            if (participantInfo == null || !Objects.equal(participantInfo.A0G, this.A00.get())) {
                return false;
            }
            C54512br c54512br = (C54512br) this.A01.get();
            String str = threadSummary.A1i;
            if ((str != null && str.length() != 0) || threadSummary.A1B.size() > c54512br.A00 || C2P5.A0G(threadSummary)) {
                return false;
            }
        }
        return true;
    }
}
