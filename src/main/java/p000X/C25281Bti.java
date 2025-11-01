package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

@Deprecated
/* renamed from: X.Bti, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25281Bti extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A00;

    public C25281Bti() {
        super("MigBottomSheetHandleComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A00;
        C24750yX.A0I(c41681s6, migColorScheme);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        Context context = c41681s6.A0C;
        anonymousClass273A00.A19(context.getResources().getDimensionPixelSize(2132344832));
        anonymousClass273A00.A1J(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b));
        anonymousClass273A00.A1Q(AbstractC50172Iv.A05(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190008), migColorScheme.AbF()));
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
