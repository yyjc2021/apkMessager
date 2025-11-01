package p000X;

import androidx.lifecycle.MediatorLiveData;

/* renamed from: X.LLd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45035LLd extends MediatorLiveData {
    public C48193Mvh A00;
    public Throwable A01;

    public static void A00(C45035LLd c45035LLd) {
        C48193Mvh c48193Mvh = c45035LLd.A00;
        if (c48193Mvh != null) {
            c48193Mvh.A02 = null;
            if (c45035LLd.A01 != null) {
                int iA05 = c48193Mvh.A08.isEmpty() ? Integer.MAX_VALUE : 0;
                Throwable th = c45035LLd.A01;
                if (th instanceof OKB) {
                    int iA052 = AnonymousClass001.A05(c45035LLd.A00.A08);
                    int i = ((OKB) th).mNumRemainingAttempts;
                    if (iA052 > i) {
                        iA05 = i;
                    } else if (!c45035LLd.A00.A08.isEmpty()) {
                        iA05 = AnonymousClass001.A05(c45035LLd.A00.A08);
                    }
                }
                if (c45035LLd.A00.A08.size() > iA05) {
                    C48193Mvh c48193Mvh2 = c45035LLd.A00;
                    c48193Mvh2.A02 = C18N.A0w(c48193Mvh2.A08, iA05);
                }
            }
            c45035LLd.postValue(c45035LLd.A00);
        }
    }
}
