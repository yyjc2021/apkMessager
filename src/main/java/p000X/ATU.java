package p000X;

import com.facebook.expression.activities.effect.EffectActivity;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ATU implements Runnable {
    public static final String __redex_internal_original_name = "EffectActivity$5";
    public final /* synthetic */ EffectActivity A00;
    public final /* synthetic */ C1917391q A01;
    public final /* synthetic */ ImmutableList A02;

    public ATU(EffectActivity effectActivity, C1917391q c1917391q, ImmutableList immutableList) {
        this.A00 = effectActivity;
        this.A01 = c1917391q;
        this.A02 = immutableList;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1917391q c1917391q = this.A01;
        ImmutableList immutableList = this.A02;
        C24750yX.A0G(immutableList, 0);
        for (AbstractC200779fq abstractC200779fq : c1917391q.A01) {
            if (abstractC200779fq instanceof C175588Hm) {
                ((C175588Hm) abstractC200779fq).A00.A01 = immutableList;
            } else {
                AnonymousClass932 anonymousClass932 = (AnonymousClass932) abstractC200779fq;
                if (2 - anonymousClass932.f634$t == 0) {
                    C9AM c9am = (C9AM) anonymousClass932.A00;
                    C8JB c8jbA0i = AbstractC165627oS.A0i(c9am);
                    c9am.A0C(c8jbA0i.A0A(c8jbA0i.A0C()), C9YI.A03);
                }
            }
        }
    }
}
