package p000X;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.Nav, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48783Nav implements TextWatcher {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ LMD A02;

    public C48783Nav(FbUserSession fbUserSession, LMD lmd, int i) {
        this.A02 = lmd;
        this.A00 = i;
        this.A01 = fbUserSession;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length;
        String string;
        Context context;
        int i;
        LMD lmd = this.A02;
        List list = C44C.A0J;
        String strA0p = AbstractC22356AkH.A0p(lmd.A0D);
        if (strA0p != null && (length = strA0p.length()) != 0) {
            boolean z = false;
            if (length > this.A00) {
                context = lmd.A01;
                i = 2132030489;
            } else if (strA0p.matches("[0-9]+")) {
                string = null;
                z = true;
                lmd.A0A(z, string);
            } else {
                context = lmd.A01;
                i = 2132030504;
            }
            string = context.getString(i);
            lmd.A0A(z, string);
        }
        C48342Mzd c48342Mzd = lmd.A09;
        if (c48342Mzd != null) {
            c48342Mzd.A00();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
