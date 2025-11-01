package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nrb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49620Nrb implements UBW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C5AU A01;
    public final /* synthetic */ C5AT A02;

    public C49620Nrb(FbUserSession fbUserSession, C5AU c5au, C5AT c5at) {
        this.A02 = c5at;
        this.A00 = fbUserSession;
        this.A01 = c5au;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        C5AU c5au = this.A01;
        Intent intent = c5au.A00;
        Context contextA0B = AbstractC93734aB.A0B(view);
        if (intent != null) {
            AbstractC22359AkK.A16(contextA0B, intent);
        }
        UBW ubw = c5au.A02;
        if (ubw != null) {
            ubw.onClick(view);
        }
    }
}
