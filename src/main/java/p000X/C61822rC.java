package p000X;

import androidx.fragment.app.Fragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rC */
/* loaded from: classes2.dex */
public final class C61822rC extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f114$t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C61822rC(int i, int i2, Object obj) {
        super(0);
        this.f114$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f114$t) {
            case 0:
                ((C48602Cc) this.A01).A00 = this.A00;
                break;
            case 1:
                List listA0B = ((C34061dI) this.A01).A00.A0U.A0B();
                C24750yX.A0C(listA0B);
                int i = this.A00;
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA0B) {
                    if (((Fragment) obj).mFragmentId == i) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (!((Fragment) next).isHidden()) {
                            if (next != null) {
                                return next;
                            }
                        }
                    }
                }
                return AbstractC12100Xa.A0V(arrayList);
            default:
                InterfaceC76563fY interfaceC76563fY = ((C58042ip) this.A01).A0C;
                if (interfaceC76563fY != null) {
                    interfaceC76563fY.onNetworkInterfaceChanged(this.A00);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
