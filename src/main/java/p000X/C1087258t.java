package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;

/* renamed from: X.58t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1087258t implements InterfaceC163557ke {
    public MigColorScheme A00;
    public CharSequence A01;
    public CharSequence A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || interfaceC163557ke.getClass() != C1087258t.class) {
            return false;
        }
        C1087258t c1087258t = (C1087258t) interfaceC163557ke;
        return Objects.equal(this.A00, c1087258t.A00) && Objects.equal(this.A02, c1087258t.A02) && Objects.equal(this.A01, c1087258t.A01);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return 0L;
    }
}
