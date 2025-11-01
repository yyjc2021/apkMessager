package com.facebook.compphoto.sdk.pipeline.graphs.arengine.asset;

import com.facebook.cameracore.mediapipeline.services.externalasset.ExternalAssetLocalDataSource;
import com.facebook.cameracore.mediapipeline.services.externalasset.ExternalAssetResponse;
import com.facebook.native_bridge.NativeDataPromise;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import p000X.AbstractC19000nL;
import p000X.AbstractC38241l7;
import p000X.C38161kz;

/* loaded from: classes9.dex */
public class TreatmentExternalAssetLocalDataSource implements ExternalAssetLocalDataSource {
    private String getLocalFilePath(String str) throws MalformedURLException {
        Object[] objArr;
        String str2;
        String path = null;
        if (str != null) {
            try {
                URL url = new URI(str).toURL();
                String protocol = url.getProtocol();
                String host = url.getHost();
                if (protocol != null && protocol.equals("file") && host != null && host.equals("file.path")) {
                    path = url.getPath();
                    return path;
                }
            } catch (MalformedURLException e) {
                objArr = new Object[]{e};
                str2 = "Malformed URL for asset URI";
                AbstractC19000nL.A04("TreatmentExternalAssetLocalDataSource", str2, objArr);
                return path;
            } catch (URISyntaxException e2) {
                objArr = new Object[]{e2};
                str2 = "Invalid URI syntax for asset URI";
                AbstractC19000nL.A04("TreatmentExternalAssetLocalDataSource", str2, objArr);
                return path;
            }
        }
        return path;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.externalasset.ExternalAssetLocalDataSource
    public boolean getAsset(NativeDataPromise nativeDataPromise, String str, String str2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String localFilePath = getLocalFilePath(str);
        if (localFilePath == null) {
            return false;
        }
        C38161kz c38161kz = new C38161kz(localFilePath);
        byte[] bArr = new byte[(int) c38161kz.length()];
        try {
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(AbstractC38241l7.A00(c38161kz)));
            try {
                dataInputStream.readFully(bArr);
                ExternalAssetResponse externalAssetResponse = new ExternalAssetResponse();
                externalAssetResponse.buffer = bArr;
                externalAssetResponse.length = (int) c38161kz.length();
                externalAssetResponse.completed = true;
                nativeDataPromise.setValue(externalAssetResponse);
                dataInputStream.close();
                return true;
            } finally {
            }
        } catch (IOException e) {
            AbstractC19000nL.A04("TreatmentExternalAssetLocalDataSource", "Failed to read asset file", e);
            nativeDataPromise.setException("ExampleExternalAssetLocalDataSource fails to load file.");
            return false;
        }
    }

    @Override // com.facebook.cameracore.mediapipeline.services.externalasset.ExternalAssetLocalDataSource
    public String getStreamingURI(String str, String str2) {
        return null;
    }
}
