package p000X;

/* renamed from: X.0JC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JC extends AbstractC14600ds {
    public long chatHeadCollapsedDuration;
    public long chatHeadExpandedDuration;
    public long gamesActiveDuration;
    public long localSendLatencySum;
    public long lukeWarmStartLatency;
    public long numLocalMessagesSent;
    public long numThreadViewsSelected;
    public long numUserTypingEvent;
    public long threadListToThreadViewLatencySum;
    public long userTypingLatencySum;
    public long warmStartLatency;

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0B, reason: merged with bridge method [inline-methods] */
    public void A0A(C0JC c0jc) {
        C24750yX.A0G(c0jc, 0);
        this.numLocalMessagesSent = c0jc.numLocalMessagesSent;
        this.localSendLatencySum = c0jc.localSendLatencySum;
        this.numThreadViewsSelected = c0jc.numThreadViewsSelected;
        this.threadListToThreadViewLatencySum = c0jc.threadListToThreadViewLatencySum;
        this.lukeWarmStartLatency = c0jc.lukeWarmStartLatency;
        this.warmStartLatency = c0jc.warmStartLatency;
        this.chatHeadCollapsedDuration = c0jc.chatHeadCollapsedDuration;
        this.chatHeadExpandedDuration = c0jc.chatHeadExpandedDuration;
        this.gamesActiveDuration = c0jc.gamesActiveDuration;
        this.numUserTypingEvent = c0jc.numUserTypingEvent;
        this.userTypingLatencySum = c0jc.userTypingLatencySum;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C0JC c0jc = (C0JC) obj;
                if (this.numLocalMessagesSent != c0jc.numLocalMessagesSent || this.localSendLatencySum != c0jc.localSendLatencySum || this.numThreadViewsSelected != c0jc.numThreadViewsSelected || this.threadListToThreadViewLatencySum != c0jc.threadListToThreadViewLatencySum || this.lukeWarmStartLatency != c0jc.lukeWarmStartLatency || this.warmStartLatency != c0jc.warmStartLatency || this.chatHeadCollapsedDuration != c0jc.chatHeadCollapsedDuration || this.chatHeadExpandedDuration != c0jc.chatHeadExpandedDuration || this.gamesActiveDuration != c0jc.gamesActiveDuration || this.numUserTypingEvent != c0jc.numUserTypingEvent || this.userTypingLatencySum != c0jc.userTypingLatencySum) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0JC c0jc = (C0JC) abstractC14600ds;
        C0JC c0jc2 = (C0JC) abstractC14600ds2;
        if (c0jc2 == null) {
            c0jc2 = new C0JC();
        }
        if (c0jc == null) {
            c0jc2.A0A(this);
            return c0jc2;
        }
        c0jc2.numLocalMessagesSent = this.numLocalMessagesSent - c0jc.numLocalMessagesSent;
        c0jc2.localSendLatencySum = this.localSendLatencySum - c0jc.localSendLatencySum;
        c0jc2.numThreadViewsSelected = this.numThreadViewsSelected - c0jc.numThreadViewsSelected;
        c0jc2.threadListToThreadViewLatencySum = this.threadListToThreadViewLatencySum - c0jc.threadListToThreadViewLatencySum;
        c0jc2.lukeWarmStartLatency = this.lukeWarmStartLatency - c0jc.lukeWarmStartLatency;
        c0jc2.warmStartLatency = this.warmStartLatency - c0jc.warmStartLatency;
        c0jc2.chatHeadCollapsedDuration = this.chatHeadCollapsedDuration - c0jc.chatHeadCollapsedDuration;
        c0jc2.chatHeadExpandedDuration = this.chatHeadExpandedDuration - c0jc.chatHeadExpandedDuration;
        c0jc2.gamesActiveDuration = this.gamesActiveDuration - c0jc.gamesActiveDuration;
        c0jc2.numUserTypingEvent = this.numUserTypingEvent - c0jc.numUserTypingEvent;
        c0jc2.userTypingLatencySum = this.userTypingLatencySum - c0jc.userTypingLatencySum;
        return c0jc2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0JC c0jc = (C0JC) abstractC14600ds;
        C0JC c0jc2 = (C0JC) abstractC14600ds2;
        if (c0jc2 == null) {
            c0jc2 = new C0JC();
        }
        if (c0jc == null) {
            c0jc2.A0A(this);
            return c0jc2;
        }
        c0jc2.numLocalMessagesSent = this.numLocalMessagesSent + c0jc.numLocalMessagesSent;
        c0jc2.localSendLatencySum = this.localSendLatencySum + c0jc.localSendLatencySum;
        c0jc2.numThreadViewsSelected = this.numThreadViewsSelected + c0jc.numThreadViewsSelected;
        c0jc2.threadListToThreadViewLatencySum = this.threadListToThreadViewLatencySum + c0jc.threadListToThreadViewLatencySum;
        c0jc2.lukeWarmStartLatency = this.lukeWarmStartLatency + c0jc.lukeWarmStartLatency;
        c0jc2.warmStartLatency = this.warmStartLatency + c0jc.warmStartLatency;
        c0jc2.chatHeadCollapsedDuration = this.chatHeadCollapsedDuration + c0jc.chatHeadCollapsedDuration;
        c0jc2.chatHeadExpandedDuration = this.chatHeadExpandedDuration + c0jc.chatHeadExpandedDuration;
        c0jc2.gamesActiveDuration = this.gamesActiveDuration + c0jc.gamesActiveDuration;
        c0jc2.numUserTypingEvent = this.numUserTypingEvent + c0jc.numUserTypingEvent;
        c0jc2.userTypingLatencySum = this.userTypingLatencySum + c0jc.userTypingLatencySum;
        return c0jc2;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.chatHeadExpandedDuration, AnonymousClass002.A01(this.chatHeadCollapsedDuration, AnonymousClass002.A01(this.warmStartLatency, AnonymousClass002.A01(this.lukeWarmStartLatency, AnonymousClass002.A01(this.threadListToThreadViewLatencySum, AnonymousClass002.A01(this.numThreadViewsSelected, AnonymousClass002.A01(this.localSendLatencySum, AnonymousClass002.A00(this.numLocalMessagesSent))))))));
        long j = this.gamesActiveDuration;
        long j2 = j >>> 32;
        return AnonymousClass002.A02(this.userTypingLatencySum, (((iA01 + ((int) (j2 ^ j))) * 31) + ((int) (j2 ^ this.numUserTypingEvent))) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessengerExperienceMetrics{numLocalMessagesSent=");
        long j = this.numLocalMessagesSent;
        sbA0k.append(j);
        sbA0k.append(", localSendLatencySum=");
        long j2 = this.localSendLatencySum;
        sbA0k.append(j2);
        sbA0k.append(", averageLocalSendLatency=");
        sbA0k.append(j == 0 ? 0.0d : j2 / j);
        sbA0k.append(", numThreadViewsSelected=");
        long j3 = this.numThreadViewsSelected;
        sbA0k.append(j3);
        sbA0k.append(", threadListToThreadViewLatencySum=");
        long j4 = this.threadListToThreadViewLatencySum;
        sbA0k.append(j4);
        sbA0k.append(", averageThreadListToThreadViewLatency=");
        sbA0k.append(j3 == 0 ? 0.0d : j4 / j3);
        sbA0k.append(", lukeWarmStartLatency=");
        sbA0k.append(this.lukeWarmStartLatency);
        sbA0k.append(", warmStartLatency=");
        sbA0k.append(this.warmStartLatency);
        sbA0k.append(", chatHeadCollapsedDuration=");
        sbA0k.append(this.chatHeadCollapsedDuration);
        sbA0k.append(", chatHeadExpandedDuration=");
        sbA0k.append(this.chatHeadExpandedDuration);
        sbA0k.append(", gamesActiveDuration=");
        sbA0k.append(this.gamesActiveDuration);
        sbA0k.append(", numUserTypingEvent=");
        long j5 = this.numUserTypingEvent;
        sbA0k.append(j5);
        sbA0k.append(", userTypingLatencySum=");
        long j6 = this.userTypingLatencySum;
        sbA0k.append(j6);
        sbA0k.append(", averageUserTypingLatency=");
        sbA0k.append(j5 == 0 ? 0.0d : j6 / j5);
        return AnonymousClass001.A0f(sbA0k);
    }
}
