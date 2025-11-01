package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.net.URI;
import java.util.TreeSet;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.entity.ByteArrayEntity;

/* loaded from: classes9.dex */
public abstract class NBZ {
    public static final TreeSet A00;
    public static final TreeSet A01;

    static {
        Integer[] numArr = new Integer[64];
        System.arraycopy(new Integer[]{AbstractC36436HSr.A0m(), 7, 9, 11, 13, 15, 17, 19, 20, 21, 22, 23, 25, 37, 42, 43, 53, 77, 79, 87, 95, 101, 102, 103, Integer.valueOf(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), 109, 110}, 0, numArr, 0, 27);
        System.arraycopy(new Integer[]{111, 113, 115, 117, 119, 123, 135, 139, 143, 179, 389, 465, 512, 513, 514, 515, 526, 530, 531, 532, 540, 556, 563, 587, 601, 636, 993}, 0, numArr, 27, 27);
        System.arraycopy(new Integer[]{995, 2049, 3659, 4045, 6000, 6665, 6666, 6667, 6668, 6669}, 0, numArr, 54, 10);
        A01 = new TreeSet(AbstractC16250gj.A1H(numArr));
        A00 = new TreeSet(AbstractC16250gj.A1H("accept-charset", "accept-encoding", "access-control-request-headers", "access-control-request-method", "connection", "content-length", "cookie", "cookie2", "date", "dnt", "expect", ConstantsKt.DEVICE_ID_HOST, "keep-alive", "origin", "referer", "te", "trailer", "transfer-encoding", "upgrade", "via"));
    }

    public static final C61402qR A00(String str, String str2, String str3, ResponseHandler responseHandler, String[] strArr, String[] strArr2, boolean z) {
        HttpRequestBase httpGet;
        String strA0t = AbstractC93754aD.A0t(str2);
        URI uriCreate = URI.create(str);
        if (!"https".equals(uriCreate.getScheme())) {
            throw AnonymousClass001.A0L("Protocol not supported");
        }
        if (C18O.A1Z(A01, uriCreate.getPort())) {
            throw AnonymousClass001.A0L("Port not supported");
        }
        boolean zEquals = strA0t.equals("GET");
        String strA00 = C18M.A00(631);
        if (zEquals) {
            httpGet = new HttpGet(uriCreate);
        } else {
            if (!strA0t.equals("POST")) {
                throw C18O.A0S("Method '", str2, strA00);
            }
            HttpPost httpPost = new HttpPost(uriCreate);
            httpGet = httpPost;
            if (str3 != null) {
                httpGet = httpPost;
                if (str3.length() != 0) {
                    httpPost.setEntity(new ByteArrayEntity(AbstractC44813L6s.A1Z("UTF-8", str3)));
                    httpGet = httpPost;
                }
            }
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (A00.contains(strArr[i])) {
                throw C18O.A0S("Header '", strArr[i], strA00);
            }
            httpGet.setHeader(strArr[i], strArr2[i]);
        }
        HttpClientParams.setRedirecting(httpGet.getParams(), z);
        C2q2 c2q2A00 = AbstractC85523yc.A00("EFFECT_REQUEST", responseHandler, httpGet);
        c2q2A00.A05 = CallerContext.A06(C49189Niw.class);
        return c2q2A00.A00();
    }
}
