package p000X;

import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sO */
/* loaded from: classes5.dex */
public final class C187708sO implements Consumer {

    /* renamed from: $t */
    public final int f524$t;
    public final Object A00;

    public C187708sO(Object obj, int i) {
        this.f524$t = i;
        this.A00 = obj;
    }

    @Override // java.util.function.Consumer
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        AbstractC1727184t abstractC1727184t;
        boolean zA07;
        if (this.f524$t != 0) {
            ((Function1) this.A00).invoke(obj);
            return;
        }
        Number number = (Number) obj;
        if (number == null || number.intValue() != 1) {
            abstractC1727184t = (AbstractC1727184t) this.A00;
            if (!abstractC1727184t.A06) {
                return;
            }
            if (abstractC1727184t.A05) {
                abstractC1727184t.A05();
            }
            zA07 = false;
            abstractC1727184t.A06 = false;
        } else {
            abstractC1727184t = (AbstractC1727184t) this.A00;
            abstractC1727184t.A06 = true;
            zA07 = abstractC1727184t.A07();
        }
        abstractC1727184t.A05 = zA07;
    }
}
