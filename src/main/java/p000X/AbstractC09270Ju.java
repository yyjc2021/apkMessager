package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Map;

/* renamed from: X.0Ju */
/* loaded from: classes.dex */
public abstract class AbstractC09270Ju extends BroadcastReceiver implements C0NL {
    public C0V8 A00;

    public abstract Object A03(String str);

    public boolean A04() {
        return true;
    }

    public static final String A00(Context context) {
        String packageName = context.getPackageName();
        Map map = C08O.A03;
        String strA0b = AbstractC10760Rg.A0b(packageName, AbstractC069208n.A01(AbstractC09270Ju.class), '/');
        C24750yX.A0C(strA0b);
        return strA0b;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0051  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(-1791394330);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        String action = intent.getAction();
        boolean z = false;
        if (A04()) {
            if (action != null) {
            }
            C0D7 c0d7 = C0D6.A00;
            C24750yX.A0D(c0d7);
            String strA00 = A00(context);
            if (z) {
                c0d7.A00(intent, strA00, null, "allow");
                C0DX.A0D(1434617652, iA01, intent);
                return;
            } else {
                c0d7.A00(intent, strA00, null, "deny");
                SecurityException securityException = new SecurityException("The received intent failed one or more security checks, so no further action is allowed.");
                C0DX.A0D(2092530903, iA01, intent);
                throw securityException;
            }
        }
        if (action == null) {
            C0V8 c0v8 = this.A00;
            if (c0v8 != null && c0v8.A0A(this, context, intent) != null) {
                z = true;
            }
        }
        C0D7 c0d72 = C0D6.A00;
        C24750yX.A0D(c0d72);
        String strA002 = A00(context);
        if (z) {
        }
        if (C07950Cz.A03().A04(context, intent, A03(action))) {
        }
        C0D7 c0d722 = C0D6.A00;
        C24750yX.A0D(c0d722);
        String strA0022 = A00(context);
        if (z) {
        }
    }
}
