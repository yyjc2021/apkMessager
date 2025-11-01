package p000X;

import android.view.View;

/* renamed from: X.GuV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35568GuV implements UBW {
    public DialogC39082Ift A00;
    public UBW A01;

    @Override // p000X.UBW
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        this.A00.dismiss();
        UBW ubw = this.A01;
        if (ubw != null) {
            ubw.onClick(view);
        }
    }
}
