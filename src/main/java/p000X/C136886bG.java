package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6bG */
/* loaded from: classes4.dex */
public final class C136886bG {
    public static final IntentFilter A06 = new IntentFilter("com.facebook.orca.ACTION_AUTO_COMPOSE");
    public C136786b6 A00;
    public ThreadKey A01;
    public boolean A02;
    public final BroadcastReceiver A03 = new BroadcastReceiver() { // from class: X.6bH
        public C136896bH() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iA01 = C0DX.A01(-1918854377);
            C136886bG c136886bG = this.A00;
            IntentFilter intentFilter = C136886bG.A06;
            C136786b6 c136786b6 = c136886bG.A00;
            if (c136786b6 != null) {
                boolean booleanExtra = intent.getBooleanExtra("send", false);
                C136646ar.A0Y(c136786b6.A00, intent.getStringExtra("text"), booleanExtra);
            }
            C0DX.A0D(-546293339, iA01, intent);
        }
    };
    public final BroadcastReceiver A04 = new BroadcastReceiver() { // from class: X.6bH
        public C136896bH() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iA01 = C0DX.A01(-1918854377);
            C136886bG c136886bG = this.A00;
            IntentFilter intentFilter = C136886bG.A06;
            C136786b6 c136786b6 = c136886bG.A00;
            if (c136786b6 != null) {
                boolean booleanExtra = intent.getBooleanExtra("send", false);
                C136646ar.A0Y(c136786b6.A00, intent.getStringExtra("text"), booleanExtra);
            }
            C0DX.A0D(-546293339, iA01, intent);
        }
    };
    public final C28291Dn A05 = (C28291Dn) C272118f.A01(131200);

    public static void A00(C136886bG c136886bG) {
        ThreadKey threadKey;
        if (!c136886bG.A02 || (threadKey = c136886bG.A01) == null) {
            return;
        }
        c136886bG.A05.A01.A01(c136886bG.A04, new IntentFilter(String.format("com.facebook.orca.ACTION_AUTO_COMPOSE_%s", threadKey)));
    }
}
