package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U2T extends C0RQ implements Function1 {
    public static final U2T A00 = new U2T();

    public U2T() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        S7C s7c = (S7C) obj;
        if (s7c.BcT() && S7C.A0N(s7c, true)) {
            C58734Tbl c58734Tbl = s7c.A0K;
            C58452TGr c58452TGr = c58734Tbl.A0Y;
            if (c58452TGr.A00 > 0) {
                if (c58452TGr.A08 || c58452TGr.A09) {
                    c58734Tbl.A0d(false);
                }
                c58452TGr.A06.A0Z();
            }
            c58734Tbl.A0O();
            AndroidComposeView androidComposeView = (AndroidComposeView) TIq.A00(c58734Tbl);
            C58571TUp c58571TUp = androidComposeView.A0w;
            if (s7c == c58734Tbl.A0a.A09) {
                c58571TUp.A08(c58734Tbl, false);
                c58571TUp.A05(c58734Tbl);
            } else {
                c58571TUp.A06(c58734Tbl);
            }
            if (c58734Tbl.A01 > 0) {
                androidComposeView.A0i.A04.A01.A0E(c58734Tbl);
                c58734Tbl.A0Q = true;
                AndroidComposeView.A0C(null, androidComposeView);
            }
        }
        return C0Es.A00;
    }
}
