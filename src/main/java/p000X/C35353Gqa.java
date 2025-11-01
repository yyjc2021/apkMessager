package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gqa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35353Gqa implements HQD {
    public final /* synthetic */ C34110G5w A00;

    public C35353Gqa(C34110G5w c34110G5w) {
        this.A00 = c34110G5w;
    }

    public static final GIZ A00(ImmutableList immutableList, String str, String str2) {
        if (str != null && str.length() != 0) {
            return new GIZ(new C35445GsN(str, null, null), immutableList, str2);
        }
        GIZ giz = new GIZ();
        giz.A00 = null;
        giz.A01 = immutableList;
        giz.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return giz;
    }

    @Override // p000X.HQD
    public boolean BV1() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0017 A[SYNTHETIC] */
    @Override // p000X.HQD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Cit(G65 g65, ImmutableList immutableList) {
        boolean zA1E;
        C24750yX.A0G(immutableList, 0);
        boolean z = this.A00.A0B;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        String str = null;
        String str2 = null;
        int i = 0;
        while (c4ggA0e.hasNext()) {
            HPQ hpq = (HPQ) c4ggA0e.next();
            if (hpq instanceof C35445GsN) {
                C24750yX.A0K(hpq, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowHeaderModel");
                C35445GsN c35445GsN = (C35445GsN) hpq;
                String str3 = c35445GsN.A01;
                String str4 = c35445GsN.A02;
                if (!C24750yX.areEqual(str3, str)) {
                    if (i != 0) {
                        builderA0x.add((Object) A00(C1C4.A01(builderA0x2), str, str4));
                        builderA0x2 = AbstractC93734aB.A0x();
                        i = 0;
                    }
                    str2 = str4;
                    str = str3;
                }
            } else {
                if (hpq instanceof GsP) {
                    C24750yX.A0K(hpq, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowUserModel");
                    zA1E = ((GsP) hpq).A06.A0r.A00(76);
                } else if (hpq instanceof GsO) {
                    C24750yX.A0K(hpq, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowThreadModel");
                    ThreadSummary threadSummary = ((GsO) hpq).A02;
                    if (!threadSummary.A2L) {
                        zA1E = threadSummary.A0i.A1E();
                    }
                    if (!z) {
                        builderA0x2.add((Object) hpq);
                        i++;
                    }
                } else {
                    builderA0x2.add((Object) hpq);
                    i++;
                }
                if (zA1E) {
                    if (!z) {
                    }
                }
                builderA0x2.add((Object) hpq);
                i++;
            }
        }
        if (i != 0) {
            builderA0x.add((Object) A00(C1C4.A01(builderA0x2), str, str2));
        }
        return C1C4.A01(builderA0x);
    }

    @Override // p000X.HQD
    public void Cq4(G65 g65, ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C34110G5w c34110G5w = this.A00;
        if (c34110G5w.A09 != null) {
            EnumC32454FKw enumC32454FKw = c34110G5w.A07;
            if (enumC32454FKw == EnumC32454FKw.SEARCH_LOADING || (enumC32454FKw == EnumC32454FKw.SEARCH_LOADED && C18N.A1X(C1CO.A0B(c34110G5w.A01, 0), 36315932763105745L))) {
                C34127G8d c34127G8d = c34110G5w.A09;
                if (c34127G8d == null) {
                    throw AnonymousClass001.A0O();
                }
                c34127G8d.A00(c34110G5w.A07, immutableList);
            }
        }
    }
}
