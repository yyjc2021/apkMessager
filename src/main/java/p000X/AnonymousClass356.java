package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableSet;
import java.util.Set;

/* renamed from: X.356 */
/* loaded from: classes2.dex */
public final class AnonymousClass356 extends AbstractC120575mF {
    public C1Ae A00;

    @Override // p000X.AbstractC120575mF
    public long A01() {
        return 0L;
    }

    @Override // p000X.AbstractC120575mF
    public Intent A02(Context context) {
        return new Intent();
    }

    @Override // p000X.AbstractC120575mF
    public String A04() {
        return "Messenger Android Me Settings Banner";
    }

    @Override // p000X.AbstractC120575mF
    public /* bridge */ /* synthetic */ Set A05() {
        ImmutableSet immutableSetA04 = ImmutableSet.A04(QuickPromotionDefinition.TemplateType.A0L, QuickPromotionDefinition.TemplateType.A0h, QuickPromotionDefinition.TemplateType.A0j);
        C24750yX.A0C(immutableSetA04);
        return immutableSetA04;
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "10508";
    }
}
