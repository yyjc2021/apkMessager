package p000X;

import android.content.Context;
import java.io.File;

/* renamed from: X.5KD */
/* loaded from: classes4.dex */
public abstract class C5KD {
    public static final File A00(Context context, File file, String str) {
        File file2 = new File(new File(file, "media_bank"), "AdvancedCrypto");
        C0MD c0md = new C0MD();
        C0MD.A07(C0P9.A03.A00(context), c0md, file2, str);
        return new File(c0md.A0A(), "persistent");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final File A01(File file, String str, String str2, int i, boolean z, boolean z2) {
        String str3;
        if (!z) {
            str3 = "";
        } else if (i == AbstractC1291566q.A00(C0RG.A01)) {
            str3 = "prev.";
        } else if (i == AbstractC1291566q.A00(C0RG.A0C)) {
            str3 = "att.";
        } else if (i == AbstractC1291566q.A00(C0RG.A0N)) {
            str3 = "header_attribution.";
        } else if (i == AbstractC1291566q.A00(C0RG.A0Y)) {
            str3 = "static_preview.";
        } else if (i == AbstractC1291566q.A00(C0RG.A0j)) {
            str3 = "overlay.";
        }
        String strA0k = AbstractC10760Rg.A0k(str3, str, z2 ? A02(str2) : "");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, strA0k);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0137 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(String str) {
        String str2;
        String str3;
        if (str != null) {
            switch (str.hashCode()) {
                case -1662384007:
                    if (str.equals("video/mp2t")) {
                        return ".ts";
                    }
                    break;
                case -1662382439:
                    if (str.equals("video/mpeg")) {
                        return ".mpeg";
                    }
                    break;
                case -1487103447:
                    if (str.equals("image/tiff")) {
                        return ".tif";
                    }
                    break;
                case -1487018032:
                    if (str.equals("image/webp")) {
                        return ".webp";
                    }
                    break;
                case -1248334925:
                    if (str.equals("application/pdf")) {
                        return ".pdf";
                    }
                    break;
                case -1248332507:
                    str3 = "application/rtf";
                    if (!str.equals(str3)) {
                        return ".rtf";
                    }
                    break;
                case -1248326952:
                    if (str.equals("application/xml")) {
                        return ".xml";
                    }
                    break;
                case -1248325150:
                    if (str.equals(C18M.A00(159))) {
                        return ".zip";
                    }
                    break;
                case -1178209489:
                    if (str.equals("application/vnd.apple.pages")) {
                        return ".pages";
                    }
                    break;
                case -1082243251:
                    if (str.equals("text/html")) {
                        return ".html";
                    }
                    break;
                case -1073633483:
                    if (str.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation")) {
                        return ".pptx";
                    }
                    break;
                case -1071817359:
                    if (str.equals("application/vnd.ms-powerpoint")) {
                        return ".ppt";
                    }
                    break;
                case -1050893613:
                    if (str.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
                        return ".docx";
                    }
                    break;
                case -1004747231:
                    if (str.equals("text/css")) {
                        return ".css";
                    }
                    break;
                case -1004747228:
                    if (str.equals("text/csv")) {
                        return ".csv";
                    }
                    break;
                case -1004732798:
                    str3 = "text/rtf";
                    if (!str.equals(str3)) {
                    }
                    break;
                case -958424608:
                    if (str.equals("text/calendar")) {
                        return ".ics";
                    }
                    break;
                case -879272239:
                    if (str.equals("image/bmp")) {
                        return ".bmp";
                    }
                    break;
                case -879267568:
                    if (str.equals("image/gif")) {
                        return ".gif";
                    }
                    break;
                case -879258763:
                    if (str.equals("image/png")) {
                        return ".png";
                    }
                    break;
                case -533161071:
                    if (str.equals("text/markdown")) {
                        return ".md";
                    }
                    break;
                case -366307023:
                    if (str.equals("application/vnd.ms-excel")) {
                        return ".xls";
                    }
                    break;
                case -43840953:
                    if (str.equals(AbstractC50862Ofx.A00(25))) {
                        return ".json";
                    }
                    break;
                case 187078282:
                    if (str.equals("audio/aac")) {
                        return ".aac";
                    }
                    break;
                case 187090232:
                    str2 = "audio/mp4";
                    if (!str.equals(str2)) {
                        return ".mp4";
                    }
                    break;
                case 187091926:
                    if (str.equals("audio/ogg")) {
                        return ".oga";
                    }
                    break;
                case 187099443:
                    if (str.equals("audio/wav")) {
                        return ".wav";
                    }
                    break;
                case 363965503:
                    if (str.equals("application/x-rar-compressed")) {
                        return ".rar";
                    }
                    break;
                case 364534113:
                    if (str.equals("font/otf")) {
                        return ".otf";
                    }
                    break;
                case 364538918:
                    if (str.equals("font/ttf")) {
                        return ".ttf";
                    }
                    break;
                case 415064821:
                    if (str.equals("application/vnd.apple.numbers")) {
                        return ".numbers";
                    }
                    break;
                case 817335912:
                    if (str.equals("text/plain")) {
                        return ".txt";
                    }
                    break;
                case 904647503:
                    if (str.equals("application/msword")) {
                        return ".doc";
                    }
                    break;
                case 1178484637:
                    if (str.equals(AnonymousClass000.A00(114))) {
                        return ".dat";
                    }
                    break;
                case 1331848029:
                    str2 = "video/mp4";
                    if (!str.equals(str2)) {
                    }
                    break;
                case 1331849723:
                    if (str.equals("video/ogg")) {
                        return ".ogv";
                    }
                    break;
                case 1504831518:
                    if (str.equals("audio/mpeg")) {
                        return ".mp3";
                    }
                    break;
                case 1504891608:
                    if (str.equals("audio/opus")) {
                        return ".opus";
                    }
                    break;
                case 1505118770:
                    if (str.equals("audio/webm")) {
                        return ".weba";
                    }
                    break;
                case 1600904060:
                    if (str.equals("application/vnd.apple.keynote")) {
                        return ".key";
                    }
                    break;
                case 1993842850:
                    if (str.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
                        return ".xlsx";
                    }
                    break;
            }
        }
        return ".jpg";
    }
}
