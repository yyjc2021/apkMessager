package p000X;

import android.webkit.DownloadListener;

/* renamed from: X.Nbl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48834Nbl implements DownloadListener {
    public final /* synthetic */ LLK A00;
    public final /* synthetic */ LVK A01;

    public C48834Nbl(LLK llk, LVK lvk) {
        this.A00 = llk;
        this.A01 = lvk;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        LLK llk = this.A00;
        if (llk.A0V(str)) {
            return;
        }
        LVK lvk = this.A01;
        if (str.equals(lvk.A0H())) {
            if (!lvk.A0S()) {
                if (llk.A1Q.size() > 1) {
                    LLK.A0D(llk);
                    return;
                } else {
                    llk.AGL(str);
                    return;
                }
            }
            M1G m1g = ((LVJ) lvk).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.goBack();
        }
    }
}
