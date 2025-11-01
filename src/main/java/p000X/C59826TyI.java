package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.TyI */
/* loaded from: classes11.dex */
public final class C59826TyI implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3439$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59826TyI(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f3439$t = i2;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A03 = obj;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C58448TGh c58448TGh;
        QMI qmi;
        if (this.f3439$t != 0) {
            Object obj2 = this.A01;
            TEP tep = (TEP) this.A02;
            C56375S3u c56375S3u = (C56375S3u) this.A03;
            int i = this.A00;
            if (obj == obj2) {
                throw AnonymousClass001.A0P("A derived state calculation cannot read itself");
            }
            if (obj instanceof UA8) {
                c56375S3u.A08(obj, Math.min(tep.A00 - i, c56375S3u.A06(obj, Integer.MAX_VALUE)));
            }
        } else {
            TUX[] tuxArr = (TUX[]) this.A01;
            C58703TbF c58703TbF = (C58703TbF) this.A02;
            int i2 = this.A00;
            int[] iArr = (int[]) this.A03;
            AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
            int length = tuxArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                TUX tux = tuxArr[i3];
                int i5 = i4 + 1;
                C24750yX.A0F(tux);
                Object objB4Q = tux.B4Q();
                abstractC58758TcA.A06(tux, 0.0f, iArr[i4], (!(objB4Q instanceof C58448TGh) || (c58448TGh = (C58448TGh) objB4Q) == null || (qmi = c58448TGh.A01) == null) ? AbstractC36435HSq.A0A(AbstractC36435HSq.A01(i2 - tux.A00), 1.0f + ((C58637TaA) c58703TbF.A01).A00) : qmi.A00(EnumC56738STv.A02, i2 - tux.A00));
                i3++;
                i4 = i5;
            }
        }
        return C0Es.A00;
    }
}
