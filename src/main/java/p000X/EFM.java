package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EFM implements HQC {
    public InterfaceC76673fl A00;
    public final EFN A01 = new EFN(this);
    public final C208909wL A02 = (C208909wL) C272118f.A01(67496);

    @NeverInline
    public EFM(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    @Override // p000X.HQC
    public /* bridge */ /* synthetic */ String Ad4(Object obj) {
        return (String) ((C30246EEu) obj).A08(EF0.A00);
    }

    @Override // p000X.HQC
    public /* bridge */ /* synthetic */ ImmutableList B2N(Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        if (c30246EEu == null) {
            return ImmutableList.m410of();
        }
        ImmutableList immutableList = (ImmutableList) c30246EEu.A08(this.A01);
        return immutableList == null ? C18N.A0c() : immutableList;
    }

    @Override // p000X.HQC
    public /* bridge */ /* synthetic */ Object BNz(Object obj) {
        return obj;
    }
}
