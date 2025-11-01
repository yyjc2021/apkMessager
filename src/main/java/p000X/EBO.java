package p000X;

import android.view.KeyEvent;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public interface EBO {
    @NeverInline
    static int A00(EBO ebo) {
        return ebo.getText().length();
    }

    static String A01(EBO ebo) {
        return ebo.getText().toString();
    }

    void A7k(CharSequence charSequence);

    void AOw(KeyEvent keyEvent);

    int AwA();

    C7sY BCr();

    void BSO();

    boolean BaJ();

    void CqE(CharSequence charSequence, int i, int i2, boolean z);

    void CrI();

    void D4U(int i, int i2);

    void D4p(int i, int i2, Object obj);

    void D5L(CharSequence charSequence);

    void D5M(CharSequence charSequence);

    void D9b();

    void clearFocus();

    int getSpanStart(Object obj);

    CharSequence getText();

    void removeSpan(Object obj);
}
