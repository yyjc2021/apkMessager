package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.577, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass577 implements InterfaceC163557ke {
    public InterfaceC163557ke A00;
    public UBW A01;
    public C27506CwL A02;
    public MigColorScheme A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public Integer A06;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || interfaceC163557ke.getClass() != AnonymousClass577.class) {
            return false;
        }
        AnonymousClass577 anonymousClass577 = (AnonymousClass577) interfaceC163557ke;
        return AbstractC152607Bw.A00(this.A05, anonymousClass577.A05) && AbstractC152607Bw.A00(this.A04, anonymousClass577.A04) && this.A00.Bak(anonymousClass577.A00) && Objects.equal(this.A03, anonymousClass577.A03);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00.getId();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("listItem", this.A00.toString());
        return stringHelper.toString();
    }
}
