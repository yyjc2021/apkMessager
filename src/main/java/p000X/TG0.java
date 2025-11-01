package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TG0 {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public static TG0 A00(JSONObjectImpl jSONObjectImpl) {
        String strA04;
        try {
            strA04 = jSONObjectImpl.A04("logo_url");
        } catch (IOException unused) {
            strA04 = "";
        }
        String strA042 = jSONObjectImpl.A04("key");
        String strA043 = jSONObjectImpl.A04("text");
        String strA044 = jSONObjectImpl.A04("subtext");
        String strA045 = jSONObjectImpl.A04("type");
        long jLongValue = jSONObjectImpl.A03("cooldown_in_sec").longValue();
        TG0 tg0 = new TG0();
        tg0.A05 = strA043;
        tg0.A04 = strA044;
        tg0.A01 = strA045;
        tg0.A02 = strA042;
        tg0.A00 = jLongValue;
        tg0.A03 = strA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tg0;
    }

    public JSONObjectImpl A01() {
        C3Jz c3Jz = new C3Jz();
        c3Jz.A05("key", this.A02);
        c3Jz.A05("text", this.A05);
        c3Jz.A05("subtext", this.A04);
        c3Jz.A05("type", this.A01);
        c3Jz.A03(Long.valueOf(this.A00), "cooldown_in_sec");
        String str = this.A03;
        if (str != null) {
            c3Jz.A05("logo_url", str);
        }
        return c3Jz.A00();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof TG0) {
                    TG0 tg0 = (TG0) obj;
                    if (!this.A05.equals(tg0.A05) || !this.A04.equals(tg0.A04) || !this.A01.equals(tg0.A01) || !this.A02.equals(tg0.A02) || !this.A03.equals(tg0.A03) || this.A00 != tg0.A00) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
