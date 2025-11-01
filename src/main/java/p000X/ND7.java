package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.util.EntityUtils;

/* loaded from: classes9.dex */
public final class ND7 {
    public final C0M4 A01 = C271818c.A00(132696);
    public final C0M4 A00 = AbstractC44811L6q.A0D();

    public static /* synthetic */ String A00(HttpResponse httpResponse) throws ParseException, IOException {
        String string = null;
        if (httpResponse == null) {
            return null;
        }
        try {
            HttpEntity entity = httpResponse.getEntity();
            Preconditions.checkNotNull(entity);
            string = EntityUtils.toString(entity);
            return string;
        } catch (IOException e) {
            AbstractC19000nL.A04("CarrierSignalHTTPRequestHandlerImpl", "Failed to convert HTTP response to string", e);
            return string;
        }
    }
}
