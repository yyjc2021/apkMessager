package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* renamed from: X.8zQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191278zQ extends BroadcastReceiver {

    /* renamed from: $t */
    public final int f598$t;
    public final Object A00;

    public C191278zQ(C174298Bw c174298Bw, int i) {
        this.f598$t = i;
        this.A00 = c174298Bw;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01;
        int i;
        int i2;
        C176488Lz c176488LzA01;
        C176488Lz c176488LzA012;
        if (this.f598$t != 0) {
            iA01 = C0DX.A01(-152189397);
            boolean zA0U = C24750yX.A0U(context, intent);
            if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", zA0U ? 1 : 0);
                if (intExtra == intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", zA0U ? 1 : 0)) {
                    i = -1887795000;
                } else {
                    C8C2 c8c2 = ((C174298Bw) this.A00).A0H;
                    if (c8c2 != null) {
                        c8c2.A00(intExtra);
                    }
                    i = -155654456;
                }
            } else {
                i = -155654456;
            }
        } else {
            iA01 = C0DX.A01(1266213740);
            boolean zA0Q = C24750yX.A0Q(0, context, intent);
            if ("android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(intent.getAction())) {
                C174298Bw c174298Bw = (C174298Bw) this.A00;
                int i3 = c174298Bw.A00;
                c174298Bw.A00 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                C8C2 c8c22 = c174298Bw.A0H;
                if (c8c22 != null) {
                    int i4 = c174298Bw.A00;
                    C8C1 c8c1 = c8c22.A00;
                    InterfaceC22218Ahv interfaceC22218Ahv = c8c1.A08;
                    if (interfaceC22218Ahv != null) {
                        interfaceC22218Ahv.AMZ("BluetoothConnectionStrategy", AbstractC10760Rg.A0C(i3, i4, "onScoAudioStateChanged: ", " --> "), new Object[0]);
                    }
                    InterfaceC22175Ah3 interfaceC22175Ah3 = c8c1.A07;
                    String str = i3 != -1 ? i3 != 0 ? i3 != zA0Q ? i3 != 2 ? "invalid" : "connecting" : "connected" : "disconnected" : "error";
                    String str2 = i4 != -1 ? i4 != 0 ? i4 != zA0Q ? i4 != 2 ? "invalid" : "connecting" : "connected" : "disconnected" : "error";
                    interfaceC22175Ah3.Bin("on_sco_audio_state_changed", AbstractC10760Rg.A0x("previous_state=", str, " state=", str2));
                    C174278Bu c174278Bu = c8c1.A04;
                    if (c174278Bu != null && (c176488LzA012 = c174278Bu.A01()) != null) {
                        c176488LzA012.A00(AbstractC10760Rg.A0x("on_sco_audio_state_changed previous_state=", str, " state=", str2));
                    }
                    if (i4 == 0) {
                        if (i3 == zA0Q || i3 == 2) {
                            C8C1.A01(c8c1, false);
                        }
                        if (c8c1.A02 && (i2 = c8c1.A00) <= 3) {
                            interfaceC22175Ah3.Bin("restart bluetooth sco", AbstractC10760Rg.A0V("attempts=", i2));
                            if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                                c176488LzA01.A00(AbstractC10760Rg.A0V("restart bluetooth sco attempts=", c8c1.A00));
                            }
                            Handler handler = c8c1.A03;
                            handler.removeMessages(zA0Q ? 1 : 0);
                            handler.sendEmptyMessage(zA0Q ? 1 : 0);
                        }
                    } else if (i4 == zA0Q) {
                        c8c1.A03.removeMessages(2);
                    }
                    C8NH c8nh = c8c1.A01;
                    if (c8nh == null) {
                        C24750yX.A0O("callback");
                        throw C0RU.createAndThrow();
                    }
                    c8nh.A00.A08();
                }
            }
            i = -702591665;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
