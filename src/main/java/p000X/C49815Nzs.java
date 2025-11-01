package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.Nzs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49815Nzs implements InterfaceC09600Lq {
    public final FbUserSession A00;
    public final /* synthetic */ NNH A01;

    public C49815Nzs(FbUserSession fbUserSession, NNH nnh) {
        this.A01 = nnh;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new IntentFilter("com.facebook.orca.media.bandwidth.ACTION_PURGE_NETWORKS_IN_SHARED_PREFS"));
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        List listA0t;
        NNH nnh = this.A01;
        FbSharedPreferences fbSharedPreferences = nnh.A05;
        C28051Cd c28051Cd = nnh.A06;
        if (fbSharedPreferences.BRj(c28051Cd)) {
            String strA0q = AbstractC93754aD.A0q(fbSharedPreferences, c28051Cd);
            if (strA0q.length() > 0) {
                List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strA0q, 0);
                if (listA04.isEmpty()) {
                    listA0t = C17700kr.A00;
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA04, listIteratorA0z);
                            break;
                        }
                    }
                    listA0t = C17700kr.A00;
                }
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                C48c c48cEdit = fbSharedPreferences.edit();
                for (String str : strArrA1b) {
                    c48cEdit.Co4(C18O.A0K(nnh.A07, str));
                }
                c48cEdit.Co4(c28051Cd);
                c48cEdit.commit();
            }
        }
    }
}
