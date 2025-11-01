package p000X;

/* renamed from: X.0J8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J8 extends AbstractC14600ds {
    public int acraActiveRadioTimeS;
    public int acraRadioWakeupCount;
    public int acraTailRadioTimeS;
    public long acraTxBytes;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC14600ds
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void A0A(C0J8 c0j8) {
        C24750yX.A0G(c0j8, 0);
        this.acraActiveRadioTimeS = c0j8.acraActiveRadioTimeS;
        this.acraTailRadioTimeS = c0j8.acraTailRadioTimeS;
        this.acraRadioWakeupCount = c0j8.acraRadioWakeupCount;
        this.acraTxBytes = c0j8.acraTxBytes;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C0J8 c0j8 = (C0J8) obj;
                if (this.acraActiveRadioTimeS != c0j8.acraActiveRadioTimeS || this.acraTailRadioTimeS != c0j8.acraTailRadioTimeS || this.acraRadioWakeupCount != c0j8.acraRadioWakeupCount || this.acraTxBytes != c0j8.acraTxBytes) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0J8 c0j8 = (C0J8) abstractC14600ds;
        C0J8 c0j82 = (C0J8) abstractC14600ds2;
        if (c0j82 == null) {
            c0j82 = new C0J8();
        }
        if (c0j8 == null) {
            c0j82.A0A(this);
            return c0j82;
        }
        c0j82.acraActiveRadioTimeS = this.acraActiveRadioTimeS - c0j8.acraActiveRadioTimeS;
        c0j82.acraTailRadioTimeS = this.acraTailRadioTimeS - c0j8.acraTailRadioTimeS;
        c0j82.acraRadioWakeupCount = this.acraRadioWakeupCount - c0j8.acraRadioWakeupCount;
        c0j82.acraTxBytes = this.acraTxBytes - c0j8.acraTxBytes;
        return c0j82;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0J8 c0j8 = (C0J8) abstractC14600ds;
        C0J8 c0j82 = (C0J8) abstractC14600ds2;
        if (c0j82 == null) {
            c0j82 = new C0J8();
        }
        if (c0j8 == null) {
            c0j82.A0A(this);
            return c0j82;
        }
        c0j82.acraActiveRadioTimeS = this.acraActiveRadioTimeS + c0j8.acraActiveRadioTimeS;
        c0j82.acraTailRadioTimeS = this.acraTailRadioTimeS + c0j8.acraTailRadioTimeS;
        c0j82.acraRadioWakeupCount = this.acraRadioWakeupCount + c0j8.acraRadioWakeupCount;
        c0j82.acraTxBytes = this.acraTxBytes + c0j8.acraTxBytes;
        return c0j82;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.acraTxBytes, ((((((super.hashCode() * 31) + this.acraActiveRadioTimeS) * 31) + this.acraTailRadioTimeS) * 31) + this.acraRadioWakeupCount) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AcraRadioMetrics{acraActiveRadioTimeS=");
        sbA0k.append(this.acraActiveRadioTimeS);
        sbA0k.append(", acraTailRadioTimeS=");
        sbA0k.append(this.acraTailRadioTimeS);
        sbA0k.append(", acraRadioWakeupCount=");
        sbA0k.append(this.acraRadioWakeupCount);
        sbA0k.append(", acraTxBytes=");
        return AnonymousClass002.A09(sbA0k, this.acraTxBytes);
    }
}
