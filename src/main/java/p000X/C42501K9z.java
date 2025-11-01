package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.K9z, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42501K9z implements C4BP, C4BC {
    public final Function0 A00;
    public final InterfaceC44256Ktd A01;

    @NeverInline
    public C42501K9z(InterfaceC44256Ktd interfaceC44256Ktd, Function0 function0) {
        this.A00 = function0;
        this.A01 = interfaceC44256Ktd;
    }

    public static C20H A00(C42501K9z c42501K9z) {
        return (C20H) c42501K9z.A00.invoke();
    }

    @Override // p000X.C4BP
    public synchronized AbstractC64162vT A99(AbstractC64162vT abstractC64162vT, String str, boolean z) {
        C24750yX.A0G(abstractC64162vT, 1);
        C20H c20hA00 = A00(this);
        if (c20hA00 != null) {
            AbstractC64162vT abstractC64162vTA02 = c20hA00.A02(abstractC64162vT, str, z);
            if (abstractC64162vTA02 != null) {
                abstractC64162vT = abstractC64162vTA02;
            }
        }
        return abstractC64162vT;
    }

    @Override // p000X.C4BP
    public boolean ADg(C2JH c2jh, Object obj, boolean z) {
        C24750yX.A0G(c2jh, 0);
        C20H c20hA00 = A00(this);
        if (c20hA00 != null) {
            return c20hA00.A0E(c2jh, new C61792r9(obj, 5), z);
        }
        return false;
    }

    @Override // p000X.C4BP
    public boolean ADh(C2JH c2jh, Function1 function1, boolean z) {
        C24750yX.A0I(function1, c2jh);
        C20H c20hA00 = A00(this);
        if (c20hA00 != null) {
            return c20hA00.A0E(c2jh, function1, z);
        }
        return false;
    }

    @Override // p000X.C4BP
    public synchronized Object AdD(Object obj, String str, int i, boolean z) {
        C20H c20hA00;
        AbstractC93754aD.A1K(str, obj);
        c20hA00 = A00(this);
        return c20hA00 != null ? c20hA00.A03(obj, str, i, z) : null;
    }

    @Override // p000X.C4BC
    public C20H AfE() {
        return BLf();
    }

    @Override // p000X.C4BP
    public C52052Sj An1(C57162hE c57162hE, int i) {
        C24750yX.A0G(c57162hE, 0);
        C20H c20hA00 = A00(this);
        if (c20hA00 != null) {
            return c20hA00.A00(c57162hE, i);
        }
        return null;
    }

    @Override // p000X.C4BP
    public C52052Sj An2(String str) {
        C24750yX.A0G(str, 0);
        C20H c20hA00 = A00(this);
        if (c20hA00 != null) {
            return c20hA00.A01(str);
        }
        return null;
    }

    @Override // p000X.C4BC
    public synchronized C20H BLf() {
        return A00(this);
    }

    @Override // p000X.C4BP
    public boolean BXe() {
        C20L c20l;
        C20H c20hA00 = A00(this);
        if (c20hA00 == null || (c20l = c20hA00.A05) == null) {
            return false;
        }
        return c20l.A01;
    }

    @Override // p000X.C4BP
    public synchronized void Ck0(Object obj, Object obj2, String str, int i, boolean z) {
        AbstractC93754aD.A1K(str, obj);
        C20H c20hA00 = A00(this);
        if (c20hA00 != null) {
            c20hA00.A0C(obj, obj2, str, i, z);
        }
    }

    @Override // p000X.C4BP
    public void CpO(String str, boolean z) {
        throw AnonymousClass001.A0q("This API should not be invoked. Nested Litho Tree updates will\nbe cleared when nested layout state is committed.");
    }

    @Override // p000X.C4BP
    public void Cz5(boolean z) {
        C20L c20l;
        C20H c20hA00 = A00(this);
        if (c20hA00 == null || (c20l = c20hA00.A05) == null) {
            return;
        }
        c20l.A01 = z;
    }

    @Override // p000X.C4BP
    public void DIA(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        this.A01.Cr6(new C70193Js(interfaceC76693fn, c2jh, str, z, C24750yX.A0Q(0, c2jh, interfaceC76693fn), false));
    }

    @Override // p000X.C4BP
    public void DIB(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        boolean zA0U = C24750yX.A0U(c2jh, interfaceC76693fn);
        this.A01.Cr6(new C70193Js(interfaceC76693fn, c2jh, str, z, zA0U, zA0U));
    }

    @Override // p000X.C4BP
    public void DJH(C52122Sr c52122Sr, String str, String str2, boolean z) {
        this.A01.Cr6(new C70193Js(c52122Sr, str, str2, z, C24750yX.A0Q(0, str, c52122Sr), false));
    }

    @Override // p000X.C4BP
    public void DJI(C52122Sr c52122Sr, String str, boolean z) {
        C24750yX.A0G(c52122Sr, 1);
        this.A01.Cr6(new C70193Js(c52122Sr, str, null, z, false, true));
    }

    @Override // p000X.C4BP
    public void DJJ(C52122Sr c52122Sr, String str, String str2, boolean z) {
        boolean zA0U = C24750yX.A0U(str, c52122Sr);
        this.A01.Cr6(new C70193Js(c52122Sr, str, str2, z, zA0U, zA0U));
    }
}
