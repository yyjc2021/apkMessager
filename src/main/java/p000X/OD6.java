package p000X;

import android.text.TextUtils;

/* loaded from: classes9.dex */
public final class OD6 implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteWebViewClient$2";
    public final /* synthetic */ LVI A00;
    public final /* synthetic */ LVK A01;
    public final /* synthetic */ String A02;

    public OD6(LVI lvi, LVK lvk, String str) {
        this.A00 = lvi;
        this.A01 = lvk;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        LVK lvk = this.A01;
        LLK llk = this.A00.A05;
        if (lvk == llk.BKL() && TextUtils.equals(lvk.A0H(), this.A02)) {
            llk.requireActivity().onBackPressed();
        }
    }
}
