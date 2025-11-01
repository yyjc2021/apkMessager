package p000X;

import android.text.method.PasswordTransformationMethod;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterEditTextView;

/* loaded from: classes8.dex */
public final class JW6 {
    public boolean A00;
    public final C0M4 A01 = AbstractC36436HSr.A0a();

    public void A00(FbImageView fbImageView, BetterEditTextView betterEditTextView) {
        betterEditTextView.setTransformationMethod(PasswordTransformationMethod.getInstance());
        AbstractC36436HSr.A1F(fbImageView, EnumC34131dQ.A31, AbstractC36435HSq.A0q(this.A01));
        this.A00 = true;
        fbImageView.setOnClickListener(new K08(5, betterEditTextView, fbImageView, this));
        betterEditTextView.setOnFocusChangeListener(new K0D(1, this, fbImageView, betterEditTextView));
    }
}
