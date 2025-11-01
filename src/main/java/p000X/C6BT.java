package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;

/* renamed from: X.6BT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BT extends AbstractC187088rA {
    public final long A00;
    public final Uri A01;
    public final WaveformData A02;
    public final boolean A03;
    public final InterfaceC21902AcM A04;

    public C6BT(C130836Dn c130836Dn) {
        super(c130836Dn);
        this.A04 = C5W3.A04;
        Uri uri = c130836Dn.A01;
        if (uri == null) {
            throw C18N.A0j();
        }
        this.A01 = uri;
        this.A00 = c130836Dn.A00;
        this.A02 = c130836Dn.A02;
        this.A03 = c130836Dn.A03;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C130836Dn c130836Dn = new C130836Dn(this);
        c130836Dn.A01 = this.A01;
        c130836Dn.A00 = this.A00;
        c130836Dn.A02 = this.A02;
        c130836Dn.A03 = this.A03;
        return c130836Dn;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C6BT;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A04;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6BT) {
                C6BT c6bt = (C6BT) obj;
                if (this.A00 != c6bt.A00 || !C24750yX.areEqual(this.A01, c6bt.A01) || !C24750yX.areEqual(this.A02, c6bt.A02) || this.A03 != c6bt.A03 || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.A01.hashCode()) * 31;
        long j = this.A00;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        WaveformData waveformData = this.A02;
        return ((i + (waveformData != null ? waveformData.hashCode() : 0)) * 31) + AbstractC56782gY.A02(this.A03);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[AudioMessage uri=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC36434HSp.A00(12));
        sbA0k.append(this.A00);
        sbA0k.append(", waveformData=");
        sbA0k.append(AbstractC93754aD.A0s(this.A02));
        sbA0k.append(", isHeard=");
        sbA0k.append(this.A03);
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
