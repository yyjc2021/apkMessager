package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2Xc */
/* loaded from: classes2.dex */
public final class C52822Xc extends C4ED {
    @Override // p000X.C4ED
    public String A00() {
        return "android_messenger_thread_capability";
    }

    @Override // p000X.C4ED
    public boolean A01(Boolean bool, Long l, String str, Map map) {
        if (l != null) {
            int iLongValue = (int) l.longValue();
            InterstitialTriggerContext interstitialTriggerContext = AbstractC140736iB.A00;
            if (interstitialTriggerContext != null) {
                String strA00 = interstitialTriggerContext.A00("thread_capabilities_long_array");
                if (strA00.length() != 0) {
                    List listA0N = AbstractC18130li.A0N(strA00, new String[]{", "}, 0);
                    ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0N, 10));
                    Iterator it = listA0N.iterator();
                    while (it.hasNext()) {
                        Long lA0g = AbstractC18180ln.A0g((String) it.next());
                        arrayList.add(Long.valueOf(lA0g != null ? lA0g.longValue() : 0L));
                    }
                    return Capabilities.A01.A03(AbstractC12100Xa.A19(arrayList)).A00(iLongValue);
                }
            }
        }
        return false;
    }
}
