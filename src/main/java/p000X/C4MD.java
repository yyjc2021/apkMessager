package p000X;

import java.util.concurrent.Future;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4MD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4MD extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f344$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4MD(int i, Object obj, Object obj2) {
        super(1);
        this.f344$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f344$t) {
            case 0:
                Throwable th = (Throwable) obj;
                if (th instanceof AnonymousClass460) {
                    ((AbstractC44838L7w) this.A01).stop(((AnonymousClass460) th).reason);
                }
                ((Future) this.A00).cancel(false);
                break;
            case 1:
                C76883hb c76883hb = (C76883hb) this.A01;
                c76883hb.A02.invoke();
                C2J8 c2j8 = (C2J8) this.A00;
                C24750yX.A0G(c76883hb.A00, 0);
                C2J8.A0N(c2j8, "ai_voice_button", 14);
                break;
            default:
                C2J8 c2j82 = (C2J8) this.A00;
                C24750yX.A0G(((C76883hb) this.A01).A00, 0);
                C2J8.A0C(null, null, c2j82, "ai_voice_button", 1, 14);
                break;
        }
        return C0Es.A00;
    }
}
