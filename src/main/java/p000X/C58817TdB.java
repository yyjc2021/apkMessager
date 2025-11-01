package p000X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.TdB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58817TdB implements CallerContextable {
    public static final String __redex_internal_original_name = "ManageMessagesTextRowWrapper";
    public final ViewGroup A00;
    public final BetterTextView A01;
    public final BetterTextView A02;
    public final C43961wV A03;

    public C58817TdB(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e03bf, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        this.A00 = viewGroup2;
        this.A02 = (BetterTextView) AbstractC07540Bh.A02(viewGroup2, R.id._name_removed__res_0x7f0b1707);
        this.A01 = (BetterTextView) AbstractC07540Bh.A02(viewGroup2, R.id._name_removed__res_0x7f0b068e);
        View viewA02 = AbstractC07540Bh.A02(viewGroup2, R.id._name_removed__res_0x7f0b0a39);
        C24750yX.A0K(viewA02, C18M.A00(4));
        this.A03 = C43961wV.A00((ViewStub) viewA02);
    }
}
