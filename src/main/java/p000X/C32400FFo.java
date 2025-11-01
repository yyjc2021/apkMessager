package p000X;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* renamed from: X.FFo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32400FFo extends HTS {
    public int A00;
    public View.OnClickListener A01;
    public Button A02;
    public TextView A03;

    public final void setTextColor(int i) {
        this.A03.setTextColor(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
