package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.4aM */
/* loaded from: classes4.dex */
public final class C93834aM {
    public final C273418w A00;
    public final C273418w A01;
    public final C1Ae A02;

    public C93834aM(C1Ae c1Ae) {
        this.A02 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 66205);
        this.A00 = C273318u.A03(interfaceC76673fl, 66204);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(View.OnClickListener onClickListener, View view, View view2, MigColorScheme migColorScheme, AbstractC40250J6n abstractC40250J6n, CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z) {
        C273418w c273418w;
        AbstractC93764aE.A13(view, migColorScheme, charSequence);
        if (!z) {
            if (migColorScheme instanceof LightColorScheme) {
                c273418w = this.A00;
                migColorScheme = (MigColorScheme) C273418w.A0D(c273418w);
            } else {
                if (!(migColorScheme instanceof DarkColorScheme)) {
                    if (!(migColorScheme instanceof DelegatingMigColorScheme)) {
                        throw AnonymousClass001.A0L("Unrecognized color scheme");
                    }
                    if (C0BV.A01(((DelegatingMigColorScheme) migColorScheme).BHB())) {
                    }
                    migColorScheme = (MigColorScheme) C273418w.A0D(c273418w);
                }
                c273418w = this.A01;
                migColorScheme = (MigColorScheme) C273418w.A0D(c273418w);
            }
        }
        C39319Imt c39319ImtA00 = C39319Imt.A00(null, view, charSequence, i);
        c39319ImtA00.A0B(migColorScheme.Ab7());
        c39319ImtA00.A0C(migColorScheme.B7S());
        c39319ImtA00.A0A(migColorScheme.AwF());
        c39319ImtA00.A0D(onClickListener, charSequence2);
        if (abstractC40250J6n != null) {
            List listA0t = c39319ImtA00.A0G;
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                c39319ImtA00.A0G = listA0t;
            }
            listA0t.add(abstractC40250J6n);
        }
        c39319ImtA00.A0C.A00 = i2;
        c39319ImtA00.A09(view2);
        c39319ImtA00.A06();
    }

    @NeverInline
    public final void A01(View.OnClickListener onClickListener, View view, MigColorScheme migColorScheme, AbstractC40250J6n abstractC40250J6n, CharSequence charSequence, CharSequence charSequence2, int i) {
        C24750yX.A0G(view, 0);
        C18P.A1I(migColorScheme, charSequence);
        A00(onClickListener, view, null, migColorScheme, abstractC40250J6n, charSequence, charSequence2, i, 0, false);
    }

    public final void A02(View view, View view2, MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        A00(null, view, view2, migColorScheme, null, charSequence, null, i, 0, false);
    }

    public final void A03(View view, MigColorScheme migColorScheme, CharSequence charSequence) {
        A01(null, view, migColorScheme, null, charSequence, null, -1);
    }

    public final void A04(View view, MigColorScheme migColorScheme, CharSequence charSequence) {
        A01(null, view, migColorScheme, null, charSequence, null, 0);
    }
}
