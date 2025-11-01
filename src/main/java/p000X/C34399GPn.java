package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.GPn */
/* loaded from: classes7.dex */
public final class C34399GPn {
    public static boolean A07;
    public static final C152467Be A08;
    public boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06 = C273318u.A00(164115);

    static {
        AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(" \u2022 ");
        if (anonymousClass571A00 == null) {
            throw AnonymousClass001.A0O();
        }
        A08 = new C152467Be(anonymousClass571A00, null, true);
    }

    public C34399GPn() {
        C273418w c273418wA0H = ECG.A0H();
        this.A04 = c273418wA0H;
        this.A05 = C273518x.A00(99233);
        this.A03 = C273318u.A00(68349);
        this.A01 = C273318u.A00(147886);
        this.A02 = C273318u.A00(67750);
        C273418w.A0G(c273418wA0H);
        A07 = true;
    }

    public static final ImmutableMap A00(EFJ efj, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd) {
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put("result_type", c51b.loggingName);
        builderA15.put("rank_section", interfaceC36423HSd.AxF());
        builderA15.put(C18M.A00(175), dataSourceIdentifier.AxF());
        if (efj != null) {
            builderA15.put("is_online", String.valueOf(efj.A01));
            Long l = efj.A00;
            if (l != null) {
                builderA15.put("last_active_time", String.valueOf(l));
            }
        }
        return AbstractC93744aC.A0R(builderA15);
    }
}
