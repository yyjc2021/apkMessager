package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1ZI */
/* loaded from: classes2.dex */
public final class C1ZI implements InterfaceC09660Lx {
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public C1ZK A00;
    public C0FG A01;
    public String A02;
    public final InterfaceC17960lN A03;
    public final SimpleDateFormat A04;

    static {
        C28051Cd c28051Cd = C1DM.A2X;
        A05 = (C28051Cd) c28051Cd.A06("mqtt/");
        A06 = (C28051Cd) c28051Cd.A06("notification/");
    }

    public C1ZI(Context context, InterfaceC17960lN interfaceC17960lN, String str, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
        this.A04 = simpleDateFormat;
        this.A01 = null;
        this.A02 = str;
        this.A03 = interfaceC17960lN;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/Los_Angeles"));
        this.A00 = new C1ZK(context, interfaceC17960lN, str.equals("mqtt_instance") ? "mqtt_log_event" : "notification_log_event", executorService, scheduledExecutorService);
    }

    public static String A00(C1ZI c1zi, String str) {
        String strA0k = AbstractC10760Rg.A0k(c1zi.A04.format(new Date(c1zi.A03.now())), " ", str);
        return strA0k.length() > 500 ? strA0k.substring(0, 500) : strA0k;
    }

    public ArrayList A01() {
        C1ZK c1zk = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C1ZX c1zx = c1zk.A08;
        int i = c1zx.A01;
        int i2 = c1zx.A02;
        for (int i3 = 0; i3 < i; i3++) {
            File fileA0F = AnonymousClass001.A0F(c1zk.A03.getCacheDir(), AbstractC10760Rg.A0i(c1zk.A05, ".txt", i2));
            if (fileA0F.exists()) {
                arrayListA0t.add(fileA0F);
            }
            i2 = (i2 + 1) % 5;
        }
        return arrayListA0t;
    }

    public void A02() {
        C0FG c0fg = this.A01;
        String str = this.A02;
        if (c0fg != null) {
            if (str.equals("notification_instance")) {
                Iterator itA10 = AnonymousClass001.A10(c0fg.A00());
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    Bet(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
            } else {
                Beu("DumpSys", c0fg.A00());
            }
        } else if (str.equals("mqtt_instance")) {
            Bes("SystemDumper not connected");
        }
        this.A00.A04();
    }

    @Override // p000X.InterfaceC09660Lx
    public void Bes(String str) {
        String strA00 = A00(this, str);
        C1ZK c1zk = this.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(c1zk.A03, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1ZK.A02(C1BN.A06(interfaceC90234Iy), c1zk, strA00);
    }

    @Override // p000X.InterfaceC09660Lx
    public void Bet(String str, String str2) {
        Bes(AbstractC10760Rg.A0x("[", str, "] ", str2));
    }

    @Override // p000X.InterfaceC09660Lx
    public void Beu(String str, Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(str);
        sb.append("] ");
        for (Map.Entry entry : map.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            sb.append((String) entry.getValue());
            sb.append("; ");
        }
        Bes(sb.toString());
    }

    @Override // p000X.InterfaceC09660Lx
    public void D58(C0FG c0fg) {
        this.A01 = c0fg;
    }
}
