package p000X;

import android.util.Log;

/* renamed from: X.0nJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18980nJ implements InterfaceC17310kC {
    public static final C18980nJ A01 = new C18980nJ();
    public int A00;

    @Override // p000X.InterfaceC17310kC
    public int B0a() {
        return this.A00;
    }

    @Override // p000X.InterfaceC17310kC
    public boolean BYv(int i) {
        return this.A00 <= i;
    }

    @Override // p000X.InterfaceC17310kC
    public void Bep(int i, String str, String str2) {
        Log.println(i, str, str2);
    }

    @Override // p000X.InterfaceC17310kC
    public void DMm(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: e */
    public void mo2e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: w */
    public void mo5w(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }

    public C18980nJ(int i) {
    }

    @Override // p000X.InterfaceC17310kC
    public void D1O(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC17310kC
    public void DMl(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: d */
    public void mo0d(String str, String str2) {
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: i */
    public void mo3i(String str, String str2) {
    }

    public C18980nJ() {
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: e */
    public void mo1e(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: w */
    public void mo4w(String str, String str2) {
        Log.w(str, str2);
    }
}
