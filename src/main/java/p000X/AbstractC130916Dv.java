package p000X;

import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.6Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC130916Dv {
    @Deprecated(message = "Please use run API with Annotation Site ID", replaceWith = @ReplaceWith(expression = "Zone.run(zonePolicy, annotationSiteID, func)", imports = {}))
    public static final ZonedValue A00(InterfaceC162707jE interfaceC162707jE, ZonePolicy zonePolicy) {
        OY9 oy9 = AbstractC130926Dw.A00;
        if (oy9 == null) {
            oy9 = C130936Dx.A00;
        }
        AbstractC46712MMs abstractC46712MMsCt7 = oy9.Ct7(interfaceC162707jE, zonePolicy, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        C24750yX.A0C(abstractC46712MMsCt7);
        Object objA00 = abstractC46712MMsCt7 instanceof C6E0 ? ((C6E0) abstractC46712MMsCt7).A00 : AbstractC44834L7r.A00(abstractC46712MMsCt7);
        C24750yX.A0C(objA00);
        return (ZonedValue) objA00;
    }

    public static final Object A01(InterfaceC162707jE interfaceC162707jE, ZonePolicy zonePolicy, Integer num) throws Exception {
        C24750yX.A0G(num, 1);
        OY9 oy9 = AbstractC130926Dw.A00;
        if (oy9 == null) {
            oy9 = C130936Dx.A00;
        }
        AbstractC46712MMs abstractC46712MMsCt7 = oy9.Ct7(interfaceC162707jE, zonePolicy, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        C24750yX.A0C(abstractC46712MMsCt7);
        Object objA00 = AbstractC44834L7r.A00(abstractC46712MMsCt7);
        C24750yX.A0C(objA00);
        return C6E1.A00((ZonedValue) objA00, num);
    }

    public static final Object A02(ZonedValue zonedValue) {
        OY9 oy9 = AbstractC130926Dw.A00;
        if (oy9 == null) {
            oy9 = C130936Dx.A00;
        }
        return AbstractC44834L7r.A00(oy9.DHJ(zonedValue));
    }

    public static final void A03(InterfaceC162707jE interfaceC162707jE, ZonePolicy zonePolicy, String str) {
        OY9 oy9 = AbstractC130926Dw.A00;
        if (oy9 == null) {
            oy9 = C130936Dx.A00;
        }
        C24750yX.A0C(oy9.Ct7(interfaceC162707jE, zonePolicy, str));
    }
}
