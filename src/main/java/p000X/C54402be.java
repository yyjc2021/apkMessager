package p000X;

import android.text.style.AbsoluteSizeSpan;
import android.text.style.TypefaceSpan;
import java.util.List;

/* renamed from: X.2be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54402be implements InterfaceC89164Ds {
    public final int A00;

    public C54402be(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC89164Ds
    public List ALt(JTX jtx) {
        return AbstractC16250gj.A1H(new TypefaceSpan("monospace"), new AbsoluteSizeSpan(this.A00));
    }
}
