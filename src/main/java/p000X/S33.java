package p000X;

import android.content.Context;
import android.preference.Preference;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S33 extends Preference {
    public InterfaceC76673fl A00;
    public ZeroNativeRequestInterceptor A01;
    public C61452qX A02;

    public static final S33 A00(C45U c45u) {
        S33 s33 = new S33((Context) AbstractC272018e.A06(66026));
        s33.A00 = c45u.BBz();
        C61452qX c61452qX = (C61452qX) C272118f.A01(68605);
        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) C272118f.A01(16858);
        s33.A02 = c61452qX;
        s33.A01 = zeroNativeRequestInterceptor;
        s33.setOnPreferenceClickListener(new TXh(s33, 4));
        s33.setTitle(2132030919);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s33;
    }
}
