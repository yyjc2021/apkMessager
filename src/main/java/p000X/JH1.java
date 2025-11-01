package p000X;

import android.content.Context;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JH1 {
    public static final C39654Isi A00(Context context, AnonymousClass473 anonymousClass473, ImagineMEmuParams imagineMEmuParams, Function0 function0, Function1 function1) {
        C24750yX.A0G(function0, 4);
        C24750yX.A0G(anonymousClass473, 0);
        C39654Isi c39654Isi = new C39654Isi(context, anonymousClass473);
        c39654Isi.A03 = imagineMEmuParams;
        c39654Isi.A08 = function1;
        c39654Isi.A07 = function0;
        c39654Isi.A05 = AnonymousClass016.A00(C0RG.A0C, C43752Kka.A00(anonymousClass473, c39654Isi, 11));
        c39654Isi.A00 = imagineMEmuParams.A0D ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
        c39654Isi.A0D = AbstractC33121bL.A0P();
        c39654Isi.A01 = AbstractC33121bL.A05("IMPLEMENTATION").A00;
        c39654Isi.A04 = AbstractC33121bL.A05("IMPLEMENTATION").A02;
        c39654Isi.A06 = AbstractC22352AkD.A0C(C43746KkU.A00(c39654Isi, 9), C43752Kka.A00(anonymousClass473, c39654Isi, 12), new C43227KbE(0), AbstractC93734aB.A1G(C39562Ir3.class));
        C41916Jrg c41916Jrg = (C41916Jrg) c39654Isi.A05.getValue();
        C43989Kok c43989KokA01 = C43989Kok.A01(c39654Isi, 19);
        C24750yX.A0G(c41916Jrg, 2);
        C40202J4q c40202J4q = new C40202J4q();
        c40202J4q.A00 = context;
        c40202J4q.A01 = c41916Jrg;
        c40202J4q.A02 = c43989KokA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39654Isi.A02 = c40202J4q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39654Isi;
    }
}
