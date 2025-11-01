package com.facebook.cameracore.mediapipeline.services.externalasset;

import com.facebook.native_bridge.NativeDataPromise;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import p000X.AbstractC19000nL;
import p000X.AbstractC38241l7;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C38161kz;

/* loaded from: classes9.dex */
public class ExampleExternalAssetLocalDataSource implements ExternalAssetLocalDataSource {
    private String getLocalFilePath(String str) throws MalformedURLException {
        Object[] objArr;
        String str2;
        String path = null;
        if (str != null) {
            try {
                URL url = new URI(str).toURL();
                String protocol = url.getProtocol();
                if (protocol != null && protocol.equals("file")) {
                    path = url.getPath();
                    return path;
                }
            } catch (MalformedURLException e) {
                objArr = new Object[]{e};
                str2 = "Malformed URL when parsing asset URI";
                AbstractC19000nL.A04("ExampleExternalAssetLocalDataSource", str2, objArr);
                return path;
            } catch (URISyntaxException e2) {
                objArr = new Object[]{e2};
                str2 = "Failed to parse asset URI";
                AbstractC19000nL.A04("ExampleExternalAssetLocalDataSource", str2, objArr);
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
        } catch (IOException unused) {
            nativeDataPromise.setException("ExampleExternalAssetLocalDataSource fails to load file.");
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    @Override // com.facebook.cameracore.mediapipeline.services.externalasset.ExternalAssetLocalDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getStreamingURI(String str, String str2) {
        Integer num;
        String localFilePath;
        switch (str2.hashCode()) {
            case -384488815:
                if (!str2.equals("model/gltf-binary")) {
                    num = C0RG.A0N;
                    break;
                } else {
                    num = C0RG.A0C;
                    break;
                }
            case 452781974:
                if (str2.equals(AnonymousClass000.A00(83))) {
                    num = C0RG.A01;
                    break;
                }
                break;
            case 1911932022:
                if (str2.equals("image/*")) {
                    num = C0RG.A00;
                    break;
                }
                break;
        }
        if (num != C0RG.A01 || (localFilePath = getLocalFilePath(str)) == null) {
            return null;
        }
        File fileA0G = AnonymousClass001.A0G(localFilePath);
        if (fileA0G.isFile()) {
            return fileA0G.toURI().toString();
        }
        return null;
    }
}
