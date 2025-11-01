package p000X;

import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;

/* renamed from: X.700, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass700 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final ActivateEvent A03;

    public AnonymousClass700(ActivateEvent activateEvent, int i, int i2, int i3) {
        this.A03 = activateEvent;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass700) {
                AnonymousClass700 anonymousClass700 = (AnonymousClass700) obj;
                if (!C24750yX.areEqual(this.A03, anonymousClass700.A03) || this.A00 != anonymousClass700.A00 || this.A01 != anonymousClass700.A01 || this.A02 != anonymousClass700.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C2N6.A03(this.A03) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }
}
