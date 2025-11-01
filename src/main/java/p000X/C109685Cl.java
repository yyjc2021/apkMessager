package p000X;

import android.net.Uri;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109685Cl implements E7D {
    public Uri A00;
    public C53292Zf A01;
    public MigColorScheme A02;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        if (e7d.getClass() != C109685Cl.class) {
            return false;
        }
        C109685Cl c109685Cl = (C109685Cl) e7d;
        return this.A00.equals(c109685Cl.A00) && this.A02.equals(c109685Cl.A02);
    }
}
