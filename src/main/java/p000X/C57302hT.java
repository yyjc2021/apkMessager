package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57302hT extends C48U {
    public static final StaticUnitConfig A01 = C18O.A0H(C0RG.A0L, "5891184464321497", null);
    public final EnumC28201Db A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C57302hT(EnumC28201Db enumC28201Db) {
        super(null, A01);
        C24750yX.A0G(enumC28201Db, 1);
        this.A00 = enumC28201Db;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0b;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "INBOX_SUBTABS_NULL_STATE";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C57302hT)) {
            return false;
        }
        "INBOX_SUBTABS_NULL_STATE".equals("INBOX_SUBTABS_NULL_STATE");
        return this.A00 == ((C57302hT) interfaceC877646s).A00;
    }
}
