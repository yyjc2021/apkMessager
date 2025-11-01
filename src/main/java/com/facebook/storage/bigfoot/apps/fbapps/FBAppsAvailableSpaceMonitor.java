package com.facebook.storage.bigfoot.apps.fbapps;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONException;
import p000X.AbstractC159197dF;
import p000X.AbstractC28041Cc;
import p000X.C0M4;
import p000X.C105654xl;
import p000X.C18P;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C28051Cd;
import p000X.C48c;
import p000X.C4K1;

/* loaded from: classes4.dex */
public final class FBAppsAvailableSpaceMonitor extends AbstractC159197dF implements C4K1 {
    public static final C28051Cd A03 = (C28051Cd) AbstractC28041Cc.A00.A06("bigfoot/available_space_monitor/device_data.v1");
    public final C0M4 A01 = new C271818c(65992);
    public final C0M4 A02 = new C271818c(65663);
    public final C0M4 A00 = new C271918d(49202);

    @NeverInline
    public FBAppsAvailableSpaceMonitor() {
    }

    @Override // p000X.C4K1
    public void CcI(long j) {
        synchronized (this) {
            C105654xl c105654xlA00 = super.A00;
            if (c105654xlA00 == null) {
                c105654xlA00 = A00();
            }
            super.A00 = c105654xlA00;
            long j2 = c105654xlA00.A00;
            long j3 = c105654xlA00.A07;
            long j4 = j2 * j3;
            long j5 = j3 + 1;
            c105654xlA00.A07 = j5;
            c105654xlA00.A00 = (j4 + j) / j5;
            long j6 = c105654xlA00.A08;
            c105654xlA00.A08 = j6 < 0 ? j : Math.min(j6, j);
            long j7 = c105654xlA00.A06;
            c105654xlA00.A06 = j7 < 0 ? j : Math.max(j7, j);
            long jCurrentTimeMillis = c105654xlA00.A02;
            if (jCurrentTimeMillis < 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            c105654xlA00.A02 = jCurrentTimeMillis;
            long j8 = c105654xlA00.A01;
            if (j8 < 0) {
                j8 = j;
            }
            c105654xlA00.A01 = j8;
            c105654xlA00.A09 = j;
            c105654xlA00.A04 += j < 209715200 ? 1 : 0;
            c105654xlA00.A05 += j < OdexSchemeArtXdex.MIN_DISK_FREE_FOR_MIXED_MODE ? 1 : 0;
            c105654xlA00.A03 += j >= 1073741824 ? 0 : 1;
            try {
                C48c c48cEdit = ((FbSharedPreferences) this.A02.get()).edit();
                c48cEdit.CkF(A03, c105654xlA00.DF8().toString());
                c48cEdit.commit();
            } catch (JSONException unused) {
                C48c c48cA0V = C18P.A0V(this.A02);
                c48cA0V.Co4(A03);
                c48cA0V.commit();
            }
        }
    }
}
