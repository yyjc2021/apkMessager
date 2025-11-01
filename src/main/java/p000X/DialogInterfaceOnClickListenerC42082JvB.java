package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.JvB */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42082JvB implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2288$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DialogInterfaceOnClickListenerC42082JvB(Context context, FbUserSession fbUserSession, C6W2 c6w2, int i) {
        this.f2288$t = i;
        this.A00 = c6w2;
        this.A02 = fbUserSession;
        this.A01 = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f2288$t;
        C6W2 c6w2 = (C6W2) this.A00;
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        C6W2.A00(fbUserSession, c6w2, "RESPONSE", i2 != 0 ? "YES_SELLER_COMPACT_SURVEY" : "NO_SELLER_COMPACT_SURVEY");
        c6w2.A02((Context) this.A01, fbUserSession, EnumC113315Th.A08);
    }
}
