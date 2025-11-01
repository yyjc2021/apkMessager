package p000X;

import android.content.Intent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.7UL, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UL {
    public static C5AU A00(Intent intent, EnumC34141dR enumC34141dR, UBW ubw, InterfaceC165347no interfaceC165347no, MigColorScheme migColorScheme, String str, String str2) {
        C5AU c5au = new C5AU();
        c5au.A06 = str2;
        c5au.A05 = str;
        c5au.A04 = migColorScheme;
        c5au.A01 = enumC34141dR;
        c5au.A03 = interfaceC165347no;
        c5au.A02 = ubw;
        c5au.A00 = intent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5au;
    }
}
