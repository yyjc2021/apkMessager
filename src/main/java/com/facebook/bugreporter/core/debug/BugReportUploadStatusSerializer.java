package com.facebook.bugreporter.core.debug;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes9.dex */
public class BugReportUploadStatusSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new BugReportUploadStatusSerializer(), BugReportUploadStatus.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        BugReportUploadStatus bugReportUploadStatus = (BugReportUploadStatus) obj;
        if (bugReportUploadStatus == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "reportId", bugReportUploadStatus.reportId);
        AbstractC39481nm.A0E(c4mk, "creationTime", bugReportUploadStatus.creationTime);
        AbstractC39481nm.A0E(c4mk, "description", bugReportUploadStatus.description);
        AbstractC39481nm.A0E(c4mk, "networkType", bugReportUploadStatus.networkType);
        boolean z = bugReportUploadStatus.isSuccessfullyUploaded;
        c4mk.A16("isSuccessfullyUploaded");
        c4mk.A1D(z);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "failedUploadAttempts", bugReportUploadStatus.failedUploadAttempts);
        ECK.A1X(c4mk, "wallTimeOfLastUpdateOfStatus", bugReportUploadStatus.wallTimeOfLastUpdateOfStatus);
    }
}
