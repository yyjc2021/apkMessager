package p000X;

/* renamed from: X.0J5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J5 extends AbstractC14600ds {
    public int ligerFullPowerTimeS;
    public int ligerLowPowerTimeS;
    public int ligerRequestCount;
    public long ligerRxBytes;
    public long ligerTxBytes;
    public int ligerWakeupCount;
    public int mqttFullPowerTimeS;
    public int mqttLowPowerTimeS;
    public int mqttRequestCount;
    public long mqttRxBytes;
    public long mqttTxBytes;
    public int mqttWakeupCount;
    public int proxygenActiveRadioTimeS;
    public int proxygenTailRadioTimeS;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC14600ds
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void A0A(C0J5 c0j5) {
        C24750yX.A0G(c0j5, 0);
        this.mqttFullPowerTimeS = c0j5.mqttFullPowerTimeS;
        this.mqttLowPowerTimeS = c0j5.mqttLowPowerTimeS;
        this.mqttTxBytes = c0j5.mqttTxBytes;
        this.mqttRxBytes = c0j5.mqttRxBytes;
        this.mqttRequestCount = c0j5.mqttRequestCount;
        this.mqttWakeupCount = c0j5.mqttWakeupCount;
        this.ligerFullPowerTimeS = c0j5.ligerFullPowerTimeS;
        this.ligerLowPowerTimeS = c0j5.ligerLowPowerTimeS;
        this.ligerTxBytes = c0j5.ligerTxBytes;
        this.ligerRxBytes = c0j5.ligerRxBytes;
        this.ligerRequestCount = c0j5.ligerRequestCount;
        this.ligerWakeupCount = c0j5.ligerWakeupCount;
        this.proxygenActiveRadioTimeS = c0j5.proxygenActiveRadioTimeS;
        this.proxygenTailRadioTimeS = c0j5.proxygenTailRadioTimeS;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C0J5 c0j5 = (C0J5) obj;
                if (this.mqttFullPowerTimeS != c0j5.mqttFullPowerTimeS || this.mqttLowPowerTimeS != c0j5.mqttLowPowerTimeS || this.mqttTxBytes != c0j5.mqttTxBytes || this.mqttRxBytes != c0j5.mqttRxBytes || this.mqttRequestCount != c0j5.mqttRequestCount || this.mqttWakeupCount != c0j5.mqttWakeupCount || this.ligerFullPowerTimeS != c0j5.ligerFullPowerTimeS || this.ligerLowPowerTimeS != c0j5.ligerLowPowerTimeS || this.ligerTxBytes != c0j5.ligerTxBytes || this.ligerRxBytes != c0j5.ligerRxBytes || this.ligerRequestCount != c0j5.ligerRequestCount || this.ligerWakeupCount != c0j5.ligerWakeupCount || this.proxygenActiveRadioTimeS != c0j5.proxygenActiveRadioTimeS || this.proxygenTailRadioTimeS != c0j5.proxygenTailRadioTimeS) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0J5 c0j5 = (C0J5) abstractC14600ds;
        C0J5 c0j52 = (C0J5) abstractC14600ds2;
        if (c0j52 == null) {
            c0j52 = new C0J5();
        }
        if (c0j5 == null) {
            c0j52.A0A(this);
            return c0j52;
        }
        c0j52.mqttFullPowerTimeS = this.mqttFullPowerTimeS - c0j5.mqttFullPowerTimeS;
        c0j52.mqttLowPowerTimeS = this.mqttLowPowerTimeS - c0j5.mqttLowPowerTimeS;
        c0j52.mqttTxBytes = this.mqttTxBytes - c0j5.mqttTxBytes;
        c0j52.mqttRxBytes = this.mqttRxBytes - c0j5.mqttRxBytes;
        c0j52.mqttRequestCount = this.mqttRequestCount - c0j5.mqttRequestCount;
        c0j52.mqttWakeupCount = this.mqttWakeupCount - c0j5.mqttWakeupCount;
        c0j52.ligerFullPowerTimeS = this.ligerFullPowerTimeS - c0j5.ligerFullPowerTimeS;
        c0j52.ligerLowPowerTimeS = this.ligerLowPowerTimeS - c0j5.ligerLowPowerTimeS;
        c0j52.ligerTxBytes = this.ligerTxBytes - c0j5.ligerTxBytes;
        c0j52.ligerRxBytes = this.ligerRxBytes - c0j5.ligerRxBytes;
        c0j52.ligerRequestCount = this.ligerRequestCount - c0j5.ligerRequestCount;
        c0j52.ligerWakeupCount = this.ligerWakeupCount - c0j5.ligerWakeupCount;
        c0j52.proxygenActiveRadioTimeS = this.proxygenActiveRadioTimeS - c0j5.proxygenActiveRadioTimeS;
        c0j52.proxygenTailRadioTimeS = this.proxygenTailRadioTimeS - c0j5.proxygenTailRadioTimeS;
        return c0j52;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0J5 c0j5 = (C0J5) abstractC14600ds;
        C0J5 c0j52 = (C0J5) abstractC14600ds2;
        if (c0j52 == null) {
            c0j52 = new C0J5();
        }
        if (c0j5 == null) {
            c0j52.A0A(this);
            return c0j52;
        }
        c0j52.mqttFullPowerTimeS = this.mqttFullPowerTimeS + c0j5.mqttFullPowerTimeS;
        c0j52.mqttLowPowerTimeS = this.mqttLowPowerTimeS + c0j5.mqttLowPowerTimeS;
        c0j52.mqttTxBytes = this.mqttTxBytes + c0j5.mqttTxBytes;
        c0j52.mqttRxBytes = this.mqttRxBytes + c0j5.mqttRxBytes;
        c0j52.mqttRequestCount = this.mqttRequestCount + c0j5.mqttRequestCount;
        c0j52.mqttWakeupCount = this.mqttWakeupCount + c0j5.mqttWakeupCount;
        c0j52.ligerFullPowerTimeS = this.ligerFullPowerTimeS + c0j5.ligerFullPowerTimeS;
        c0j52.ligerLowPowerTimeS = this.ligerLowPowerTimeS + c0j5.ligerLowPowerTimeS;
        c0j52.ligerTxBytes = this.ligerTxBytes + c0j5.ligerTxBytes;
        c0j52.ligerRxBytes = this.ligerRxBytes + c0j5.ligerRxBytes;
        c0j52.ligerRequestCount = this.ligerRequestCount + c0j5.ligerRequestCount;
        c0j52.ligerWakeupCount = this.ligerWakeupCount + c0j5.ligerWakeupCount;
        c0j52.proxygenActiveRadioTimeS = this.proxygenActiveRadioTimeS + c0j5.proxygenActiveRadioTimeS;
        c0j52.proxygenTailRadioTimeS = this.proxygenTailRadioTimeS + c0j5.proxygenTailRadioTimeS;
        return c0j52;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A01(this.ligerRxBytes, AnonymousClass002.A01(this.ligerTxBytes, (((((((AnonymousClass002.A01(this.mqttRxBytes, AnonymousClass002.A01(this.mqttTxBytes, ((this.mqttFullPowerTimeS * 31) + this.mqttLowPowerTimeS) * 31)) + this.mqttRequestCount) * 31) + this.mqttWakeupCount) * 31) + this.ligerFullPowerTimeS) * 31) + this.ligerLowPowerTimeS) * 31)) + this.ligerRequestCount) * 31) + this.ligerWakeupCount) * 31) + this.proxygenActiveRadioTimeS) * 31) + this.proxygenTailRadioTimeS;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProxygenMetrics{mqttFullPowerTimeS=");
        sbA0k.append(this.mqttFullPowerTimeS);
        sbA0k.append(", mqttLowPowerTimeS=");
        sbA0k.append(this.mqttLowPowerTimeS);
        sbA0k.append(", mqttTxBytes=");
        sbA0k.append(this.mqttTxBytes);
        sbA0k.append(", mqttRxBytes=");
        sbA0k.append(this.mqttRxBytes);
        sbA0k.append(", mqttRequestCount=");
        sbA0k.append(this.mqttRequestCount);
        sbA0k.append(", mqttWakeupCount=");
        sbA0k.append(this.mqttWakeupCount);
        sbA0k.append(", ligerFullPowerTimeS=");
        sbA0k.append(this.ligerFullPowerTimeS);
        sbA0k.append(", ligerLowPowerTimeS=");
        sbA0k.append(this.ligerLowPowerTimeS);
        sbA0k.append(", ligerTxBytes=");
        sbA0k.append(this.ligerTxBytes);
        sbA0k.append(", ligerRxBytes=");
        sbA0k.append(this.ligerRxBytes);
        sbA0k.append(", ligerRequestCount=");
        sbA0k.append(this.ligerRequestCount);
        sbA0k.append(", ligerWakeupCount=");
        sbA0k.append(this.ligerWakeupCount);
        sbA0k.append(", proxygenActiveRadioTimeS=");
        sbA0k.append(this.proxygenActiveRadioTimeS);
        sbA0k.append(", proxygenTailRadioTimeS=");
        sbA0k.append(this.proxygenTailRadioTimeS);
        return AnonymousClass001.A0f(sbA0k);
    }
}
