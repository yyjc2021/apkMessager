package p000X;

import android.content.res.Resources;
import android.text.Spannable;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.6BF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BF implements InterfaceC22067Af3 {
    public static final C6BF A01 = new C6BF();
    public static final C273418w A00 = C273518x.A00(65574);

    @Override // p000X.InterfaceC22067Af3
    public boolean A5p(Spannable spannable, InterfaceC77103i2 interfaceC77103i2, int i, boolean z) {
        C24750yX.A0G(interfaceC77103i2, 0);
        return interfaceC77103i2.Bbq(spannable, 3) ? interfaceC77103i2.A7b(spannable, ((Resources) A00.A00.get()).getDimensionPixelSize(C01882._name_removed__res_0x7f19001a)) : z ? interfaceC77103i2.A6A(spannable) : interfaceC77103i2.A7c(spannable, i);
    }
}
