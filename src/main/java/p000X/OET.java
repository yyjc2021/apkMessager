package p000X;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;

/* loaded from: classes9.dex */
public final class OET implements Runnable {
    public static final String __redex_internal_original_name = "BloksPrepackagedCdnFetcher$fetchFromCdn$request$1$1";
    public final /* synthetic */ C48004Mrv A00;
    public final /* synthetic */ C39365Inm A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ HttpResponse A03;

    public OET(C48004Mrv c48004Mrv, C39365Inm c39365Inm, String str, HttpResponse httpResponse) {
        this.A03 = httpResponse;
        this.A00 = c48004Mrv;
        this.A02 = str;
        this.A01 = c39365Inm;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        HttpEntity entity = this.A03.getEntity();
        C48004Mrv c48004Mrv = this.A00;
        if (entity == null) {
            ClientProtocolException clientProtocolException = new ClientProtocolException(AbstractC10760Rg.A0Z("Missing HTTP entity for ", this.A02));
            C39365Inm c39365Inm = this.A01;
            C24750yX.A0G(c39365Inm, 1);
            c48004Mrv.A01.A02(c39365Inm, clientProtocolException);
            return;
        }
        ZipInputStream zipInputStream = new ZipInputStream(entity.getContent());
        C39365Inm c39365Inm2 = this.A01;
        C24750yX.A0G(c39365Inm2, 1);
        try {
            try {
                byte[] bArr = new byte[1024];
                for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                    if (!nextEntry.isDirectory()) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int i = zipInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        }
                        zipInputStream.closeEntry();
                        String strA03 = C24750yX.A03(byteArrayOutputStream);
                        zipInputStream.close();
                        String str = c48004Mrv.A02.A01;
                        Charset charset = AnonymousClass062.A05;
                        byte[] bArrA1Z = AbstractC93744aC.A1Z(strA03, charset);
                        Mac mac = Mac.getInstance("HmacSHA256");
                        mac.init(new SecretKeySpec(AbstractC93744aC.A1Z("prepackaged", charset), "HmacSHA256"));
                        byte[] bArrDoFinal = mac.doFinal(bArrA1Z);
                        C24750yX.A0C(bArrDoFinal);
                        String strA04 = C24750yX.A04(C0DH.A00(bArrDoFinal, false));
                        C24750yX.A0G(str, 0);
                        if (!str.equalsIgnoreCase(strA04)) {
                            throw AnonymousClass001.A0P("Downloaded zip file does not have valid checksum");
                        }
                        c48004Mrv.A01.A01(c39365Inm2, strA03, C17700kr.A00, null);
                        return;
                    }
                }
                zipInputStream.close();
                throw new Exception("Found no Bloks bundle in the downloaded zip.");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(zipInputStream, th);
                }
            }
        } catch (Exception e) {
            c48004Mrv.A01.A02(c39365Inm2, e);
        }
    }
}
