package p000X;

import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.3y2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85253y2 extends C84783ws implements C4FP, Cloneable {
    public C85253y2(Class cls, String str, String str2, int i, long j, long j2) {
        super(cls, null, str, str2, "fbandroid", null, i, 0, j, j2, false, true);
        synchronized (this) {
            C58472je c58472je = new C58472je(169);
            c58472je.A07("client_has_ods_usecase_counters", true);
            C06T c06tA03 = this.A00.A00.A03();
            if (0 < c06tA03.A00) {
                c06tA03.A0H();
            }
            this.A00.A01(c58472je, "%options");
        }
    }

    @Override // p000X.C4FP
    public ViewerContext BO7() {
        return null;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return super.clone();
    }
}
