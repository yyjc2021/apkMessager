package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.28f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C477428f extends C48U {
    public final Integer A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C477428f(StaticUnitConfig staticUnitConfig, Integer num, String str) {
        super(EnumC477528g.A04, staticUnitConfig);
        C24750yX.A0G(staticUnitConfig, 1);
        C24750yX.A0G(num, 2);
        this.A00 = num;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0c;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "MORE_THREADS";
    }

    @Override // p000X.AbstractC877946x, p000X.InterfaceC877646s
    public boolean BRH() {
        return false;
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!C24750yX.areEqual(interfaceC877646s.getClass(), C477428f.class)) {
            return false;
        }
        C477428f c477428f = (C477428f) interfaceC877646s;
        return this.A00 == c477428f.A00 && C24750yX.areEqual(this.A01, c477428f.A01);
    }
}
