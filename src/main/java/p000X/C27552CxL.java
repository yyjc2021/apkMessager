package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CxL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27552CxL {
    public long A02;
    public View.OnClickListener A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public String A06;
    public String A07 = "";
    public int A01 = 1;
    public boolean A08 = true;
    public int A00 = 2;

    public final C1086058h A00() {
        int i = this.A01;
        int i2 = this.A00;
        long j = this.A02;
        String str = this.A07;
        boolean z = this.A08;
        CharSequence charSequence = this.A05;
        String str2 = this.A06;
        View.OnClickListener onClickListener = this.A03;
        MigColorScheme migColorScheme = this.A04;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0O();
        }
        C1086058h c1086058h = new C1086058h();
        c1086058h.A02 = j;
        c1086058h.A07 = str;
        c1086058h.A01 = i;
        c1086058h.A08 = z;
        c1086058h.A05 = charSequence;
        c1086058h.A00 = i2;
        c1086058h.A06 = str2;
        c1086058h.A03 = onClickListener;
        c1086058h.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1086058h;
    }
}
