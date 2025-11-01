package p000X;

import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public class L8G {
    public final LruCache A00 = new LruCache(10);
    public final InterfaceC12750aj A01;
    public final InterfaceC12750aj A02;
    public final InterfaceC12750aj A03;

    public L8G(InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3) {
        this.A03 = interfaceC12750aj;
        this.A01 = interfaceC12750aj2;
        this.A02 = interfaceC12750aj3;
    }

    public static final C1288265b A04(L8G l8g, Object obj) {
        C1288265b c1288265b = (C1288265b) l8g.A03.get();
        c1288265b.A08 = l8g;
        LruCache lruCache = l8g.A00;
        if (obj == null) {
            obj = "NULL";
        }
        lruCache.put(c1288265b, obj);
        return c1288265b;
    }

    private void A05(C3lQ c3lQ, String str) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A02.get(), "android_sound_player_event");
        if (c62112rgA0A.isSampled()) {
            String str2 = c3lQ instanceof M1P ? "Remote sound not available" : c3lQ == AbstractC47515Mjc.A00 ? "Noop sound (likely incorrect setup)" : "Sound not available (unknown reason)";
            c62112rgA0A.A7f("sound_type", str);
            c62112rgA0A.A0K("volume", Float.valueOf(0.0f));
            c62112rgA0A.A0E("was_played");
            c62112rgA0A.A7f("reason_not_played", str2);
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A06(C3lQ c3lQ, String str, float f) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A02.get(), "android_sound_player_event");
        if (c62112rgA0A.isSampled()) {
            if (f == -1.0f && (c3lQ instanceof OX3)) {
                f = ((OX3) c3lQ).BOO();
            }
            c62112rgA0A.A7f("sound_type", str);
            c62112rgA0A.A0K("volume", Float.valueOf(f));
            c62112rgA0A.A0D("was_played");
            c62112rgA0A.Beo();
        }
    }

    public final C1288265b A07(String str, float f) {
        C1288265b c1288265bA04 = A04(this, str);
        c1288265bA04.A02 = false;
        C3lQ c3lQA09 = A09(str);
        if (c3lQA09.A05(c1288265bA04, f, 1)) {
            A06(c3lQA09, str, f);
            return c1288265bA04;
        }
        A05(c3lQA09, str);
        this.A00.remove(c1288265bA04);
        return null;
    }

    public final C1288265b A08(String str, float f, int i) {
        C1288265b c1288265bA04 = A04(this, str);
        c1288265bA04.A02 = false;
        C3lQ c3lQA09 = A09(str);
        if (c3lQA09.A05(c1288265bA04, f, i)) {
            A06(c3lQA09, str, f);
            return c1288265bA04;
        }
        A05(c3lQA09, str);
        this.A00.remove(c1288265bA04);
        return null;
    }

    public final C3lQ A09(String str) {
        return ((C78823lP) this.A01.get()).A00(AbstractC22358AkJ.A0N(C18P.A0H()), str);
    }

    public final void A0A(String str) {
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        C1288265b c1288265bA04 = A04(this, str);
        C3lQ c3lQA00 = ((C78823lP) this.A01.get()).A00(fbUserSessionA06, str);
        if (c3lQA00.A03(fbUserSessionA06, c1288265bA04)) {
            A06(c3lQA00, str, -1.0f);
        } else {
            A05(c3lQA00, str);
            this.A00.remove(c1288265bA04);
        }
    }
}
