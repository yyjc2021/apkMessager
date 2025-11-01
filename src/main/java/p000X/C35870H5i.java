package p000X;

/* renamed from: X.H5i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35870H5i implements InterfaceC36365HPq {

    /* renamed from: $t */
    public final int f2016$t;
    public final Object A00;
    public final Object A01;

    public C35870H5i(Object obj, Object obj2, int i) {
        this.f2016$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC36365HPq
    public void C5c(int i) {
        if (this.f2016$t != 0) {
            ((InterfaceC36365HPq) this.A01).C5c(i);
            ((C34798GfV) this.A00).A03.C5c(i);
        }
    }

    @Override // p000X.InterfaceC36365HPq
    public void CWG(Integer num) {
        Integer num2;
        if (this.f2016$t != 0) {
            ((InterfaceC36365HPq) this.A01).CWG(num);
            ((C34798GfV) this.A00).A03.CWG(num);
            return;
        }
        C32811FcW c32811FcW = (C32811FcW) this.A01;
        c32811FcW.A05 = num;
        Integer num3 = C0RG.A01;
        if (num == num3) {
            C34800GfX c34800GfX = (C34800GfX) this.A00;
            c32811FcW.A00 = c34800GfX.A07.now();
            C34800GfX.A01(c34800GfX);
        }
        C34800GfX c34800GfX2 = (C34800GfX) this.A00;
        C4GG it = c34800GfX2.A0A.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C32811FcW c32811FcW2 = (C32811FcW) it.next();
            if (!c32811FcW2.A07 && (num2 = C0RG.A00) == c32811FcW2.A05) {
                num3 = num2;
                break;
            }
        }
        if (num3 != c34800GfX2.A03) {
            c34800GfX2.A03 = num3;
            InterfaceC36365HPq interfaceC36365HPq = c34800GfX2.A01;
            if (interfaceC36365HPq != null) {
                interfaceC36365HPq.CWG(num3);
            }
        }
    }
}
