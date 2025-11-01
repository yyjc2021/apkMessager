package p000X;

import android.webkit.WebView;

/* renamed from: X.6E6, reason: invalid class name */
/* loaded from: classes4.dex */
public interface C6E6 {
    public static final C6E6 A00 = new C6E6() { // from class: X.6E7
        @Override // p000X.C6E6
        public String AU2(String str) {
            return WebView.findAddress(str);
        }
    };

    String AU2(String str);
}
