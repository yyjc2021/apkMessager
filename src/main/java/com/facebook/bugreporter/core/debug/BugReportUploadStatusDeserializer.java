package com.facebook.bugreporter.core.debug;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class BugReportUploadStatusDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public BugReportUploadStatusDeserializer() {
        this.A00 = BugReportUploadStatus.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (BugReportUploadStatusDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1940613496:
                        if (str.equals("networkType")) {
                            fbJsonFieldA0B = C18Q.A0A(BugReportUploadStatus.class, "networkType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1724546052:
                        if (str.equals("description")) {
                            fbJsonFieldA0B = C18Q.A0A(BugReportUploadStatus.class, "description");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1573000874:
                        if (str.equals("wallTimeOfLastUpdateOfStatus")) {
                            fbJsonFieldA0B = C18Q.A0A(BugReportUploadStatus.class, "wallTimeOfLastUpdateOfStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1130292732:
                        if (str.equals("failedUploadAttempts")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(BugReportUploadStatus.class.getDeclaredField("failedUploadAttempts"), String.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -670503567:
                        if (str.equals("isSuccessfullyUploaded")) {
                            fbJsonFieldA0B = C18Q.A0A(BugReportUploadStatus.class, "isSuccessfullyUploaded");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -427040401:
                        if (str.equals("reportId")) {
                            fbJsonFieldA0B = C18Q.A0A(BugReportUploadStatus.class, "reportId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1586015820:
                        if (str.equals("creationTime")) {
                            fbJsonFieldA0B = C18Q.A0A(BugReportUploadStatus.class, "creationTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
