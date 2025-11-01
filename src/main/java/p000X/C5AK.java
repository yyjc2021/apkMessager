package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.5AK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AK implements InterfaceC163557ke {
    public InterfaceC21978Adb A00;
    public MigColorScheme A01;
    public QuickPromotionDefinition.Creative A02;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        C5AK c5ak = interfaceC163557ke instanceof C5AK ? (C5AK) interfaceC163557ke : null;
        return c5ak != null && C24750yX.areEqual(this.A01, c5ak.A01) && C24750yX.areEqual(this.A00, c5ak.A00) && C24750yX.areEqual(this.A02, c5ak.A02);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C5AK.class.hashCode();
    }
}
