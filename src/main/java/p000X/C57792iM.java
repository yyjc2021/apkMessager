package p000X;

import android.text.SpannableStringBuilder;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.2iM */
/* loaded from: classes2.dex */
public final class C57792iM {
    public Set A00;
    public final FbSharedPreferences A01;
    public final C28051Cd A02;

    public C57792iM(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C24750yX.A0G(fbSharedPreferences, 1);
        C24750yX.A0G(c28051Cd, 2);
        this.A01 = fbSharedPreferences;
        this.A02 = c28051Cd;
    }

    private final synchronized void A00() {
        C48c c48cEdit;
        Set set = this.A00;
        if (set == null || set.isEmpty()) {
            c48cEdit = this.A01.edit();
            c48cEdit.Co4(this.A02);
        } else {
            ArrayList arrayListA0v = AnonymousClass001.A0v(set);
            SpannableStringBuilder spannableStringBuilderA01 = AbstractC29281Ij.A01(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0v.subList(Math.max(0, arrayListA0v.size() - 100), Math.min(arrayListA0v.size(), arrayListA0v.size())));
            c48cEdit = this.A01.edit();
            c48cEdit.CkF(this.A02, spannableStringBuilderA01.toString());
        }
        c48cEdit.commit();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2iM) */
    public static final synchronized void A01(C57792iM c57792iM) {
        Collection collectionA07;
        synchronized (c57792iM) {
            if (c57792iM.A00 == null) {
                String strBGH = c57792iM.A01.BGH(c57792iM.A02);
                if (strBGH == null) {
                    collectionA07 = new ArrayList();
                } else {
                    collectionA07 = AbstractC29281Ij.A07(strBGH, ',');
                    C24750yX.A0C(collectionA07);
                }
                c57792iM.A00 = new LinkedHashSet(collectionA07);
            }
        }
    }

    public final synchronized void A02(String str) {
        A01(this);
        Set set = this.A00;
        if (set != null && set.add(str)) {
            A00();
        }
    }

    public final synchronized void A03(String str) {
        A01(this);
        Set set = this.A00;
        if (set != null && set.remove(str)) {
            A00();
        }
    }

    public final synchronized boolean A04(String str) {
        boolean z;
        z = false;
        if (str != null) {
            A01(this);
            Set set = this.A00;
            if (set != null) {
                if (set.contains(str)) {
                    z = true;
                }
            }
        }
        return z;
    }
}
