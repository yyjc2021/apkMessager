package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.1Sz */
/* loaded from: classes2.dex */
public final class C31501Sz implements InterfaceC90274Jd {
    public int A00;
    public boolean A01;
    public final C273418w A02;
    public final C273418w A03;
    public final boolean A04;
    public final C273418w A05;
    public final boolean A06;

    public C31501Sz() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A03 = c273418wA00;
        this.A04 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36313287062920144L);
        this.A06 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A03.A00.get())).Ac4(36313287065672672L);
        this.A05 = C273518x.A00(16494);
        this.A02 = C273518x.A00(67800);
    }

    public static final QuickPerformanceLogger A00(C31501Sz c31501Sz) {
        return (QuickPerformanceLogger) c31501Sz.A05.A00.get();
    }

    @Override // p000X.InterfaceC90274Jd
    public void Bu8(String str, int i, String str2) {
        if (this.A01) {
            A00(this).markerPoint(729356554, "login_end");
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void Bu9() {
        if (this.A01) {
            A00(this).markerPoint(729356554, "login_start");
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuA(String str, String str2, int i, int i2, int i3, int i4, int i5) {
        if (this.A01) {
            A00(this).markerPoint(729356554, AbstractC10760Rg.A0i("connection_", "_end", this.A00));
            if (this.A00 == 1) {
                A00(this).markerAnnotate(729356554, "first_disconnect_flag", i4);
                A00(this).markerAnnotate(729356554, "first_disconnect_code", i3);
                A00(this).markerAnnotate(729356554, "first_disconnect_state_change_source", i);
                A00(this).markerAnnotate(729356554, "first_disconnect_dns_resolution_method", i5);
                if (this.A06) {
                    A00(this).markerAnnotate(729356554, "first_disconnect_ip_addresses", str2);
                }
            }
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuB(int i, int i2, int i3) {
        if (this.A01) {
            int i4 = this.A00 + 1;
            this.A00 = i4;
            if (i4 <= 20) {
                A00(this).markerPoint(729356554, AbstractC10760Rg.A0i("connection_", "_start", this.A00));
                A00(this).markerAnnotate(729356554, AbstractC10760Rg.A0i("connection_", "_hostname", this.A00), ((AbstractC63262tc) this.A02.A00.get()).A01);
                if (this.A00 == 2) {
                    A00(this).markerAnnotate(729356554, "first_reconnect_reason", i3);
                    A00(this).markerAnnotate(729356554, "first_reconnect_state_change_source", i);
                    A00(this).markerAnnotate(729356554, "first_reconnect_state_change_reason", i2);
                    return;
                }
                return;
            }
            AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(114734);
            if (abstractC90794Lp != null) {
                A00(this).markerAnnotate(729356554, "dialtone", abstractC90794Lp.A0T());
            }
            A00(this).markerAnnotate(729356554, TraceFieldType.RetryCount, this.A00 - 1);
            A00(this).markerAnnotate(729356554, "state_change_source", i);
            A00(this).markerAnnotate(729356554, "state_change_reason", i2);
            A00(this).markerAnnotate(729356554, "connect_reason", i3);
            A00(this).markerEnd(729356554, (short) 3);
            this.A01 = false;
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuC(int i, int i2, String str, int i3, String str2) {
        if (this.A01) {
            AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(114734);
            if (abstractC90794Lp != null) {
                A00(this).markerAnnotate(729356554, "dialtone", abstractC90794Lp.A0T());
            }
            A00(this).markerPoint(729356554, AbstractC10760Rg.A0i("connection_", "_end", this.A00));
            A00(this).markerAnnotate(729356554, TraceFieldType.RetryCount, this.A00 - 1);
            A00(this).markerAnnotate(729356554, "connection_id", i);
            A00(this).markerAnnotate(729356554, "winner_stream_ip_address", str);
            A00(this).markerAnnotate(729356554, "winner_stream_port", i2);
            A00(this).markerAnnotate(729356554, "connected_dns_resolution_method", i3);
            if (this.A06) {
                A00(this).markerAnnotate(729356554, "connected_ip_addresses", str2);
            }
            A00(this).markerEnd(729356554, (short) 2);
            this.A01 = false;
        }
    }
}
