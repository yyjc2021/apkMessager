package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableSet;
import java.util.Set;

/* renamed from: X.5jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C119195jf {
    public final QuickPromotionDefinition A00;
    public final Set A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C119195jf(QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(quickPromotionDefinition, 1);
        this.A00 = quickPromotionDefinition;
        ImmutableSet immutableSetA08 = ImmutableSet.A08(quickPromotionDefinition.triggers);
        C24750yX.A0C(immutableSetA08);
        this.A01 = immutableSetA08;
        this.A03 = AnonymousClass016.A01(new C186638qM(this, 24));
        this.A02 = AnonymousClass016.A01(new C186638qM(this, 23));
    }

    public boolean A00() {
        return this.A00.A01.contains(QuickPromotionDefinition.Attribute.A04);
    }
}
