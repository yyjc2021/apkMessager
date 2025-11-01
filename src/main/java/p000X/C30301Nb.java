package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.1Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30301Nb {
    public ImmutableList A00;

    public final ImmutableList A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ImmutableList immutableListM410of = this.A00;
        if (immutableListM410of == null) {
            String strA0k = C18O.A0k(C1CO.A08(), 36878835477775263L);
            immutableListM410of = TextUtils.isEmpty(strA0k) ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) C18O.A0w(strA0k, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
            this.A00 = immutableListM410of;
        }
        return immutableListM410of == null ? C18N.A0c() : immutableListM410of;
    }
}
