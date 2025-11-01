package p000X;

/* renamed from: X.0DQ */
/* loaded from: classes.dex */
public final class C0DQ extends AbstractC14600ds {
    public int chatdActiveRadioTimeS;
    public int chatdRadioWakeupCount;
    public int chatdTailRadioTimeS;
    public long connectedCount;
    public long connectedDuration;
    public long disconnectedCount;
    public long misfiredEventCounts;
    public long receiveBytes;
    public long receiveCount;
    public long sendBytes;
    public long sendCount;

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0B */
    public void A0A(C0DQ c0dq) {
        C24750yX.A0G(c0dq, 0);
        this.connectedCount = c0dq.connectedCount;
        this.disconnectedCount = c0dq.disconnectedCount;
        this.sendBytes = c0dq.sendBytes;
        this.sendCount = c0dq.sendCount;
        this.receiveBytes = c0dq.receiveBytes;
        this.receiveCount = c0dq.receiveCount;
        this.connectedDuration = c0dq.connectedDuration;
        this.misfiredEventCounts = c0dq.misfiredEventCounts;
        this.chatdActiveRadioTimeS = c0dq.chatdActiveRadioTimeS;
        this.chatdTailRadioTimeS = c0dq.chatdTailRadioTimeS;
        this.chatdRadioWakeupCount = c0dq.chatdRadioWakeupCount;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C0DQ c0dq = (C0DQ) obj;
                if (this.connectedCount != c0dq.connectedCount || this.disconnectedCount != c0dq.disconnectedCount || this.sendBytes != c0dq.sendBytes || this.sendCount != c0dq.sendCount || this.receiveBytes != c0dq.receiveBytes || this.receiveCount != c0dq.receiveCount || this.connectedDuration != c0dq.connectedDuration || this.misfiredEventCounts != c0dq.misfiredEventCounts || this.chatdActiveRadioTimeS != c0dq.chatdActiveRadioTimeS || this.chatdTailRadioTimeS != c0dq.chatdTailRadioTimeS || this.chatdRadioWakeupCount != c0dq.chatdRadioWakeupCount) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0DQ c0dq = (C0DQ) abstractC14600ds;
        C0DQ c0dq2 = (C0DQ) abstractC14600ds2;
        if (c0dq2 == null) {
            c0dq2 = new C0DQ();
        }
        if (c0dq == null) {
            c0dq2.A0A(this);
            return c0dq2;
        }
        c0dq2.connectedCount = this.connectedCount - c0dq.connectedCount;
        c0dq2.disconnectedCount = this.disconnectedCount - c0dq.disconnectedCount;
        c0dq2.sendBytes = this.sendBytes - c0dq.sendBytes;
        c0dq2.sendCount = this.sendCount - c0dq.sendCount;
        c0dq2.receiveBytes = this.receiveBytes - c0dq.receiveBytes;
        c0dq2.receiveCount = this.receiveCount - c0dq.receiveCount;
        c0dq2.connectedDuration = this.connectedDuration - c0dq.connectedDuration;
        c0dq2.misfiredEventCounts = this.misfiredEventCounts - c0dq.misfiredEventCounts;
        c0dq2.chatdActiveRadioTimeS = this.chatdActiveRadioTimeS - c0dq.chatdActiveRadioTimeS;
        c0dq2.chatdTailRadioTimeS = this.chatdTailRadioTimeS - c0dq.chatdTailRadioTimeS;
        c0dq2.chatdRadioWakeupCount = this.chatdRadioWakeupCount - c0dq.chatdRadioWakeupCount;
        return c0dq2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0DQ c0dq = (C0DQ) abstractC14600ds;
        C0DQ c0dq2 = (C0DQ) abstractC14600ds2;
        if (c0dq2 == null) {
            c0dq2 = new C0DQ();
        }
        if (c0dq == null) {
            c0dq2.A0A(this);
            return c0dq2;
        }
        c0dq2.connectedCount = this.connectedCount + c0dq.connectedCount;
        c0dq2.disconnectedCount = this.disconnectedCount + c0dq.disconnectedCount;
        c0dq2.sendBytes = this.sendBytes + c0dq.sendBytes;
        c0dq2.sendCount = this.sendCount + c0dq.sendCount;
        c0dq2.receiveBytes = this.receiveBytes + c0dq.receiveBytes;
        c0dq2.receiveCount = this.receiveCount + c0dq.receiveCount;
        c0dq2.connectedDuration = this.connectedDuration + c0dq.connectedDuration;
        c0dq2.misfiredEventCounts = this.misfiredEventCounts + c0dq.misfiredEventCounts;
        c0dq2.chatdActiveRadioTimeS = this.chatdActiveRadioTimeS + c0dq.chatdActiveRadioTimeS;
        c0dq2.chatdTailRadioTimeS = this.chatdTailRadioTimeS + c0dq.chatdTailRadioTimeS;
        c0dq2.chatdRadioWakeupCount = this.chatdRadioWakeupCount + c0dq.chatdRadioWakeupCount;
        return c0dq2;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.misfiredEventCounts, AnonymousClass002.A01(this.connectedDuration, AnonymousClass002.A01(this.receiveCount, AnonymousClass002.A01(this.receiveBytes, AnonymousClass002.A01(this.sendCount, AnonymousClass002.A01(this.sendBytes, AnonymousClass002.A01(this.disconnectedCount, AnonymousClass002.A00(this.connectedCount))))))));
        int i = this.chatdActiveRadioTimeS;
        int i2 = (iA01 + (i ^ (i >>> 32))) * 31;
        int i3 = this.chatdTailRadioTimeS;
        int i4 = (i2 + (i3 ^ (i3 >>> 32))) * 31;
        int i5 = this.chatdRadioWakeupCount;
        return i4 + (i5 ^ (i5 >>> 32));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChatdMetrics{connectedCount=");
        sbA0k.append(this.connectedCount);
        sbA0k.append(", disconnectedCount=");
        sbA0k.append(this.disconnectedCount);
        sbA0k.append(", sendBytes=");
        sbA0k.append(this.sendBytes);
        sbA0k.append(", sendCount=");
        sbA0k.append(this.sendCount);
        sbA0k.append(", receieveBytes=");
        sbA0k.append(this.receiveBytes);
        sbA0k.append(", receiveCount=");
        sbA0k.append(this.receiveCount);
        sbA0k.append(", connectedDuration=");
        sbA0k.append(this.connectedDuration);
        sbA0k.append(", misfiredEventCount=");
        sbA0k.append(this.misfiredEventCounts);
        sbA0k.append(", chatdActiveRadioTimeS=");
        sbA0k.append(this.chatdActiveRadioTimeS);
        sbA0k.append(", chatdTailRadioTimeS=");
        sbA0k.append(this.chatdTailRadioTimeS);
        sbA0k.append(", chatdRadioWakeupCount=");
        sbA0k.append(this.chatdRadioWakeupCount);
        return AnonymousClass001.A0f(sbA0k);
    }
}
