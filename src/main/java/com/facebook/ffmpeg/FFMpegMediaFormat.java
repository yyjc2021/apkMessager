package com.facebook.ffmpeg;

import android.media.MediaFormat;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.webrtc.legacy.MediaCodecVideoDecoder;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C52792Wy;

/* loaded from: classes10.dex */
public class FFMpegMediaFormat {
    public static final C52792Wy ALL_KEYS;
    public final Map mMap = AnonymousClass001.A0w();

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("mime", String.class);
        mapA0w.put("language", String.class);
        mapA0w.put("sample-rate", Integer.class);
        mapA0w.put("channel-count", Integer.class);
        mapA0w.put(Property.ICON_TEXT_FIT_WIDTH, Integer.class);
        mapA0w.put(Property.ICON_TEXT_FIT_HEIGHT, Integer.class);
        mapA0w.put("max-width", Integer.class);
        mapA0w.put("max-height", Integer.class);
        mapA0w.put("max-input-size", Integer.class);
        mapA0w.put(TraceFieldType.Bitrate, Integer.class);
        mapA0w.put("color-format", Integer.class);
        mapA0w.put("frame-rate", Integer.class);
        mapA0w.put("i-frame-interval", Integer.class);
        mapA0w.put(MediaCodecVideoDecoder.FORMAT_KEY_STRIDE, Integer.class);
        mapA0w.put(MediaCodecVideoDecoder.FORMAT_KEY_SLICE_HEIGHT, Integer.class);
        mapA0w.put("repeat-previous-frame-after", Long.class);
        mapA0w.put("push-blank-buffers-on-shutdown", Integer.class);
        mapA0w.put("durationUs", Long.class);
        mapA0w.put("is-adts", Integer.class);
        mapA0w.put("channel-mask", Integer.class);
        mapA0w.put("aac-profile", Integer.class);
        mapA0w.put("flac-compression-level", Integer.class);
        mapA0w.put("is-autoselect", Integer.class);
        mapA0w.put("is-default", Integer.class);
        mapA0w.put("is-forced-subtitle", Integer.class);
        mapA0w.put("rotation", Integer.class);
        mapA0w.put("csd-0", ByteBuffer.class);
        mapA0w.put("csd-1", ByteBuffer.class);
        ALL_KEYS = new C52792Wy(mapA0w);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FFMpegMediaFormat toFFMpegMediaFormat(MediaFormat mediaFormat) {
        float f;
        Float fValueOf;
        int iIntValue;
        FFMpegMediaFormat fFMpegMediaFormat = new FFMpegMediaFormat();
        Iterator itA10 = AnonymousClass001.A10(ALL_KEYS);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            if (mediaFormat.containsKey(strA0j)) {
                if (value == String.class) {
                    try {
                        fFMpegMediaFormat.setString(strA0j, mediaFormat.getString(strA0j));
                    } catch (ClassCastException e) {
                        Long lValueOf = null;
                        if (value != Integer.class) {
                            fValueOf = null;
                            if (value == Integer.class) {
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(e.getMessage());
                            sbA0k.append(" : name=");
                            sbA0k.append(strA0j);
                            sbA0k.append(",type=");
                            AnonymousClass001.A1H(sbA0k, value);
                            sbA0k.append(",possibleFloatValue=");
                            sbA0k.append(fValueOf);
                            throw new ClassCastException(AnonymousClass001.A0Z(lValueOf, ",possibleLongValue=", sbA0k));
                        }
                        try {
                            f = mediaFormat.getFloat(strA0j);
                            fValueOf = Float.valueOf(f);
                        } catch (ClassCastException unused) {
                            fValueOf = null;
                            if (value == Integer.class) {
                            }
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append(e.getMessage());
                            sbA0k2.append(" : name=");
                            sbA0k2.append(strA0j);
                            sbA0k2.append(",type=");
                            AnonymousClass001.A1H(sbA0k2, value);
                            sbA0k2.append(",possibleFloatValue=");
                            sbA0k2.append(fValueOf);
                            throw new ClassCastException(AnonymousClass001.A0Z(lValueOf, ",possibleLongValue=", sbA0k2));
                        }
                        if (fValueOf == null || f % 1.0f != 0.0f) {
                            if (value == Integer.class) {
                                try {
                                    lValueOf = Long.valueOf(mediaFormat.getLong(strA0j));
                                } catch (ClassCastException unused2) {
                                }
                                if (lValueOf != null && lValueOf.longValue() <= 2147483647L) {
                                    iIntValue = lValueOf.intValue();
                                }
                            }
                            StringBuilder sbA0k22 = AnonymousClass001.A0k();
                            sbA0k22.append(e.getMessage());
                            sbA0k22.append(" : name=");
                            sbA0k22.append(strA0j);
                            sbA0k22.append(",type=");
                            AnonymousClass001.A1H(sbA0k22, value);
                            sbA0k22.append(",possibleFloatValue=");
                            sbA0k22.append(fValueOf);
                            throw new ClassCastException(AnonymousClass001.A0Z(lValueOf, ",possibleLongValue=", sbA0k22));
                        }
                        iIntValue = fValueOf.intValue();
                        fFMpegMediaFormat.setInteger(strA0j, iIntValue);
                    }
                } else if (value == Integer.class) {
                    fFMpegMediaFormat.setInteger(strA0j, mediaFormat.getInteger(strA0j));
                } else if (value == Long.class) {
                    fFMpegMediaFormat.setLong(strA0j, mediaFormat.getLong(strA0j));
                } else if (value == Float.class) {
                    fFMpegMediaFormat.setFloat(strA0j, mediaFormat.getFloat(strA0j));
                } else if (value == ByteBuffer.class) {
                    fFMpegMediaFormat.setByteBuffer(strA0j, mediaFormat.getByteBuffer(strA0j));
                }
            }
        }
        return fFMpegMediaFormat;
    }

    public final boolean containsKey(String str) {
        return this.mMap.containsKey(str);
    }

    public final ByteBuffer getByteBuffer(String str) {
        return (ByteBuffer) this.mMap.get(str);
    }

    public final float getFloat(String str) {
        return C18N.A00(this.mMap.get(str));
    }

    public final int getInteger(String str) {
        return AbstractC50866Og1.A0A(str, this.mMap);
    }

    public final long getLong(String str) {
        return AnonymousClass001.A07(this.mMap.get(str));
    }

    public final String getString(String str) {
        return AnonymousClass001.A0c(str, this.mMap);
    }

    public final void setByteBuffer(String str, ByteBuffer byteBuffer) {
        this.mMap.put(str, byteBuffer);
    }

    public final void setFloat(String str, float f) {
        this.mMap.put(str, new Float(f));
    }

    public final void setInteger(String str, int i) {
        this.mMap.put(str, new Integer(i));
    }

    public final void setLong(String str, long j) {
        this.mMap.put(str, new Long(j));
    }

    public final void setString(String str, String str2) {
        this.mMap.put(str, str2);
    }

    public String toString() {
        return this.mMap.toString();
    }

    public final int getInteger(String str, int i) {
        try {
            return AbstractC50866Og1.A0A(str, this.mMap);
        } catch (ClassCastException | NullPointerException unused) {
            return i;
        }
    }

    public final long getLong(String str, long j) {
        try {
            return getLong(str);
        } catch (ClassCastException | NullPointerException unused) {
            return j;
        }
    }
}
