package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57292hS extends C48U {
    public static final StaticUnitConfig A02 = C18O.A0H(C0RG.A07, "633087555246225", null);
    public final EnumC28201Db A00;
    public final HeterogeneousMap A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C57292hS(EnumC28201Db enumC28201Db, HeterogeneousMap heterogeneousMap) {
        super(null, A02);
        C24750yX.A0G(enumC28201Db, 1);
        this.A00 = enumC28201Db;
        this.A01 = heterogeneousMap;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0a;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "INBOX_SUBTABS";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C57292hS)) {
            return false;
        }
        C57292hS c57292hS = (C57292hS) interfaceC877646s;
        "INBOX_SUBTABS".equals("INBOX_SUBTABS");
        EnumC28201Db enumC28201Db = this.A00;
        EnumC28201Db enumC28201Db2 = c57292hS.A00;
        if (enumC28201Db != enumC28201Db2 || !C24750yX.areEqual(this.A01, c57292hS.A01)) {
            return false;
        }
        EnumC28201Db enumC28201Db3 = EnumC28201Db.A07;
        return (enumC28201Db != enumC28201Db3) == (enumC28201Db2 != enumC28201Db3);
    }
}
