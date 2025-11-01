package p000X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import org.webrtc.EglBase$Context;
import org.webrtc.Logging;
import org.webrtc.VideoCodecInfo;
import org.webrtc.VideoDecoder;
import org.webrtc.VideoDecoderFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oou, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51263Oou implements VideoDecoderFactory {
    public static final String TAG = "MediaCodecVideoDecoderFactory";
    public final InterfaceC55780RpG codecAllowedPredicate;
    public final boolean enableMTKH264Decoder;
    public final Map extendedSettings;
    public final EglBase$Context sharedContext;

    public AbstractC51263Oou(EglBase$Context eglBase$Context, InterfaceC55780RpG interfaceC55780RpG) {
        this(eglBase$Context, interfaceC55780RpG, null);
    }

    private MediaCodecInfo findCodecForType(EnumC51308Oq7 enumC51308Oq7) {
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder() && isSupportedCodec(mediaCodecInfo, enumC51308Oq7)) {
                return mediaCodecInfo;
            }
        }
        return null;
    }

    public static boolean isAdaptivePlaybackEnabled(Map map, boolean z) {
        Number numberA0m;
        return map != null && (numberA0m = C18N.A0m("fb-adaptive-playback-enabled", map)) != null && z && numberA0m.intValue() == 1;
    }

    private boolean isCodecAllowed(MediaCodecInfo mediaCodecInfo) {
        InterfaceC55780RpG interfaceC55780RpG = this.codecAllowedPredicate;
        if (interfaceC55780RpG == null) {
            return true;
        }
        return interfaceC55780RpG.test(mediaCodecInfo);
    }

    private boolean isH264HighProfileSupported(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        return name.startsWith("OMX.qcom.") || name.startsWith("OMX.Exynos.") || ((name.startsWith("OMX.MS.") || name.startsWith("OMX.MTK.")) && this.enableMTKH264Decoder);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r5 >= 7) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isSupportedCodec(MediaCodecInfo mediaCodecInfo, EnumC51308Oq7 enumC51308Oq7) {
        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
        int length = supportedTypes.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (enumC51308Oq7.mimeType.equals(supportedTypes[i])) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            int[] iArr = AbstractC51282OpH.A00;
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(enumC51308Oq7.mimeType);
            int i2 = 0;
            while (true) {
                int i3 = iArr[i2];
                int[] iArr2 = capabilitiesForType.colorFormats;
                int length2 = iArr2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        break;
                    }
                    int i5 = iArr2[i4];
                    if (i5 != i3) {
                        i4++;
                    } else if (Integer.valueOf(i5) != null) {
                        return isCodecAllowed(mediaCodecInfo);
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009e, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a0, code lost:
    
        if (r5 < 7) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
    
        r0 = null;
     */
    @Override // org.webrtc.VideoDecoderFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        Integer numValueOf;
        EnumC51308Oq7 enumC51308Oq7ValueOf = EnumC51308Oq7.valueOf(videoCodecInfo.name);
        MediaCodecInfo mediaCodecInfoFindCodecForType = findCodecForType(enumC51308Oq7ValueOf);
        if (mediaCodecInfoFindCodecForType == null) {
            return null;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoFindCodecForType.getCapabilitiesForType(enumC51308Oq7ValueOf.mimeType);
        String name = mediaCodecInfoFindCodecForType.getName();
        int[] iArr = AbstractC51282OpH.A00;
        int i = 0;
        loop0: while (true) {
            int i2 = iArr[i];
            int[] iArr2 = capabilitiesForType.colorFormats;
            int length = iArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                int i4 = iArr2[i3];
                if (i4 == i2) {
                    numValueOf = Integer.valueOf(i4);
                    break loop0;
                }
                i3++;
            }
        }
        int iIntValue = numValueOf.intValue();
        boolean zIsAdaptivePlaybackEnabled = isAdaptivePlaybackEnabled(this.extendedSettings, capabilitiesForType.isFeatureSupported("adaptive-playback"));
        EglBase$Context eglBase$Context = this.sharedContext;
        C55154RbK c55154RbK = new C55154RbK();
        c55154RbK.A08 = AnonymousClass001.A0S();
        c55154RbK.A09 = AnonymousClass001.A0S();
        int i5 = 0;
        while (iArr[i5] != iIntValue) {
            i5++;
            if (i5 >= 7) {
                throw AbstractC10760Rg.A03("Unsupported color format: ", iIntValue);
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ctor name: ");
        sbA0k.append(name);
        sbA0k.append(" type: ");
        sbA0k.append(enumC51308Oq7ValueOf);
        sbA0k.append(" color format: ");
        sbA0k.append(iIntValue);
        Logging.m493d("AndroidVideoDecoder", AnonymousClass001.A0Z(eglBase$Context, " context: ", sbA0k));
        c55154RbK.A0A = name;
        c55154RbK.A0H = enumC51308Oq7ValueOf;
        c55154RbK.A00 = iIntValue;
        c55154RbK.A0C = eglBase$Context;
        c55154RbK.A0B = new LinkedBlockingDeque();
        c55154RbK.A0J = zIsAdaptivePlaybackEnabled;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55154RbK;
    }

    @Override // org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        EnumC51308Oq7 enumC51308Oq7 = EnumC51308Oq7.VP8;
        EnumC51308Oq7 enumC51308Oq72 = EnumC51308Oq7.VP9;
        EnumC51308Oq7 enumC51308Oq73 = EnumC51308Oq7.H264;
        EnumC51308Oq7[] enumC51308Oq7Arr = {enumC51308Oq7, enumC51308Oq72, enumC51308Oq73, EnumC51308Oq7.AV1, EnumC51308Oq7.H265};
        int i = 0;
        do {
            EnumC51308Oq7 enumC51308Oq74 = enumC51308Oq7Arr[i];
            MediaCodecInfo mediaCodecInfoFindCodecForType = findCodecForType(enumC51308Oq74);
            if (mediaCodecInfoFindCodecForType != null) {
                String strName = enumC51308Oq74.name();
                if (enumC51308Oq74 == enumC51308Oq73 && isH264HighProfileSupported(mediaCodecInfoFindCodecForType)) {
                    arrayListA0t.add(new VideoCodecInfo(strName, AbstractC51282OpH.A00(enumC51308Oq74, true)));
                }
                arrayListA0t.add(new VideoCodecInfo(strName, AbstractC51282OpH.A00(enumC51308Oq74, false)));
            }
            i++;
        } while (i < 5);
        return (VideoCodecInfo[]) arrayListA0t.toArray(new VideoCodecInfo[arrayListA0t.size()]);
    }

    public AbstractC51263Oou(EglBase$Context eglBase$Context, InterfaceC55780RpG interfaceC55780RpG, Map map) {
        this(eglBase$Context, false, interfaceC55780RpG, map);
    }

    public AbstractC51263Oou(EglBase$Context eglBase$Context, boolean z, InterfaceC55780RpG interfaceC55780RpG, Map map) {
        this.sharedContext = eglBase$Context;
        this.codecAllowedPredicate = interfaceC55780RpG;
        this.extendedSettings = map;
        this.enableMTKH264Decoder = z;
    }
}
