package p000X;

import com.facebook.breakpad.BreakpadManager;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C185868oo {
    public static final void A00(Function0 function0) {
        try {
            function0.invoke();
        } catch (RuntimeException e) {
            String str = String.format("exception: %s\ntracking: %s", Arrays.copyOf(new Object[]{e.toString(), AbstractC185858on.A01.toString()}, 2));
            C24750yX.A0C(str);
            BreakpadManager.setCustomData("ConnectivityManagerProxy", str, new Object[0]);
            C18960nH.A0E("ConnectivityManagerProxy", str);
            throw e;
        }
    }
}
