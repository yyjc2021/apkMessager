package p000X;

import android.content.res.Resources;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

/* renamed from: X.HpT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37391HpT extends SwitchCompat implements CompoundButton.OnCheckedChangeListener {
    public C89744Gn A00;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        C24750yX.A0G(compoundButton, 0);
        C89744Gn c89744Gn = this.A00;
        if (c89744Gn != null) {
            C40709JPc c40709JPc = new C40709JPc();
            c40709JPc.A00 = compoundButton;
            c40709JPc.A01 = z;
            c89744Gn.A00(c40709JPc);
            if (compoundButton.isEnabled() && C18N.A1X(C41868Jqo.A00(), 72341886513586006L)) {
                AbstractC41812Jo5.A02(compoundButton, z ? C0RG.A00 : C0RG.A01);
            }
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) throws Resources.NotFoundException {
        boolean zIsChecked = isChecked();
        super.setChecked(z);
        if (zIsChecked == z || !isEnabled() || isClickable() || !C18N.A1X(C41868Jqo.A00(), 72341886513586006L)) {
            return;
        }
        AbstractC41812Jo5.A02(this, z ? C0RG.A00 : C0RG.A01);
    }
}
