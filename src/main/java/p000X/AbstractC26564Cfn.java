package p000X;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import com.facebook.primitive.textinput.TextInputView;

/* renamed from: X.Cfn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26564Cfn {
    public static final C22899AtX A00(TextInputView textInputView) {
        Drawable textCursorDrawable = Build.VERSION.SDK_INT >= 29 ? textInputView.getTextCursorDrawable() : null;
        float fA00 = AbstractC22896AtU.A00(textInputView);
        boolean zA03 = AbstractC22896AtU.A03(textInputView);
        int iA00 = AbstractC22902Ata.A00(textInputView);
        Editable text = textInputView.getText();
        float textSize = textInputView.getTextSize();
        ColorStateList textColors = textInputView.getTextColors();
        CharSequence hint = textInputView.getHint();
        ColorStateList hintTextColors = textInputView.getHintTextColors();
        int gravity = textInputView.getGravity();
        Rect rect = new Rect(textInputView.getPaddingLeft(), textInputView.getPaddingTop(), textInputView.getPaddingRight(), textInputView.getPaddingBottom());
        C22901AtZ c22901AtZ = new C22901AtZ(textInputView.getShadowDx(), textInputView.getShadowDy(), textInputView.getShadowRadius(), textInputView.getShadowColor(), 1);
        float lineSpacingExtra = textInputView.getLineSpacingExtra();
        float lineSpacingMultiplier = textInputView.getLineSpacingMultiplier();
        Drawable background = textInputView.getBackground();
        int imeOptions = textInputView.getImeOptions();
        int inputType = textInputView.getInputType();
        return new C22899AtX(textColors, hintTextColors, rect, textInputView.getTypeface(), textCursorDrawable, background, text, textInputView.getEllipsize(), textInputView.getKeyListener(), c22901AtZ, hint, textSize, lineSpacingExtra, lineSpacingMultiplier, fA00, iA00, gravity, imeOptions, inputType, textInputView.getMaxLines(), textInputView.A00(), zA03);
    }
}
