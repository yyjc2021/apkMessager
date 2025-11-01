package p000X;

import android.net.Uri;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;

/* renamed from: X.5Cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109795Cw implements E7D {
    public int A00;
    public Uri A01;
    public C53292Zf A02;
    public EnumC53302Zg A03;
    public MigColorScheme A04;
    public String A05;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        if (e7d.getClass() != C109795Cw.class) {
            return false;
        }
        C109795Cw c109795Cw = (C109795Cw) e7d;
        return Objects.equal(this.A01, c109795Cw.A01) && Objects.equal(this.A02, c109795Cw.A02) && Objects.equal(this.A03, c109795Cw.A03) && Objects.equal(this.A04, c109795Cw.A04) && Objects.equal(this.A05, c109795Cw.A05) && Objects.equal(Integer.valueOf(this.A00), Integer.valueOf(c109795Cw.A00));
    }
}
