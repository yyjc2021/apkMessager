package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;

/* renamed from: X.59V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59V implements InterfaceC163557ke {
    public long A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || interfaceC163557ke.getClass() != C59V.class) {
            return false;
        }
        C59V c59v = (C59V) interfaceC163557ke;
        return this.A00 == c59v.A00 && Objects.equal(this.A01, c59v.A01) && Objects.equal(this.A04, c59v.A04) && Objects.equal(this.A03, c59v.A03) && Objects.equal(this.A02, c59v.A02);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }
}
