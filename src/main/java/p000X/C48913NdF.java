package p000X;

import android.net.Uri;

/* renamed from: X.NdF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48913NdF implements InterfaceC50425OSd {
    public final /* synthetic */ C46924MWn A00;

    public C48913NdF(C46924MWn c46924MWn) {
        this.A00 = c46924MWn;
    }

    @Override // p000X.InterfaceC50425OSd
    public final void CLQ(Uri uri, MXU mxu, JKA jka) {
        C24750yX.A0G(mxu, 1);
        String strA00 = mxu.A00();
        if (strA00 != null) {
            this.A00.postMessage(strA00);
        }
    }
}
