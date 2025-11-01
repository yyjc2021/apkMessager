package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.N2n */
/* loaded from: classes9.dex */
public final class C48396N2n {
    public final C273418w A00 = C273518x.A00(65723);

    @NeverInline
    public C48396N2n() {
    }

    public final void A00() {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C45063LNg.A00(ECH.A08(this.A00)), "android_messenger_edit_username_activity_entered");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A03();
        }
    }

    public final void A01(int i) {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C45063LNg.A00(ECH.A08(this.A00)), "android_messenger_edit_username_save_successful");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A07("android_messenger_number_of_availability_checks", i);
            abstractC62122riA0G.A03();
        }
    }

    public final void A02(int i) {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C45063LNg.A00(ECH.A08(this.A00)), "android_messenger_edit_username_activity_exited");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A07("android_messenger_number_of_availability_checks", i);
            abstractC62122riA0G.A03();
        }
    }
}
