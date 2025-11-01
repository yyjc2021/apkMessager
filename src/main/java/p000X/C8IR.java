package p000X;

import android.content.Context;
import android.text.TextUtils;
import androidx.window.sidecar.SidecarProvider;
import java.math.BigInteger;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.8IR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8IR {
    public static InterfaceC21870Abp A00;
    public static final C0K4 A01;
    public static final /* synthetic */ C8IR A02 = new C8IR();

    static {
        Map map = C08O.A03;
        AbstractC069208n.A01(C8IQ.class);
        A01 = AnonymousClass016.A01(C8IS.A00);
        A00 = C8IT.A00;
    }

    public final C175788Ij A00(Context context) {
        String strGroup;
        C8IZ c8iz = (C8IZ) A01.getValue();
        if (c8iz == null) {
            if (C175718Ia.A03 == null) {
                ReentrantLock reentrantLock = C175718Ia.A02;
                reentrantLock.lock();
                try {
                    if (C175718Ia.A03 == null) {
                        C175738Ic c175738Ic = null;
                        try {
                            String apiVersion = SidecarProvider.getApiVersion();
                            if (!TextUtils.isEmpty(apiVersion) && apiVersion != null && !AbstractC18130li.A0Q(apiVersion)) {
                                Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(apiVersion);
                                if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                                    int i = Integer.parseInt(strGroup);
                                    String strGroup2 = matcher.group(2);
                                    if (strGroup2 != null) {
                                        int i2 = Integer.parseInt(strGroup2);
                                        String strGroup3 = matcher.group(3);
                                        if (strGroup3 != null) {
                                            int i3 = Integer.parseInt(strGroup3);
                                            String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
                                            C24750yX.A0E(strGroup4);
                                            C175728Ib c175728Ib = new C175728Ib(i, i2, i3, strGroup4);
                                            C175728Ib c175728Ib2 = C175728Ib.A05;
                                            C24750yX.A0G(c175728Ib2, 0);
                                            Object value = c175728Ib.A03.getValue();
                                            C24750yX.A0C(value);
                                            Object value2 = c175728Ib2.A03.getValue();
                                            C24750yX.A0C(value2);
                                            if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                                C175738Ic c175738Ic2 = new C175738Ic(context);
                                                if (c175738Ic2.A03()) {
                                                    c175738Ic = c175738Ic2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        C175718Ia.A03 = new C175718Ia(c175738Ic);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            c8iz = C175718Ia.A03;
            if (c8iz == null) {
                C24750yX.A0F(c8iz);
            }
        }
        return new C175788Ij(C40791qO.A00, c8iz);
    }
}
