package p000X;

import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.Reference;

/* renamed from: X.HqQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37425HqQ extends AbstractC52803Pte {
    public Reference A00;

    @Override // p000X.AbstractC52803Pte
    public void A00() {
        SwitchCompat switchCompat = (SwitchCompat) this.A00.get();
        if (switchCompat != null) {
            SwitchCompat.A07(switchCompat, switchCompat.A0J);
            SwitchCompat.A06(switchCompat, switchCompat.A0I);
            switchCompat.requestLayout();
        }
    }

    @Override // p000X.AbstractC52803Pte
    public void A01() {
        SwitchCompat switchCompat = (SwitchCompat) this.A00.get();
        if (switchCompat != null) {
            SwitchCompat.A07(switchCompat, switchCompat.A0J);
            SwitchCompat.A06(switchCompat, switchCompat.A0I);
            switchCompat.requestLayout();
        }
    }
}
