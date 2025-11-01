package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import kotlin.Deprecated;

@Deprecated(message = "see comment in class definition, use new secure receivers")
/* renamed from: X.0La */
/* loaded from: classes.dex */
public abstract class AbstractC09500La extends BroadcastReceiver implements C0NL {
    public C0V8 A00;
    public C03m A01;
    public String A02;

    public abstract InterfaceC09450Kv A01(String str);

    public abstract boolean A06(String str);

    public String A03() {
        return "SecureBroadcastReceiver";
    }

    public boolean A05(Context context, Intent intent) {
        C0V8 c0v8 = this.A00;
        return c0v8 == null || c0v8.A0A(this, context, intent) != null;
    }

    public AbstractC09500La() {
        C03m c03m = C03m.A00;
        C24750yX.A0D(c03m);
        this.A01 = c03m;
    }

    public void A04(String str) {
        String strA03 = A03();
        Log.e(strA03, AbstractC10760Rg.A0n("Rejected the intent for the receiver because it was not registered: ", str, strA03, ':'));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        boolean zA00;
        int iA01 = C0DX.A01(-1544703797);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        String strA0b = this.A02;
        if (strA0b == null) {
            strA0b = AbstractC10760Rg.A0b(context.getPackageName(), getClass().getSimpleName(), '/');
            this.A02 = strA0b;
        }
        if (strA0b == null) {
            throw AnonymousClass001.A0R("Object is null!");
        }
        String action = intent.getAction();
        if (action == null) {
            Log.e(A03(), "action is null for SecureBroadcastReceiver");
            i = -1553093352;
        } else {
            InterfaceC09450Kv interfaceC09450KvA01 = A01(action);
            if (interfaceC09450KvA01 != null) {
                if (C07950Cz.A03().A04(context, intent, A02(interfaceC09450KvA01))) {
                    synchronized (this) {
                        zA00 = this.A01.A00();
                    }
                    if (zA00 && A05(context, intent)) {
                        C0D7 c0d7 = C0D6.A00;
                        C24750yX.A0D(c0d7);
                        c0d7.A00(intent, strA0b, null, "allow");
                        interfaceC09450KvA01.CO9(context, intent, this);
                    } else {
                        C0D7 c0d72 = C0D6.A00;
                        C24750yX.A0D(c0d72);
                        c0d72.A00(intent, strA0b, null, "deny");
                        i = 1800194351;
                    }
                } else {
                    C0D7 c0d73 = C0D6.A00;
                    C24750yX.A0D(c0d73);
                    c0d73.A00(intent, strA0b, null, "deny");
                    i = -975594931;
                }
            } else if (!A06(action)) {
                C0D7 c0d74 = C0D6.A00;
                C24750yX.A0D(c0d74);
                c0d74.A00(intent, strA0b, null, "deny");
                A04(action);
            }
            i = -1140512073;
        }
        C0DX.A0D(i, iA01, intent);
    }

    public Object A02(InterfaceC09450Kv interfaceC09450Kv) {
        return interfaceC09450Kv;
    }
}
