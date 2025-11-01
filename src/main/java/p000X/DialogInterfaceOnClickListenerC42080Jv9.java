package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Jv9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42080Jv9 implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2286$t;
    public final Object A00;
    public final Object A01;

    public DialogInterfaceOnClickListenerC42080Jv9(FbUserSession fbUserSession, C6W4 c6w4, int i) {
        this.f2286$t = i;
        this.A00 = c6w4;
        this.A01 = fbUserSession;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        FbUserSession fbUserSession;
        int i2 = this.f2286$t;
        C6W4 c6w4 = (C6W4) this.A00;
        if (i2 != 0) {
            fbUserSession = (FbUserSession) this.A01;
            C6W4.A01(fbUserSession, c6w4, null, "RESPONSE", "NO_SELLER_COMPACT_SURVEY");
        } else {
            String str = c6w4.A00.A0l.A00.A08;
            fbUserSession = (FbUserSession) this.A01;
            C6W4.A01(fbUserSession, c6w4, str, "RESPONSE", "YES_SELLER_COMPACT_SURVEY");
        }
        C6W4.A00(fbUserSession, c6w4);
    }
}
