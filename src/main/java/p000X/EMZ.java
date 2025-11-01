package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class EMZ implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f1690$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EMZ(int i, Object obj, Object obj2, Object obj3) {
        this.f1690$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f1690$t) {
            case 0:
                C30430EMt c30430EMt = (C30430EMt) this.A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A01;
                C28051Cd c28051Cd = (C28051Cd) this.A02;
                ((C32951Fft) c30430EMt.A00).A0D.setVisibility(8);
                AbstractC22359AkK.A1Q(fbSharedPreferences.edit(), c28051Cd);
                return C0Es.A00;
            case 1:
                ((EMY) this.A00).A00((G65) this.A02, (ImmutableList) this.A01);
                return null;
            default:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                GE9 ge9 = (GE9) this.A01;
                HO5 ho5 = (HO5) this.A02;
                c41681s6.A06(C1GE.A03, C32025Exl.class, "M4ThreadContextBanner", null, -1115756780);
                if (C18N.A1X(ge9.A00, 72343359687829387L) && ho5 != null) {
                    ho5.onClick(null);
                }
                return AnonymousClass001.A0K();
        }
    }
}
