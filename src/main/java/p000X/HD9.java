package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class HD9 implements Runnable {
    public static final String __redex_internal_original_name = "DeltaLiveLocationDataHandler$1";
    public final /* synthetic */ F6I A00;
    public final /* synthetic */ C34199GCc A01;

    public HD9(F6I f6i, C34199GCc c34199GCc) {
        this.A00 = f6i;
        this.A01 = c34199GCc;
    }

    @Override // java.lang.Runnable
    public void run() {
        F6I f6i = this.A00;
        H17 h17 = (H17) C32393FEv.A00((C32393FEv) this.A01.A02, 8);
        ThreadKey threadKeyA01 = ECJ.A0O(f6i.A07).A01(h17.threadKey);
        for (H5A h5a : h17.messageLiveLocations) {
            C32979Fga c32979Fga = (C32979Fga) f6i.A04.get();
            if (threadKeyA01 == null) {
                throw AnonymousClass001.A0O();
            }
            String strA0z = threadKeyA01.A0z();
            ArrayList arrayListA0y = AbstractC22356AkH.A0y(strA0z);
            arrayListA0y.add(c32979Fga.A01(strA0z));
            arrayListA0y.add(c32979Fga.A00(strA0z));
            Iterator it = arrayListA0y.iterator();
            while (it.hasNext()) {
                ((InterfaceC36294HMv) it.next()).Bzw(h5a);
            }
        }
    }
}
