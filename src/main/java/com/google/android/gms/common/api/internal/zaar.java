package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import java.lang.ref.WeakReference;
import p000X.C0DX;
import p000X.C18N;
import p000X.C46486M8a;
import p000X.C49882O2j;
import p000X.C49886O2n;

/* loaded from: classes9.dex */
public final class zaar extends zac {
    public WeakReference A00;

    @Override // com.google.android.gms.signin.internal.zae
    public final void DMt(zak zakVar) {
        int i;
        int iA03 = C0DX.A03(1474510984);
        C49882O2j c49882O2j = (C49882O2j) this.A00.get();
        if (c49882O2j == null) {
            i = -1937852179;
        } else {
            C49886O2n c49886O2n = c49882O2j.A05;
            C18N.A1C(c49886O2n.A06, new C46486M8a(c49882O2j, c49882O2j, zakVar), 1);
            i = 579599609;
        }
        C0DX.A09(i, iA03);
    }
}
