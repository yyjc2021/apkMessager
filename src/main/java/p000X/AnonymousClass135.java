package p000X;

import android.util.Pair;
import com.facebook.mqtt.service.XplatNativeClientWrapper;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.135, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass135 implements Runnable {
    public static final String __redex_internal_original_name = "FbnsConnectionManager$6";
    public final /* synthetic */ Pair A00;
    public final /* synthetic */ C13J A01;
    public final /* synthetic */ Boolean A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ boolean A04;

    public AnonymousClass135(Pair pair, C13J c13j, Boolean bool, Integer num, boolean z) {
        this.A01 = c13j;
        this.A00 = pair;
        this.A04 = z;
        this.A02 = bool;
        this.A03 = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        C13J c13j;
        final List list;
        final List list2;
        String strA04;
        byte[] bArrAIT;
        try {
            Pair pair = this.A00;
            Boolean bool = null;
            if (pair != null) {
                list = (List) pair.first;
                list2 = (List) pair.second;
            } else {
                list = null;
                list2 = null;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayListA0t.add(((SubscribeTopic) it.next()).A01);
                }
            }
            c13j = this.A01;
            C15A c15a = c13j.A0V;
            if (this.A04) {
                strA04 = null;
            } else {
                bool = this.A02;
                C08310Eq c08310EqA00 = C08310Eq.A00();
                strA04 = bool != null ? bool.booleanValue() ? c08310EqA00.A04(false) : c08310EqA00.A03(false) : null;
            }
            bArrAIT = c15a.AIT(bool, this.A03, strA04, list, arrayListA0t);
        } catch (C14W unused) {
            c13j = this.A01;
        }
        if (bArrAIT != null) {
            int iA07 = c13j.A07(new AnonymousClass132() { // from class: X.134
                @Override // p000X.AnonymousClass132
                public void C4Y(C14V c14v) {
                    AnonymousClass135 anonymousClass135 = this.A00;
                    anonymousClass135.A01.A0T(anonymousClass135.A02);
                }

                @Override // p000X.AnonymousClass132
                public void CXd(long j) {
                    AnonymousClass135 anonymousClass135 = this.A00;
                    anonymousClass135.A01.A0U(anonymousClass135.A02);
                }
            }, C0RG.A01, XplatNativeClientWrapper.UPDATE_FOREGROUND_TOPIC, bArrAIT);
            if (iA07 >= 0) {
                if (list != null) {
                    c13j.A14.CaO(list, iA07);
                }
                if (list2 != null) {
                    c13j.A14.CaP(list2, iA07);
                    return;
                }
                return;
            }
            c13j.A0S(this.A02);
        }
    }
}
