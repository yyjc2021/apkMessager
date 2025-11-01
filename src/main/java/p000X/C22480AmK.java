package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.AmK */
/* loaded from: classes6.dex */
public final class C22480AmK extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f945$t;
    public final int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22480AmK(Object obj, String str, int i, int i2) {
        super(0);
        this.f945$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f945$t) {
            case 0:
                C1T1 c1t1 = (C1T1) this.A01;
                int i = this.A00;
                if (C1T1.A05(c1t1, i)) {
                    C1T1.A00(c1t1).markerPoint(729351308, i, this.A02);
                    break;
                }
                break;
            case 1:
                AbstractC65232xP abstractC65232xP = (AbstractC65232xP) this.A01;
                abstractC65232xP.A01.flowAnnotate(abstractC65232xP.A00, this.A02, this.A00);
                break;
            default:
                DAM dam = (DAM) this.A01;
                EBO ebo = dam.A09;
                int i2 = this.A00;
                ebo.CqE(this.A02, i2, EBO.A00(ebo), false);
                ebo.D4p(i2, EBO.A00(ebo), dam.A0B.getValue());
                if (ebo.BCr().A01 > i2 || ebo.BCr().A00 > i2) {
                    ebo.D4U(i2, i2);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
