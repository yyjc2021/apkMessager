package p000X;

import android.view.View;
import androidx.lifecycle.Observer;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.orca.R;

/* loaded from: classes9.dex */
public abstract class M32 extends O1R {
    public Observer A00;
    public InterfaceC50561OYr A01;
    public C47912MqN A02;
    public IABAdsContext A03;
    public C0K4 A04;

    public final void A00() {
        View view;
        View viewFindViewById;
        View viewFindViewById2;
        MPV mpv = ((M30) super.A04).A02;
        if (mpv == null || (view = ((LLK) ((C46467M2z) mpv).A02).A0D) == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0e53)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
        if (!C18N.A1X(NOo.A00(), 36314554079453735L) || (viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b1896)) == null) {
            return;
        }
        viewFindViewById2.setPadding(viewFindViewById2.getPaddingLeft(), viewFindViewById2.getPaddingTop(), viewFindViewById2.getPaddingRight(), 0);
        viewFindViewById2.requestLayout();
    }
}
