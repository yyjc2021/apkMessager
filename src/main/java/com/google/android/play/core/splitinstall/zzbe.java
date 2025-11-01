package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.C0DX;
import p000X.C18O;
import p000X.C3LD;

/* loaded from: classes11.dex */
public final class zzbe extends zzbh {
    @Override // com.google.android.play.core.splitinstall.zzbh, com.google.android.play.core.splitinstall.internal.zzbq
    public final void DOZ(List list) {
        int iA03 = C0DX.A03(2119863800);
        super.DOZ(list);
        ArrayList arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(C3LD.A00((Bundle) it.next()));
        }
        this.A00.A03(arrayListA0r);
        C0DX.A09(357027513, iA03);
    }
}
