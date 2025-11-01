package p000X;

import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50252OIo implements C44E {
    public static final C50252OIo A00;
    public static final SerialDescriptor A01;

    static {
        C50252OIo c50252OIo = new C50252OIo();
        A00 = c50252OIo;
        C2WO c2woA0p = ECJ.A0p("com.meta.flytrap.attachment.model.BugReportAttachment", c50252OIo, 5);
        AbstractC44815L6u.A1N("path", c2woA0p);
        c2woA0p.A01("async");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = BugReportAttachment.A05;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c47rArr[2], c47rArr[3], C55081RZu.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = BugReportAttachment.A05;
        String strAND = null;
        String strAND2 = null;
        BugReportAttachmentMediaType bugReportAttachmentMediaType = null;
        BugReportAttachmentMediaSource bugReportAttachmentMediaSource = null;
        int i = 0;
        boolean zAMi = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (15 != (i & 15)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 15);
                    throw C0RU.createAndThrow();
                }
                BugReportAttachment bugReportAttachment = new BugReportAttachment();
                bugReportAttachment.A03 = strAND;
                bugReportAttachment.A02 = strAND2;
                bugReportAttachment.A01 = bugReportAttachmentMediaType;
                bugReportAttachment.A00 = bugReportAttachmentMediaSource;
                if ((i & 16) == 0) {
                    bugReportAttachment.A04 = true;
                } else {
                    bugReportAttachment.A04 = zAMi;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bugReportAttachment;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                bugReportAttachmentMediaType = (BugReportAttachmentMediaType) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 2);
                i |= 4;
            } else if (iAMp == 3) {
                bugReportAttachmentMediaSource = (BugReportAttachmentMediaSource) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 4);
                i |= 16;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        BugReportAttachment bugReportAttachment = (BugReportAttachment) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, bugReportAttachment);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = BugReportAttachment.A05;
        oz0ABO.ARA(bugReportAttachment.A03, serialDescriptor, 0);
        oz0ABO.ARA(bugReportAttachment.A02, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR6(bugReportAttachment.A01, c47rArr[2], serialDescriptor, 2);
        oz0ABO.AR6(bugReportAttachment.A00, c47rArr[3], serialDescriptor, 3);
        if (oz0ABO.D7h() || bugReportAttachment.A04 != zA0Q) {
            oz0ABO.AQs(serialDescriptor, 4, bugReportAttachment.A04);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
