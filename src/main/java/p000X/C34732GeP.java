package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GeP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34732GeP implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public C1YE A06;
    public InterfaceC36308HNj A07;

    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItem");
        c1ye.A00();
        return null;
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A06);
    }

    @Override // p000X.HQR
    public void dispose() {
        C18N.A19();
        ECI.A1R(this.A06);
    }

    @Override // p000X.HQR
    public void init() {
        C18N.A19();
        ECI.A1Q(this.A06);
    }
}
