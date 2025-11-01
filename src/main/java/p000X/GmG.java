package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class GmG implements HPB {
    public final /* synthetic */ F4I A00;
    public final /* synthetic */ Integer A01;

    public GmG(F4I f4i, Integer num) {
        this.A00 = f4i;
        this.A01 = num;
    }

    @Override // p000X.HPB
    public void Bpv() {
        F4I f4i = this.A00;
        C32996Fgv c32996FgvA01 = F4I.A01(f4i);
        if (c32996FgvA01 == null) {
            throw AnonymousClass001.A0O();
        }
        if (f4i.A02 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ECH.A1T(ECH.A0e(c32996FgvA01.A09), 2132027121);
    }

    @Override // p000X.HPB
    public void Bpw(EnumC32498FMq enumC32498FMq) {
        int iOrdinal;
        F4I f4i = this.A00;
        if (f4i.isAdded()) {
            f4i.A01 = enumC32498FMq;
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(f4i.A0U);
            f4i.A0C = GGC.A00(enumC32498FMq, f4i.A07);
            String str = f4i.A04;
            if (str != null && str.length() != 0) {
                c0m4A0I.get();
                if (enumC32498FMq != null && ((iOrdinal = enumC32498FMq.ordinal()) == 6 || iOrdinal == 7 || iOrdinal == 8 || iOrdinal == 9)) {
                    C44827L7j c44827L7j = f4i.A0H;
                    Context contextRequireContext = f4i.requireContext();
                    C0X0 c0x0 = f4i.mFragmentManager;
                    C24750yX.A0C(c0x0);
                    N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.well_being.youth.messenger_nido.in_app_settings");
                    n3iA0D.A02("access_type", String.valueOf(enumC32498FMq));
                    Locale locale = Locale.ROOT;
                    n3iA0D.A02("usf_node_id", AbstractC93734aB.A1B(locale, "STORY_PRIVACY"));
                    String str2 = f4i.A04;
                    n3iA0D.A02("audience_mode", str2 != null ? AbstractC93734aB.A1B(locale, str2) : null);
                    c44827L7j.A0A(contextRequireContext, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), f4i.A0X, n3iA0D.A00(), 50, 80);
                }
            }
            Integer numA00 = ((C34640Gcq) C273418w.A0D(f4i.A0L)).A00();
            f4i.A04 = numA00 != null ? AbstractC28071Cf.A01(numA00) : null;
            f4i.A1f();
            f4i.A1d();
            C32996Fgv c32996FgvA01 = F4I.A01(f4i);
            if (c32996FgvA01 == null) {
                throw AnonymousClass001.A0O();
            }
            FbUserSession fbUserSession = f4i.A02;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c32996FgvA01.A00(f4i.getContext(), fbUserSession, new C35189Gma(f4i), this.A01);
        }
    }
}
