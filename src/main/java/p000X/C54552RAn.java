package p000X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.RAn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54552RAn implements InterfaceC56077RvR {
    public final Context A00;
    public final boolean A01;
    public final ConcurrentHashMap A02 = AbstractC50863Ofy.A15();
    public final boolean A03;

    public C54552RAn(Context context, boolean z, boolean z2) {
        this.A00 = context;
        this.A01 = z;
        this.A03 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[Catch: Exception -> 0x0102, all -> 0x018d, TryCatch #7 {Exception -> 0x0102, blocks: (B:14:0x002e, B:17:0x0038, B:40:0x009d, B:49:0x00c0, B:51:0x00c6, B:52:0x00ce, B:55:0x00d8, B:56:0x00e0, B:48:0x00b1, B:43:0x00a4, B:62:0x0101, B:61:0x00f2, B:44:0x00a8, B:46:0x00ac, B:59:0x00ec), top: B:91:0x002e, outer: #4 }] */
    @Override // p000X.InterfaceC56077RvR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53733QZw AT2(Uri uri) {
        String path;
        C53733QZw c53733QZwA01;
        Context context;
        C24750yX.A0G(uri, 0);
        boolean z = this.A03;
        if (!z) {
            ConcurrentHashMap concurrentHashMap = this.A02;
            if (concurrentHashMap.containsKey(uri)) {
                Object obj = concurrentHashMap.get(uri);
                if (obj != null) {
                    return (C53733QZw) obj;
                }
                throw AnonymousClass001.A0O();
            }
        }
        AbstractC53794QbQ.A01("SystemVideoMetadataExtractor.extract");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (z) {
                try {
                    c53733QZwA01 = C48729NNy.A01(uri, C48729NNy.A02);
                    if (c53733QZwA01 == null) {
                        if (this.A01) {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = null;
                            try {
                                try {
                                    context = this.A00;
                                } catch (SecurityException e) {
                                    AbstractC19000nL.A04("SystemVideoMetadataExtractor", "Failed to access file with content resolver", e);
                                    if (0 != 0) {
                                    }
                                }
                                if (context == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                try {
                                    assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                        throw AnonymousClass001.A0L("file descriptor null");
                                    }
                                    FileDescriptor fileDescriptor = assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor();
                                    if (!fileDescriptor.valid()) {
                                        throw AnonymousClass001.A0L("file description invalid");
                                    }
                                    if (assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength() < 0) {
                                        mediaMetadataRetriever.setDataSource(fileDescriptor);
                                    } else {
                                        mediaMetadataRetriever.setDataSource(fileDescriptor, assetFileDescriptorOpenAssetFileDescriptor.getStartOffset(), assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength());
                                    }
                                    try {
                                        assetFileDescriptorOpenAssetFileDescriptor.close();
                                    } catch (IOException e2) {
                                        AbstractC19000nL.A04("SystemVideoMetadataExtractor", AbstractC76793hO.A00(50), e2);
                                    }
                                } catch (FileNotFoundException e3) {
                                    throw new IllegalArgumentException("file not found", e3);
                                }
                            } catch (Throwable th) {
                                if (0 == 0) {
                                    throw th;
                                }
                                try {
                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                    throw th;
                                } catch (IOException e4) {
                                    AbstractC19000nL.A04("SystemVideoMetadataExtractor", AbstractC76793hO.A00(50), e4);
                                    throw th;
                                }
                            }
                        } else {
                            Context context2 = this.A00;
                            if (context2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            mediaMetadataRetriever.setDataSource(context2, uri);
                        }
                        c53733QZwA01 = AbstractC53949Qjg.A02(mediaMetadataRetriever, uri, uri.getPath() != null ? AbstractC50864Ofz.A0N(uri.getPath()) : 0L);
                        if (z) {
                            C48729NNy.A02(uri, c53733QZwA01, C48729NNy.A00, C48729NNy.A02);
                        } else {
                            this.A02.put(uri, c53733QZwA01);
                        }
                    }
                } catch (Exception e5) {
                    if (uri.getPath() == null) {
                        throw AnonymousClass001.A0T(AnonymousClass001.A0Z(uri, "Exception in extractMediaMetadata invalid path, uri is: ", AnonymousClass001.A0k()));
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Exception in extractMediaMetadata isFileExists: ");
                    AbstractC50865Og0.A1K(uri, sbA0k, AnonymousClass001.A1V(uri.getPath()));
                    sbA0k.append(AbstractC50864Ofz.A0N(uri.getPath()));
                    String strA0Z = AnonymousClass001.A0Z(uri, " file uri is: ", sbA0k);
                    if (AbstractC50864Ofz.A0N(uri.getPath()) == 576 && (path = uri.getPath()) != null && AbstractC18130li.A0V(path, "tts_audio", false)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(AnonymousClass001.A0G(uri.getPath()));
                            byte[] bArr = new byte[32];
                            fileInputStream.read(bArr, 0, 32);
                            fileInputStream.close();
                            strA0Z = AbstractC10760Rg.A0k(strA0Z, " file contents: ", AbstractC54086QoK.A05(bArr));
                        } catch (Exception e6) {
                            strA0Z = AbstractC10760Rg.A0k(strA0Z, " failed to read file contents: ", e6.getMessage());
                        }
                    }
                    throw C18N.A0r(strA0Z, e5);
                }
            }
            return c53733QZwA01;
        } finally {
            AbstractC53794QbQ.A00();
            AbstractC53949Qjg.A03(mediaMetadataRetriever);
        }
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT3(URL url) {
        C24750yX.A0G(url, 0);
        Uri uriA0F = AbstractC93734aB.A0F(url.toString());
        ConcurrentHashMap concurrentHashMap = this.A02;
        if (concurrentHashMap.containsKey(uriA0F)) {
            return (C53733QZw) concurrentHashMap.get(uriA0F);
        }
        AbstractC53794QbQ.A01("SystemVideoMetadataExtractor.extract");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(url.toString(), AnonymousClass001.A0w());
                C53733QZw c53733QZwA02 = AbstractC53949Qjg.A02(mediaMetadataRetriever, uriA0F, -1L);
                concurrentHashMap.put(C0C4.A04(url.toString()), c53733QZwA02);
                return c53733QZwA02;
            } catch (Exception e) {
                throw C18N.A0r(AnonymousClass001.A0Z(url, "Exception in extractMediaMetadata:  file url is: ", AnonymousClass001.A0k()), e);
            }
        } finally {
            AbstractC53794QbQ.A00();
            AbstractC53949Qjg.A03(mediaMetadataRetriever);
        }
    }
}
