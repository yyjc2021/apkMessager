package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LFj extends AbstractC120575mF {
    public final C1Ae A00;

    public LFj(C1Ae c1Ae) {
        super(ECJ.A04(c1Ae));
        this.A00 = c1Ae;
    }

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
        return "Messenger Android Community Channel List Banner";
    }

    @Override // p000X.AbstractC120575mF
    public Set A05() {
        return new SingletonImmutableSet(QuickPromotionDefinition.TemplateType.A08);
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "9821";
    }
}
