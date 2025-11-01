package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableSet;
import java.util.Set;

/* renamed from: X.LzZ */
/* loaded from: classes9.dex */
public final class C46404LzZ extends AbstractC120575mF {
    public C1Ae A00;

    @Override // p000X.AbstractC120575mF
    public long A01() {
        return 0L;
    }

    @Override // p000X.AbstractC120575mF
    public Intent A02(Context context) {
        return AbstractC76803hP.A03();
    }

    @Override // p000X.AbstractC120575mF
    public String A04() {
        return "Messenger Recent Thread List Banner";
    }

    @Override // p000X.AbstractC120575mF
    public /* bridge */ /* synthetic */ Set A05() {
        ImmutableSet immutableSetA03 = ImmutableSet.A03(QuickPromotionDefinition.TemplateType.A08, QuickPromotionDefinition.TemplateType.A09);
        C24750yX.A0C(immutableSetA03);
        return immutableSetA03;
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "4408";
    }
}
