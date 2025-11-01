package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.text.BreakIterator;

/* renamed from: X.2Je */
/* loaded from: classes2.dex */
public final class C50242Je {
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public ThreadLocal A00;
    public final C0M4 A01 = new C271818c(65675);
    public final FbSharedPreferences A02;
    public final C50272Jh A03;
    public final C50252Jf A04;
    public final C1D3 A05;

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A05.A06("contact_phone_book_utils/");
        A07 = c28051Cd;
        A06 = (C28051Cd) c28051Cd.A06("phone_book_index_conversion");
    }

    public C50242Je() {
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        C50252Jf c50252Jf = (C50252Jf) C272118f.A01(16771);
        C50272Jh c50272Jh = (C50272Jh) AbstractC272018e.A05(16772);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        this.A05 = c1d3;
        this.A04 = c50252Jf;
        this.A03 = c50272Jh;
        this.A02 = fbSharedPreferences;
        this.A00 = new ThreadLocal() { // from class: X.2Ji
            public C50282Ji() {
            }

            @Override // java.lang.ThreadLocal
            public /* bridge */ /* synthetic */ Object initialValue() {
                return BreakIterator.getCharacterInstance();
            }
        };
    }
}
