package p000X;

import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Failed;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIp */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50253OIp implements C44E {
    public static final C50253OIp A00;
    public static final SerialDescriptor A01;

    static {
        C50253OIp c50253OIp = new C50253OIp();
        A00 = c50253OIp;
        C2WO c2woA0p = ECJ.A0p("com.meta.flytrap.attachment.model.BugReportAttachmentResult.Failed", c50253OIp, 5);
        AbstractC44815L6u.A1N("fileName", c2woA0p);
        c2woA0p.A00("errorMessage");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = BugReportAttachmentResult$Failed.A05;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{AbstractC53297QAy.A00(c5iv), c5iv, c47rArr[2], c47rArr[3], c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = BugReportAttachmentResult$Failed.A05;
        String strA0j = null;
        String strAND = null;
        BugReportAttachmentMediaType bugReportAttachmentMediaType = null;
        BugReportAttachmentMediaSource bugReportAttachmentMediaSource = null;
        String strAND2 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (31 != (i & 31)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 31);
                    throw C0RU.createAndThrow();
                }
                BugReportAttachmentResult$Failed bugReportAttachmentResult$Failed = new BugReportAttachmentResult$Failed();
                bugReportAttachmentResult$Failed.A03 = strA0j;
                bugReportAttachmentResult$Failed.A04 = strAND;
                bugReportAttachmentResult$Failed.A01 = bugReportAttachmentMediaType;
                bugReportAttachmentResult$Failed.A00 = bugReportAttachmentMediaSource;
                bugReportAttachmentResult$Failed.A02 = strAND2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bugReportAttachmentResult$Failed;
            }
            if (iAMp == 0) {
                strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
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
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 4);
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
        BugReportAttachmentResult$Failed bugReportAttachmentResult$Failed = (BugReportAttachmentResult$Failed) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, bugReportAttachmentResult$Failed);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = BugReportAttachmentResult$Failed.A05;
        oz0ABO.AR5(bugReportAttachmentResult$Failed.A03, C5IV.A01, serialDescriptor, 0);
        oz0ABO.ARA(bugReportAttachmentResult$Failed.A04, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR6(bugReportAttachmentResult$Failed.A01, c47rArr[2], serialDescriptor, 2);
        oz0ABO.AR6(bugReportAttachmentResult$Failed.A00, c47rArr[3], serialDescriptor, 3);
        oz0ABO.ARA(bugReportAttachmentResult$Failed.A02, serialDescriptor, 4);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
