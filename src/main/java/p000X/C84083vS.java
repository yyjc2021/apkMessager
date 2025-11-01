package p000X;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3vS */
/* loaded from: classes3.dex */
public final class C84083vS {
    public final /* synthetic */ C4Di A00;
    public final /* synthetic */ C1ZS A01;

    public C84083vS(C4Di c4Di, C1ZS c1zs) {
        this.A01 = c1zs;
        this.A00 = c4Di;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Bundle bundle, Integer num) {
        EnumC34711eb enumC34711eb;
        if (C0RG.A0u.equals(num)) {
            this.A00.Cg2(this.A01.A0U());
            return;
        }
        boolean zEquals = C0RG.A1O.equals(num);
        C34011dC c34011dCA01 = C1ZS.A01(this.A01);
        if (!zEquals) {
            EnumC34711eb enumC34711eb2 = EnumC34711eb.A02;
            C24750yX.A0G(num, 0);
            AbstractC81043pZ abstractC81043pZ = AbstractC81043pZ.$redex_init_class;
            switch (num.intValue()) {
                case 3:
                    enumC34711eb = EnumC34711eb.A0C;
                    break;
                case 4:
                    enumC34711eb = EnumC34711eb.A09;
                    break;
                case 5:
                case 9:
                case 10:
                    enumC34711eb = EnumC34711eb.A08;
                    break;
                case 6:
                case 7:
                case 8:
                case 11:
                case 12:
                case 14:
                default:
                    enumC34711eb = EnumC34711eb.A0A;
                    break;
                case 13:
                    enumC34711eb = EnumC34711eb.A04;
                    break;
                case 15:
                    enumC34711eb = EnumC34711eb.A02;
                    break;
                case 16:
                    enumC34711eb = EnumC34711eb.A0G;
                    break;
                case 17:
                    enumC34711eb = EnumC34711eb.A03;
                    break;
                case 18:
                    enumC34711eb = EnumC34711eb.A0D;
                    break;
            }
        }
        c34011dCA01.A0C(bundle, enumC34711eb);
    }

    public void A01(BRJ brj) {
        C1ZS.A01(this.A01).A0E(brj, EnumC680738j.DEEPLINK);
    }

    @NeverInline
    public void A02(String str) {
        C1ZS c1zs = this.A01;
        FbFragmentActivity fbFragmentActivityA0U = c1zs.A0U();
        ((C93834aM) AbstractC272018e.A07(fbFragmentActivityA0U, 67082)).A01(null, c1zs.A00, (MigColorScheme) AbstractC272018e.A07(fbFragmentActivityA0U, 66203), null, str, str, -1);
    }
}
