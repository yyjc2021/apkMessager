package p000X;

import android.content.Context;
import java.util.List;

/* renamed from: X.HbO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36675HbO implements InterfaceC89214Ea {
    public final C118825ig A00;
    public final HTZ A01;
    public final List A02;

    public C36675HbO(C118825ig c118825ig, HTZ htz, List list) {
        this.A00 = c118825ig;
        this.A02 = list;
        this.A01 = htz;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        List list = this.A02;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            HTZ htz = (HTZ) list.get(i);
            try {
                if (AbstractC40851qU.A01.Bc3()) {
                    AbstractC40851qU.A01(AbstractC10760Rg.A0V("bindExtension: ", htz.A05));
                }
                HY0.A00().A07.A0B(this.A00, htz, this.A01, obj);
                if (AbstractC40851qU.A01.Bc3()) {
                    AbstractC40851qU.A00();
                }
            } catch (Throwable th) {
                AbstractC36438HSt.A11();
                throw th;
            }
        }
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return true;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        List list = this.A02;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            HTZ htz = (HTZ) list.get(i);
            try {
                if (AbstractC40851qU.A01.Bc3()) {
                    AbstractC40851qU.A01(AbstractC10760Rg.A0V("unbindExtension: ", htz.A05));
                }
                HY0.A00().A07.A0C(this.A00, htz, this.A01, obj);
                if (AbstractC40851qU.A01.Bc3()) {
                    AbstractC40851qU.A00();
                }
            } catch (Throwable th) {
                AbstractC36438HSt.A11();
                throw th;
            }
        }
    }
}
