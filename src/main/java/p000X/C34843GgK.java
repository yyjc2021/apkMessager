package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GgK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34843GgK implements HMQ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C45611zV A02;
    public final /* synthetic */ String A03;

    public C34843GgK(FbUserSession fbUserSession, C41681s6 c41681s6, C45611zV c45611zV, String str) {
        this.A02 = c45611zV;
        this.A01 = c41681s6;
        this.A03 = str;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HMQ
    public void CaN(I04 i04) {
        C45611zV c45611zV = this.A02;
        Integer num = C0RG.A0K;
        Context contextA00 = C41681s6.A00(this.A01);
        String str = this.A03;
        c45611zV.A0E(contextA00, AbstractC93734aB.A0G(str), Uri.parse(str), this.A00, num);
    }
}
