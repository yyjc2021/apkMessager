package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2rY */
/* loaded from: classes2.dex */
public final class C62042rY extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f136$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62042rY(Object obj, Object obj2, String str, String str2, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.f136$t = i5;
        this.A05 = obj;
        this.A02 = i;
        this.A04 = obj2;
        this.A00 = i2;
        this.A07 = str;
        this.A03 = i3;
        this.A01 = i4;
        this.A06 = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f136$t != 0) {
            C1T2 c1t2 = (C1T2) this.A04;
            c1t2.A07 = true;
            C1T1 c1t1 = (C1T1) this.A05;
            c1t2.A03 = ((C0Js) c1t1.A0B.A00.get()).now();
            int i = this.A02;
            if (C1T1.A05(c1t1, i) && c1t2.A00 <= 5) {
                C1T1.A00(c1t1).markerPoint(729351308, i, AbstractC10760Rg.A0V("connected_", c1t2.A00));
                if (i == 1) {
                    C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("connection_id", c1t2.A00), this.A00);
                    C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("winner_stream_ip_address", c1t2.A00), this.A07);
                    C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("winner_stream_port", c1t2.A00), this.A03);
                    C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("connected_dns_resolution_method", c1t2.A00), this.A01);
                    if (c1t1.A0H) {
                        C1T1.A00(c1t1).markerAnnotate(729351308, i, AbstractC10760Rg.A0V("connected_ip_addresses", c1t2.A00), this.A06);
                    }
                }
            }
        } else {
            C1T5 c1t5 = (C1T5) this.A05;
            int i2 = this.A02;
            if (C1T5.A01(c1t5).isMarkerOn(729363290, i2)) {
                C1T6 c1t6 = (C1T6) this.A04;
                c1t6.A0K = true;
                C1T5.A01(c1t5).markerPoint(729363290, i2, "connected");
                C1T5.A01(c1t5).markerAnnotate(729363290, i2, "connected_time_since_app_launch_ms", ((C1GO) c1t5.A02.A00.get()).A09());
                if (c1t6.A06 != 0) {
                    C1T5.A01(c1t5).markerAnnotate(729363290, i2, "retry_count_for_success_connection", c1t6.A06);
                    C1T5.A01(c1t5).markerAnnotate(729363290, i2, "retry_time_for_success_connection_sec", (C273418w.A01(c1t5.A09) - c1t6.A0D) / 1000);
                }
                if (i2 == 2) {
                    C1T5.A01(c1t5).markerAnnotate(729363290, i2, "connection_id", this.A00);
                    C1T5.A01(c1t5).markerAnnotate(729363290, i2, "winner_stream_ip_address", this.A07);
                    C1T5.A01(c1t5).markerAnnotate(729363290, i2, "winner_stream_port", this.A03);
                    C1T5.A01(c1t5).markerAnnotate(729363290, i2, "connected_dns_resolution_method", this.A01);
                    if (c1t5.A0E) {
                        C1T5.A01(c1t5).markerAnnotate(729363290, i2, "connected_ip_addresses", this.A06);
                    }
                }
                C1T5.A01(c1t5).markerAnnotate(729363290, i2, "diff_time_from_last_success_connection_sec", c1t6.A0C == 0 ? 0L : (C273418w.A01(c1t5.A09) - c1t6.A0C) / 1000);
            }
            C1T6 c1t62 = (C1T6) this.A04;
            c1t62.A06 = 0;
            c1t62.A0D = 0L;
            c1t62.A0C = ((C0Js) c1t5.A09.A00.get()).now();
        }
        return C0Es.A00;
    }
}
