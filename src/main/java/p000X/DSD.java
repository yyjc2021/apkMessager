package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DSD implements S2B {

    /* renamed from: $t */
    public final int f1306$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public DSD(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f1306$t = i;
        this.A04 = obj6;
        this.A05 = obj3;
        this.A02 = obj;
        this.A03 = obj2;
        this.A01 = obj4;
        this.A00 = obj5;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C181488gO c181488gO;
        C0X0 c0x0;
        Context contextA03;
        InterfaceC141096ir interfaceC141096ir;
        boolean z;
        switch (this.f1306$t) {
            case 0:
                C2J8 c2j8A00 = C8V0.A00((C8V0) this.A05);
                c181488gO = (C181488gO) this.A04;
                ThreadKey threadKey = c181488gO.A03.A0V;
                C2J8.A0K(C2J9.A00(threadKey), c2j8A00, AbstractC165647oU.A0W(threadKey), C18M.A00(389));
                c0x0 = (C0X0) this.A03;
                contextA03 = AbstractC22354AkF.A03(this.A00);
                interfaceC141096ir = (InterfaceC141096ir) this.A01;
                z = false;
                break;
            case 1:
                C2J8 c2j8A002 = C8V0.A00((C8V0) this.A05);
                c181488gO = (C181488gO) this.A04;
                ThreadKey threadKey2 = c181488gO.A03.A0V;
                C2J8.A0K(C2J9.A00(threadKey2), c2j8A002, AbstractC165647oU.A0W(threadKey2), C18M.A00(404));
                c0x0 = (C0X0) this.A03;
                contextA03 = AbstractC22354AkF.A03(this.A00);
                interfaceC141096ir = (InterfaceC141096ir) this.A01;
                z = true;
                break;
            default:
                C24750yX.A0G(view, 0);
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(((C41611JkR) this.A04).A02);
                c141626jvA00.A04(EnumC40018Iyh.A09, "8");
                c141626jvA00.A04(EnumC40018Iyh.A05, "deterministic_entrypoint");
                c141626jvA00.A03();
                ThreadKey threadKey3 = (ThreadKey) this.A05;
                String strA0n = AbstractC93744aC.A0n(threadKey3);
                String str = ThreadKey.A0q(threadKey3) ? "ONE_TO_ONE" : "GROUP";
                FragmentActivity fragmentActivity = (FragmentActivity) this.A02;
                C0X0 c0x0BH4 = fragmentActivity.BH4();
                if (c0x0BH4 != null) {
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A03;
                    if (!C18N.A1X(C1CO.A08(), 36323766786675342L) || !str.equals("GROUP")) {
                        ((C166767qn) AbstractC29061Hl.A06(anonymousClass473, 68006)).A02(fragmentActivity, c0x0BH4, C2ON.A0t, EnumC25928CKa.A0K, threadKey3, EnumC170477xf.A08, new C43402Keo(fragmentActivity, anonymousClass473, view, this.A01, threadKey3, this.A00, strA0n, str, 0), C29327Dqq.A00, false);
                        return;
                    }
                    InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0D(fragmentActivity, c0x0BH4, null, EnumC25905CJd.A02, Long.valueOf(interfaceC17960lNA0P.now()), EnumC28021Bz.A1a.toString(), C18O.A0g(threadKey3), true);
                        return;
                    }
                    return;
                }
                return;
        }
        C8V0.A01(contextA03, c0x0, interfaceC141096ir, c181488gO, z);
    }
}
