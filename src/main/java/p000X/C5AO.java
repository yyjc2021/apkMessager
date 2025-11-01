package p000X;

import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;

/* renamed from: X.5AO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AO implements InterfaceC163557ke {
    public int A00;
    public int A01;
    public C0X0 A02;
    public InterfaceC44436Kwe A03;
    public ReplyEntry A04;
    public MigColorScheme A05;
    public String A06;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || interfaceC163557ke.getClass() != C5AO.class) {
            return false;
        }
        C5AO c5ao = (C5AO) interfaceC163557ke;
        return Objects.equal(this.A05, c5ao.A05) && Objects.equal(this.A04, c5ao.A04) && Objects.equal(Integer.valueOf(this.A00), Integer.valueOf(c5ao.A00)) && Objects.equal(Integer.valueOf(this.A01), Integer.valueOf(c5ao.A01)) && Objects.equal(this.A03, c5ao.A03) && Objects.equal(this.A02, c5ao.A02) && Objects.equal(this.A06, c5ao.A06);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return 0L;
    }
}
