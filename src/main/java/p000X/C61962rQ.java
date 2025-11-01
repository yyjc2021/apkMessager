package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61962rQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f128$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61962rQ(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f128$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
        this.A03 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f128$t) {
            case 0:
                C03G c03g = (C03G) this.A02;
                C479229a c479229a = new C479229a((C41681s6) this.A00);
                if (!c479229a.A05) {
                    throw AnonymousClass001.A0P("This ComponentScope already executed withResolveContext and cannot be reused");
                }
                c479229a.A05 = false;
                try {
                    c479229a.A02 = (C466623n) this.A01;
                    C1GB c1gbRender = ((C1H4) this.A03).render(c479229a);
                    c479229a.A02 = null;
                    c03g.element = new AnonymousClass297(c479229a.A03, c1gbRender, c479229a.A04);
                    break;
                } catch (Throwable th) {
                    c479229a.A02 = null;
                    throw th;
                }
            case 1:
                C45251ym c45251ym = (C45251ym) this.A02;
                C2TZ.A04(((C52202Sz) this.A03).A0A, (C873844v) this.A01, c45251ym, (List) this.A00);
                break;
            default:
                C3Jk c3Jk = new C3Jk(new C2YD(), C2YE.A00);
                c3Jk.A01(new C22428AlS(2, this.A00, this.A01, this.A02, this.A03));
                return c3Jk.A00();
        }
        return C0Es.A00;
    }
}
