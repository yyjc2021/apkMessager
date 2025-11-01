package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.xapp.messaging.composer.text.event.AfterTextChangedEvent;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;

/* renamed from: X.71l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1511371l implements TextWatcher {
    public final C137236bs A00;

    public C1511371l(C137236bs c137236bs) {
        this.A00 = c137236bs;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        AbstractC167517se.A02(this.A00, AfterTextChangedEvent.A03);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        AbstractC167517se.A02(this.A00, TextChangedEventInternal.A03);
    }
}
