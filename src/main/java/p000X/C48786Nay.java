package p000X;

import android.text.Editable;
import android.text.TextWatcher;

/* renamed from: X.Nay, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48786Nay implements TextWatcher {
    public String A00;
    public boolean A01;

    public C48786Nay(int i) {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.A01 || editable.toString().matches("[0-9]*") || this.A00 == null) {
            return;
        }
        this.A01 = true;
        editable.replace(0, editable.length(), this.A00);
        this.A01 = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.A01) {
            return;
        }
        this.A00 = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C48786Nay() {
    }
}
