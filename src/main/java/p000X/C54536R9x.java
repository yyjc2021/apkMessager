package p000X;

import android.net.Uri;
import com.facebook.ffmpeg.FFMpegBadDataException;
import com.facebook.ffmpeg.FFMpegMediaMetadataRetriever;
import com.facebook.videocodec.base.SphericalMetadata;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.R9x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54536R9x implements InterfaceC55713RnE {
    public final C273418w A00 = C273518x.A00(131281);
    public final QEX A01 = (QEX) AbstractC272018e.A05(148462);

    @Override // p000X.InterfaceC55713RnE
    public EFY AT6(Uri uri) throws IOException {
        String sphericalMetadataXml;
        XmlPullParserFactory xmlPullParserFactoryNewInstance;
        SphericalMetadata sphericalMetadata;
        C24750yX.A0G(uri, 0);
        try {
            L9Q l9qA02 = ((L9O) C273418w.A0D(this.A00)).A02(uri, C0RG.A0C);
            try {
                QEX qex = this.A01;
                File file = l9qA02.A00;
                FFMpegMediaMetadataRetriever fFMpegMediaMetadataRetriever = new FFMpegMediaMetadataRetriever(qex.A00, file.getPath());
                fFMpegMediaMetadataRetriever.initialize();
                try {
                    long durationMs = fFMpegMediaMetadataRetriever.getDurationMs();
                    int width = fFMpegMediaMetadataRetriever.getWidth();
                    int height = fFMpegMediaMetadataRetriever.getHeight();
                    int rotation = fFMpegMediaMetadataRetriever.getRotation();
                    int bitRate = fFMpegMediaMetadataRetriever.getBitRate();
                    long length = file.length();
                    int audioBitRate = fFMpegMediaMetadataRetriever.getAudioBitRate();
                    String copyright = fFMpegMediaMetadataRetriever.getCopyright();
                    String comment = fFMpegMediaMetadataRetriever.getComment();
                    String composer = fFMpegMediaMetadataRetriever.getComposer();
                    String description = fFMpegMediaMetadataRetriever.getDescription();
                    String codecType = fFMpegMediaMetadataRetriever.getCodecType();
                    C1BN.A0A();
                    SphericalMetadata sphericalMetadata2 = null;
                    String audioCodecType = C18N.A1X(C1CO.A08(), 36314060156903483L) ? fFMpegMediaMetadataRetriever.getAudioCodecType() : null;
                    try {
                        sphericalMetadataXml = fFMpegMediaMetadataRetriever.getSphericalMetadataXml();
                        C24750yX.A0C(sphericalMetadataXml);
                        try {
                            xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                        } catch (Exception e) {
                            throw new C52283Pjq(e);
                        }
                    } catch (Exception e2) {
                        AbstractC19000nL.A04("FFMpegVideoMetadataExtractor", "Failed to extract spherical metadata", e2);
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
                    String str = "";
                    String str2 = "";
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
                                        str = text;
                                    }
                                } else if (strA04.equals("spherical")) {
                                    zEqualsIgnoreCase = text.equalsIgnoreCase("true");
                                }
                            } else if (strA04.equals("stereomode")) {
                                str2 = text;
                            }
                        } else if (eventType == 4 && (text = xmlPullParserNewPullParser.getText()) == null) {
                            text = "";
                        }
                    }
                    if (zEqualsIgnoreCase) {
                        sphericalMetadata = new SphericalMetadata();
                        C2N6.A07(str, "projectionType");
                        sphericalMetadata.A00 = str;
                        C2N6.A07(str2, "stereoMode");
                        sphericalMetadata.A01 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        sphericalMetadata = null;
                    }
                    sphericalMetadata2 = sphericalMetadata;
                    if (sphericalMetadata != null) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "video_upload_spherical_metadata_found");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("isSpherical", "true");
                            c62112rgA0A.A7f("projectionType", sphericalMetadata.A00);
                            c62112rgA0A.A7f("stereoMode", sphericalMetadata.A01);
                            c62112rgA0A.Beo();
                        }
                    }
                    return new EFY(sphericalMetadata2, copyright, comment, null, null, codecType, audioCodecType, composer, description, width, height, rotation, bitRate, audioBitRate, durationMs, length);
                } finally {
                    fFMpegMediaMetadataRetriever.release();
                }
            } finally {
                l9qA02.A00();
            }
        } catch (FFMpegBadDataException e3) {
            throw new IOException(e3);
        } catch (RuntimeException e4) {
            throw new IOException(e4);
        }
    }
}
