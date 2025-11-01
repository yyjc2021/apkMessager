package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109625Cf implements E7D {
    public int A00;
    public EnumC34141dR A01;
    public U9Q A02;
    public U9Q A03;
    public MigColorScheme A04;
    public Integer A05;
    public String A06;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(e7d, 0), C109625Cf.class)) {
            return false;
        }
        C109625Cf c109625Cf = (C109625Cf) e7d;
        return this.A01 == c109625Cf.A01 && this.A05 == c109625Cf.A05 && C24750yX.areEqual(this.A04, c109625Cf.A04) && C24750yX.areEqual(this.A03, c109625Cf.A03) && C24750yX.areEqual(this.A02, c109625Cf.A02);
    }
}
