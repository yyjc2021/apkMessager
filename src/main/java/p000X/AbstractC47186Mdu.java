package p000X;

import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.proxygen.TraceFieldType;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: X.Mdu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47186Mdu {
    public static void A00(GraphQlCallInput graphQlCallInput, String str, Calendar calendar, Calendar calendar2) {
        graphQlCallInput.A0A("name", str);
        graphQlCallInput.A0A("start_date", calendar == null ? null : new SimpleDateFormat("MM/dd/yyyy", Locale.US).format(calendar.getTime()));
        graphQlCallInput.A09(TraceFieldType.StartTime, calendar == null ? null : Integer.valueOf((calendar.get(11) * ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS) + (calendar.get(12) * 60)));
        graphQlCallInput.A0A("end_date", calendar2 == null ? null : new SimpleDateFormat("MM/dd/yyyy", Locale.US).format(calendar2.getTime()));
        graphQlCallInput.A09("end_time", calendar2 == null ? null : Integer.valueOf((calendar2.get(11) * ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS) + (calendar2.get(12) * 60)));
        graphQlCallInput.A0A("timezone", calendar.getTimeZone().getID());
    }
}
