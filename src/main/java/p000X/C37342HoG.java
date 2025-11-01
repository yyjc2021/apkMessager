package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.RoundedCornersFrameLayout;

/* renamed from: X.HoG */
/* loaded from: classes8.dex */
public final class C37342HoG extends RelativeLayout {
    public View A00;
    public LithoView A01;
    public InterfaceC44329Kup A02;
    public RoundedCornersFrameLayout A03;

    public C37342HoG(Context context) {
        super(context);
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e0364, this);
        this.A01 = AbstractC22352AkD.A0R(this, R.id._name_removed__res_0x7f0b0fa7);
        this.A00 = requireViewById(R.id._name_removed__res_0x7f0b01eb);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b1352);
        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type com.facebook.widget.RoundedCornersFrameLayout");
        this.A03 = (RoundedCornersFrameLayout) viewFindViewById;
        View view = this.A00;
        if (view != null) {
            K07.A01(view, this, 38);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0DX.A0B(-1326806973, C0DX.A05(33599327));
        return true;
    }
}
