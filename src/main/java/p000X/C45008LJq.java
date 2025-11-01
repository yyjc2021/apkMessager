package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.LJq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45008LJq extends RelativeLayout implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(C45008LJq.class);
    public static final String __redex_internal_original_name = "CreateShortcutDialogView";
    public View A00;
    public View A01;
    public View A02;
    public ImageView A03;
    public TextView A04;

    public C45008LJq(Context context) {
        super(context, null, 0);
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e0284, this);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0926);
        C24750yX.A0K(viewFindViewById, ECE.A00(0));
        this.A03 = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id._name_removed__res_0x7f0b05ee);
        C24750yX.A0K(viewFindViewById2, AbstractC36434HSp.A00(0));
        this.A04 = (TextView) viewFindViewById2;
        this.A00 = findViewById(R.id._name_removed__res_0x7f0b03de);
        this.A01 = findViewById(R.id._name_removed__res_0x7f0b05ed);
        this.A02 = findViewById(R.id._name_removed__res_0x7f0b0a08);
        View view = this.A00;
        View view2 = this.A01;
        if (view != null) {
            C2KC.A01(view, C0RG.A01);
        }
        if (view2 != null) {
            C2KC.A01(view2, C0RG.A01);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0DX.A0B(818563586, C0DX.A05(1309505255));
        return true;
    }
}
