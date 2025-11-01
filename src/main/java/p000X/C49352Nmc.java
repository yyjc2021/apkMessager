package p000X;

import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.nio.ByteBuffer;

/* renamed from: X.Nmc */
/* loaded from: classes9.dex */
public final class C49352Nmc implements OWF {
    public static final C49352Nmc A01 = new C49352Nmc();
    public final C5I4 A00 = C5IA.A00(OQ7.A00, C5I4.A03);

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ int AUv(NOW now, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, obj, now);
        C5I4 c5i4 = this.A00;
        C47R[] c47rArr = BugReportAttachment.A05;
        int iA06 = now.A06(c5i4.A01(obj, C50252OIo.A00));
        now.A09(zA0Q ? 1 : 0);
        now.A0A(0, iA06);
        return now.A04();
    }

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ Object BTe(ByteBuffer byteBuffer, int i) {
        C24750yX.A0G(byteBuffer, 0);
        String strA03 = NP5.A03(byteBuffer, i, 0);
        if (strA03 == null) {
            return null;
        }
        C5I4 c5i4 = this.A00;
        C47R[] c47rArr = BugReportAttachment.A05;
        return c5i4.A00(strA03, AbstractC53297QAy.A00(C50252OIo.A00));
    }
}
