package p000X;

import android.util.Log;

/* renamed from: X.0kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17520kY implements InterfaceC17550kb {
    public C15V A00;
    public C17650km A01;

    @Override // p000X.InterfaceC17550kb
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) {
        String str = this.A00.AVw().sourceDir;
        if (AnonymousClass001.A1V(str)) {
            Log.w("soloader.recovery.CheckBaseApkExists", AbstractC10760Rg.A0Z("Base apk exists: ", str));
            return false;
        }
        StringBuilder sbA0o = AnonymousClass001.A0o("Base apk does not exist: ");
        sbA0o.append(str);
        sbA0o.append(". ");
        this.A01.A00(sbA0o);
        throw new C21990sb(sbA0o.toString());
    }
}
