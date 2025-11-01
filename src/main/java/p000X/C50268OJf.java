package p000X;

import com.google.common.base.Preconditions;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ResponseHandler;
import org.json.JSONException;

/* renamed from: X.OJf */
/* loaded from: classes9.dex */
public final class C50268OJf implements ResponseHandler {
    public final /* synthetic */ NFS A00;

    public C50268OJf(NFS nfs) {
        this.A00 = nfs;
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws IOException {
        Integer num;
        HttpEntity entity = httpResponse.getEntity();
        NFS nfs = this.A00;
        StatusLine statusLine = httpResponse.getStatusLine();
        Preconditions.checkNotNull(statusLine);
        nfs.A00 = statusLine.getStatusCode();
        C0M4 c0m4 = nfs.A05;
        NLV nlvA0M = AbstractC44810L6p.A0M(c0m4);
        int i = nfs.A00;
        nlvA0M.A01 = i;
        if (i == 400 || i == 500) {
            num = C0RG.A0C;
        } else if (i == 200 || i == 403) {
            Preconditions.checkNotNull(entity);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(entity.getContent());
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream, "UTF-8"));
            try {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        return C18N.A18(sbA0k.toString());
                    }
                    sbA0k.append(line);
                }
            } catch (JSONException e) {
                NLV.A01(c0m4, e);
                return null;
            } finally {
                bufferedInputStream.close();
                bufferedReader.close();
            }
        } else {
            num = C0RG.A0j;
        }
        nfs.A02 = num;
        return null;
    }
}
