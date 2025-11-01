package p000X;

/* renamed from: X.0eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14910eN implements InterfaceC14870eJ {
    public final C0SJ A00 = new C0SJ(0);

    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C14650dx c14650dx = (C14650dx) abstractC14600ds;
        int i = 0;
        while (true) {
            C0SJ c0sj = this.A00;
            if (i >= c0sj.size()) {
                return;
            }
            Class cls = (Class) c0sj.A04(i);
            if (c14650dx.A0G(cls)) {
                AbstractC14600ds abstractC14600dsA0B = c14650dx.A0B(cls);
                Object obj = c0sj.get(cls);
                AnonymousClass066.A00(obj);
                ((InterfaceC14870eJ) obj).Cr1(abstractC14600dsA0B, interfaceC14920eO);
            }
            i++;
        }
    }
}
