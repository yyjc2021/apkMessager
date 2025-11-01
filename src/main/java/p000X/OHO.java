package p000X;

import com.facebook.messaging.media.upload.apis.ResumableUploadCallableFactory;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.Callable;
import org.apache.http.client.HttpResponseException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OHO implements Callable {
    public final C46903MVp A00;
    public final /* synthetic */ ResumableUploadCallableFactory A01;

    public OHO(C46903MVp c46903MVp, ResumableUploadCallableFactory resumableUploadCallableFactory) {
        this.A01 = resumableUploadCallableFactory;
        this.A00 = c46903MVp;
    }

    public static void A00(Object obj, Map map) {
        Object obj2 = map.get(obj);
        Preconditions.checkNotNull(obj2);
        map.put(obj, Long.toString(Long.parseLong((String) obj2) + 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b A[Catch: HttpResponseException -> 0x0106, TryCatch #3 {HttpResponseException -> 0x0106, blocks: (B:2:0x0000, B:4:0x0013, B:6:0x0019, B:8:0x001d, B:10:0x002c, B:11:0x0032, B:19:0x0063, B:21:0x007b, B:23:0x0083, B:24:0x0087, B:26:0x008f, B:27:0x0097, B:29:0x009b, B:30:0x00a2, B:31:0x00a7, B:33:0x00ab, B:35:0x00af, B:37:0x00b3, B:43:0x00e8, B:45:0x00ec, B:50:0x00fa, B:52:0x00fe, B:53:0x0105, B:16:0x004e, B:14:0x0047, B:38:0x00b8, B:40:0x00c8, B:42:0x00e2, B:47:0x00f4, B:48:0x00f8), top: B:66:0x0000, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[Catch: HttpResponseException -> 0x0106, TryCatch #3 {HttpResponseException -> 0x0106, blocks: (B:2:0x0000, B:4:0x0013, B:6:0x0019, B:8:0x001d, B:10:0x002c, B:11:0x0032, B:19:0x0063, B:21:0x007b, B:23:0x0083, B:24:0x0087, B:26:0x008f, B:27:0x0097, B:29:0x009b, B:30:0x00a2, B:31:0x00a7, B:33:0x00ab, B:35:0x00af, B:37:0x00b3, B:43:0x00e8, B:45:0x00ec, B:50:0x00fa, B:52:0x00fe, B:53:0x0105, B:16:0x004e, B:14:0x0047, B:38:0x00b8, B:40:0x00c8, B:42:0x00e2, B:47:0x00f4, B:48:0x00f8), top: B:66:0x0000, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b A[Catch: HttpResponseException -> 0x0106, TryCatch #3 {HttpResponseException -> 0x0106, blocks: (B:2:0x0000, B:4:0x0013, B:6:0x0019, B:8:0x001d, B:10:0x002c, B:11:0x0032, B:19:0x0063, B:21:0x007b, B:23:0x0083, B:24:0x0087, B:26:0x008f, B:27:0x0097, B:29:0x009b, B:30:0x00a2, B:31:0x00a7, B:33:0x00ab, B:35:0x00af, B:37:0x00b3, B:43:0x00e8, B:45:0x00ec, B:50:0x00fa, B:52:0x00fe, B:53:0x0105, B:16:0x004e, B:14:0x0047, B:38:0x00b8, B:40:0x00c8, B:42:0x00e2, B:47:0x00f4, B:48:0x00f8), top: B:66:0x0000, inners: #1 }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws IOException, MLW {
        int iIntValue;
        InterfaceC75683dS interfaceC75683dS;
        String strA0l;
        C46860MTg c46860MTg;
        MSR msr;
        C48257My9 c48257My9;
        MQR mqrA01;
        try {
            C46903MVp c46903MVp = this.A00;
            String str = c46903MVp.A07;
            ResumableUploadCallableFactory resumableUploadCallableFactory = this.A01;
            InterfaceC50553OYf interfaceC50553OYf = resumableUploadCallableFactory.A03;
            String str2 = (String) interfaceC50553OYf.AsH(str);
            String str3 = null;
            if (c46903MVp.A08) {
                iIntValue = 0;
            } else {
                OqL oqL = c46903MVp.A01;
                if (!oqL.A01) {
                    strA0l = null;
                    H9G h9g = c46903MVp.A03;
                    c46860MTg = new C46860MTg();
                    c46860MTg.A03 = str;
                    c46860MTg.A00 = h9g;
                    c46860MTg.A02 = null;
                    c46860MTg.A01 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    msr = (MSR) resumableUploadCallableFactory.A00.A00(resumableUploadCallableFactory.A01, c46903MVp.A02, c46860MTg);
                    iIntValue = msr.A01.intValue();
                    if (Platform.stringIsNullOrEmpty(str2)) {
                        String str4 = msr.A02;
                        if (!Platform.stringIsNullOrEmpty(str4)) {
                            str2 = str4;
                            interfaceC50553OYf.Cju(str, str4);
                        }
                    }
                    if (msr.A00.booleanValue()) {
                        iIntValue = (int) c46903MVp.A06.length();
                        str3 = strA0l;
                    }
                    c48257My9 = c46903MVp.A04;
                    if (c48257My9 != null) {
                        A00("num_fetching_offset", c48257My9.A00);
                    }
                    c46903MVp.A06.getName();
                } else {
                    if (oqL.A00 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    try {
                        mqrA01 = new C44926LCt(c46903MVp.A06, null).A01(oqL.A02);
                    } catch (NoSuchAlgorithmException unused) {
                        strA0l = null;
                    }
                    if (mqrA01 != null) {
                        strA0l = AbstractC44811L6q.A0l(mqrA01.A01);
                        try {
                            H9G h9g2 = c46903MVp.A03;
                            c46860MTg = new C46860MTg();
                            c46860MTg.A03 = str;
                            c46860MTg.A00 = h9g2;
                            c46860MTg.A02 = strA0l;
                            c46860MTg.A01 = str2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } catch (NoSuchAlgorithmException unused2) {
                        }
                        msr = (MSR) resumableUploadCallableFactory.A00.A00(resumableUploadCallableFactory.A01, c46903MVp.A02, c46860MTg);
                        iIntValue = msr.A01.intValue();
                        if (Platform.stringIsNullOrEmpty(str2)) {
                        }
                        if (msr.A00.booleanValue()) {
                        }
                        c48257My9 = c46903MVp.A04;
                        if (c48257My9 != null) {
                        }
                        c46903MVp.A06.getName();
                    }
                    H9G h9g3 = c46903MVp.A03;
                    c46860MTg = new C46860MTg();
                    c46860MTg.A03 = str;
                    c46860MTg.A00 = h9g3;
                    c46860MTg.A02 = null;
                    c46860MTg.A01 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    msr = (MSR) resumableUploadCallableFactory.A00.A00(resumableUploadCallableFactory.A01, c46903MVp.A02, c46860MTg);
                    iIntValue = msr.A01.intValue();
                    if (Platform.stringIsNullOrEmpty(str2)) {
                    }
                    if (msr.A00.booleanValue()) {
                    }
                    c48257My9 = c46903MVp.A04;
                    if (c48257My9 != null) {
                    }
                    c46903MVp.A06.getName();
                }
            }
            C863740i c863740i = c46903MVp.A02;
            if (c863740i != null && (interfaceC75683dS = c863740i.A02) != null && (interfaceC75683dS instanceof C49520Npt)) {
                ((C49520Npt) interfaceC75683dS).A00 = iIntValue;
            }
            try {
                C5RA c5ra = resumableUploadCallableFactory.A00;
                C34918GhX c34918GhX = resumableUploadCallableFactory.A02;
                File file = c46903MVp.A06;
                MediaResource mediaResource = c46903MVp.A05;
                H9G h9g4 = c46903MVp.A03;
                if (c46903MVp.A01.A00 == null) {
                    throw AnonymousClass001.A0O();
                }
                long j = c46903MVp.A00;
                C46898MVi c46898MVi = new C46898MVi();
                c46898MVi.A04 = file;
                c46898MVi.A07 = str;
                c46898MVi.A03 = mediaResource;
                c46898MVi.A00 = iIntValue;
                c46898MVi.A02 = h9g4;
                c46898MVi.A06 = str3;
                c46898MVi.A05 = str2;
                c46898MVi.A01 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C46904MVq c46904MVq = (C46904MVq) c5ra.A00(c34918GhX, c863740i, c46898MVi);
                C48257My9 c48257My92 = c46903MVp.A04;
                if (c48257My92 != null) {
                    A00("num_send_bytes", c48257My92.A00);
                }
                return c46904MVq;
            } catch (Throwable th) {
                C48257My9 c48257My93 = c46903MVp.A04;
                if (c48257My93 == null) {
                    throw th;
                }
                A00("num_send_bytes", c48257My93.A00);
                throw th;
            }
        } catch (HttpResponseException e) {
            if (e.getStatusCode() != 400) {
                throw e;
            }
            throw new MLW(AbstractC10760Rg.A0k("Server returned fatal http error code (", e.getMessage(), ")"), e);
        }
    }
}
