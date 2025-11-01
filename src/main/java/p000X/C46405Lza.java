package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Set;

/* renamed from: X.Lza */
/* loaded from: classes9.dex */
public final class C46405Lza extends AbstractC120575mF {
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
        return "Messenger RTC Peek Promotion";
    }

    @Override // p000X.AbstractC120575mF
    public /* bridge */ /* synthetic */ Set A05() {
        return new SingletonImmutableSet(QuickPromotionDefinition.TemplateType.A07);
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "8470";
    }
}
