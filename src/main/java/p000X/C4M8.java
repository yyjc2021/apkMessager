package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4M8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4M8 extends C0JW {

    /* renamed from: $t */
    public final int f339$t = 0;
    public final Object A00;

    @NeverInline
    public C4M8(AbstractC191478zr abstractC191478zr) {
        C24750yX.A0G(abstractC191478zr, 1);
        this.A00 = abstractC191478zr;
    }

    @NeverInline
    public static boolean A00(int i, Object obj) {
        return (obj instanceof C4M8) && ((C4M8) obj).f339$t == i;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f339$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        return A00(i, obj) && C24750yX.areEqual(this.A00, ((C4M8) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        if (1 - this.f339$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PreCallStateUpdateAction(preCallState=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @NeverInline
    public C4M8(AbstractC191508zu abstractC191508zu) {
        C24750yX.A0G(abstractC191508zu, 1);
        this.A00 = abstractC191508zu;
    }
}
