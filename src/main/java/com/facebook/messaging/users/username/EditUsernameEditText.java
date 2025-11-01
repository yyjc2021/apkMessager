package com.facebook.messaging.users.username;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27022CnY;
import p000X.DEV;

/* loaded from: classes6.dex */
public final class EditUsernameEditText extends CustomFrameLayout {
    public int A00;
    public int A01;
    public EditText A02;
    public ProgressBar A03;
    public TextView A04;
    public TextView A05;
    public C27022CnY A06;
    public MigColorScheme A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditUsernameEditText(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A09 = "";
        A00();
    }

    private final void A00() {
        String str;
        A0T(C01932._name_removed__res_0x7f1e0582);
        Context context = getContext();
        context.getResources();
        this.A01 = 5;
        context.getResources();
        this.A00 = 30;
        this.A04 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1812);
        this.A05 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1814);
        this.A0A = AbstractC93744aC.A0l(context.getResources(), Integer.valueOf(this.A01), 2132035095);
        EditText editText = (EditText) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1810);
        this.A02 = editText;
        if (editText == null) {
            str = "editText";
        } else {
            editText.addTextChangedListener(new DEV(this, 9));
            TextView textView = this.A04;
            if (textView != null) {
                textView.setText("");
                this.A0B = false;
                A02(this);
                ProgressBar progressBar = (ProgressBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b180f);
                this.A03 = progressBar;
                if (progressBar != null) {
                    progressBar.getIndeterminateDrawable().setColorFilter(context.getColor(C01872._name_removed__res_0x7f1802a5), PorterDuff.Mode.SRC_ATOP);
                    return;
                }
                return;
            }
            str = "errorStatusTextView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(Context context, EditUsernameEditText editUsernameEditText) {
        String str;
        TextView textView = editUsernameEditText.A05;
        if (textView == null) {
            str = "numCharactersTextView";
        } else {
            Resources resources = context.getResources();
            EditText editText = editUsernameEditText.A02;
            if (editText != null) {
                Integer numValueOf = Integer.valueOf(AbstractC22358AkJ.A06(AbstractC22356AkH.A0p(editText)));
                Integer num = editUsernameEditText.A08;
                textView.setText(resources.getString(2132021939, AnonymousClass001.A1a(numValueOf, num != null ? num.intValue() : editUsernameEditText.A00)));
                return;
            }
            str = "editText";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(EditUsernameEditText editUsernameEditText) {
        MigColorScheme migColorScheme = editUsernameEditText.A07;
        int color = migColorScheme == null ? editUsernameEditText.getContext().getColor(C01872._name_removed__res_0x7f1802a5) : migColorScheme.B7P();
        EditText editText = editUsernameEditText.A02;
        if (editText == null) {
            C24750yX.A0O("editText");
            throw C0RU.createAndThrow();
        }
        editText.getBackground().setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
    }

    public static final void A03(EditUsernameEditText editUsernameEditText) {
        MigColorScheme migColorScheme = editUsernameEditText.A07;
        int color = migColorScheme == null ? editUsernameEditText.getContext().getColor(C01872._name_removed__res_0x7f1801f0) : migColorScheme.B98();
        EditText editText = editUsernameEditText.A02;
        if (editText == null) {
            C24750yX.A0O("editText");
            throw C0RU.createAndThrow();
        }
        editText.getBackground().setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditUsernameEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A09 = "";
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditUsernameEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A09 = "";
        A00();
    }
}
