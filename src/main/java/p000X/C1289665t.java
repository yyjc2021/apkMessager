package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.65t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1289665t implements InterfaceC76693fn {
    public final Function1 A00;
    public final /* synthetic */ C2JG A01;

    public C1289665t(C2JG c2jg, Function1 function1) {
        this.A01 = c2jg;
        this.A00 = function1;
    }

    @Override // p000X.InterfaceC76693fn
    public C2JD BM9(C2JD c2jd) {
        C24750yX.A0G(c2jd, 0);
        int i = this.A01.A00;
        return new C2JD(c2jd, this.A00.invoke(((C2JF) c2jd.A00.get(i)).A00), ((C2JF) c2jd.A00.get(i)).A01, i);
    }
}
