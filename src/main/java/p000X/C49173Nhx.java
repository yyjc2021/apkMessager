package p000X;

import com.facebook.bugreporter.core.debug.BugReportUploadStatus;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: X.Nhx */
/* loaded from: classes9.dex */
public final class C49173Nhx implements InterfaceC50529OXa {
    public static final C28051Cd A03 = C18O.A0K(AbstractC28041Cc.A03.A06(InterfaceC50529OXa.class.getName()), "status");
    public final FbSharedPreferences A02 = C18P.A0W();
    public final C37991kY A00 = (C37991kY) AbstractC272018e.A05(98420);
    public final InterfaceC17960lN A01 = C18P.A0P();

    private final BugReportUploadStatus A00(BugReport bugReport) {
        BugReportUploadStatus bugReportUploadStatusA01;
        FbSharedPreferences fbSharedPreferences = this.A02;
        String strValueOf = String.valueOf(bugReport.A06);
        C24750yX.A0G(strValueOf, 0);
        String strBGH = fbSharedPreferences.BGH(C18O.A0K(A03, strValueOf));
        if (strBGH != null && (bugReportUploadStatusA01 = A01(this.A00, strBGH)) != null) {
            return bugReportUploadStatusA01;
        }
        String strValueOf2 = String.valueOf(bugReport.A06);
        String str = bugReport.A0a;
        C24750yX.A0F(str);
        String str2 = bugReport.A0c;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = bugReport.A0l;
        C24750yX.A0F(str3);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        BugReportUploadStatus bugReportUploadStatus = new BugReportUploadStatus();
        bugReportUploadStatus.reportId = strValueOf2;
        bugReportUploadStatus.creationTime = str;
        bugReportUploadStatus.description = str2;
        bugReportUploadStatus.networkType = str3;
        bugReportUploadStatus.isSuccessfullyUploaded = false;
        bugReportUploadStatus.failedUploadAttempts = arrayListA0t;
        bugReportUploadStatus.wallTimeOfLastUpdateOfStatus = 0L;
        return bugReportUploadStatus;
    }

    public static final BugReportUploadStatus A01(C47P c47p, String str) {
        C24750yX.A0I(c47p, str);
        try {
            Object objA0S = c47p.A0S(str, BugReportUploadStatus.class);
            if (objA0S != null) {
                return (BugReportUploadStatus) objA0S;
            }
            throw C18O.A0W("Deserialization failed for: ", str);
        } catch (IOException e) {
            throw new AWP(e);
        }
    }

    private final void A02(BugReportUploadStatus bugReportUploadStatus, BugReport bugReport) {
        FbSharedPreferences fbSharedPreferences = this.A02;
        C48c c48cEdit = fbSharedPreferences.edit();
        String strValueOf = String.valueOf(bugReport.A06);
        C24750yX.A0G(strValueOf, 0);
        C28051Cd c28051Cd = A03;
        C28051Cd c28051CdA0K = C18O.A0K(c28051Cd, strValueOf);
        C37991kY c37991kY = this.A00;
        C24750yX.A0G(c37991kY, 0);
        try {
            String strA0T = c37991kY.A0T(bugReportUploadStatus);
            C24750yX.A0F(strA0T);
            c48cEdit.CkF(c28051CdA0K, strA0T);
            c48cEdit.commit();
            if (fbSharedPreferences.AvC(c28051Cd).size() > 20) {
                TreeMap treeMapAmS = fbSharedPreferences.AmS(c28051Cd);
                Collection collectionValues = treeMapAmS.values();
                C24750yX.A0C(collectionValues);
                ArrayList<BugReportUploadStatus> arrayListA0u = AnonymousClass001.A0u(treeMapAmS.size());
                for (Object obj : collectionValues) {
                    AbstractC44810L6p.A1J(obj);
                    arrayListA0u.add(A01(c37991kY, (String) obj));
                }
                if (arrayListA0u.size() > 1) {
                    C0VB.A02(arrayListA0u, new C50194OGc(8));
                }
                C48c c48cEdit2 = fbSharedPreferences.edit();
                int i = 0;
                for (BugReportUploadStatus bugReportUploadStatus2 : arrayListA0u) {
                    if (i >= 5) {
                        break;
                    }
                    String str = bugReportUploadStatus2.reportId;
                    if (str != null) {
                        c48cEdit2.Co4(C18O.A0K(c28051Cd, str));
                        i++;
                    }
                }
                c48cEdit2.commit();
            }
        } catch (AbstractC79203mA e) {
            throw new AWP(e);
        }
    }

    @Override // p000X.InterfaceC50529OXa
    public void ATF(BugReport bugReport, Exception exc) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Type: %s, message: %s", AnonymousClass001.A0X(exc), exc.getMessage());
        C24750yX.A0C(strLocaleSafe);
        BugReportUploadStatus bugReportUploadStatusA00 = A00(bugReport);
        long jNow = this.A01.now();
        bugReportUploadStatusA00.failedUploadAttempts.add(strLocaleSafe);
        bugReportUploadStatusA00.wallTimeOfLastUpdateOfStatus = jNow;
        A02(bugReportUploadStatusA00, bugReport);
    }

    @Override // p000X.InterfaceC50529OXa
    public void ATG(BugReport bugReport, String str, int i) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("ErrorCode: %s, message: %s", Integer.valueOf(i), str);
        C24750yX.A0C(strLocaleSafe);
        BugReportUploadStatus bugReportUploadStatusA00 = A00(bugReport);
        long jNow = this.A01.now();
        bugReportUploadStatusA00.failedUploadAttempts.add(strLocaleSafe);
        bugReportUploadStatusA00.wallTimeOfLastUpdateOfStatus = jNow;
        A02(bugReportUploadStatusA00, bugReport);
    }

    @Override // p000X.InterfaceC50529OXa
    public void DE4(BugReport bugReport) {
        BugReportUploadStatus bugReportUploadStatusA00 = A00(bugReport);
        long jNow = this.A01.now();
        bugReportUploadStatusA00.isSuccessfullyUploaded = true;
        bugReportUploadStatusA00.wallTimeOfLastUpdateOfStatus = jNow;
        A02(bugReportUploadStatusA00, bugReport);
        FbSharedPreferences fbSharedPreferences = this.A02;
        C48c c48cEdit = fbSharedPreferences.edit();
        String strValueOf = String.valueOf(bugReport.A06);
        C24750yX.A0G(strValueOf, 0);
        C28051Cd c28051CdA0K = C18O.A0K(A03, strValueOf);
        if (fbSharedPreferences.BRj(c28051CdA0K)) {
            c48cEdit.Co4(c28051CdA0K);
            c48cEdit.commit();
        }
    }
}
