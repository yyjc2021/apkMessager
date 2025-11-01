package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.3RF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3RF implements InterfaceC76363f9 {
    public C179598cJ A00;
    public Function1 A01;
    public Object[] A02;
    public List A03;

    @Override // p000X.InterfaceC76363f9
    public AbstractC51872Rq AM7(InterfaceC75353cu interfaceC75353cu) {
        List list;
        if (interfaceC75353cu != null && !(interfaceC75353cu instanceof C3R3)) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        C3R3 c3r3 = (C3R3) interfaceC75353cu;
        AbstractC51872Rq abstractC51872Rq = null;
        abstractC51872Rq = null;
        if (!C2HV.A02(c3r3 != null ? c3r3.A01 : null, this.A02)) {
            List list2 = c3r3 != null ? c3r3.A00 : null;
            J37 j37 = new J37();
            j37.A01 = list2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC51872Rq = (AbstractC51872Rq) this.A01.invoke(j37);
            if (abstractC51872Rq != null) {
                C2S2.A01(abstractC51872Rq, this.A00.A00);
            }
            if (this.A03 == null) {
                list = j37.A00;
                if (list == null) {
                    list = C17700kr.A00;
                }
            }
            return abstractC51872Rq;
        }
        list = c3r3 != null ? c3r3.A00 : null;
        this.A03 = list;
        return abstractC51872Rq;
    }

    @Override // p000X.InterfaceC76363f9
    public C179598cJ AsG() {
        return this.A00;
    }

    @Override // p000X.InterfaceC76363f9
    public boolean BHA() {
        return true;
    }

    @Override // p000X.InterfaceC76363f9
    public InterfaceC75353cu ClY() {
        Object[] objArr = this.A02;
        List list = this.A03;
        C24750yX.A0G(objArr, 1);
        C3R3 c3r3 = new C3R3();
        c3r3.A01 = objArr;
        c3r3.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3r3;
    }
}
