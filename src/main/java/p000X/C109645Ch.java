package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109645Ch implements E7D {
    public int A00;
    public MigColorScheme A01;
    public ImmutableList A02;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        C24750yX.A0G(e7d, 0);
        if (!(e7d instanceof C109645Ch)) {
            return false;
        }
        C109645Ch c109645Ch = (C109645Ch) e7d;
        return this.A00 == c109645Ch.A00 && Objects.equal(this.A02, c109645Ch.A02) && Objects.equal(this.A01, c109645Ch.A01);
    }
}
