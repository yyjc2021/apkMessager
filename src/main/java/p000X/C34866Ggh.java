package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Ggh */
/* loaded from: classes7.dex */
public final class C34866Ggh implements InterfaceC162207iM {
    public final /* synthetic */ int A00;
    public final /* synthetic */ GDB A01;
    public final /* synthetic */ HPL A02;
    public final /* synthetic */ C32712FZr A03;
    public final /* synthetic */ String A04;

    public C34866Ggh(GDB gdb, HPL hpl, C32712FZr c32712FZr, String str, int i) {
        this.A01 = gdb;
        this.A00 = i;
        this.A03 = c32712FZr;
        this.A04 = str;
        this.A02 = hpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x01b2  */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        HT4 ht4;
        C31665EqS c31665EqS;
        HT4 ht4A0J;
        String strA0t;
        boolean z;
        Enum enumA0h;
        String strA0t2;
        String strA0t3;
        ImmutableList immutableListA0R;
        C31350ElB c31350ElBA0w;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        FM4 fm4;
        FO9 fo9;
        HT4 ht4A0J4;
        String strA0t4;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        Object next;
        HT4 ht4A0O;
        HT4 ht4A0I;
        HT4 ht4A0J7;
        this.A01.A01(this.A00);
        ImmutableList immutableListA0R2 = null;
        ImmutableList immutableListA0q = (interfaceC50532OXf == null || (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) == null || (ht4A0J7 = C18N.A0J(ht4A0I, C31352ElD.class, -1296981563, -1530845401)) == null) ? null : AbstractC22354AkF.A0q(ht4A0J7, C31351ElC.class, 697794780);
        String str = this.A04;
        HPL hpl = this.A02;
        if (immutableListA0q == null || (ht4 = (HT4) AbstractC12100Xa.A0W(immutableListA0q)) == null || (c31665EqS = (C31665EqS) ht4.A0T(C31665EqS.class, -1639583189)) == null) {
            return;
        }
        C31350ElB c31350ElBA0w2 = c31665EqS.A0w();
        if (c31350ElBA0w2 != null) {
            Iterator<E> it = AbstractC165607oQ.A0x(c31350ElBA0w2, C31349ElA.class, -34547388, -1654148139).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (C24750yX.areEqual(((TreeJNI) next).getTypeName(), "XFBGenAISearchViewModel")) {
                        break;
                    }
                }
            }
            HT4 ht42 = (HT4) next;
            ht4A0J = (ht42 == null || (ht4A0O = AbstractC22353AkE.A0O(ht42, C31348El9.class, -1858420097, 636277080, -1660621322)) == null) ? null : C18N.A0J(ht4A0O, C31347El8.class, -539718687, -1852511840);
        }
        EnumC32497FMp enumC32497FMp = EnumC32497FMp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        EnumC32497FMp enumC32497FMp2 = (EnumC32497FMp) c31665EqS.A0f(enumC32497FMp);
        C24750yX.A0K(enumC32497FMp2, "null cannot be cast to non-null type com.crossapp.graphql.facebook.enums.GraphQLXFBMessagingSearchMetaAISnippetStatus");
        C31350ElB c31350ElBA0w3 = c31665EqS.A0w();
        String strA0t5 = (c31350ElBA0w3 == null || (ht4A0J6 = C18N.A0J(c31350ElBA0w3, C31345El6.class, -340323263, -1789752602)) == null) ? null : ht4A0J6.A0t(951530617);
        String str2 = "";
        if (strA0t5 == null) {
            strA0t5 = "";
        }
        ImmutableList immutableListA0R3 = AbstractC93764aE.A0R(c31665EqS, 661869171);
        C31350ElB c31350ElBA0w4 = c31665EqS.A0w();
        if (c31350ElBA0w4 == null || (ht4A0J5 = C18N.A0J(c31350ElBA0w4, C31346El7.class, 3658093, -432793640)) == null || (strA0t = ht4A0J5.A0t(1847552473)) == null) {
            strA0t = "";
        }
        C31350ElB c31350ElBA0w5 = c31665EqS.A0w();
        if (c31350ElBA0w5 != null && (ht4A0J4 = C18N.A0J(c31350ElBA0w5, C31346El7.class, 3658093, -432793640)) != null && (strA0t4 = ht4A0J4.A0t(37109963)) != null) {
            str2 = strA0t4;
        }
        if (ht4A0J != null) {
            z = true;
            enumA0h = ht4A0J.A0h(EnumC56794SWc.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1061643449);
        } else {
            z = false;
            enumA0h = null;
        }
        String strValueOf = String.valueOf(enumA0h);
        if (ht4A0J != null) {
            strA0t2 = ht4A0J.A0t(461177713);
            strA0t3 = ht4A0J.A0t(114773946);
            immutableListA0R = AbstractC93764aE.A0R(ht4A0J, 1466350913);
            immutableListA0R2 = AbstractC93764aE.A0R(ht4A0J, -538629663);
        } else {
            strA0t2 = null;
            strA0t3 = null;
            immutableListA0R = null;
        }
        hpl.DJG(new C31757Es4(enumC32497FMp2, null, null, null, str, strA0t5, strA0t, str2, strValueOf, strA0t2, strA0t3, null, null, immutableListA0R3, immutableListA0R, immutableListA0R2, z, false));
        if ((c31665EqS.A0f(enumC32497FMp) != EnumC32497FMp.SNIPPET_ERROR && c31665EqS.A0f(enumC32497FMp) != EnumC32497FMp.SUGGESTED_PROMPT_ERROR) || (c31350ElBA0w = c31665EqS.A0w()) == null || (ht4A0J2 = C18N.A0J(c31350ElBA0w, El5.class, -1369227315, 1610638212)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, El4.class, -1180613237, -1188124189)) == null || (fm4 = (FM4) ht4A0J3.A0h(FM4.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 382350310)) == null) {
            return;
        }
        int iOrdinal = fm4.ordinal();
        if (iOrdinal == 2) {
            fo9 = FO9.REFUSAL_WITH_SNIPPET;
        } else if (iOrdinal == 1) {
            fo9 = FO9.ERROR_WITH_SNIPPET;
        } else if (iOrdinal != 4) {
            return;
        } else {
            fo9 = FO9.NEEDS_MORE_INFO_WITH_SNIPPET;
        }
        hpl.CSD(fo9);
    }
}
