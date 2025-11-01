package p000X;

import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class CYQ {
    public ThreadThemeInfo A00;
    public ImmutableList A01;
    public String A02;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof CYQ)) {
                CYQ cyq = (CYQ) obj;
                if (C24750yX.areEqual(this.A02, cyq.A02)) {
                    ImmutableList immutableList = this.A01;
                    ImmutableList immutableList2 = cyq.A01;
                    if (immutableList == null) {
                        if (immutableList2 != null) {
                            return false;
                        }
                    }
                    ThreadThemeInfo threadThemeInfo = this.A00;
                    ThreadThemeInfo threadThemeInfo2 = cyq.A00;
                    if (threadThemeInfo != null) {
                        if (!threadThemeInfo.equals(threadThemeInfo2)) {
                            return false;
                        }
                    } else if (threadThemeInfo2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A07(this, this.A02, this.A01, this.A00);
    }
}
