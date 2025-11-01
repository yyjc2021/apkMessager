package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;

/* renamed from: X.9vi */
/* loaded from: classes5.dex */
public final class C208619vi {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(String str, String str2, String str3, String str4) {
        if (str4 != null) {
            C56332fO c56332fOA04 = C56332fO.A04(C273418w.A03(this.A00));
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("action", str);
            if (!C0JZ.A00(c56332fOA04) || str2 == null) {
                return;
            }
            c56332fOA04.A0C("event_type", "quick_replies_interactions");
            c56332fOA04.A0C("thread_id", str2);
            c56332fOA04.A0C(TraceFieldType.TransportType, str4);
            c56332fOA04.A0E(null);
            c56332fOA04.A0C("thread_type", str3);
            c56332fOA04.A0C("entry_point", null);
            c56332fOA04.A0F(mapA0w);
            c56332fOA04.Beo();
        }
    }
}
