package p000X;

import android.content.Context;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JrF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41894JrF {
    public final C273418w A01 = C273518x.A00(131089);
    public final C273418w A00 = C273318u.A00(83317);

    @NeverInline
    public static final C4A5 A00(C41894JrF c41894JrF) {
        return (C4A5) C273418w.A0D(c41894JrF.A01);
    }

    public static final boolean A01(C41894JrF c41894JrF) {
        Object objA08;
        long j;
        C1BN.A0A();
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36312123127435710L)) {
            objA08 = A00(c41894JrF);
            j = 72339240819687900L;
        } else {
            objA08 = C1CO.A08();
            j = 36312123128615362L;
        }
        return C18N.A1X(objA08, j);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final EnumC39819IvQ A02(boolean z) {
        String strA0v = C18N.A0v(A00(this), z ? 72902190768586797L : 72902190768652334L);
        switch (strA0v.hashCode()) {
            case 461675386:
                if (strA0v.equals("travel_distance")) {
                    return EnumC39819IvQ.A04;
                }
                break;
            case 1414813204:
                if (strA0v.equals("travel_or_velocity")) {
                    return EnumC39819IvQ.A05;
                }
                break;
            case 1499847498:
                if (strA0v.equals("travel_and_velocity")) {
                    return EnumC39819IvQ.A03;
                }
                break;
            case 2134260957:
                if (strA0v.equals("velocity")) {
                    return EnumC39819IvQ.A06;
                }
                break;
        }
        return EnumC39819IvQ.A02;
    }

    public final boolean A03(Context context) {
        C24750yX.A0G(context, 0);
        if (AbstractC879047q.A00(context)) {
            return false;
        }
        if (context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006)) {
            return C18N.A1X(A00(this), 72339240819818973L);
        }
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36310774506849648L)) {
            return true;
        }
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36312123127435710L);
    }
}
