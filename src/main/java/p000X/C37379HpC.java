package p000X;

import android.widget.CompoundButton;

/* renamed from: X.HpC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37379HpC extends C37340HoD implements CompoundButton.OnCheckedChangeListener {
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
        }
    }
}
