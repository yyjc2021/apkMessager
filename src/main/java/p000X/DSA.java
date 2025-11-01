package p000X;

import android.view.View;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DSA implements S2B {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ LightweightInteractions A02;
    public final /* synthetic */ C25072Bq1 A03;
    public final /* synthetic */ InterfaceC78183kB A04;

    public DSA(C273418w c273418w, LightweightInteractions lightweightInteractions, C25072Bq1 c25072Bq1, InterfaceC78183kB interfaceC78183kB, int i) {
        this.A03 = c25072Bq1;
        this.A02 = lightweightInteractions;
        this.A04 = interfaceC78183kB;
        this.A00 = i;
        this.A01 = c273418w;
    }

    @Override // p000X.S2B
    public void onClick(View view) {
        C25072Bq1 c25072Bq1 = this.A03;
        Function1 function1 = c25072Bq1.A07;
        User user = this.A02.A00;
        function1.invoke(user);
        Note note = c25072Bq1.A03;
        if (note != null) {
            CXy cXy = (CXy) C273418w.A0D(this.A01);
            BS3 bs3 = c25072Bq1.A04;
            EnumC131656Hr enumC131656Hr = bs3.A02;
            EnumC56827SXp enumC56827SXp = bs3.A03;
            boolean z = bs3.A0A;
            long j = note.A05;
            long jA0B = AbstractC22358AkJ.A0B(user);
            long j2 = note.A07;
            EnumC51172Oe enumC51172OeBJY = this.A04.BJY();
            C24750yX.A0C(enumC51172OeBJY);
            cXy.A00(enumC131656Hr, enumC56827SXp, C25072Bq1.A05(enumC51172OeBJY), this.A00, j, jA0B, j2, z, bs3.A09);
        }
    }
}
