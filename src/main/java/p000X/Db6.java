package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class Db6 implements InterfaceC22141AgR {
    public final /* synthetic */ MigColorScheme A00;

    public Db6(MigColorScheme migColorScheme) {
        this.A00 = migColorScheme;
    }

    @Override // p000X.InterfaceC22141AgR
    public int Aku(Context context, boolean z) {
        MigColorScheme migColorScheme = this.A00;
        return z ? AbstractC43351vP.A06(migColorScheme.BOc(), 179) : migColorScheme.B98();
    }

    @Override // p000X.InterfaceC22141AgR
    public int Akv(Context context, boolean z) {
        MigColorScheme migColorScheme = this.A00;
        return z ? migColorScheme.Abh() : migColorScheme.BOd();
    }
}
