package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Set;

/* renamed from: X.K4h, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42353K4h implements InterfaceC90384Js {

    /* renamed from: $t */
    public final int f2359$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C42353K4h(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f2359$t = i;
        this.A00 = obj;
        this.A03 = obj2;
        this.A05 = str;
        this.A04 = obj4;
        this.A02 = obj5;
        this.A01 = obj3;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        C2FD c2fd;
        if (this.f2359$t != 0) {
            return ((C2DT) this.A04).A07((InterfaceC90054Ia) this.A03, (EnumC49242Fa) this.A02, (C2CD) this.A01, this.A00, this.A05);
        }
        AbstractC41776JnM abstractC41776JnM = (AbstractC41776JnM) this.A00;
        InterfaceC44505Kxn interfaceC44505Kxn = (InterfaceC44505Kxn) this.A03;
        String str = this.A05;
        Object obj = this.A04;
        Object obj2 = this.A02;
        Integer num = (Integer) this.A01;
        if (abstractC41776JnM instanceof C37855Hyu) {
            throw AnonymousClass001.A0p();
        }
        C2CD c2cd = (C2CD) obj;
        C2DT c2dt = ((C37854Hyt) abstractC41776JnM).A01;
        EnumC49242Fa enumC49242Fa = num.intValue() != 0 ? EnumC49242Fa.BITMAP_MEMORY_CACHE : EnumC49242Fa.FULL_FETCH;
        if (interfaceC44505Kxn instanceof AbstractC37853Hys) {
            AbstractC37853Hys abstractC37853Hys = (AbstractC37853Hys) interfaceC44505Kxn;
            synchronized (abstractC37853Hys) {
                Set set = abstractC37853Hys.A09;
                c2fd = set != null ? new C2FD(set) : null;
            }
        } else {
            c2fd = null;
        }
        return c2dt.A07(c2fd, enumC49242Fa, c2cd, obj2, str);
    }

    public String toString() {
        int i = this.f2359$t;
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        if (i != 0) {
            C82733sb.A00(c82733sbA00, ((C2CD) this.A01).A05, TraceFieldType.Uri);
            return C24750yX.A03(c82733sbA00);
        }
        C82733sb.A00(c82733sbA00, this.A04.toString(), "request");
        return c82733sbA00.toString();
    }
}
