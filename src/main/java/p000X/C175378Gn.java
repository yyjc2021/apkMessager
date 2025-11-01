package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.8Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175378Gn {
    public View A00;
    public FbFrameLayout A01;
    public final Context A02;
    public final FbUserSession A03;
    public final InterfaceC22214Ahr A04 = new C1916791i(this, 14);

    public C175378Gn(FbUserSession fbUserSession, Context context) {
        this.A02 = context;
        this.A03 = fbUserSession;
    }

    public View A00(ViewGroup viewGroup) {
        if (this.A00 == null) {
            View viewInflate = LayoutInflater.from(this.A02).inflate(C01932._name_removed__res_0x7f1e06e1, viewGroup, false);
            this.A00 = viewInflate;
            if (viewInflate == null) {
                throw AnonymousClass001.A0O();
            }
            this.A01 = (FbFrameLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1368);
        }
        View view = this.A00;
        if (view != null) {
            return view;
        }
        throw AnonymousClass001.A0O();
    }
}
