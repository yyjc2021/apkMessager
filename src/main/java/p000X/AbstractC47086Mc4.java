package p000X;

import android.os.Parcelable;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.bugreporter.core.model.BugReport;

/* renamed from: X.Mc4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47086Mc4 {
    public static ViewerContext A00(BugReport bugReport) {
        String str = bugReport.A11;
        String str2 = bugReport.A0S;
        boolean z = bugReport.A14;
        if (AbstractC29281Ij.A09(str) || AbstractC29281Ij.A09(str2)) {
            return null;
        }
        Parcelable.Creator creator = ViewerContext.CREATOR;
        C1B5 c1b5 = new C1B5();
        c1b5.A05 = str;
        c1b5.A01 = str2;
        c1b5.A0A = z;
        return c1b5.A00();
    }
}
