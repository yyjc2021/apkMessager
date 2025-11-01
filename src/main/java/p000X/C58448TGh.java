package p000X;

/* renamed from: X.TGh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58448TGh {
    public float A00 = 0.0f;
    public boolean A02 = true;
    public QMI A01 = null;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58448TGh) {
                C58448TGh c58448TGh = (C58448TGh) obj;
                if (Float.compare(this.A00, c58448TGh.A00) != 0 || this.A02 != c58448TGh.A02 || !C24750yX.areEqual(this.A01, c58448TGh.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC56782gY.A01(AbstractC36435HSq.A09(this.A00), this.A02) + AnonymousClass001.A00(this.A01)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RowColumnParentData(weight=");
        sbA0k.append(this.A00);
        sbA0k.append(", fill=");
        sbA0k.append(this.A02);
        sbA0k.append(", crossAxisAlignment=");
        sbA0k.append(this.A01);
        sbA0k.append(", flowLayoutData=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
