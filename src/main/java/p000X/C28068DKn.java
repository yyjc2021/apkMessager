package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DKn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28068DKn implements InterfaceC162337iZ {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C28068DKn(Context context, C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey, String str, String str2) {
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = c0x0;
        this.A04 = threadKey;
        this.A05 = str;
        this.A06 = str2;
        this.A03 = c273418w;
    }

    @Override // p000X.InterfaceC162337iZ
    public void Buj(C137756cn c137756cn) {
        C24750yX.A0G(c137756cn, 0);
        C22939AuB c22939AuB = new C22939AuB(c137756cn, this.A06, this.A05, 1);
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        ThreadKey threadKey = this.A04;
        C273418w c273418w = this.A03;
        C22552AnX c22552AnX = new C22552AnX(1, context, c0x0, c22939AuB, threadKey, c273418w, c137756cn);
        ((C143036mS) C273418w.A0D(c273418w)).A0K(context, c0x0, C2ON.A0Q, this.A02, EnumC25928CKa.A08, threadKey, c22552AnX, C29960E3b.A00(c22939AuB, 3));
    }
}
