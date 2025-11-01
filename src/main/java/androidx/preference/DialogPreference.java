package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.orca.R;
import p000X.AbstractC56225RyY;
import p000X.AbstractC57434SnD;
import p000X.T9Z;

/* loaded from: classes11.dex */
public abstract class DialogPreference extends Preference {
    public int A00;
    public Drawable A01;
    public CharSequence A02;
    public CharSequence A03;
    public CharSequence A04;
    public CharSequence A05;

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A02, i, 0);
        String strA0v = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 9, 0);
        this.A03 = strA0v;
        if (strA0v == null) {
            this.A03 = this.A0D;
        }
        this.A02 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 8, 1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.A01 = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(2) : drawable;
        this.A05 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 11, 3);
        this.A04 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 10, 4);
        this.A00 = typedArrayObtainStyledAttributes.getResourceId(7, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC57434SnD.A00(context, R.attr._name_removed__res_0x7f040304, android.R.attr.dialogPreferenceStyle));
    }
}
