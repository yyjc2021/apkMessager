package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.GgQ */
/* loaded from: classes7.dex */
public final class C34849GgQ implements HMR {
    public final C0M4 A00 = C271818c.A00(65723);

    @Override // p000X.HMR
    public void CjL(ImmutableMap immutableMap) {
        C35291fi c35291fi = (C35291fi) this.A00.get();
        if (C30475EPd.A00 == null) {
            synchronized (C30475EPd.class) {
                if (C30475EPd.A00 == null) {
                    C30475EPd.A00 = new C30475EPd(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30475EPd.A00, "google_play_referrer");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "growth");
            C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
            while (c4ggA0S.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                abstractC62122riA0G.A09(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            abstractC62122riA0G.A03();
        }
    }
}
