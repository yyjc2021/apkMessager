package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class LEM {
    public final C273418w A01 = C273518x.A00(65648);
    public final C273418w A00 = ECF.A0a();
    public final C273418w A03 = AbstractC165607oQ.A0K();
    public final C273418w A02 = AbstractC165607oQ.A0L();

    @NeverInline
    public static final void A00(Context context, FbUserSession fbUserSession, MYP myp, LEM lem, LEO leo, Map map) {
        AbstractC22360AkL.A1N(context, map);
        ExecutorService executorServiceA18 = ECH.A18(lem.A00);
        executorServiceA18.execute(new OG6(context, fbUserSession, myp, lem, leo, null, null, null, map, executorServiceA18));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, FbUserSession fbUserSession, LEM lem, LEO leo, SettableFuture settableFuture, Integer num, Integer num2, ExecutorService executorService) throws JSONException {
        String strA01;
        C84793wt c84793wtA0e;
        LF8 lf8;
        LEQ leq;
        HXU.A00(context);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36323848387318529L);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(8);
        String str = leo.A01;
        c58472jeA0H.A0A("app_id", str);
        c58472jeA0H.A0A("bloks_versioning_id", "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093");
        int i = leo.f2695$t;
        boolean z = leo.A02;
        if (i != 0) {
            Object objPut = leo.A00;
            if (!z) {
                objPut = AnonymousClass001.A15().put("params", AnonymousClass001.A15().put("server_params", objPut));
                C24750yX.A0C(objPut);
            }
            strA01 = objPut.toString();
        } else {
            Map mapA01 = (Map) leo.A00;
            if (!z) {
                mapA01 = C3K5.A01(mapA01);
            }
            if (zA1X) {
                strA01 = LF6.A00(mapA01);
                c58472jeA0H.A0A("params", strA01);
                C64352vo c64352voA00 = C64352vo.A00(4);
                c64352voA00.A02(c58472jeA0H, "params");
                c64352voA00.A02(AbstractC84903x6.A00(), "nt_context");
                c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
                c84793wtA0e.A0F(false);
                c84793wtA0e.A0A = AbstractC10760Rg.A0b(c84793wtA0e.A0A, str, '-');
                if (num2 != null) {
                    c84793wtA0e.A0A(num2.intValue());
                }
                lf8 = new LF8(2, settableFuture, num, lem);
                leq = new LEQ(1, lem, settableFuture, num);
                if (num != null) {
                    C273418w.A0C(lem.A02).markerPoint(num.intValue(), "bloks_network_request_start");
                }
                if (((AnonymousClass497) C273418w.A0D(lem.A01)).BRa() || ((FbUserSessionImpl) fbUserSession).A04) {
                    C65602y5.A01(C1O9.A01(context), leq, lf8, c84793wtA0e, executorService);
                } else {
                    ((C1OB) C1C7.A05(fbUserSession, 16586)).ASc(leq, lf8, c84793wtA0e, executorService);
                    return;
                }
            }
            strA01 = LDT.A01(mapA01);
        }
        C24750yX.A0C(strA01);
        c58472jeA0H.A0A("params", strA01);
        C64352vo c64352voA002 = C64352vo.A00(4);
        c64352voA002.A02(c58472jeA0H, "params");
        c64352voA002.A02(AbstractC84903x6.A00(), "nt_context");
        c84793wtA0e = AbstractC36438HSt.A0e(c64352voA002);
        c84793wtA0e.A0F(false);
        c84793wtA0e.A0A = AbstractC10760Rg.A0b(c84793wtA0e.A0A, str, '-');
        if (num2 != null) {
        }
        lf8 = new LF8(2, settableFuture, num, lem);
        leq = new LEQ(1, lem, settableFuture, num);
        if (num != null) {
        }
        if (((AnonymousClass497) C273418w.A0D(lem.A01)).BRa()) {
        }
        C65602y5.A01(C1O9.A01(context), leq, lf8, c84793wtA0e, executorService);
    }

    @NeverInline
    public final void A02(Context context, FbUserSession fbUserSession, InterfaceC50507OVy interfaceC50507OVy, LEO leo) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0E(this.A00).execute(new LEN(context, fbUserSession, interfaceC50507OVy, this, leo));
    }
}
