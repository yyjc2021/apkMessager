package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dj1 */
/* loaded from: classes6.dex */
public final class C28926Dj1 implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f1406$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C28926Dj1(List list, Function1 function1, int i) {
        this.f1406$t = i;
        switch (i) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 8:
                this.A01 = function1;
                this.A00 = list;
                break;
            case 1:
            case 3:
            case 5:
            case 7:
            default:
                this.A00 = function1;
                this.A01 = list;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA01;
        Function1 function1;
        Object obj2;
        switch (this.f1406$t) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 8:
                iA01 = AnonymousClass001.A01(obj);
                function1 = (Function1) this.A01;
                obj2 = this.A00;
                break;
            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
            case 10:
            default:
                iA01 = AnonymousClass001.A01(obj);
                function1 = (Function1) this.A00;
                obj2 = this.A01;
                break;
            case 11:
                CVT cvt = ((C25301BuP) this.A00).A01;
                View view = ((C4b5) obj).A00;
                C18P.A1I(cvt, view);
                cvt.A02.onClick(view);
                return C0Es.A00;
            case 12:
                AbstractC22352AkD.A1R(this.A01);
                return null;
        }
        return function1.invoke(AbstractC22352AkD.A0o(obj2, iA01));
    }

    public C28926Dj1(Object obj, Object obj2, int i) {
        this.f1406$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
