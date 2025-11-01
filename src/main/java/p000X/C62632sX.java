package p000X;

/* renamed from: X.2sX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62632sX extends AbstractC63242ta {

    /* renamed from: $t */
    public final int f183$t;
    public final Object A00;
    public final Object A01;

    public C62632sX(Object obj, Object obj2, int i) {
        this.f183$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    @Override // p000X.AbstractC63242ta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A00() {
        InterfaceC90164Io interfaceC90164Io;
        long j;
        boolean zA1X;
        switch (this.f183$t) {
            case 0:
                String strA01 = ((C1S1) C272118f.A01(68031)).A01();
                if (strA01 == null) {
                    return null;
                }
                return AbstractC10760Rg.A0Z(strA01, "/");
            case 1:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 36313287066328035L;
                break;
            case 2:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 36317831138325513L;
                break;
            case 3:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 2342164542615602862L;
                break;
            case 4:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 36317831138128904L;
                break;
            case 5:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 36315803914217757L;
                break;
            case 6:
                ((C30761Pn) this.A00).A0E.get();
                if (!C30341Nf.A06()) {
                    zA1X = false;
                    if (C18N.A1X((InterfaceC90164Io) this.A01, 36322212008315598L)) {
                        zA1X = true;
                    }
                }
                return Boolean.valueOf(zA1X);
            case 7:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 36321696609224703L;
                break;
            case 8:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 36315803914742048L;
                break;
            default:
                interfaceC90164Io = (InterfaceC90164Io) this.A01;
                j = 36315803914610975L;
                break;
        }
        zA1X = C18N.A1X(interfaceC90164Io, j);
        return Boolean.valueOf(zA1X);
    }
}
