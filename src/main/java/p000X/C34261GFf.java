package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFf */
/* loaded from: classes7.dex */
public final class C34261GFf {
    public static C35356Gqd A00(Context context, FbUserSession fbUserSession, ImmutableSet immutableSet) {
        C35356Gqd c35356Gqd = new C35356Gqd();
        c35356Gqd.A00 = context;
        c35356Gqd.A06 = immutableSet;
        c35356Gqd.A07 = AbstractC93764aE.A0b("CacheSearchItemDataSource(", AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableSet));
        AbstractC272018e.A07(context, 99295);
        c35356Gqd.A05 = new H7M(ClientDataSourceIdentifier.A0r);
        c35356Gqd.A04 = AbstractC22352AkD.A0J(context, 99426);
        c35356Gqd.A03 = AbstractC22352AkD.A0J(context, 101073);
        c35356Gqd.A02 = AbstractC22352AkD.A0J(context, 99163);
        c35356Gqd.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c35356Gqd;
    }
}
