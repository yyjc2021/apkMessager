package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* renamed from: X.5Ul */
/* loaded from: classes4.dex */
public final class CallableC113585Ul implements Callable, C4J1 {
    public static final Object A03 = ListenableFuture.class;
    public final C0M4 A02 = new C271818c(65950);
    public final C0M4 A00 = new C271818c(65725);
    public final C0M4 A01 = new C271918d(65773);

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(final QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        return ((C1U3) this.A01.get()).A00(new InterfaceC162747jI() { // from class: X.5Uo
            @Override // p000X.InterfaceC162747jI
            public final void ANK(Object obj3, Object obj4) {
                CallableC113585Ul callableC113585Ul = this;
                QuickEventImpl quickEventImpl2 = quickEventImpl;
                C86033zW c86033zW = (C86033zW) obj4;
                if (c86033zW != null) {
                    quickEventImpl2.B04().A05("network_info_rtt_avg", c86033zW.A0J);
                    C0EF c0efB04 = quickEventImpl2.B04();
                    Double d = c86033zW.A07;
                    if (d != null) {
                        c0efB04.A06("network_info_rtt_stddev", d);
                    }
                    quickEventImpl2.B04().A04("network_info_network_changed", c86033zW.A02);
                    quickEventImpl2.B04().A04("network_info_celltower_changed", c86033zW.A01);
                    quickEventImpl2.B04().A05("network_info_opened_conn", c86033zW.A0G);
                    C0EF c0efB042 = quickEventImpl2.B04();
                    Integer num = c86033zW.A0D;
                    if (num != null) {
                        c0efB042.A02("network_info_signal_level", num.intValue());
                    }
                    C0EF c0efB043 = quickEventImpl2.B04();
                    Integer num2 = c86033zW.A0C;
                    if (num2 != null) {
                        c0efB043.A02("network_info_signal_dbm", num2.intValue());
                    }
                    C0EF c0efB044 = quickEventImpl2.B04();
                    Integer num3 = c86033zW.A09;
                    if (num3 != null) {
                        c0efB044.A02("network_info_frequency_mhz", num3.intValue());
                    }
                    C0EF c0efB045 = quickEventImpl2.B04();
                    Integer num4 = c86033zW.A0A;
                    if (num4 != null) {
                        c0efB045.A02("network_info_link_speed_mbps", num4.intValue());
                    }
                    quickEventImpl2.B04().A04("network_info_app_backgrounded", c86033zW.A00);
                    quickEventImpl2.B04().A05("network_info_ms_since_init", Long.valueOf(((C1GO) callableC113585Ul.A00.get()).A08()));
                    quickEventImpl2.B04().A04("network_info_may_have_network", c86033zW.A03);
                    quickEventImpl2.B04().A05("network_info_req_bw_ingress_avg", c86033zW.A0I);
                    C0EF c0efB046 = quickEventImpl2.B04();
                    Double d2 = c86033zW.A06;
                    if (d2 != null) {
                        c0efB046.A06("network_info_req_bw_ingress_std_dev", d2);
                    }
                    quickEventImpl2.B04().A05("network_info_req_bw_egress_avg", c86033zW.A0H);
                    C0EF c0efB047 = quickEventImpl2.B04();
                    Double d3 = c86033zW.A05;
                    if (d3 != null) {
                        c0efB047.A06("network_info_req_bw_egress_std_dev", d3);
                    }
                    quickEventImpl2.B04().A07("network_info_latency_quality", c86033zW.A0L);
                    quickEventImpl2.B04().A07("network_info_upload_bw_quality", c86033zW.A0M);
                    quickEventImpl2.B04().A07("network_info_download_bw_quality", c86033zW.A0K);
                    quickEventImpl2.B04().A05("estimated_ttfb_ms", c86033zW.A0F);
                    quickEventImpl2.B04().A05("estimated_bandwidth_bps", c86033zW.A0E);
                    int iIntValue = c86033zW.A0B.intValue();
                    if (iIntValue <= 0) {
                        quickEventImpl2.B04().A02("reference_received_signal_quality_db", iIntValue);
                    }
                    quickEventImpl2.B04().A06("download_bwe_kbps", c86033zW.A04);
                    quickEventImpl2.B04().A06("upload_bwe_kbps", c86033zW.A08);
                }
            }
        }, null, (ListenableFuture) obj2);
    }

    @Override // p000X.C4J1
    public String B84() {
        return "network_detailed_info";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 13;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return ListenableFuture.class;
    }

    @Override // p000X.C4J1
    public Class BFH() {
        return Void.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ Object DBD(int i, int i2) {
        return ((C1U3) this.A01.get()).A01(this);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ Object DBb(int i, int i2) {
        return null;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ void DDB(Object obj) {
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return ((InterfaceC76443fK) this.A02.get()).B1j();
    }
}
