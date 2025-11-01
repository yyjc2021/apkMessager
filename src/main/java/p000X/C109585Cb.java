package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109585Cb extends AbstractC156937Xd implements E7D {
    public MigColorScheme A00;
    public String A01;
    public boolean A02;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        C24750yX.A0G(e7d, 0);
        if (!(e7d instanceof C109585Cb)) {
            return false;
        }
        C109585Cb c109585Cb = (C109585Cb) e7d;
        return this.A02 == c109585Cb.A02 && C24750yX.areEqual(this.A00, c109585Cb.A00);
    }
}
