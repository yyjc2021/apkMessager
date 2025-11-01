package p000X;

import com.google.common.collect.ImmutableList;
import org.apache.http.HttpException;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34915GhU implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "TakeScreenshotMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        FW3 fw3 = (FW3) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new BasicNameValuePair("session_id", fw3 != null ? fw3.A01 : null));
        builder.add((Object) new BasicNameValuePair("app_id", fw3 != null ? fw3.A00 : null));
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "take-screenshot-in-game");
        c864640t.A0F = "me/take_game_screenshot";
        c864640t.A06 = C0RG.A01;
        c864640t.A0J = builder.build();
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws HttpException {
        if (c867842a != null) {
            c867842a.A03();
            if (c867842a.A00 == 200) {
                return c867842a.A01();
            }
        }
        throw new HttpException(AbstractC10760Rg.A0Z("Take screenshot failed: ", AbstractC93754aD.A0s(c867842a)));
    }
}
