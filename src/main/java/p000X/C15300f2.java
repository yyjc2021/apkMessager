package p000X;

import android.content.Context;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.0f2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15300f2 extends C23800vx {
    public String A00;

    public C15300f2(Context context) {
        super(context, AnonymousClass001.A0G(context.getApplicationInfo().sourceDir), "lib-assets", "^assets/lib/([^/]+)/([^/]+\\.so)$");
        this.A00 = "lib-assets";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C23800vx, p000X.AnonymousClass144, p000X.C15G
    public String A06() {
        return "ExtractFromApkSoSource";
    }

    @Override // p000X.AbstractC258612w
    public byte[] A0C() {
        return AbstractC15220eu.A00(((AbstractC258612w) this).A01, ((C23800vx) this).A00, this.A00);
    }

    public C15300f2(Context context, File file, File file2, String str, String str2) {
        super(context, file, file2, str2);
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
