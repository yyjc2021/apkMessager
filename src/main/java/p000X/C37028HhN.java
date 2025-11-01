package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HhN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37028HhN extends BroadcastReceiver {
    public Context A00;
    public Handler A01;
    public HandlerThread A02;
    public C40989JaJ A03;
    public Object A04;
    public Function1 A05;

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        String str;
        C39705ItX c39705ItX;
        StringBuilder sbA0k;
        String str2;
        StringBuilder sbA0k2;
        String str3;
        C40989JaJ c40989JaJ;
        EnumC39786Iut enumC39786Iut;
        int iA01 = C0DX.A01(-1041930259);
        boolean zA0V = C24750yX.A0V(context, intent);
        String action = intent.getAction();
        if (action == null) {
            C39705ItX.A00.mo4w("WiFiGlobalSettingBroadcastReceiver", AbstractC10760Rg.A0Z("Unexpected action=", intent.getAction()));
        } else {
            int iHashCode = action.hashCode();
            if (iHashCode != -1875733435) {
                if (iHashCode == 1695662461 && action.equals(AbstractC165597oP.A00(146))) {
                    int intExtra = intent.getIntExtra(AbstractC165597oP.A00(766), zA0V ? 1 : 0);
                    str = "WiFiGlobalSettingBroadcastReceiver";
                    if (intExtra == zA0V) {
                        c39705ItX = C39705ItX.A00;
                        sbA0k = AnonymousClass001.A0k();
                        str2 = "Wi-Fi P2P disabled. Action=";
                        sbA0k.append(str2);
                        AbstractC42362K4q.A05(c39705ItX, intent.getAction(), str, sbA0k);
                        c40989JaJ = this.A03;
                        enumC39786Iut = EnumC39786Iut.A02;
                        synchronized (c40989JaJ.A00) {
                        }
                    } else if (intExtra == 2) {
                        c39705ItX = C39705ItX.A00;
                        sbA0k2 = AnonymousClass001.A0k();
                        str3 = "Wi-Fi P2P enabled. Action=";
                        sbA0k2.append(str3);
                        AbstractC42362K4q.A05(c39705ItX, intent.getAction(), str, sbA0k2);
                        c40989JaJ = this.A03;
                        enumC39786Iut = EnumC39786Iut.A03;
                        synchronized (c40989JaJ.A00) {
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            sbA0k3.append("Wi-Fi system state changed from ");
                            C0WC c0wc = c40989JaJ.A01;
                            sbA0k3.append(c0wc.getValue());
                            AbstractC42362K4q.A02(c39705ItX, enumC39786Iut, " to ", "ConnectivityIndicator", sbA0k3);
                            c0wc.D60(enumC39786Iut);
                        }
                    }
                }
            } else if (action.equals(AbstractC93724aA.A00(27))) {
                int intExtra2 = intent.getIntExtra(AbstractC76793hO.A00(239), zA0V ? 1 : 0);
                str = "WiFiGlobalSettingBroadcastReceiver";
                if (intExtra2 == zA0V) {
                    c39705ItX = C39705ItX.A00;
                    sbA0k = AnonymousClass001.A0k();
                    str2 = "Wi-Fi disabled. Action=";
                    sbA0k.append(str2);
                    AbstractC42362K4q.A05(c39705ItX, intent.getAction(), str, sbA0k);
                    c40989JaJ = this.A03;
                    enumC39786Iut = EnumC39786Iut.A02;
                    synchronized (c40989JaJ.A00) {
                    }
                } else if (intExtra2 == 3) {
                    c39705ItX = C39705ItX.A00;
                    sbA0k2 = AnonymousClass001.A0k();
                    str3 = "Wi-Fi enabled. Action=";
                    sbA0k2.append(str3);
                    AbstractC42362K4q.A05(c39705ItX, intent.getAction(), str, sbA0k2);
                    c40989JaJ = this.A03;
                    enumC39786Iut = EnumC39786Iut.A03;
                    synchronized (c40989JaJ.A00) {
                    }
                }
            }
        }
        C0DX.A0D(-1745901200, iA01, intent);
    }
}
