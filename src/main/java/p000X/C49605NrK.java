package p000X;

import com.facebook.common.callercontext.CallerContextable;
import com.facebook.msys.mci.DataTask;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.NetworkUtils;
import com.facebook.msys.mci.UrlRequest;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.tigon.TigonBodyStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.apache.http.client.methods.HttpPost;

/* renamed from: X.NrK */
/* loaded from: classes9.dex */
public final class C49605NrK implements InterfaceC76193ee, CallerContextable {
    public static final String __redex_internal_original_name = "StreamingUploadDataTask";
    public int A00 = 0;
    public int A01;
    public int A02;
    public long A03;
    public C61402qR A04;
    public TigonBodyStream A05;
    public C4M1 A06;
    public long A07;
    public final C60192oE A08;
    public final C0M4 A09;
    public final C47931Mqh A0A;
    public final DataTask A0B;
    public final NetworkSession A0C;
    public final UrlRequest A0D;
    public final Long A0E;
    public final C0M4 A0F;
    public final Boolean A0G;
    public final Boolean A0H;
    public final ExecutorService A0I;
    public volatile EnumC46572MFz A0J;

    public C49605NrK(C60192oE c60192oE, C0M4 c0m4, C0M4 c0m42, C47931Mqh c47931Mqh, DataTask dataTask, NetworkSession networkSession, C4M1 c4m1, Boolean bool, ExecutorService executorService, int i, int i2) throws IOException {
        this.A0J = EnumC46572MFz.IDLE;
        this.A0H = bool;
        this.A0G = Boolean.valueOf(bool.booleanValue());
        this.A0I = executorService;
        long j = dataTask.mContentLength;
        this.A0E = Long.valueOf(j);
        this.A0F = c0m4;
        this.A06 = c4m1;
        this.A09 = c0m42;
        this.A01 = i;
        this.A02 = i2;
        try {
            if (j == 0) {
                throw AnonymousClass001.A0H("Content-Length cannot be empty for streaming upload");
            }
            this.A07 = 0L;
            this.A03 = 0L;
            this.A0A = c47931Mqh;
            this.A0B = dataTask;
            this.A08 = c60192oE;
            this.A0C = networkSession;
            this.A0D = dataTask.mUrlRequest;
            this.A0J = EnumC46572MFz.STARTED;
            C02M.A05("StreamUploadDataTask.startRequest", 1206207067);
            UrlRequest urlRequest = this.A0D;
            HttpPost httpPost = new HttpPost(URI.create(urlRequest.getUrl()));
            Long l = this.A0E;
            C42Q c42q = new C42Q(new C47763Mnn(this), l.longValue());
            c42q.setContentType(AbstractC76793hO.A00(5));
            httpPost.setEntity(c42q);
            Iterator itA12 = AnonymousClass001.A12(urlRequest.getHttpHeaders());
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String lowerCase = AnonymousClass001.A0j(entryA13).toLowerCase(Locale.US);
                if (!lowerCase.equals(C18M.A00(2248)) && !lowerCase.equals("x-meta-priority-context") && !lowerCase.equals(C18M.A00(2249))) {
                    httpPost.addHeader(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
            }
            httpPost.setHeader(C18M.A00(693), String.valueOf(l));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataTask dataTask2 = this.A0B;
            C2q2 c2q2A00 = C61402qR.A00(AbstractC10760Rg.A0V("msysDataTask", dataTask2.mTaskType), new C85513yb(this.A09, dataTask2, this.A0C, urlRequest, byteArrayOutputStream, null, dataTask2.mTaskIdentifier, __redex_internal_original_name, false), httpPost);
            C24750yX.A0G(dataTask2.mTaskCategory, 0);
            c2q2A00.A05 = AbstractC93744aC.A0C(this);
            c2q2A00.A00 = this.A01;
            c2q2A00.A01 = this.A02;
            c2q2A00.A0A = this.A06;
            C61402qR c61402qRA00 = c2q2A00.A00();
            this.A04 = c61402qRA00;
            C85723yy c85723yyA00 = this.A08.A00(c61402qRA00);
            C5RQ c5rqA01 = C33091bI.A01(dataTask2.mUrlRequest);
            A01(c5rqA01, this, "rich_media_stream_upload_tigon_request_start");
            int i3 = this.A04.A00;
            if (c5rqA01 != null) {
                C0M4 c0m43 = this.A09;
                ECF.A0y(c0m43).flowAnnotate(ECF.A0y(c0m43).generateFlowId(c5rqA01.A01, c5rqA01.A00), "connection_timeout_ms", i3);
            }
            int i4 = this.A04.A01;
            if (c5rqA01 != null) {
                C0M4 c0m44 = this.A09;
                ECF.A0y(c0m44).flowAnnotate(ECF.A0y(c0m44).generateFlowId(c5rqA01.A01, c5rqA01.A00), "idle_timeout_ms", i4);
            }
            AbstractC85763z2.A01(LFk.A00(this, 19), c85723yyA00.A02, C85753z1.A00);
            C02M.A00(1514321488);
        } catch (IOException e) {
            C18960nH.A0H(__redex_internal_original_name, "Error while initializing StreamingUploadDataTask", e);
            throw e;
        }
    }

    public static ArrayList A00(UrlRequest urlRequest) {
        if (urlRequest != null) {
            try {
                urlRequest.getHttpHeaders();
                if (urlRequest.getHttpHeaders().get("trace_media_type") != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C18N.A1R(arrayListA0t, Long.parseLong(AnonymousClass001.A0c("trace_media_type", urlRequest.getHttpHeaders())));
                    return arrayListA0t;
                }
            } catch (NumberFormatException e) {
                C18960nH.A0Q(__redex_internal_original_name, e, "StreamingUploadDataTask failed to parse media type http header");
                return null;
            }
        }
        return null;
    }

    public static void A01(C5RQ c5rq, C49605NrK c49605NrK, String str) {
        if (c5rq != null) {
            C0M4 c0m4 = c49605NrK.A09;
            ECF.A0y(c0m4).flowMarkPoint(ECF.A0y(c0m4).generateFlowId(c5rq.A01, c5rq.A00), str);
        }
    }

    public static void A02(C49605NrK c49605NrK) {
        if (c49605NrK.A0J != EnumC46572MFz.STARTED) {
            C18N.A0I(c49605NrK.A0F).DBI(__redex_internal_original_name, String.format("canHandleStreamingUploadUpdateCallback() on illegal state : %s, bytesSoFar = %d, totalExpectedBytes = %d", c49605NrK.A0J, Long.valueOf(c49605NrK.A07), c49605NrK.A0E));
        }
    }

    public static void A03(C49605NrK c49605NrK, byte[] bArr, int i) {
        String strA0c;
        String strA0c2;
        if (c49605NrK.A05 != null) {
            DataTask dataTask = c49605NrK.A0B;
            UrlRequest urlRequest = dataTask.mUrlRequest;
            if (urlRequest != null) {
                urlRequest.getHttpHeaders();
                strA0c = AnonymousClass001.A0c("data_trace_id", urlRequest.getHttpHeaders());
            } else {
                strA0c = null;
            }
            C5RQ c5rqA01 = C33091bI.A01(dataTask.mUrlRequest);
            ArrayList arrayListA00 = A00(dataTask.mUrlRequest);
            C02M.A05("StreamUploadDataTask.transferBytes", -762724870);
            C33091bI.A07(strA0c, arrayListA00, 0, 1152);
            A01(c5rqA01, c49605NrK, "rich_media_stream_upload_tigon_bytes_write_begin");
            UrlRequest urlRequest2 = dataTask.mUrlRequest;
            if (AbstractC36437HSs.A1b(urlRequest2 == null ? false : urlRequest2.getUrl().contains("messenger_eb"))) {
                UrlRequest urlRequest3 = dataTask.mUrlRequest;
                if (urlRequest3 == null || (strA0c2 = AnonymousClass001.A0c("media_type", urlRequest3.getHttpHeaders())) == null) {
                    strA0c2 = StrictModeDI.empty;
                }
                if (c5rqA01 != null) {
                    C0M4 c0m4 = c49605NrK.A09;
                    ECF.A0y(c0m4).flowAnnotate(ECF.A0y(c0m4).generateFlowId(c5rqA01.A01, c5rqA01.A00), "encrypted_backup_media_type", strA0c2);
                }
            }
            c49605NrK.A05.transferBytes(bArr, i);
            c49605NrK.A03 += i;
            C33091bI.A07(strA0c, arrayListA00, 0, 1153);
            A01(c5rqA01, c49605NrK, "rich_media_stream_upload_tigon_bytes_write_end");
            C02M.A00(2135217797);
            Execution.executeOnNetworkContext(new C46301Lvt(c49605NrK, i), 0, 0L, false);
            boolean zBooleanValue = c49605NrK.A0G.booleanValue();
            if ((zBooleanValue ? c49605NrK.A03 : c49605NrK.A07) < c49605NrK.A0E.longValue()) {
                if (zBooleanValue) {
                    return;
                }
                Execution.executeOnNetworkContext(new C46299Lvr(c49605NrK), 0, 0L, false);
            } else {
                C02M.A05("StreamUploadDataTask.writeEOM", 1685013780);
                c49605NrK.A05.writeEOM();
                C33091bI.A07(strA0c, A00(dataTask.mUrlRequest), 0, 1154);
                A01(c5rqA01, c49605NrK, "rich_media_stream_upload_tigon_last_bytes_uploaded");
                C02M.A00(468444902);
            }
        }
    }

    @Override // p000X.InterfaceC76193ee
    public void AEH() {
        this.A0J = EnumC46572MFz.CANCELED;
        DataTask dataTask = this.A0B;
        A01(C33091bI.A01(dataTask.mUrlRequest), this, "rich_media_stream_upload_tigon_cancelled");
        TigonBodyStream tigonBodyStream = this.A05;
        if (tigonBodyStream != null) {
            tigonBodyStream.writeEOM();
        }
        C61402qR c61402qR = this.A04;
        if (c61402qR != null) {
            this.A08.A02(c61402qR);
        }
        NetworkUtils.A02(dataTask, this.A0C, NetworkUtils.A00(this.A0D), null, AnonymousClass001.A0H("Task cancelled."), __redex_internal_original_name, null);
    }

    @Override // p000X.InterfaceC76193ee
    public void BR6(byte[] bArr) throws IOException {
        ExecutorService executorService;
        if (this.A05 == null) {
            throw AnonymousClass001.A0H("TigonBodyStream has not been properly initialized.");
        }
        A01(C33091bI.A01(this.A0B.mUrlRequest), this, "rich_media_stream_upload_tigon_handle_update");
        int length = bArr.length;
        this.A07 += length;
        this.A00++;
        if (!this.A0H.booleanValue() || (executorService = this.A0I) == null) {
            A03(this, bArr, length);
        } else {
            executorService.execute(new RunnableC50115ODb(this, bArr, length));
        }
        if (!this.A0G.booleanValue() || this.A07 >= this.A0E.longValue()) {
            return;
        }
        Execution.executeOnNetworkContext(new C46299Lvr(this), 0, 0L, false);
    }
}
