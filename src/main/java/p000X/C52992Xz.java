package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2Xz */
/* loaded from: classes2.dex */
public final class C52992Xz extends C0JW implements C3d3 {
    public final ThreadKey A00;
    public final HeterogeneousMap A01;
    public final C44K A02;
    public final InterfaceC63682uU A03;
    public final boolean A04;
    public final InterfaceC90074Ie A05;

    public C52992Xz(ThreadKey threadKey, HeterogeneousMap heterogeneousMap, InterfaceC90074Ie interfaceC90074Ie, C44K c44k, InterfaceC63682uU interfaceC63682uU, boolean z) {
        C24750yX.A0G(interfaceC90074Ie, 2);
        C24750yX.A0G(interfaceC63682uU, 4);
        this.A00 = threadKey;
        this.A05 = interfaceC90074Ie;
        this.A02 = c44k;
        this.A03 = interfaceC63682uU;
        this.A04 = z;
        this.A01 = heterogeneousMap;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52992Xz) {
                C52992Xz c52992Xz = (C52992Xz) obj;
                if (!C24750yX.areEqual(this.A00, c52992Xz.A00) || !C24750yX.areEqual(this.A05, c52992Xz.A05) || !C24750yX.areEqual(this.A02, c52992Xz.A02) || !C24750yX.areEqual(this.A03, c52992Xz.A03) || this.A04 != c52992Xz.A04 || !C24750yX.areEqual(this.A01, c52992Xz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A05, C18N.A06(this.A00)))), this.A04));
    }
}
