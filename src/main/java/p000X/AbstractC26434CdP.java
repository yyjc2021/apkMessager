package p000X;

/* renamed from: X.CdP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26434CdP {
    public static final int A00(InterfaceC77103i2 interfaceC77103i2, CharSequence charSequence, boolean z) {
        C24750yX.A0G(interfaceC77103i2, 3);
        if (charSequence == null || charSequence.length() == 0) {
            return 0;
        }
        return (!z || AbstractC18130li.A0A(charSequence).length() < 2 || interfaceC77103i2.Bbq(charSequence, 1)) ? 1 : 2;
    }
}
