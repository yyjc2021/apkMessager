package com.facebook.messaging.users.displayname;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.EditText;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import java.util.Locale;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC43441vY;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C33954Fyn;
import p000X.C34472Ga0;
import p000X.C3G5;
import p000X.ViewOnKeyListenerC34512Gak;

/* loaded from: classes7.dex */
public final class EditDisplayNameEditText extends CustomLinearLayout {
    public EditText A00;
    public EditText A01;
    public C33954Fyn A02;
    public boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditDisplayNameEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        A00(context, attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(Context context, AttributeSet attributeSet) {
        EditText editText;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0b);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        int i = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        int i2 = C01932._name_removed__res_0x7f1e01ad;
        if (i == 1) {
            i2 = C01932._name_removed__res_0x7f1e01ac;
        }
        A0E(i2);
        this.A01 = (EditText) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b101e);
        this.A00 = (EditText) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b101f);
        if (C3G5.A01.contains(((Locale) AbstractC272018e.A05(98392)).getLanguage())) {
            this.A03 = true;
            EditText editText2 = this.A01;
            if (editText2 != null) {
                editText2.setHint(2132029764);
                EditText editText3 = this.A00;
                if (editText3 != null) {
                    editText3.setHint(2132029763);
                    editText = this.A01;
                    if (editText != null) {
                        editText.addTextChangedListener(new C34472Ga0(this, 5));
                        EditText editText4 = this.A00;
                        if (editText4 != null) {
                            editText4.addTextChangedListener(new C34472Ga0(this, 6));
                            EditText editText5 = this.A00;
                            if (editText5 != null) {
                                editText5.setOnKeyListener(new ViewOnKeyListenerC34512Gak(this, 3));
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O("familyNameEditText");
            }
            C24750yX.A0O("firstNameEditText");
        } else {
            editText = this.A01;
            if (editText != null) {
            }
            C24750yX.A0O("firstNameEditText");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditDisplayNameEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        A00(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditDisplayNameEditText(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00(context, null);
    }
}
