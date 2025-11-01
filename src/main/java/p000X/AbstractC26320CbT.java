package p000X;

import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.EventRsvpInputParams;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CbT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26320CbT {
    public static final ExtensionParams A00(MigColorScheme migColorScheme, String str, String str2, String str3, long j, long j2) {
        C24750yX.A0G(migColorScheme, 4);
        EventRsvpInputParams eventRsvpInputParams = new EventRsvpInputParams();
        eventRsvpInputParams.A02 = str3;
        eventRsvpInputParams.A00 = j;
        eventRsvpInputParams.A03 = str;
        eventRsvpInputParams.A04 = str2;
        eventRsvpInputParams.A01 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return EDJ.A02(eventRsvpInputParams, new ExtensionIconModel(EnumC34141dR.A0h, migColorScheme.B1d()), EnumC32436FKd.A04, EnumC32538FOo.A0D, null, null, null, -1, -1, 2132021502, false, false, true);
    }
}
