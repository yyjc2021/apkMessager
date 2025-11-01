package p000X;

import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import java.nio.ByteBuffer;

/* renamed from: X.Nmd */
/* loaded from: classes9.dex */
public final class C49353Nmd implements OWF {
    public static final C49353Nmd A01 = new C49353Nmd();
    public final C5I4 A00 = C5IA.A00(OQ8.A00, C5I4.A03);

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ int AUv(NOW now, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, obj, now);
        int iA06 = now.A06(this.A00.A01(obj, AttachmentCounter.Companion.serializer((C47R) BugReportAttachmentMediaSource.A00.getValue())));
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
        return this.A00.A00(strA03, AbstractC53297QAy.A00(AttachmentCounter.Companion.serializer((C47R) BugReportAttachmentMediaSource.A00.getValue())));
    }
}
