package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.59u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1089959u implements InterfaceC163557ke {
    public BQQ A00;
    public MigColorScheme A01;

    @NeverInline
    public C1089959u(BQQ bqq, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A01 = migColorScheme;
        this.A00 = bqq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1089959u.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.storagemanagement.threadmanager.component.listitem.ThreadManagerListItem");
        C1089959u c1089959u = (C1089959u) interfaceC163557ke;
        return C24750yX.areEqual(this.A01, c1089959u.A01) && C24750yX.areEqual(this.A00, c1089959u.A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1089959u.class.hashCode();
    }
}
