package p000X;

import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.p116ui.media.attachments.model.VideoTranscodeParams;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.RaK */
/* loaded from: classes10.dex */
public final /* synthetic */ class C55103RaK implements C44E {
    public static final C55103RaK A00;
    public static final SerialDescriptor A01;

    static {
        C55103RaK c55103RaK = new C55103RaK();
        A00 = c55103RaK;
        C2WO c2wo = new C2WO("com.facebook.ui.media.attachments.model.VideoTranscodeParams", c55103RaK, 6);
        c2wo.A00("backgroundColor");
        c2wo.A01("scale");
        c2wo.A01("rotate");
        c2wo.A01("leftPercentage");
        c2wo.A01("topPercentage");
        c2wo.A01("swipeableEffect");
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = VideoTranscodeParams.A06;
        C55451Ri5 c55451Ri5 = C55451Ri5.A00;
        C55085RZy c55085RZy = C55085RZy.A00;
        return new C47R[]{c55451Ri5, c55085RZy, c55085RZy, c55085RZy, c55085RZy, c47rArr[5]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = VideoTranscodeParams.A06;
        MessengerIgluFilter messengerIgluFilter = null;
        float fAMs = 0.0f;
        int[] iArr = null;
        int i = 0;
        float fAMs2 = 0.0f;
        float fAMs3 = 0.0f;
        float fAMs4 = 0.0f;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (1 != (i & 1)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                        throw C0RU.createAndThrow();
                    }
                    VideoTranscodeParams videoTranscodeParams = new VideoTranscodeParams();
                    videoTranscodeParams.A05 = iArr;
                    if ((i & 2) == 0) {
                        fAMs4 = 1.0f;
                    }
                    videoTranscodeParams.A02 = fAMs4;
                    if ((i & 4) == 0) {
                        videoTranscodeParams.A01 = 0.0f;
                    } else {
                        videoTranscodeParams.A01 = fAMs3;
                    }
                    if ((i & 8) == 0) {
                        videoTranscodeParams.A00 = 0.0f;
                    } else {
                        videoTranscodeParams.A00 = fAMs;
                    }
                    if ((i & 16) == 0) {
                        videoTranscodeParams.A03 = 0.0f;
                    } else {
                        videoTranscodeParams.A03 = fAMs2;
                    }
                    if ((i & 32) == 0) {
                        messengerIgluFilter = MessengerIgluFilter.A0A;
                    }
                    videoTranscodeParams.A04 = messengerIgluFilter;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return videoTranscodeParams;
                case 0:
                    iArr = (int[]) interfaceC56098RvoABN.AN8(C55451Ri5.A00, serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    fAMs4 = interfaceC56098RvoABN.AMs(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    fAMs3 = interfaceC56098RvoABN.AMs(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    fAMs = interfaceC56098RvoABN.AMs(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    fAMs2 = interfaceC56098RvoABN.AMs(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    messengerIgluFilter = (MessengerIgluFilter) interfaceC56098RvoABN.AN8(c47rArr[5], serialDescriptor, 5);
                    i |= 32;
                    break;
                default:
                    throw new C36256HLg(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        VideoTranscodeParams videoTranscodeParams = (VideoTranscodeParams) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, videoTranscodeParams);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = VideoTranscodeParams.A06;
        oz0ABO.AR6(videoTranscodeParams.A05, C55451Ri5.A00, serialDescriptor, 0);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || Float.compare(videoTranscodeParams.A02, 1.0f) != 0) {
            oz0ABO.AQy(serialDescriptor, videoTranscodeParams.A02, zA0Q ? 1 : 0);
        }
        if (zD7h || Float.compare(videoTranscodeParams.A01, 0.0f) != 0) {
            oz0ABO.AQy(serialDescriptor, videoTranscodeParams.A01, 2);
        }
        if (zD7h || Float.compare(videoTranscodeParams.A00, 0.0f) != 0) {
            oz0ABO.AQy(serialDescriptor, videoTranscodeParams.A00, 3);
        }
        if (zD7h || Float.compare(videoTranscodeParams.A03, 0.0f) != 0) {
            oz0ABO.AQy(serialDescriptor, videoTranscodeParams.A03, 4);
        }
        if (zD7h || videoTranscodeParams.A04 != MessengerIgluFilter.A0A) {
            oz0ABO.AR6(videoTranscodeParams.A04, c47rArr[5], serialDescriptor, 5);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
