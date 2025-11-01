package p000X;

import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DlA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29014DlA extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1434$t;
    public int A00;
    public Object A01;
    public final double A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29014DlA(Object obj, InterfaceC09350Kg interfaceC09350Kg, double d, int i) {
        super(2, interfaceC09350Kg);
        this.f1434$t = i;
        this.A03 = obj;
        this.A02 = d;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C29014DlA c29014DlA = new C29014DlA(this.A03, interfaceC09350Kg, this.A02, AbstractC22358AkJ.A1Z(this.f1434$t) ? 1 : 0);
        c29014DlA.A01 = obj;
        return c29014DlA;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29014DlA) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object value;
        BR9 br9;
        boolean z;
        InterfaceC17470kT interfaceC17470kT;
        if (this.f1434$t != 0) {
            C0AY c0ay = C0AY.A02;
            int i = this.A00;
            if (i == 0) {
                C0AX.A01(obj);
                interfaceC17470kT = (InterfaceC17470kT) this.A01;
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) this.A03;
                long j = (long) this.A02;
                this.A01 = interfaceC17470kT;
                this.A00 = 1;
                obj = MetaAiThreadSummaryRepository.A00(metaAiThreadSummaryRepository, this, 50, j);
                if (obj == c0ay) {
                    return c0ay;
                }
            } else if (i != 1) {
                C0AX.A01(obj);
            } else {
                interfaceC17470kT = (InterfaceC17470kT) this.A01;
                C0AX.A01(obj);
            }
            this.A01 = null;
            this.A00 = 2;
            if (interfaceC17470kT.emit(obj, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (this.A00 != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            C0BU c0bu = (C0BU) this.A01;
            int i2 = c0bu.A00;
            BTR btr = (BTR) c0bu.A01;
            C23139Axq c23139Axq = (C23139Axq) this.A03;
            C0WC c0wc = c23139Axq.A0D;
            do {
                value = c0wc.getValue();
                br9 = (BR9) value;
                z = br9.A04;
            } while (!c0wc.AH4(value, BR9.A00(null, btr.A01, br9.A01, i2 + 1, z)));
            Number number = (Number) btr.A00;
            if (number != null) {
                double d = this.A02;
                long jLongValue = number.longValue();
                C23139Axq.A0H.put(Double.valueOf(d), number);
                C0WC c0wc2 = c23139Axq.A0C;
                while (!c0wc2.AH4(c0wc2.getValue(), new C23917BQu(jLongValue, 0))) {
                }
            }
        }
        return C0Es.A00;
    }
}
