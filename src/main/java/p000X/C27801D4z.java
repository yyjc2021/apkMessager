package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Locale;

/* renamed from: X.D4z */
/* loaded from: classes6.dex */
public final class C27801D4z {
    public static final List A03;
    public final C273418w A02 = C273518x.A00(100825);
    public final C273418w A00 = C273518x.A00(83120);
    public final C273418w A01 = AbstractC93734aB.A0X();

    static {
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) "pages_messaging_android", (Object) "PagesComms", (Object) "OneClick");
        C24750yX.A0C(immutableListM413of);
        A03 = immutableListM413of;
    }

    public final void A00(long j, int i, boolean z, String str) {
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        if (str.length() != 0) {
            c2l6.A0r("message", str);
        }
        if (i >= 0) {
            c2l6.A0n("position", i);
        }
        if (z) {
            c2l6.A0s("icebreaker_from_api", z);
        }
        C34375GKo c34375GKo = (C34375GKo) C273418w.A0D(this.A02);
        Integer num = C0RG.A01;
        Pi8 pi8 = Pi8.A03;
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        c34375GKo.A01(pi8, c2l6, num, AbstractC93734aB.A1B(locale, "ANDROID_WELCOME_PAGE"), A03, j);
        C273418w.A0G(((C27038Cnp) C273418w.A0D(this.A00)).A00);
    }

    public final void A01(String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "ls_business_icebreaker_tapped_ib_sheet");
        if (c62112rgA0A.isSampled()) {
            AbstractC22363AkO.A1C(new C23252Azk(), c62112rgA0A, str);
            C23253Azl c23253Azl = new C23253Azl();
            c23253Azl.A07("id", str3);
            c23253Azl.A07("name", str2);
            AbstractC165607oQ.A1I(c23253Azl, "type", 64);
            c62112rgA0A.A7h(c23253Azl, "quick_reply");
            c62112rgA0A.Beo();
        }
    }
}
