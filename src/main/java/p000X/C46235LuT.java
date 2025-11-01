package p000X;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.inject.FbInjector;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.LuT */
/* loaded from: classes9.dex */
public final class C46235LuT extends MZ3 {
    public List A00;

    public C46235LuT() {
        FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) C272118f.A01(16831);
        C0NH c0nhA0O = C18P.A0O();
        C48370N0n c48370N0n = (C48370N0n) C272118f.A01(132609);
        TelephonyManager telephonyManager = (TelephonyManager) AbstractC44811L6q.A0S(131203);
        Context contextA00 = FbInjector.A00();
        C4BJ c4bj = (C4BJ) C272118f.A01(66262);
        this.A06 = C1CO.A08();
        this.A03 = fbDataConnectionManager;
        this.A05 = c48370N0n;
        this.A01 = telephonyManager;
        super.A00 = contextA00;
        this.A04 = c0nhA0O;
        this.A02 = c4bj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = AnonymousClass001.A0t();
    }
}
