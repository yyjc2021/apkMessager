package p000X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$style.C01942;
import com.google.common.base.Preconditions;
import java.util.HashMap;

/* renamed from: X.Ifs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39081Ifs extends AbstractDialogC37018HhD {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37736Hvn A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39081Ifs(Context context, FbUserSession fbUserSession, C37736Hvn c37736Hvn) {
        super(context, C01942._name_removed__res_0x7f1f020e);
        this.A01 = c37736Hvn;
        this.A00 = fbUserSession;
        super.A00 = true;
        this.A02 = false;
        super.A01 = false;
    }

    @Override // p000X.AbstractDialogC37018HhD, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Object systemService = getContext().getSystemService("input_method");
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            Preconditions.checkNotNull(systemService);
            AbstractC22359AkK.A1A(currentFocus, (InputMethodManager) systemService);
        }
        C37736Hvn c37736Hvn = this.A01;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("stage", c37736Hvn.A04);
        mapA0w.put("category", c37736Hvn.A02);
        mapA0w.put("comment", c37736Hvn.A03);
        mapA0w.put("map_uri", c37736Hvn.A00.toString());
        C53996QlE.A0A.A05(mapA0w);
        super.dismiss();
    }
}
