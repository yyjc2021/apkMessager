package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.ohai.ohaiconfigprovider.base.OHAIConfig;

/* renamed from: X.L9i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44869L9i {
    public final InterfaceC056402f A00;
    public final Long A01;
    public final Object A02 = AnonymousClass001.A0S();

    public AbstractC44869L9i(InterfaceC056402f interfaceC056402f, Long l) {
        this.A00 = interfaceC056402f;
        this.A01 = l;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: all -> 0x008c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:6:0x0008, B:8:0x001a, B:10:0x002c, B:14:0x0037, B:27:0x006e, B:29:0x007b), top: B:36:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(InterfaceC50509OWa interfaceC50509OWa) {
        Object obj;
        InterfaceC056402f interfaceC056402f;
        String string;
        Long l = this.A01;
        if (l != null) {
            synchronized (this.A02) {
                InterfaceC056402f interfaceC056402f2 = this.A00;
                long j = interfaceC056402f2.getLong("server_driven_minimum_force_refetch_key", 0L);
                long jLongValue = l.longValue();
                if (j < jLongValue) {
                    C06F c06fAQD = interfaceC056402f2.AQD();
                    c06fAQD.A07("ohai_config");
                    c06fAQD.A09("server_driven_minimum_force_refetch_key", jLongValue);
                    if (!c06fAQD.A0D()) {
                        C18960nH.A0E("OHAIConfigFetcherBase", "Failed to clear OHAI Configs and update minimum force refetch value");
                    }
                }
            }
            obj = this.A02;
            synchronized (obj) {
                interfaceC056402f = this.A00;
                string = interfaceC056402f.getString("ohai_config", "");
            }
            try {
                if (!C24750yX.areEqual(string, "")) {
                    OHAIConfig oHAIConfig = (OHAIConfig) C5I4.A03.A00(string, C66X.A00);
                    if (oHAIConfig != null && System.currentTimeMillis() < oHAIConfig.A04 * 1000) {
                        interfaceC50509OWa.CXu(oHAIConfig, false);
                        return;
                    }
                }
            } catch (C79363mS e) {
                C18960nH.A0H("OHAIConfigFetcherBase", "Failed to parse OHAI Config from local storage", e);
            }
            synchronized (obj) {
                C06F c06fAQD2 = interfaceC056402f.AQD();
                c06fAQD2.A07("ohai_config");
                if (!c06fAQD2.A0D()) {
                    C18960nH.A0E("OHAIConfigFetcherBase", "Failed to remove OHAI Config from local storage");
                }
            }
            A03(new C44874L9o(interfaceC50509OWa, this));
            return;
        }
        obj = this.A02;
        synchronized (obj) {
        }
    }

    public void A03(OU6 ou6) {
        AbstractC44868L9h abstractC44868L9h = (AbstractC44868L9h) this;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C84783ws c84783ws = new C84783ws(C45621LhA.class, null, "FBMessagingOHAIConfigsQuery", null, "fbandroid", null, -690948496, 0, 2018550679L, 2018550679L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A0A(((C66U) abstractC44868L9h).A00);
        c84793wtA00.A04 = 0L;
        abstractC44868L9h.A00.ASc(new C49374Nmy(ou6, 16), new C49376Nn0(abstractC44868L9h, ou6, 4), c84793wtA00, abstractC44868L9h.A01);
    }
}
