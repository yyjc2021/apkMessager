package p000X;

import com.facebook.http.interfaces.RequestPriority;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes9.dex */
public final class LP4 extends AbstractC48238Mxf {
    public final /* synthetic */ NFF A00;

    public LP4(NFF nff) {
        this.A00 = nff;
    }

    @Override // p000X.AbstractC48238Mxf
    public InputStream A00(URL url) {
        try {
            C2q2 c2q2A00 = C61402qR.A00("fb-maps", NFF.A05, new HttpGet(url.toURI()));
            c2q2A00.A07 = RequestPriority.INTERACTIVE;
            return ((HttpResponse) this.A00.A00.A01(c2q2A00.A00())).getEntity().getContent();
        } catch (URISyntaxException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
