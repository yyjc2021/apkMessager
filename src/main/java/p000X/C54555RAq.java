package p000X;

import android.net.Uri;
import com.facebook.ffmpeg.FFMpegMediaMetadataRetriever;
import com.facebook.videolite.transcoder.base.SphericalMetadata;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: X.RAq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54555RAq implements InterfaceC56077RvR {
    public final C117345fP A00;
    public final ConcurrentHashMap A01;
    public final boolean A02;

    public C54555RAq(C117345fP c117345fP, boolean z) {
        C24750yX.A0G(c117345fP, 1);
        this.A00 = c117345fP;
        this.A02 = z;
        this.A01 = AbstractC50863Ofy.A15();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C53733QZw A00(FFMpegMediaMetadataRetriever fFMpegMediaMetadataRetriever, long j) throws XmlPullParserException, IOException, C52287Pju {
        SphericalMetadata sphericalMetadata;
        String sphericalMetadataXml;
        XmlPullParserFactory xmlPullParserFactoryNewInstance;
        long durationMs = fFMpegMediaMetadataRetriever.getDurationMs();
        int width = fFMpegMediaMetadataRetriever.getWidth();
        int height = fFMpegMediaMetadataRetriever.getHeight();
        int rotation = fFMpegMediaMetadataRetriever.getRotation();
        String colorTransferType = fFMpegMediaMetadataRetriever.getColorTransferType();
        C24750yX.A0C(colorTransferType);
        String str = "smpte2084";
        int i = colorTransferType.equals("smpte2084") ? 6 : 3;
        int i2 = 1;
        switch (colorTransferType.hashCode()) {
            case -974099030:
                if (colorTransferType.equals("smpte170m")) {
                    i2 = 4;
                    break;
                }
                break;
            case -974075775:
                if (colorTransferType.equals(str)) {
                    i2 = 6;
                    break;
                }
                break;
            case 2113018878:
                str = "bt2020-10";
                if (colorTransferType.equals(str)) {
                }
                break;
            case 2113018909:
                str = "bt2020-20";
                if (colorTransferType.equals(str)) {
                }
                break;
        }
        int bitRate = fFMpegMediaMetadataRetriever.getBitRate();
        int audioBitRate = fFMpegMediaMetadataRetriever.getAudioBitRate();
        String codecType = fFMpegMediaMetadataRetriever.getCodecType();
        String audioCodecType = fFMpegMediaMetadataRetriever.getAudioCodecType();
        String copyright = fFMpegMediaMetadataRetriever.getCopyright();
        String composer = fFMpegMediaMetadataRetriever.getComposer();
        String description = fFMpegMediaMetadataRetriever.getDescription();
        String comment = fFMpegMediaMetadataRetriever.getComment();
        String creationTime = fFMpegMediaMetadataRetriever.getCreationTime();
        if (durationMs < 0 && bitRate > 0) {
            durationMs = ((8 * j) * 1000) / bitRate;
        }
        try {
            sphericalMetadataXml = fFMpegMediaMetadataRetriever.getSphericalMetadataXml();
            C24750yX.A0C(sphericalMetadataXml);
            try {
                xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            } catch (Exception e) {
                throw new C52287Pju(e);
            }
        } catch (Exception unused) {
            sphericalMetadata = null;
        }
        if (xmlPullParserFactoryNewInstance == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        if (xmlPullParserNewPullParser == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        xmlPullParserNewPullParser.setInput(new StringReader(sphericalMetadataXml));
        boolean zEqualsIgnoreCase = false;
        String str2 = "";
        String str3 = "";
        String text = "";
        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
            if (eventType == 3) {
                String name = xmlPullParserNewPullParser.getName();
                if (name == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA04 = C24750yX.A04(name);
                int iHashCode = strA04.hashCode();
                if (iHashCode != 688264603) {
                    if (iHashCode != 1033550429) {
                        if (iHashCode == 1135581705 && strA04.equals("projectiontype")) {
                            str2 = text;
                        }
                    } else if (strA04.equals("spherical")) {
                        zEqualsIgnoreCase = text.equalsIgnoreCase("true");
                    }
                } else if (strA04.equals("stereomode")) {
                    str3 = text;
                }
            } else if (eventType == 4 && (text = xmlPullParserNewPullParser.getText()) == null) {
                text = "";
            }
        }
        sphericalMetadata = zEqualsIgnoreCase ? new SphericalMetadata(str2, str3) : null;
        return new C53733QZw(sphericalMetadata, copyright, null, comment, null, creationTime, codecType, audioCodecType, composer, description, "VIDEO", null, C18170lm.A00, width, height, rotation, i, i2, audioBitRate, durationMs, bitRate, j, C18O.A1T(audioBitRate));
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT2(Uri uri) {
        C24750yX.A0G(uri, 0);
        boolean z = this.A02;
        if (!z) {
            ConcurrentHashMap concurrentHashMap = this.A01;
            if (concurrentHashMap.containsKey(uri)) {
                Object obj = concurrentHashMap.get(uri);
                if (obj != null) {
                    return (C53733QZw) obj;
                }
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        AbstractC53794QbQ.A01("FFMpegVideoMetadataExtractor.extract");
        if (z) {
            try {
                C53733QZw c53733QZwA01 = C48729NNy.A01(uri, C48729NNy.A01);
                if (c53733QZwA01 != null) {
                    return c53733QZwA01;
                }
            } catch (Exception e) {
                AbstractC53794QbQ.A00();
                throw new IOException(AnonymousClass001.A0Z(uri, "Error initializing FFMpegMetadataExtractor ", AnonymousClass001.A0k()), e);
            }
        }
        String path = uri.getPath();
        if (path == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        File fileA0G = AnonymousClass001.A0G(path);
        FFMpegMediaMetadataRetriever fFMpegMediaMetadataRetriever = new FFMpegMediaMetadataRetriever(this.A00, fileA0G.getPath());
        fFMpegMediaMetadataRetriever.initialize();
        try {
            try {
                C53733QZw c53733QZwA00 = A00(fFMpegMediaMetadataRetriever, fileA0G.length());
                if (z) {
                    C48729NNy.A02(uri, c53733QZwA00, C48729NNy.A00, C48729NNy.A01);
                } else {
                    this.A01.put(uri, c53733QZwA00);
                }
                AbstractC53794QbQ.A00();
                try {
                    fFMpegMediaMetadataRetriever.release();
                } catch (Exception unused) {
                }
                return c53733QZwA00;
            } catch (Exception e2) {
                throw new IOException("Error extracting metadata", e2);
            }
        } finally {
        }
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT3(URL url) throws IOException {
        C24750yX.A0G(url, 0);
        ConcurrentHashMap concurrentHashMap = this.A01;
        if (concurrentHashMap.containsKey(Uri.parse(url.toString()))) {
            Object obj = concurrentHashMap.get(Uri.parse(url.toString()));
            if (obj != null) {
                return (C53733QZw) obj;
            }
            throw AnonymousClass001.A0O();
        }
        AbstractC53794QbQ.A01("FFMpegVideoMetadataExtractor.extract");
        try {
            FFMpegMediaMetadataRetriever fFMpegMediaMetadataRetriever = new FFMpegMediaMetadataRetriever(this.A00, url.toString());
            fFMpegMediaMetadataRetriever.initialize();
            try {
                try {
                    C53733QZw c53733QZwA00 = A00(fFMpegMediaMetadataRetriever, -1L);
                    concurrentHashMap.put(C0C4.A04(url.toString()), c53733QZwA00);
                    AbstractC53794QbQ.A00();
                    try {
                        fFMpegMediaMetadataRetriever.release();
                    } catch (Exception unused) {
                    }
                    return c53733QZwA00;
                } finally {
                }
            } catch (Exception e) {
                throw new IOException("Error extracting metadata", e);
            }
        } catch (Exception e2) {
            AbstractC53794QbQ.A00();
            throw new IOException(AnonymousClass001.A0Z(url, "Error initializing FFMpegMetadataExtractor ", AnonymousClass001.A0k()), e2);
        }
    }
}
