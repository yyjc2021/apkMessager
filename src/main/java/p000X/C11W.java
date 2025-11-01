package p000X;

import android.content.SharedPreferences;

/* renamed from: X.11W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11W implements C11S {
    public SharedPreferences.Editor A00;

    @Override // p000X.C11S
    public void Cjz(String str, boolean z) {
        C24750yX.A0G(str, 0);
        this.A00.putBoolean(str, z);
    }

    @Override // p000X.C11S
    public void Ck9(String str, int i) {
        C24750yX.A0G(str, 0);
        this.A00.putInt(str, i);
    }

    @Override // p000X.C11S
    public void CkC(String str, long j) {
        C24750yX.A0G(str, 0);
        this.A00.putLong(str, j);
    }

    @Override // p000X.C11S
    public void Co5(String str) {
        C24750yX.A0G(str, 0);
        this.A00.remove(str);
    }

    @Override // p000X.C11S
    public void AFF() {
        this.A00.clear();
    }

    @Override // p000X.C11S
    public void AGx() {
        SharedPreferences.Editor editor = this.A00;
        C24750yX.A0G(editor, 0);
        editor.apply();
    }

    @Override // p000X.C11S
    public void AGy(AnonymousClass167 anonymousClass167) {
        SharedPreferences.Editor editor = this.A00;
        C24750yX.A0G(editor, 0);
        editor.apply();
        AnonymousClass168 anonymousClass168 = anonymousClass167.A01;
        anonymousClass168.A01 = anonymousClass167.A00;
        anonymousClass168.A03 = true;
        anonymousClass167.A02.countDown();
    }

    @Override // p000X.C11S
    public void AGz() {
        SharedPreferences.Editor editor = this.A00;
        C24750yX.A0G(editor, 0);
        editor.apply();
    }

    @Override // p000X.C11S
    public void commit() {
        SharedPreferences.Editor editor = this.A00;
        C24750yX.A0G(editor, 0);
        editor.apply();
    }

    @Override // p000X.C11S
    public void CkG(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A00.putString(str, str2);
    }
}
