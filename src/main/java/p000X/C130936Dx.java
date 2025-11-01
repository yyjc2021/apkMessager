package p000X;

import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;

/* renamed from: X.6Dx */
/* loaded from: classes4.dex */
public final class C130936Dx implements OY9 {
    public static final C130936Dx A00 = new C130936Dx();

    @Override // p000X.OY9
    public AbstractC46712MMs Ct7(InterfaceC162707jE interfaceC162707jE, ZonePolicy zonePolicy, String str) {
        try {
            return new C6E0(new ZonedValue(zonePolicy, interfaceC162707jE.get(), str));
        } catch (Exception e) {
            return new C46390LzI(e);
        }
    }

    @Override // p000X.OY9
    public AbstractC46712MMs DHJ(ZonedValue zonedValue) {
        return new C6E0(zonedValue.A01);
    }

    @Override // p000X.OY9
    public Object DHK(ZonedValue zonedValue, Integer num) {
        return zonedValue.A01;
    }

    @Override // p000X.OY9
    public boolean isEnabled() {
        return false;
    }
}
