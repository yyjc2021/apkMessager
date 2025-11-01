package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109725Cp implements E7D {
    public C83K A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        C24750yX.A0G(e7d, 0);
        if (!(e7d instanceof C109725Cp)) {
            return false;
        }
        C109725Cp c109725Cp = (C109725Cp) e7d;
        return this.A01 == c109725Cp.A01 && this.A00 == c109725Cp.A00;
    }
}
