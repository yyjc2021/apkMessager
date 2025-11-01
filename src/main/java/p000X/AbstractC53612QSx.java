package p000X;

import android.media.MediaFormat;
import android.os.Build;
import com.facebook.common.dextricks.Constants;
import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* renamed from: X.QSx */
/* loaded from: classes10.dex */
public abstract class AbstractC53612QSx {
    public static MediaFormat A00(C53771Qak c53771Qak, String str, boolean z, boolean z2, boolean z3) {
        int i;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, c53771Qak.A05, c53771Qak.A04);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger(TraceFieldType.Bitrate, c53771Qak.A00);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", c53771Qak.A03);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 5);
        mediaFormatCreateVideoFormat.setInteger("channel-count", 1);
        mediaFormatCreateVideoFormat.setInteger("max-input-size", 0);
        if (c53771Qak.A09) {
            mediaFormatCreateVideoFormat.setInteger("color-range", 2);
            mediaFormatCreateVideoFormat.setInteger("color-standard", c53771Qak.A01);
            mediaFormatCreateVideoFormat.setInteger("color-transfer", c53771Qak.A02);
        }
        if (!"video/av01".equals(str)) {
            if ("video/hevc".equals(str)) {
                mediaFormatCreateVideoFormat.setInteger("profile", 1);
                mediaFormatCreateVideoFormat.setInteger("level", 1024);
                if (c53771Qak.A02 == 7) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 2);
                    mediaFormatCreateVideoFormat.setInteger("level", Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                    if (Build.VERSION.SDK_INT >= 33) {
                        mediaFormatCreateVideoFormat.setFeatureEnabled("hdr-editing", true);
                        return mediaFormatCreateVideoFormat;
                    }
                }
            } else {
                i = 256;
                if (z) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 8);
                    mediaFormatCreateVideoFormat.setInteger("level", 256);
                    if (z2) {
                        mediaFormatCreateVideoFormat.setInteger(Build.VERSION.SDK_INT >= 29 ? "max-bframes" : "latency", 1);
                        return mediaFormatCreateVideoFormat;
                    }
                } else if (z3) {
                    mediaFormatCreateVideoFormat.setInteger("profile", 1);
                }
            }
            return mediaFormatCreateVideoFormat;
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0i("Attempting to configure AV1 codec on API level ", " (<29)", 28));
        }
        mediaFormatCreateVideoFormat.setInteger("profile", 1);
        i = 512;
        mediaFormatCreateVideoFormat.setInteger("level", i);
        return mediaFormatCreateVideoFormat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Boolean, java.lang.Object] */
    public static void A01(MediaFormat mediaFormat, String str, Map map) {
        String str2;
        if (mediaFormat == null || map == null) {
            return;
        }
        String strA0Z = AbstractC10760Rg.A0Z(str, "_MF_");
        String string = mediaFormat.getString("mime");
        if (string != null) {
            map.put(AbstractC10760Rg.A0Z(strA0Z, "mime"), string);
        }
        try {
            Integer numValueOf = Integer.valueOf(mediaFormat.getInteger("color-format"));
            if (numValueOf != null) {
                AbstractC36436HSr.A1U(numValueOf, AbstractC10760Rg.A0Z(strA0Z, "color-format"), map);
            }
        } catch (Exception unused) {
        }
        try {
            Integer numValueOf2 = Integer.valueOf(mediaFormat.getInteger("color-range"));
            if (numValueOf2 != null) {
                AbstractC36436HSr.A1U(numValueOf2, AbstractC10760Rg.A0Z(strA0Z, "color-range"), map);
            }
        } catch (Exception unused2) {
        }
        try {
            Integer numValueOf3 = Integer.valueOf(mediaFormat.getInteger("color-standard"));
            if (numValueOf3 != null) {
                AbstractC36436HSr.A1U(numValueOf3, AbstractC10760Rg.A0Z(strA0Z, "color-standard"), map);
            }
        } catch (Exception unused3) {
        }
        try {
            Integer numValueOf4 = Integer.valueOf(mediaFormat.getInteger("color-transfer"));
            if (numValueOf4 != null) {
                AbstractC36436HSr.A1U(numValueOf4, AbstractC10760Rg.A0Z(strA0Z, "color-transfer"), map);
            }
        } catch (Exception unused4) {
        }
        try {
            Integer numValueOf5 = Integer.valueOf(mediaFormat.getInteger("profile"));
            if (numValueOf5 != null) {
                AbstractC36436HSr.A1U(numValueOf5, AbstractC10760Rg.A0Z(strA0Z, "profile"), map);
            }
        } catch (Exception unused5) {
        }
        try {
            if (Integer.valueOf(mediaFormat.getInteger("level")) != null) {
                ECG.A1T(AbstractC10760Rg.A0Z(strA0Z, "level"), map, mediaFormat.getInteger("level"));
            }
        } catch (Exception unused6) {
        }
        ?? ValueOf = Build.VERSION.SDK_INT;
        if (ValueOf >= 33) {
            try {
                ValueOf = Boolean.valueOf(mediaFormat.getFeatureEnabled("HdrEditing"));
                if (ValueOf != 0) {
                    AbstractC36436HSr.A1U(ValueOf, AbstractC10760Rg.A0Z(strA0Z, "hdr-editing"), map);
                }
            } catch (Exception unused7) {
            }
        } else {
            str2 = ValueOf < 29 ? "latency" : "max-bframes";
        }
        try {
            Integer numValueOf6 = Integer.valueOf(mediaFormat.getInteger(str2));
            if (numValueOf6 != null) {
                AbstractC36436HSr.A1U(numValueOf6, AbstractC10760Rg.A0Z(strA0Z, str2), map);
            }
        } catch (Exception unused8) {
        }
    }
}
