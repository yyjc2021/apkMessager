package p000X;

import java.util.Map;

/* renamed from: X.Trq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59534Trq implements InterfaceC60121U8y {
    public static final InterfaceC60205UDk A03 = new InterfaceC60205UDk() { // from class: X.Tns
        @Override // p000X.InterfaceC60119U8w
        public final void AQp(Object obj, Object obj2) {
            throw new C59884TzG(AbstractC10760Rg.A0Z("Couldn't find encoder for type ", obj.getClass().getCanonicalName()));
        }
    };
    public final Map A01 = AnonymousClass001.A0w();
    public final Map A02 = AnonymousClass001.A0w();
    public InterfaceC60205UDk A00 = A03;

    @Override // p000X.InterfaceC60121U8y
    public /* bridge */ /* synthetic */ void CmJ(InterfaceC60205UDk interfaceC60205UDk, Class cls) {
        this.A01.put(cls, interfaceC60205UDk);
        this.A02.remove(cls);
    }
}
