package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.acra.util.AcraRadioMonitorBridge;
import com.facebook.acra.util.HttpConnectionProvider;
import com.facebook.acra.util.InputStreamField;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.Constants;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GV, reason: invalid class name */
/* loaded from: classes.dex */
public class C0GV implements InterfaceC23310us {
    public static final List A04 = Arrays.asList("log_type", "build_id", "app_id", "user_id", "device_id", AbstractC19630oQ.A0A.name);
    public final Uri A00;
    public final HttpConnectionProvider A01;
    public final C23400v1 A02;
    public final boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:149:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0367 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0368 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(InterfaceC20860qg interfaceC20860qg, Map map, int i) throws JSONException, ProtocolException {
        int length;
        InputStream errorStream;
        String str;
        String str2;
        String str3;
        String str4;
        InterfaceC20860qg c23380uz = interfaceC20860qg;
        Map mapA01 = map;
        C23400v1 c23400v1 = this.A02;
        if (c23400v1 != null) {
            if (c23400v1.A05) {
                c23380uz = new C23380uz(c23380uz, c23400v1);
            }
            mapA01 = c23400v1.A01(mapA01);
        }
        Uri uri = this.A00;
        HttpConnectionProvider httpConnectionProvider = this.A01;
        boolean z = this.A03;
        final C23340uv c23340uv = new C23340uv(uri, httpConnectionProvider, z);
        List list = A04;
        String[] strArrB81 = c23380uz.B81(list);
        int i2 = 0;
        while (true) {
            length = strArrB81.length;
            if (i2 >= length) {
                break;
            }
            String str5 = (String) list.get(i2);
            String str6 = strArrB81[i2];
            if (list.contains(str5) && str5 != null && (str6 == null || str6.equals(""))) {
                str6 = str5.endsWith("id") ? ConstantsKt.CAMERA_ID_FRONT : XplatRemoteAsset.UNKNOWN;
            }
            strArrB81[i2] = str6;
            i2++;
        }
        c23380uz.reset();
        HashMap map2 = new HashMap();
        String str7 = strArrB81[3];
        if (str7 != null && !str7.equals("") && !str7.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            map2.put("Cookie", AbstractC10760Rg.A0Z("c_user=", str7));
        }
        String str8 = strArrB81[2];
        if (str8 != null && !str8.equals("")) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("product", str8);
                jSONObject.put("network_tags", jSONObject2);
            } catch (JSONException e) {
                C18960nH.A0H("lacrima", "Failed to create analytics tags", e);
            }
            map2.put("X-FB-Request-Analytics-Tags", jSONObject.toString());
        }
        c23340uv.A01 = map2;
        HashMap map3 = new HashMap();
        for (int i3 = 0; i3 < length; i3++) {
            if (i3 == 5) {
                map3.put("consent_choice", "true".equals(strArrB81[i3]) ? ConstantsKt.CAMERA_ID_FRONT : ConstantsKt.CAMERA_ID_BACK);
            } else {
                map3.put(list.get(i3), strArrB81[i3]);
            }
        }
        Properties properties = new Properties();
        properties.setProperty(AbstractC19630oQ.A1Q.name, String.valueOf(i));
        String str9 = AbstractC19630oQ.A2n.name;
        C0GZ c0gz = new C0GZ();
        HashSet hashSet = new HashSet();
        while (c23380uz.B21(c0gz)) {
            if (list.contains(c0gz.A00) && (str3 = c0gz.A00) != null && ((str4 = c0gz.A01) == null || str4.equals(""))) {
                c0gz.A01 = str3.endsWith("id") ? ConstantsKt.CAMERA_ID_FRONT : XplatRemoteAsset.UNKNOWN;
            }
            String str10 = c0gz.A00;
            if (str10 != null && c0gz.A01 != null) {
                hashSet.add(str10);
            }
        }
        c23380uz.reset();
        properties.put(str9, String.valueOf(hashSet.size()));
        properties.put(AbstractC19630oQ.A9x.name, AbstractC19310nr.A00());
        c23380uz.A63(properties);
        map3.put("schema_version", String.valueOf(1));
        map3.put("schema_type", "LACRIMA");
        HttpURLConnection connection = c23340uv.A03.getConnection(new URL(c23340uv.A02.toString()));
        String string = UUID.randomUUID().toString();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("User-Agent", "Android");
        connection.setRequestProperty("Content-Type", String.format("multipart/form-data;boundary=%s", string));
        Map map4 = c23340uv.A01;
        if (map4 != null && !map4.isEmpty()) {
            for (Map.Entry entry : c23340uv.A01.entrySet()) {
                connection.setRequestProperty(entry.getKey().toString(), entry.getValue().toString());
            }
        }
        connection.setDoOutput(true);
        connection.setChunkedStreamingMode(0);
        try {
            final C0FB c0fbA01 = C0F9.A01(connection, -852882599);
            try {
                OutputStream outputStreamCreateOutputDecorator = c23340uv.A04 ? new OutputStream() { // from class: X.0uu
                    @Override // java.io.OutputStream
                    public void write(byte[] bArr, int i4, int i5) throws IOException {
                        c0fbA01.write(bArr, i4, i5);
                        c23340uv.A00 += i5;
                    }

                    @Override // java.io.OutputStream
                    public void write(int i4) throws IOException {
                        c0fbA01.write(i4);
                        C23340uv c23340uv2 = c23340uv;
                        c23340uv2.A00 = 1 + c23340uv2.A00;
                    }

                    @Override // java.io.OutputStream
                    public void write(byte[] bArr) throws IOException {
                        c0fbA01.write(bArr);
                        c23340uv.A00 += bArr.length;
                    }
                } : AcraRadioMonitorBridge.mListener == null ? c0fbA01 : AcraRadioMonitorBridge.createOutputDecorator(c0fbA01);
                try {
                    for (Map.Entry entry2 : map3.entrySet()) {
                        C23340uv.A00(outputStreamCreateOutputDecorator, (String) entry2.getKey(), String.valueOf(entry2.getValue()), string);
                    }
                    C0GZ c0gz2 = new C0GZ();
                    while (c23380uz.B21(c0gz2)) {
                        if (list.contains(c0gz2.A00) && (str = c0gz2.A00) != null && ((str2 = c0gz2.A01) == null || str2.equals(""))) {
                            c0gz2.A01 = str.endsWith("id") ? ConstantsKt.CAMERA_ID_FRONT : XplatRemoteAsset.UNKNOWN;
                        }
                        String str11 = c0gz2.A01;
                        if (str11 != null) {
                            C23340uv.A00(outputStreamCreateOutputDecorator, AbstractC10760Rg.A0k("data[", c0gz2.A00, "]"), str11, string);
                        }
                    }
                    Iterator it = mapA01.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        InputStreamField inputStreamField = (InputStreamField) entryA13.getValue();
                        boolean z2 = inputStreamField.mSendCompressed;
                        boolean z3 = inputStreamField.mSendAsAFile;
                        Object key = entryA13.getKey();
                        outputStreamCreateOutputDecorator.write(String.format("--%s\r\nContent-Disposition: %s\"%s\"\r\nContent-Type: application/binary\r\nContent-Transfer-Encoding: binary\r\n\r\n", string, z3 ? "form-data; filename=\"file\"; name=" : "form-data; name=", key.toString()).getBytes());
                        try {
                            int i4 = C23340uv.A05;
                            if (i4 > 0 && inputStreamField.mLength >= i4) {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                mapA0w.put("key", key.toString());
                                AbstractC23000uN.A01("length", String.valueOf(inputStreamField.mLength), mapA0w).C3q("AttachmentTooLarge", null, mapA0w);
                            }
                            if (z2) {
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStreamCreateOutputDecorator);
                                InputStream inputStream = inputStreamField.mInputStream;
                                byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                                while (true) {
                                    int i5 = inputStream.read(bArr);
                                    if (i5 == -1) {
                                        break;
                                    }
                                    gZIPOutputStream.write(bArr, 0, i5);
                                }
                                gZIPOutputStream.finish();
                            } else {
                                InputStream inputStream2 = inputStreamField.mInputStream;
                                byte[] bArr2 = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                                while (true) {
                                    int i6 = inputStream2.read(bArr2);
                                    if (i6 != -1) {
                                        outputStreamCreateOutputDecorator.write(bArr2, 0, i6);
                                    }
                                }
                            }
                        } catch (IOException | OutOfMemoryError e2) {
                            C18960nH.A0L("lacrima", "Attachment failed: %s %d", e2, key, Long.valueOf(inputStreamField.mLength));
                            AbstractC23000uN.A00().C3q("RelHttpRequest", e2, null);
                        }
                        outputStreamCreateOutputDecorator.write("\r\n".getBytes());
                    }
                    outputStreamCreateOutputDecorator.write(String.format("--%s--\r\n", string).getBytes());
                    outputStreamCreateOutputDecorator.flush();
                    int responseCode = connection.getResponseCode();
                    if (responseCode != 200) {
                        errorStream = connection.getErrorStream();
                        if (errorStream != null) {
                        }
                        outputStreamCreateOutputDecorator.close();
                        c0fbA01.close();
                        if (z) {
                            AbstractC23000uN.A00().BuH("report_send", Collections.singletonMap("lacrima_request_size_bytes", String.valueOf(c23340uv.A00)));
                        }
                        return responseCode != 200;
                    }
                    errorStream = C0F9.A00(connection, -1976237592);
                    errorStream.close();
                    outputStreamCreateOutputDecorator.close();
                    c0fbA01.close();
                    if (z) {
                    }
                    if (responseCode != 200) {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
            connection.disconnect();
        }
    }

    @Override // p000X.InterfaceC23310us
    public final boolean Cuq(InterfaceC20860qg interfaceC20860qg, File file, String str, Map map, int i) throws IOException {
        HashMap map2 = new HashMap();
        try {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                File file2 = (File) entryA13.getValue();
                if (file2.exists()) {
                    map2.put((String) entryA13.getKey(), new InputStreamField(new FileInputStream(file2), true, true, file2.length()));
                } else {
                    C18960nH.A0O("lacrima", "Attachment missing: %s %s", entryA13.getKey(), file2.getPath());
                }
            }
            boolean zA00 = A00(interfaceC20860qg, map2, i);
            Iterator it2 = map2.values().iterator();
            while (it2.hasNext()) {
                ((InputStreamField) it2.next()).mInputStream.close();
            }
            return zA00;
        } catch (Throwable th) {
            Iterator itA11 = AnonymousClass001.A11(map2);
            while (itA11.hasNext()) {
                ((InputStreamField) itA11.next()).mInputStream.close();
            }
            throw th;
        }
    }

    @NeverInline
    public C0GV(Uri uri, HttpConnectionProvider httpConnectionProvider, C23400v1 c23400v1, boolean z) {
        this.A00 = uri;
        this.A01 = httpConnectionProvider;
        this.A02 = c23400v1;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC23310us
    public boolean ADf(Context context) {
        return C0GY.A00(context);
    }
}
