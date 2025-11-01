package p000X;

import android.view.View;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DRJ implements UBW {

    /* renamed from: $t */
    public final int f1286$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public DRJ(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1286$t = i2;
        this.A04 = obj3;
        this.A01 = obj2;
        this.A03 = obj4;
        this.A00 = i;
        this.A02 = obj;
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        if (this.f1286$t == 0) {
            C30246EEu c30246EEu = (C30246EEu) this.A02;
            if (c30246EEu != null) {
                C35341GqN c35341GqN = (C35341GqN) this.A04;
                HRI hri = c35341GqN.A02;
                InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A01;
                FN5 fn5 = c35341GqN.A01;
                int i = this.A00;
                int i2 = ((C33759FvD) this.A03).A00;
                if (i2 == -1) {
                    throw AnonymousClass001.A0P(ECE.A00(570));
                }
                hri.CSJ(fn5, interfaceC36423HSd, c30246EEu, i, i, i, -1, i2);
                return;
            }
            return;
        }
        C25072Bq1 c25072Bq1 = (C25072Bq1) this.A04;
        Function1 function1 = c25072Bq1.A06;
        User user = ((LightweightInteractions) this.A01).A00;
        function1.invoke(user);
        Note note = c25072Bq1.A03;
        if (note != null) {
            CXy cXy = (CXy) AbstractC165617oR.A0o(this.A02);
            BS3 bs3 = c25072Bq1.A04;
            EnumC131656Hr enumC131656Hr = bs3.A02;
            EnumC56827SXp enumC56827SXp = bs3.A03;
            boolean z = bs3.A0A;
            long j = note.A05;
            long jA0B = AbstractC22358AkJ.A0B(user);
            long j2 = note.A07;
            EnumC51172Oe enumC51172OeBJY = ((C4Lg) this.A03).BJY();
            C24750yX.A0C(enumC51172OeBJY);
            cXy.A01(enumC131656Hr, enumC56827SXp, C25072Bq1.A05(enumC51172OeBJY), this.A00, j, jA0B, j2, z, bs3.A09);
        }
    }
}
