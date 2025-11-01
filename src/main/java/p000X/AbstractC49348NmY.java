package p000X;

import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Failed;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Skipped;
import java.nio.ByteBuffer;

/* renamed from: X.NmY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49348NmY implements OWF {
    public final C5I4 A00 = C5IA.A00(OQ6.A00, C5I4.A03);

    @Override // p000X.OWF
    public int AUv(NOW now, Object obj) {
        int i;
        C5I4 c5i4;
        InterfaceC874545e interfaceC874545e;
        C24750yX.A0G(now, 1);
        if (this instanceof MEX) {
            i = 0;
            C24750yX.A0G(obj, 0);
            c5i4 = this.A00;
            interfaceC874545e = C50255OIr.A00;
        } else {
            boolean z = this instanceof MEW;
            i = 0;
            C24750yX.A0G(obj, 0);
            c5i4 = this.A00;
            if (z) {
                C47R[] c47rArr = BugReportAttachmentResult$Skipped.A05;
                interfaceC874545e = C50254OIq.A00;
            } else {
                C47R[] c47rArr2 = BugReportAttachmentResult$Failed.A05;
                interfaceC874545e = C50253OIp.A00;
            }
        }
        int iA06 = now.A06(c5i4.A01(obj, interfaceC874545e));
        now.A09(1);
        now.A0A(i, iA06);
        return now.A04();
    }

    @Override // p000X.OWF
    public Object BTe(ByteBuffer byteBuffer, int i) {
        C5I4 c5i4;
        C4DL c4dl;
        C24750yX.A0G(byteBuffer, 0);
        String strA03 = NP5.A03(byteBuffer, i, 0);
        if (strA03 == null) {
            return null;
        }
        if (this instanceof MEX) {
            c5i4 = this.A00;
            c4dl = C50255OIr.A00;
        } else {
            boolean z = this instanceof MEW;
            c5i4 = this.A00;
            if (z) {
                C47R[] c47rArr = BugReportAttachmentResult$Skipped.A05;
                c4dl = C50254OIq.A00;
            } else {
                C47R[] c47rArr2 = BugReportAttachmentResult$Failed.A05;
                c4dl = C50253OIp.A00;
            }
        }
        return c5i4.A00(strA03, c4dl);
    }
}
