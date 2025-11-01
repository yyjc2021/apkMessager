package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DBB {
    public InterfaceC44603KzN A00;
    public final C41681s6 A01;
    public final MigColorScheme A02;
    public final ImmutableList.Builder A03 = AbstractC93734aB.A0x();
    public final /* synthetic */ C27464CvY A04;

    public DBB(C41681s6 c41681s6, C27464CvY c27464CvY, MigColorScheme migColorScheme) {
        this.A04 = c27464CvY;
        this.A01 = c41681s6;
        this.A02 = migColorScheme;
    }

    public static C26T A00(C41681s6 c41681s6, C2H4 c2h4, C29X c29x, DBB dbb) {
        c2h4.A00(dbb.A0A());
        return C2H5.A0F(c41681s6, c2h4, c29x);
    }

    public static final InterfaceC163557ke A01(C27312CsS c27312CsS, DBB dbb, UBW ubw, String str) {
        CJ8 cj8 = CJ8.REGULAR;
        Integer num = C0RG.A00;
        MigColorScheme migColorScheme = dbb.A02;
        boolean z = c27312CsS.A03;
        boolean z2 = c27312CsS.A04;
        C109765Ct c109765Ct = new C109765Ct(z);
        c109765Ct.A00 = migColorScheme;
        c109765Ct.A02 = z;
        c109765Ct.A03 = z2;
        c109765Ct.A01 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CharSequence charSequence = c27312CsS.A01;
        C24750yX.A0G(charSequence, 0);
        CharSequence charSequence2 = c27312CsS.A00;
        C24750yX.A0G(charSequence2, 0);
        return dbb.A09(new C27378Ctr(c109765Ct, null, ubw, null, cj8, charSequence, charSequence2, num, "android.widget.RadioButton", str, 0L, z2, true, c27312CsS.A03));
    }

    public static void A02(E7D e7d, DBB dbb, UBW ubw, CharSequence charSequence, CharSequence charSequence2, long j, boolean z, boolean z2) {
        A08(dbb, dbb.A09(new C27378Ctr(e7d, null, ubw, D12.A01(dbb.A02, "setting_component_key", "", z2, z), CJ8.REGULAR, charSequence2, charSequence, C0RG.A00, "android.widget.Switch", null, j, z, true, z2)));
    }

    public static void A03(E7D e7d, DBB dbb, UBW ubw, CharSequence charSequence, CharSequence charSequence2, long j, boolean z, boolean z2) {
        A08(dbb, dbb.A09(new C27378Ctr(e7d, null, ubw, D12.A01(dbb.A02, "setting_component_key", "", z2, z), CJ8.REGULAR, charSequence2, charSequence, C0RG.A00, "android.widget.Switch", null, j, z, true, z2)));
    }

    public static void A04(C27808D5i c27808D5i, DBB dbb) {
        dbb.A0E(c27808D5i.A01());
    }

    public static void A05(E89 e89, DBB dbb, ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        int i = 1;
        while (c4ggA0e.hasNext()) {
            C27312CsS c27312CsS = (C27312CsS) c4ggA0e.next();
            Context context = dbb.A01.A0C;
            AbstractC165637oT.A12(context);
            C24750yX.A0F(c27312CsS);
            int i2 = i + 1;
            builder.add((Object) A01(c27312CsS, dbb, new DRR(c27312CsS, e89, 30), AbstractC114355Yz.A00(context, i, immutableList.size())));
            i = i2;
        }
        dbb.A03.addAll(C1C4.A01(builder));
    }

    public static void A06(DBB dbb, UBW ubw, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        A02(null, dbb, ubw, charSequence, charSequence2, 0L, true, z);
    }

    public static void A07(DBB dbb, MigColorScheme migColorScheme, CharSequence charSequence, int i, int i2) {
        dbb.A03.add((Object) D9Y.A01(migColorScheme, charSequence, i, i2, i));
    }

    public static void A08(DBB dbb, Object obj) {
        dbb.A03.add(obj);
    }

    public final InterfaceC163557ke A09(C27378Ctr c27378Ctr) {
        UBW ubw;
        C24750yX.A0G(c27378Ctr, 0);
        CJ8 cj8 = c27378Ctr.A05;
        LinkedList linkedList = new LinkedList();
        LightColorScheme.A00();
        long j = c27378Ctr.A00;
        MigColorScheme migColorScheme = this.A02;
        Integer num = c27378Ctr.A08;
        E7D e7d = c27378Ctr.A01;
        CharSequence charSequence = c27378Ctr.A06;
        C109875De c109875DeA00 = AbstractC22743Aqr.A00(charSequence);
        boolean z = c27378Ctr.A0D;
        if (z && (ubw = c27378Ctr.A03) != null) {
            String str = c27378Ctr.A09;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            boolean z2 = c27378Ctr.A0B;
            boolean z3 = c27378Ctr.A0C;
            StringBuilder sb = new StringBuilder(c27378Ctr.A07);
            sb.append(charSequence);
            linkedList.add(C5Z0.A00(ubw, null, migColorScheme, sb.toString(), c27378Ctr.A0A, str, z2, z3));
        }
        C5DG c5dgA00 = AbstractC113435Tt.A00(c27378Ctr.A07);
        C5DG c5dg = c5dgA00 != null ? c5dgA00 : null;
        InterfaceC165347no interfaceC165347no = c27378Ctr.A04;
        InterfaceC163557ke interfaceC163557keA00 = AnonymousClass575.A00(new C1086658n(c5dg, c109875DeA00, e7d, interfaceC165347no != null ? interfaceC165347no : null, cj8, migColorScheme, null, num, j, z), linkedList);
        C24750yX.A0C(interfaceC163557keA00);
        return interfaceC163557keA00;
    }

    public final C22945AuI A0A() {
        C22957AuU c22957AuUA05 = C22945AuI.A05(this.A01);
        c22957AuUA05.A01.A02 = this.A00;
        c22957AuUA05.A2O(this.A03.build());
        c22957AuUA05.A0K();
        return C22957AuU.A06(c22957AuUA05);
    }

    public final void A0B() {
        A08(this, C1087458v.A05.A00(this.A02));
    }

    public final void A0C(int i) {
        A0L(this.A01.A0P(i));
    }

    public final void A0D(int i) {
        String strA0P = this.A01.A0P(i);
        EMK emk = (EMK) C273418w.A0D(this.A04.A00);
        emk.A04 = this.A02;
        emk.A07 = strA0P;
        emk.A00 = 1;
        A08(this, emk.A01());
    }

    public final void A0E(C26116CSn c26116CSn) {
        ImmutableList immutableList = c26116CSn.A01;
        E89 e89 = c26116CSn.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        int i = 1;
        while (c4ggA0e.hasNext()) {
            C27312CsS c27312CsS = (C27312CsS) c4ggA0e.next();
            Context context = this.A01.A0C;
            AbstractC165637oT.A12(context);
            C24750yX.A0F(c27312CsS);
            int i2 = i + 1;
            builder.add((Object) A01(c27312CsS, this, new DRR(c27312CsS, e89, 30), AbstractC114355Yz.A00(context, i, immutableList.size())));
            i = i2;
        }
        this.A03.addAll(C1C4.A01(builder));
    }

    public final void A0F(C27378Ctr c27378Ctr) {
        C24750yX.A0G(c27378Ctr, 0);
        A08(this, A09(c27378Ctr));
    }

    public final void A0G(UBW ubw, CharSequence charSequence) {
        C24750yX.A0I(charSequence, ubw);
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        c27858DAoA00.A06 = charSequence;
        c27858DAoA00.A07(ubw, "android.widget.Button");
        C27858DAo.A01(this, c27858DAoA00);
    }

    public final void A0H(UBW ubw, CharSequence charSequence, CharSequence charSequence2) {
        AbstractC93764aE.A13(charSequence, charSequence2, ubw);
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        c27858DAoA00.A06 = charSequence;
        c27858DAoA00.A05 = charSequence2;
        c27858DAoA00.A07(ubw, "android.widget.Button");
        C27858DAo.A01(this, c27858DAoA00);
    }

    public final void A0I(UBW ubw, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C24750yX.A0I(charSequence, charSequence2);
        C24750yX.A0G(ubw, 3);
        A06(this, ubw, charSequence2, charSequence, z);
    }

    public final void A0J(UBW ubw, CharSequence charSequence, boolean z) {
        AbstractC93754aD.A1K(charSequence, ubw);
        A06(this, ubw, "", charSequence, z);
    }

    public final void A0K(ImmutableList immutableList) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            if (next == null) {
                throw AnonymousClass001.A0O();
            }
            A08(this, next);
        }
    }

    public final void A0L(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        A08(this, D9Y.A01(this.A02, charSequence, i2, i, AbstractC22353AkE.A00()));
    }

    public final void A0M(String str) {
        C24750yX.A0G(str, 0);
        EMK emk = (EMK) C273418w.A0D(this.A04.A00);
        emk.A04 = this.A02;
        emk.A07 = str;
        emk.A00 = 1;
        A08(this, emk.A01());
    }
}
