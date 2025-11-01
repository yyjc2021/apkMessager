package p000X;

/* renamed from: X.2sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62712sf implements InterfaceC90384Js {

    /* renamed from: $t */
    public final int f191$t;
    public final Object A00;

    public C62712sf(InterfaceC90164Io interfaceC90164Io, int i) {
        this.f191$t = i;
        switch (i) {
            case 1:
            case 2:
            case 3:
                this.A00 = interfaceC90164Io;
                break;
            default:
                this.A00 = interfaceC90164Io;
                break;
        }
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        Object objA0N;
        long j;
        switch (this.f191$t) {
            case 0:
                return AbstractC29761Kr.A00((Throwable) this.A00);
            case 1:
                return Integer.valueOf(C1Vd.A00(C3Ey.A00, (InterfaceC88924Cq) this.A00, 3));
            case 2:
                objA0N = (InterfaceC90164Io) this.A00;
                j = 36310392255349025L;
                break;
            case 3:
                return Integer.valueOf(C18N.A08((InterfaceC90164Io) this.A00, 36591867232387259L));
            case 4:
                objA0N = (InterfaceC90164Io) this.A00;
                j = 36321846932687239L;
                break;
            case 5:
                objA0N = (C4A5) this.A00;
                j = 72340396160324476L;
                break;
            case 6:
                return C18N.A0v((C4A5) this.A00, 72903346113675508L);
            case 7:
                objA0N = (InterfaceC90164Io) this.A00;
                j = 36313016483256744L;
                break;
            case 8:
                objA0N = C18N.A0N(((C2BC) this.A00).A01);
                j = 36310688609666260L;
                break;
            default:
                return Boolean.valueOf(((C50642Kz) ((C2BC) this.A00).A07.A00.get()).A06);
        }
        return C18P.A0b(objA0N, j);
    }

    public C62712sf(Object obj, int i) {
        this.f191$t = i;
        this.A00 = obj;
    }
}
