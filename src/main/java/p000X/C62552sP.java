package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Function;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62552sP implements Function {

    /* renamed from: $t */
    public final int f175$t;
    public final Object A00;

    public C62552sP(Object obj, int i) {
        this.f175$t = i;
        this.A00 = obj;
    }

    @Override // com.google.common.base.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.f175$t) {
            case 3:
                ((Function1) this.A00).invoke(obj);
                throw null;
            case 4:
                return ((C48362Bd) ((Function1) this.A00)).invoke(obj);
            case 5:
                InterfaceC877646s interfaceC877646s = (InterfaceC877646s) obj;
                if (interfaceC877646s != null) {
                    return new C2Q4(interfaceC877646s, (MigColorScheme) this.A00);
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            default:
                return ((Function1) this.A00).invoke(obj);
            case 11:
                ((C54712cD) this.A00).A01.set(obj);
                return obj;
        }
    }

    public C62552sP(Function1 function1, int i) {
        this.f175$t = i;
        this.A00 = function1;
    }
}
