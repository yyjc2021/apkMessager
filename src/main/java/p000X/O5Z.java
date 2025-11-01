package p000X;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O5Z implements InterfaceC60121U8y {
    public InterfaceC60205UDk A00;
    public boolean A01;
    public final Map A02 = AnonymousClass001.A0w();
    public final Map A03;
    public static final InterfaceC60205UDk A04 = new InterfaceC60205UDk() { // from class: X.O5U
        @Override // p000X.InterfaceC60119U8w
        public void AQp(Object obj, Object obj2) {
            InterfaceC50853OfP interfaceC50853OfP = O5Z.A05;
            throw new C59884TzG(AbstractC10760Rg.A0Z(AbstractC56223RyW.A00(59), obj.getClass().getCanonicalName()));
        }
    };
    public static final InterfaceC50853OfP A06 = new InterfaceC50853OfP() { // from class: X.O5W
        @Override // p000X.InterfaceC60119U8w
        public void AQp(Object obj, Object obj2) {
            InterfaceC50853OfP interfaceC50853OfP = O5Z.A05;
            ((OXF) obj2).A5C((String) obj);
        }
    };
    public static final InterfaceC50853OfP A05 = new InterfaceC50853OfP() { // from class: X.O5X
        @Override // p000X.InterfaceC60119U8w
        public void AQp(Object obj, Object obj2) {
            InterfaceC50853OfP interfaceC50853OfP = O5Z.A05;
            ((OXF) obj2).A5D(((Boolean) obj).booleanValue());
        }
    };
    public static final O5Y A07 = new O5Y();

    public O5Z() {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A03 = mapA0w;
        this.A00 = A04;
        this.A01 = false;
        mapA0w.put(String.class, A06);
        this.A02.remove(String.class);
        this.A03.put(Boolean.class, A05);
        this.A02.remove(Boolean.class);
        this.A03.put(Date.class, A07);
        this.A02.remove(Date.class);
    }

    @Override // p000X.InterfaceC60121U8y
    public /* bridge */ /* synthetic */ void CmJ(InterfaceC60205UDk interfaceC60205UDk, Class cls) {
        this.A02.put(cls, interfaceC60205UDk);
        this.A03.remove(cls);
    }
}
