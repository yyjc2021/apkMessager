package p000X;

import android.content.SharedPreferences;

/* renamed from: X.Nmz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49375Nmz implements InterfaceC162207iM {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C5J4 A01;
    public final /* synthetic */ String A02;

    public C49375Nmz(C5J4 c5j4, String str, long j) {
        this.A01 = c5j4;
        this.A02 = str;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        C5J4 c5j4 = this.A01;
        String str = this.A02;
        int i = (int) this.A00;
        SharedPreferences.Editor editorEdit = c5j4.A00.getSharedPreferences("token_ack_prefs", 0).edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }
}
