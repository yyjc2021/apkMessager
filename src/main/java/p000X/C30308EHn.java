package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;

/* renamed from: X.EHn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30308EHn extends AbstractC30302EHh {
    public EHL A00;
    public final FbUserSession A01;

    public C30308EHn(ViewGroup viewGroup, FbUserSession fbUserSession, C30300EHf c30300EHf, int i) {
        super(viewGroup, c30300EHf, i);
        this.A01 = fbUserSession;
    }

    public final void A0A(EHL ehl) {
        View viewFindViewById;
        this.A00 = ehl;
        View view = super.A00;
        if (view != null) {
            if (!(view instanceof LinearLayout)) {
                view = null;
            }
            ViewOnClickListenerC34508Gag viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(view, ehl, 41);
            if (view == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b1310)) == null) {
                return;
            }
            viewFindViewById.setOnClickListener(viewOnClickListenerC34508Gag);
        }
    }
}
