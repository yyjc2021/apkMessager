package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2us */
/* loaded from: classes2.dex */
public final class C63842us implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f251$t;
    public final Object A00;

    public C63842us(Object obj, int i) {
        this.f251$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0027  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        boolean z;
        switch (this.f251$t) {
            case 0:
            case 1:
                break;
            case 2:
                C79B c79b = ((C102364qE) this.A00).A02;
                if (c79b.A0F()) {
                    z = c79b.A0G();
                }
                return Boolean.valueOf(z);
            case 3:
                C5KK.A00((C5KJ) this.A00);
                break;
            case 4:
            case 5:
            default:
                return C3D5.A00((C06T) this.A00).get("extra");
            case 6:
                return C272118f.A01(((C56S) this.A00).A02.A00.Ac4(2324153872135837929L) ? 16439 : 16431);
            case 7:
                return ((ECS) this.A00).mResultSet.getString(0, 194);
            case 8:
                return ((ECS) this.A00).mResultSet.getString(0, 207);
            case 9:
                return ((ECS) this.A00).mResultSet.getString(0, 192);
            case 10:
                return ((ECS) this.A00).mResultSet.getString(0, 61);
            case 11:
                C6SR c6sr = (C6SR) this.A00;
                return ((C127485zZ) new C271918d(101013).get()).A00(c6sr.A07, c6sr.A0F, 5512287, "orcatv_scroll_perf");
            case 12:
                return ((InterfaceC89454Ff) this.A00).ArM();
        }
        return C0Es.A00;
    }
}
