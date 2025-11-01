package p000X;

import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class GJ6 {
    public HashMap A00;
    public HashMap A01;
    public HashSet A02;
    public HashSet A03;
    public final /* synthetic */ Pair A04;
    public final /* synthetic */ C34639Gcp A05;
    public final /* synthetic */ HashMap A06;
    public final /* synthetic */ List A07;

    public GJ6(Pair pair, C34639Gcp c34639Gcp, HashMap map, List list) {
        this.A05 = c34639Gcp;
        this.A07 = list;
        this.A06 = map;
        this.A04 = pair;
        this.A03 = (HashSet) C18N.A0p(list);
        this.A02 = C18N.A0y(map.values());
        this.A00 = (HashMap) pair.first;
        this.A01 = (HashMap) pair.second;
    }

    public GJ6() {
    }
}
