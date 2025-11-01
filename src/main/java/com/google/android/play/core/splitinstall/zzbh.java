package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.google.android.play.core.splitinstall.internal.zzbp;
import com.google.android.play.core.splitinstall.internal.zzl;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C18N;
import p000X.C60602ow;

/* loaded from: classes11.dex */
public abstract class zzbh extends zzbp {
    public final AnonymousClass415 A00;
    public final /* synthetic */ C60602ow A01;

    public zzbh(AnonymousClass415 anonymousClass415, C60602ow c60602ow) {
        this.A01 = c60602ow;
        int iA03 = C0DX.A03(1902545579);
        this.A00 = anonymousClass415;
        C0DX.A09(-2036981912, iA03);
    }

    public void DNl(int i, Bundle bundle) {
        int iA00 = zzl.A00(this, 1275983726);
        C60602ow.A02.A03("onCancelInstall(%d)", AnonymousClass001.A1Z(i));
        C0DX.A09(1659203996, iA00);
    }

    public void DOA(Bundle bundle) {
        int iA00 = zzl.A00(this, -1264042034);
        C60602ow.A02.A03("onDeferredInstall", C18N.A1Z());
        C0DX.A09(1820937059, iA00);
    }

    public void DOS(Bundle bundle) {
        int iA00 = zzl.A00(this, 969156116);
        C60602ow.A02.A03("onDeferredUninstall", C18N.A1Z());
        C0DX.A09(1935872819, iA00);
    }

    public void DOZ(List list) {
        int iA00 = zzl.A00(this, 1015286713);
        C60602ow.A02.A03("onGetSessionStates", C18N.A1Z());
        C0DX.A09(1705113819, iA00);
    }

    public void DOg(int i, Bundle bundle) {
        int iA00 = zzl.A00(this, 1096559467);
        C60602ow.A02.A03("onStartInstall(%d)", AnonymousClass001.A1Z(i));
        C0DX.A09(-914453389, iA00);
    }
}
