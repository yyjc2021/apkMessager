package p000X;

import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.List;

/* renamed from: X.QhY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53861QhY {
    public double A00;
    public int A01;
    public int A02;
    public List A03;

    public static final double A00(double d, double d2, double d3) {
        if (d3 == 0.0d) {
            return d - d2;
        }
        double d4 = d3 * 2.6d;
        return (Math.min(Math.max(d, d2 - d4), d4 + d2) - d2) / d3;
    }

    public static final C53444QHq A01(C53861QhY c53861QhY, C52718PsA c52718PsA, C53718QYz c53718QYz, C52473Pnx c52473Pnx, C53712QYt c53712QYt, long j, long j2) {
        C53444QHq c53444QHq;
        double dExp;
        double dPow;
        int i;
        if (c53718QYz != null && c52718PsA != null && c53712QYt != null && c52473Pnx != null) {
            try {
                List<C52472Pnw> list = c53861QhY.A03;
                if (!list.isEmpty()) {
                    QZ8 qz8 = new QZ8();
                    double d = -1.0d;
                    C52472Pnw c52472Pnw = null;
                    for (C52472Pnw c52472Pnw2 : list) {
                        if (j2 <= 0 || (c52472Pnw2.A00 * j) / ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS <= j2) {
                            int i2 = c52472Pnw2.A00;
                            c53712QYt.A06 = i2;
                            int i3 = c53718QYz.A03;
                            int i4 = c53718QYz.A02;
                            if (i3 > i4) {
                                i3 = i4;
                            }
                            int i5 = c52472Pnw2.A01;
                            if (i5 > i3) {
                                i5 = i3;
                            }
                            c53712QYt.A07 = i5;
                            if (i3 > i4) {
                                c53718QYz.A05 = i5;
                                c53718QYz.A06 = (i5 * i3) / i4;
                            } else {
                                c53718QYz.A06 = i5;
                                c53718QYz.A05 = (i5 * i4) / i3;
                            }
                            c53718QYz.A04 = i2;
                            try {
                                int i6 = c53712QYt.A05;
                                if (i6 < 1 || (i = c53712QYt.A04) < 1 || i2 < 1) {
                                    dExp = -1.0d;
                                } else {
                                    C52711Ps3 c52711Ps3 = c52473Pnx.A00;
                                    C52729PsN c52729PsN = c52473Pnx.A01;
                                    dExp = 1.0d / (1.0d + Math.exp((-1.0d) * (((((((((c52711Ps3.A09 + (c52711Ps3.A01 * A00(c53712QYt.A02, c52729PsN.A01, c52729PsN.A0A))) + (c52711Ps3.A03 * A00(c53712QYt.A03, c52729PsN.A03, c52729PsN.A0C))) + (c52711Ps3.A06 * A00(i6, c52729PsN.A06, c52729PsN.A0F))) + (c52711Ps3.A08 * A00(i5, c52729PsN.A08, c52729PsN.A0H))) + (c52711Ps3.A07 * A00(i2, c52729PsN.A07, c52729PsN.A0G))) + (c52711Ps3.A05 * A00(i, c52729PsN.A05, c52729PsN.A0E))) + (c52711Ps3.A04 * A00(c53712QYt.A00, c52729PsN.A04, c52729PsN.A0D))) + (c52711Ps3.A02 * A00(c53712QYt.A08 ? 1.0d : 0.0d, c52729PsN.A02, c52729PsN.A0B))) + (c52711Ps3.A00 * A00(c53712QYt.A01, c52729PsN.A00, c52729PsN.A09)))));
                                }
                            } catch (Exception e) {
                                AbstractC19000nL.A04("UploadRiskPredictionProvider", "Error calculating upload risk prediction", e);
                                dExp = -1.0d;
                            }
                            dPow = dExp * Math.pow(qz8.A01(c52718PsA, c53718QYz).A00, c53861QhY.A00);
                        } else {
                            dPow = 0.0d;
                        }
                        if (dPow > d) {
                            d = dPow;
                            c52472Pnw = c52472Pnw2;
                        }
                    }
                    if (c52472Pnw != null) {
                        C52472Pnw c52472Pnw3 = c52472Pnw;
                        int i7 = c52472Pnw3.A00;
                        int i8 = c52472Pnw3.A01;
                        c53444QHq = new C53444QHq();
                        c53444QHq.A00 = i7;
                        c53444QHq.A01 = i8;
                    } else {
                        c53444QHq = null;
                    }
                    A02(c53861QhY, c53444QHq, c53718QYz, c53712QYt, null, j, j2);
                    return c53444QHq;
                }
            } catch (Exception e2) {
                A02(c53861QhY, null, c53718QYz, c53712QYt, e2.getMessage(), j, j2);
                AbstractC19000nL.A04("JarvisIngestionQualitySelector", "Error selecting transcode settings", e2);
                return null;
            }
        }
        A02(c53861QhY, null, c53718QYz, c53712QYt, null, j, j2);
        return null;
    }

    public static final void A02(C53861QhY c53861QhY, C53444QHq c53444QHq, C53718QYz c53718QYz, C53712QYt c53712QYt, String str, long j, long j2) {
        int i;
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        int i2 = c53861QhY.A02;
        if (i2 == 0 || (i = c53861QhY.A01) == 0 || qPLInstance == null) {
            return;
        }
        qPLInstance.markerAnnotate(i2, i, "jarvis_risk_features_missing", AnonymousClass001.A1T(c53712QYt));
        qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_reward_features_missing", c53718QYz == null);
        if (str != null) {
            qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_error_message", str);
        }
        if (c53718QYz != null) {
            qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_input_reward_features", c53718QYz.toString());
        }
        if (c53712QYt != null) {
            qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_input_risk_features", c53712QYt.toString());
        }
        qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_input_duration_ms", (int) j);
        qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_input_max_file_size", j2);
        if (c53444QHq != null) {
            qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_output_transcode_bitrate", c53444QHq.A00);
            qPLInstance.markerAnnotate(c53861QhY.A02, c53861QhY.A01, "jarvis_output_transcode_dimension", c53444QHq.A01);
        }
    }
}
