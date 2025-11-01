package p000X;

import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.bugreporter.core.model.BugReportExtraDataInternal;
import java.nio.ByteBuffer;

/* renamed from: X.NmZ */
/* loaded from: classes9.dex */
public final class C49349NmZ implements OWF {
    public static final OWF A00 = new C49349NmZ();

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ int AUv(NOW now, Object obj) {
        Boolean bool;
        Boolean bool2;
        BugReportExtraData bugReportExtraData = (BugReportExtraData) obj;
        C24750yX.A0I(bugReportExtraData, now);
        BugReportExtraDataInternal bugReportExtraDataInternal = bugReportExtraData.A00;
        int iA06 = now.A06(bugReportExtraDataInternal != null ? bugReportExtraDataInternal.A03 : null);
        BugReportExtraDataInternal bugReportExtraDataInternal2 = bugReportExtraData.A00;
        String string = null;
        int iA062 = now.A06(ECH.A10(null, bugReportExtraDataInternal2 != null ? bugReportExtraDataInternal2.A02 : null));
        BugReportExtraDataInternal bugReportExtraDataInternal3 = bugReportExtraData.A00;
        int iA063 = now.A06((bugReportExtraDataInternal3 == null || (bool2 = bugReportExtraDataInternal3.A01) == null) ? null : bool2.toString());
        BugReportExtraDataInternal bugReportExtraDataInternal4 = bugReportExtraData.A00;
        if (bugReportExtraDataInternal4 != null && (bool = bugReportExtraDataInternal4.A00) != null) {
            string = bool.toString();
        }
        int iA064 = now.A06(string);
        now.A09(10);
        now.A0A(2, iA06);
        now.A0A(3, iA062);
        now.A0A(8, iA063);
        now.A0A(9, iA064);
        return now.A04();
    }

    @Override // p000X.OWF
    public /* bridge */ /* synthetic */ Object BTe(ByteBuffer byteBuffer, int i) {
        C24750yX.A0G(byteBuffer, 0);
        String strA03 = NP5.A03(byteBuffer, i, 3);
        String strA032 = NP5.A03(byteBuffer, i, 8);
        String strA033 = NP5.A03(byteBuffer, i, 9);
        return new BugReportExtraData(strA03 != null ? Boolean.valueOf(Boolean.parseBoolean(strA03)) : null, strA032 != null ? Boolean.valueOf(Boolean.parseBoolean(strA032)) : null, strA033 != null ? Boolean.valueOf(Boolean.parseBoolean(strA033)) : null, NP5.A03(byteBuffer, i, 2));
    }
}
