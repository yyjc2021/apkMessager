package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Gjb */
/* loaded from: classes7.dex */
public final class C35044Gjb implements EA6 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C31737Erc A02;
    public final /* synthetic */ ThreadKey A03;

    public C35044Gjb(Context context, FbUserSession fbUserSession, C31737Erc c31737Erc, ThreadKey threadKey) {
        this.A01 = fbUserSession;
        this.A03 = threadKey;
        this.A02 = c31737Erc;
        this.A00 = context;
    }

    @Override // p000X.EA6
    public void CAk() {
        GEf.A01(this.A00, this.A02);
    }

    @Override // p000X.EA6
    public void CAl() {
    }

    @Override // p000X.EA6
    public void Ccs() {
    }
}
