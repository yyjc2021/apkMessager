package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.StatusLine;
import org.apache.http.client.ResponseHandler;
import org.apache.http.util.EntityUtils;

/* renamed from: X.OJe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50267OJe implements ResponseHandler {
    public final /* synthetic */ OWG A00;

    public C50267OJe(OWG owg) {
        this.A00 = owg;
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws ParseException, IOException {
        if (httpResponse == null) {
            this.A00.CYA(null, -1);
            return httpResponse;
        }
        try {
            String string = EntityUtils.toString(httpResponse.getEntity(), "UTF-8");
            OWG owg = this.A00;
            StatusLine statusLine = httpResponse.getStatusLine();
            Preconditions.checkNotNull(statusLine);
            owg.CYA(string, statusLine.getStatusCode());
            return httpResponse;
        } catch (IOException e) {
            OWG owg2 = this.A00;
            StatusLine statusLine2 = httpResponse.getStatusLine();
            Preconditions.checkNotNull(statusLine2);
            owg2.C4e(e, statusLine2.getStatusCode());
            return httpResponse;
        }
    }
}
