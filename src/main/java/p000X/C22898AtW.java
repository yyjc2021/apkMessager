package p000X;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import com.facebook.primitive.textinput.TextInputView;

/* renamed from: X.AtW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22898AtW implements InterfaceC90334Jk {
    public static final C22898AtW A00 = new C22898AtW();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        try {
            TextInputView textInputView = new TextInputView(context, (AttributeSet) null);
            textInputView.setBackgroundResource(R.color.transparent);
            return textInputView;
        } catch (NullPointerException e) {
            String message = e.getMessage();
            if (message == null || !AbstractC18130li.A0V(message, "ConstantState.newDrawable", false)) {
                throw e;
            }
            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e01f0, (ViewGroup) null, false);
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.primitive.textinput.TextInputView");
            return viewInflate;
        }
    }
}
