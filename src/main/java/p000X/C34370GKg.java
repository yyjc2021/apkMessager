package p000X;

import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.facebook.fbtrace.FbTraceNode;

/* renamed from: X.GKg */
/* loaded from: classes7.dex */
public final class C34370GKg {
    public final C0M4 A01 = AbstractC93744aC.A0G();
    public final C33696Ftz A00 = (C33696Ftz) AbstractC272018e.A05(100292);

    public static FbTraceNode A00(FbTraceNode fbTraceNode) {
        FbTraceNode fbTraceNode2 = FbTraceNode.A03;
        return fbTraceNode != fbTraceNode2 ? new FbTraceNode(fbTraceNode.A02, C06N.A01(), fbTraceNode.A00) : fbTraceNode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FbTraceNode A01() {
        C33696Ftz c33696Ftz = this.A00;
        if (!((TriState) AbstractC272018e.A05(66263)).asBoolean(false)) {
            int iA00 = C1Vd.A00(AbstractC33501Fqf.A00, C1CO.A08(), 0);
            if (iA00 > 0 && c33696Ftz.A00.nextInt(iA00) == 0) {
                String strA01 = C06N.A01();
                Parcelable.Creator creator = FbTraceNode.CREATOR;
                if (!"invalid_id".equals(strA01)) {
                    return new FbTraceNode(strA01, C06N.A01(), null);
                }
            }
        }
        return FbTraceNode.A03;
    }

    public FbTraceNode A02(String str) {
        FbTraceNode fbTraceNode;
        Parcelable.Creator creator = FbTraceNode.CREATOR;
        try {
        } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
            C18960nH.A09(FbTraceNode.class, "invalid FbTrace metadata: %s", e, str);
            fbTraceNode = FbTraceNode.A03;
        }
        if (str.length() != 22) {
            throw AnonymousClass001.A0L("Invalid Metadata");
        }
        long[] jArr = {C06N.A00(C24750yX.A05(str, 0, 11)), C06N.A00(C24750yX.A05(str, 11, 22))};
        fbTraceNode = new FbTraceNode(C06N.A02(jArr[0]), C06N.A02(jArr[1]), null);
        if (fbTraceNode == FbTraceNode.A03) {
            C18N.A0I(this.A01).DBI("invalid_fbtrace_metadata", AbstractC10760Rg.A0Z("invalide fbtrace metadata: ", str));
        }
        return fbTraceNode;
    }
}
