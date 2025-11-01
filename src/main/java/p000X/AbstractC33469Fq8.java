package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Fq8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33469Fq8 {
    /* JADX WARN: Incorrect type for immutable var: ssa=int, code=??, for r8v0, types: [boolean, int] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021e A[PHI: r53
      0x021e: PHI (r53v2 long) = (r53v0 long), (r53v3 long) binds: [B:122:0x0284, B:107:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b A[PHI: r9
      0x005b: PHI (r9v1 com.facebook.presence.api.model.Note) = 
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
      (r9v2 com.facebook.presence.api.model.Note)
      (r9v0 com.facebook.presence.api.model.Note)
     binds: [B:3:0x001d, B:5:0x0023, B:7:0x0035, B:9:0x003b, B:11:0x0041, B:13:0x0052, B:15:0x0058, B:51:0x010b, B:158:0x036e, B:45:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0197 A[PHI: r47
      0x0197: PHI (r47v1 long) = (r47v0 long), (r47v7 long), (r47v7 long) binds: [B:127:0x0291, B:72:0x018f, B:74:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019b A[PHI: r31 r47
      0x019b: PHI (r31v5 java.lang.String) = (r31v0 java.lang.String), (r31v6 java.lang.String) binds: [B:76:0x0199, B:74:0x0195] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r47v6 long) = (r47v1 long), (r47v7 long) binds: [B:76:0x0199, B:74:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01af A[PHI: r31 r47
      0x01af: PHI (r31v1 java.lang.String) = (r31v0 java.lang.String), (r31v5 java.lang.String), (r31v5 java.lang.String) binds: [B:76:0x0199, B:78:0x01a7, B:80:0x01ad] A[DONT_GENERATE, DONT_INLINE]
      0x01af: PHI (r47v2 long) = (r47v1 long), (r47v6 long), (r47v6 long) binds: [B:76:0x0199, B:78:0x01a7, B:80:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3 A[PHI: r31 r32 r47
      0x01b3: PHI (r31v4 java.lang.String) = (r31v1 java.lang.String), (r31v5 java.lang.String) binds: [B:82:0x01b1, B:80:0x01ad] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r32v3 java.lang.String) = (r32v0 java.lang.String), (r32v4 java.lang.String) binds: [B:82:0x01b1, B:80:0x01ad] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r47v5 long) = (r47v2 long), (r47v6 long) binds: [B:82:0x01b1, B:80:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c7 A[PHI: r31 r32 r47
      0x01c7: PHI (r31v2 java.lang.String) = (r31v1 java.lang.String), (r31v4 java.lang.String), (r31v4 java.lang.String) binds: [B:82:0x01b1, B:84:0x01bf, B:86:0x01c5] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r32v1 java.lang.String) = (r32v0 java.lang.String), (r32v3 java.lang.String), (r32v3 java.lang.String) binds: [B:82:0x01b1, B:84:0x01bf, B:86:0x01c5] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r47v3 long) = (r47v2 long), (r47v5 long), (r47v5 long) binds: [B:82:0x01b1, B:84:0x01bf, B:86:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r21v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final NoteWithUserInfo A00(FbUserSession fbUserSession, C31508Eno c31508Eno) {
        HT4 ht4A0J;
        HT4 ht4A0O;
        String strA0n;
        Long lA0g;
        String strA0m;
        Long lA0g2;
        NoteTypeEnum noteTypeEnum;
        HT4 ht4A0J2;
        HT4 ht4A0O2;
        String strA0o;
        long jLongValue;
        String strA0n2;
        long jLongValue2;
        boolean z;
        HT4 ht4A0J3;
        List listA0y;
        GIFMetadata gIFMetadata;
        HT4 ht4A0J4;
        boolean z2;
        HT4 ht4A0J5;
        Object next;
        EnumC32445FKm enumC32445FKm;
        EnumC32444FKl enumC32444FKl;
        EnumC32445FKm enumC32445FKm2;
        String strA0t;
        HT4 ht4A0J6;
        HT4 ht4A0N;
        TreeJNI treeJNIA0L;
        String strA0t2;
        Uri uriA0H;
        String strA0m2;
        Long lA0g3;
        String strA0t3;
        Long lA0g4;
        String strA0m3;
        Long lA0g5;
        String strA0t4;
        Long lA0g6;
        HT4 ht4A0J7;
        HT4 ht4A0N2;
        HT4 ht4A0N3;
        ?? A0Q = C24750yX.A0Q(0, c31508Eno, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(68418);
        String strA0m4 = c31508Eno.A0m();
        Note note = null;
        if (strA0m4 == null || (lA0g = AbstractC18180ln.A0g(strA0m4)) == null) {
            if (note != null || (ht4A0J = C18N.A0J(c31508Eno, C31503Enj.class, 106164915, 240678812)) == null || (ht4A0O = ECF.A0O(ht4A0J, C31502Eni.class, -1944148568)) == null || (strA0n = ht4A0O.A0n()) == null) {
                return null;
            }
            PicSquareUrlWithSize picSquareUrlWithSize = new PicSquareUrlWithSize(((C56662gH) C272118f.A01(16824)).A01(), strA0n);
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A04(String.valueOf(note.A06));
            c1cpA0g.A0v = ht4A0J.A0l();
            c1cpA0g.A0h = new PicSquare(picSquareUrlWithSize, null, null);
            c1cpA0g.A0P = C1CR.A03;
            String strA0t5 = ht4A0J.A0t(1565793390);
            if (strA0t5 != null) {
                c1cpA0g.A0w = strA0t5;
            }
            c1cpA0g.A0F = ECF.A07(ht4A0J, 1262854404);
            return new NoteWithUserInfo(note, ECF.A11(c1cpA0g));
        }
        long jLongValue3 = lA0g.longValue();
        HT4 ht4A0J8 = C18N.A0J(c31508Eno, C31503Enj.class, 106164915, 240678812);
        if (ht4A0J8 != null && (strA0m = ht4A0J8.A0m()) != null && (lA0g2 = AbstractC18180ln.A0g(strA0m)) != null) {
            long jLongValue4 = lA0g2.longValue();
            FMU fmu = FMU.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            FMU fmu2 = (FMU) c31508Eno.A0h(fmu, 1780989799);
            if (fmu2 != null) {
                switch (fmu2.ordinal()) {
                    case 3:
                        noteTypeEnum = NoteTypeEnum.A02;
                        long timeValue = c31508Eno.getTimeValue(1932333101) * 1000;
                        long timeValue2 = c31508Eno.getTimeValue(767170141) * 1000;
                        ht4A0J2 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                        if (ht4A0J2 != null || (ht4A0J7 = C18N.A0J(ht4A0J2, C31499Enf.class, -734364371, 368377105)) == null || (ht4A0N2 = AbstractC22360AkL.A0N(ht4A0J7, C31498Ene.class, 100526016, 1112695943)) == null) {
                            ht4A0O2 = null;
                        } else {
                            ht4A0O2 = AbstractC22353AkE.A0O(ht4A0N2, C31497End.class, 1576193569, -1900880710, -195361361);
                            if (ht4A0O2 != null && (ht4A0N3 = AbstractC22360AkL.A0N(ht4A0O2, C31495Enb.class, -1559577924, 957417531)) != null) {
                                strA0o = ht4A0N3.A0o();
                            }
                            if (c31508Eno.A0k() != null || noteTypeEnum == NoteTypeEnum.A02) {
                                if (timeValue2 > ((InterfaceC17960lN) C272118f.A01(131160)).now()) {
                                    if (AbstractC56632gB.A00(noteTypeEnum) && (ht4A0O2 == null || ht4A0O2.A0Q(C31496Enc.class, 1197956290) == null || ht4A0O2.A0L(1258734948, C31494Ena.class, 1499124357) == null || strA0o == null)) {
                                        noteTypeEnum = NoteTypeEnum.A07;
                                    }
                                    String strA0k = c31508Eno.A0k();
                                    if (strA0k == null) {
                                        strA0k = "";
                                    }
                                    BasicEmoji basicEmoji = new BasicEmoji("default_emoji");
                                    Long lValueOf = Long.valueOf(timeValue);
                                    float doubleValue = (float) c31508Eno.getDoubleValue(-1702528437);
                                    long jA07 = ECF.A07(c31508Eno, 689095611);
                                    boolean booleanValue = c31508Eno.getBooleanValue(1967575124);
                                    double doubleValue2 = c31508Eno.getDoubleValue(-1716261559);
                                    String strA0r = AbstractC22356AkH.A0r(c31508Eno, 1457688734);
                                    if (ht4A0O2 == null || (strA0t4 = ht4A0O2.A0t(-900774058)) == null || (lA0g6 = AbstractC18180ln.A0g(strA0t4)) == null) {
                                        jLongValue = 0;
                                        if (ht4A0O2 == null) {
                                            String strA0k2 = "";
                                            if (ht4A0O2 != null) {
                                                HT4 ht4A0J9 = C18N.A0J(ht4A0O2, C31494Ena.class, 1258734948, 1499124357);
                                                if (ht4A0J9 == null || (strA0k = ht4A0J9.A0k()) == null) {
                                                    String strA0k3 = "";
                                                    if (ht4A0O2 != null) {
                                                        HT4 ht4A0J10 = C18N.A0J(ht4A0O2, C31493EnZ.class, -58807444, -798905949);
                                                        if (ht4A0J10 == null || (strA0n2 = ht4A0J10.A0n()) == null) {
                                                            strA0n2 = "";
                                                        }
                                                        TreeJNI treeJNIA0L2 = c31508Eno.A0L(384096265, C31500Eng.class, -1494097825);
                                                        long jA072 = treeJNIA0L2 != null ? ECF.A07(treeJNIA0L2, 1106770299) : 0L;
                                                        String str = strA0o != null ? strA0o : "";
                                                        HT4 ht4A0J11 = C18N.A0J(c31508Eno, C31501Enh.class, 1591703009, 1355376348);
                                                        long jLongValue5 = (ht4A0J11 == null || (strA0m3 = ht4A0J11.A0m()) == null || (lA0g5 = AbstractC18180ln.A0g(strA0m3)) == null) ? 0L : lA0g5.longValue();
                                                        if (ht4A0O2 == null || (strA0t3 = ht4A0O2.A0t(-2061768941)) == null || (lA0g4 = AbstractC18180ln.A0g(strA0t3)) == null) {
                                                            jLongValue2 = 0;
                                                            if (ht4A0O2 == null) {
                                                                z = false;
                                                                ht4A0J3 = C18N.A0J(c31508Eno, C31491EnX.class, -604069943, 1867333371);
                                                                if (ht4A0J3 == null) {
                                                                    ImmutableList immutableListA0a = ht4A0J3.A0a(95504476, EnW.class);
                                                                    listA0y = AbstractC22356AkH.A0y(immutableListA0a);
                                                                    Iterator it = immutableListA0a.iterator();
                                                                    while (it.hasNext()) {
                                                                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                                                                        HT4 ht4A0J12 = C18N.A0J(ht4A0V, C31490EnV.class, -1198593471, -105645746);
                                                                        if (ht4A0J12 != null && (strA0m2 = ht4A0J12.A0m()) != null && (lA0g3 = AbstractC18180ln.A0g(strA0m2)) != null) {
                                                                            listA0y.add(new NoteMentionEntry(lA0g3.longValue(), ECF.A07(ht4A0V, -1519987610), ECG.A01(ht4A0V)));
                                                                        }
                                                                    }
                                                                } else {
                                                                    listA0y = C17700kr.A00;
                                                                }
                                                                C1DG c1dg = Capabilities.A01;
                                                                long[] jArr = new long[A0Q];
                                                                jArr[0] = ECF.A07(c31508Eno, -1487597642);
                                                                Capabilities capabilitiesA03 = c1dg.A03(jArr);
                                                                HT4 ht4A0J13 = C18N.A0J(c31508Eno, C31489EnU.class, 1780259146, -39328235);
                                                                gIFMetadata = (ht4A0J13 == null || (strA0t2 = ht4A0J13.A0t(26804852)) == null || (uriA0H = AbstractC93734aB.A0H(strA0t2)) == null) ? null : new GIFMetadata(uriA0H, ht4A0J13.getIntValue(-8766069), ht4A0J13.getIntValue(-704742910));
                                                                ht4A0J4 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                                                                if (ht4A0J4 != null || (ht4A0J6 = C18N.A0J(ht4A0J4, C31499Enf.class, -734364371, 368377105)) == null || (ht4A0N = AbstractC22360AkL.A0N(ht4A0J6, C31498Ene.class, 100526016, 1112695943)) == null || (treeJNIA0L = ht4A0N.A0L(-378918638, C31492EnY.class, -54182969)) == null) {
                                                                    z2 = false;
                                                                    c271918dA00.get();
                                                                    NotePresentation notePresentation = null;
                                                                    if (c31508Eno.A0h(fmu, 1780989799) == FMU.MOODS_NOTE && C18N.A1X(C1CO.A03(), 2378183585768871459L) && C35791gc.A05(fbUserSession, A0Q)) {
                                                                        C79943nU c79943nU = C79943nU.A00;
                                                                        String strA0k4 = c31508Eno.A0k();
                                                                        if (strA0k4 == null) {
                                                                            strA0k4 = "";
                                                                        }
                                                                        List listAlg = ((InterfaceC77103i2) C272118f.A01(66287)).Alg(strA0k4);
                                                                        notePresentation = new NotePresentation(new NoteBubbleStyle(null, C0RG.A00, c79943nU.A03((Emoji) listAlg.get(0))), null, null, new NoteUserProfileStyle(C79943nU.A01(listAlg)));
                                                                    } else {
                                                                        ht4A0J5 = C18N.A0J(c31508Eno, C31507Enn.class, 696975130, 1630783335);
                                                                        if (ht4A0J5 != null) {
                                                                            HT4 ht4A0J14 = C18N.A0J(ht4A0J5, C31505Enl.class, -1621976002, 1234252960);
                                                                            NotePresentationDecoration notePresentationDecoration = null;
                                                                            if (ht4A0J14 != null) {
                                                                                String strA0t6 = ht4A0J14.A0t(-2115337775);
                                                                                Integer num = null;
                                                                                Integer numA00 = strA0t6 != null ? GGL.A00(strA0t6) : null;
                                                                                ImmutableList immutableListA0Z = ht4A0J14.A0Z(-562411862);
                                                                                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0Z);
                                                                                Iterator it2 = immutableListA0Z.iterator();
                                                                                while (it2.hasNext()) {
                                                                                    String strA0h = AnonymousClass001.A0h(it2);
                                                                                    C24750yX.A0F(strA0h);
                                                                                    Integer numA002 = GGL.A00(strA0h);
                                                                                    if (numA002 != null) {
                                                                                        arrayListA0y.add(numA002);
                                                                                    }
                                                                                }
                                                                                EnumC32473FLp enumC32473FLp = (EnumC32473FLp) ht4A0J14.A0h(EnumC32473FLp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -591970454);
                                                                                if (enumC32473FLp != null) {
                                                                                    int iOrdinal = enumC32473FLp.ordinal();
                                                                                    num = iOrdinal != 3 ? iOrdinal != 4 ? (iOrdinal == A0Q || iOrdinal != 2) ? C0RG.A0C : C0RG.A0N : C0RG.A00 : C0RG.A01;
                                                                                }
                                                                                NoteBubbleStyle noteBubbleStyle = new NoteBubbleStyle(numA00, num, arrayListA0y);
                                                                                ImmutableList immutableListA0c = ht4A0J5.A0c(-1408207997, C31504Enk.class, -1345332463);
                                                                                ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0c);
                                                                                Iterator it3 = immutableListA0c.iterator();
                                                                                while (it3.hasNext()) {
                                                                                    HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                                                                                    C24750yX.A0F(ht4A0V2);
                                                                                    FM2 fm2 = (FM2) ht4A0V2.A0g(FM2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                                                                    if (fm2 != null) {
                                                                                        int iOrdinal2 = fm2.ordinal();
                                                                                        if (iOrdinal2 == A0Q) {
                                                                                            enumC32444FKl = EnumC32444FKl.A02;
                                                                                        } else if (iOrdinal2 == 2) {
                                                                                            enumC32444FKl = EnumC32444FKl.A03;
                                                                                        } else if (iOrdinal2 == 3) {
                                                                                            enumC32444FKl = EnumC32444FKl.A04;
                                                                                        }
                                                                                        FM3 fm3 = (FM3) ht4A0V2.A0h(FM3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 116103);
                                                                                        if (fm3 != null) {
                                                                                            int iOrdinal3 = fm3.ordinal();
                                                                                            if (iOrdinal3 == A0Q) {
                                                                                                enumC32445FKm2 = EnumC32445FKm.A02;
                                                                                            } else if (iOrdinal3 == 2) {
                                                                                                enumC32445FKm2 = EnumC32445FKm.A03;
                                                                                            }
                                                                                            String strA0t7 = ht4A0V2.A0t(-373202742);
                                                                                            if (strA0t7 != null && (strA0t = ht4A0V2.A0t(-896505829)) != null) {
                                                                                                arrayListA0y2.add(new NotePresentationDecoration(enumC32444FKl, enumC32445FKm2, Float.valueOf((float) ECF.A04(ht4A0V2)), Float.valueOf((float) ECF.A00(ht4A0V2)), ECH.A0q(ht4A0V2, 1531291615), null, strA0t7, strA0t, null, (float) ht4A0V2.getDoubleValue(-971180690), (float) ht4A0V2.getDoubleValue(-971180689), (float) ht4A0V2.getDoubleValue(-755984436), (float) ht4A0V2.getDoubleValue(-755984435), (float) ECF.A01(ht4A0V2)));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                ImmutableList immutableListA0c2 = ht4A0J5.A0c(-1299347219, C31506Enm.class, 437123382);
                                                                                ArrayList arrayListA0y3 = AbstractC22356AkH.A0y(immutableListA0c2);
                                                                                Iterator it4 = immutableListA0c2.iterator();
                                                                                while (it4.hasNext()) {
                                                                                    HT4 ht4A0V3 = AbstractC93734aB.A0V(it4);
                                                                                    C24750yX.A0F(ht4A0V3);
                                                                                    FM3 fm32 = (FM3) ht4A0V3.A0h(FM3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 116103);
                                                                                    if (fm32 != null) {
                                                                                        int iOrdinal4 = fm32.ordinal();
                                                                                        if (iOrdinal4 == A0Q) {
                                                                                            enumC32445FKm = EnumC32445FKm.A02;
                                                                                        } else if (iOrdinal4 == 2) {
                                                                                            enumC32445FKm = EnumC32445FKm.A03;
                                                                                        }
                                                                                        String strA0t8 = ht4A0V3.A0t(96632902);
                                                                                        if (strA0t8 != null) {
                                                                                            arrayListA0y3.add(new NotePresentationDecoration(EnumC32444FKl.A03, enumC32445FKm, null, null, null, ECH.A0q(ht4A0V3, -1539906063), null, null, strA0t8, (float) ht4A0V3.getDoubleValue(-971180690), (float) ht4A0V3.getDoubleValue(-971180689), (float) ht4A0V3.getDoubleValue(-755984436), (float) ht4A0V3.getDoubleValue(-755984435), (float) ECF.A01(ht4A0V3)));
                                                                                        }
                                                                                    }
                                                                                }
                                                                                ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0y3, arrayListA0y2);
                                                                                Iterator it5 = arrayListA0e.iterator();
                                                                                while (true) {
                                                                                    if (it5.hasNext()) {
                                                                                        next = it5.next();
                                                                                        if (((NotePresentationDecoration) next).A04 == EnumC32445FKm.A02) {
                                                                                        }
                                                                                    } else {
                                                                                        next = null;
                                                                                    }
                                                                                }
                                                                                NotePresentationDecoration notePresentationDecoration2 = (NotePresentationDecoration) next;
                                                                                Iterator it6 = arrayListA0e.iterator();
                                                                                while (true) {
                                                                                    if (it6.hasNext()) {
                                                                                        ?? next2 = it6.next();
                                                                                        if (((NotePresentationDecoration) next2).A04 == EnumC32445FKm.A03) {
                                                                                            notePresentationDecoration = next2;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                notePresentation = new NotePresentation(noteBubbleStyle, notePresentationDecoration2, notePresentationDecoration, null);
                                                                            } else {
                                                                                notePresentation = null;
                                                                            }
                                                                        }
                                                                    }
                                                                    note = new Note(gIFMetadata, null, noteTypeEnum, notePresentation, basicEmoji, capabilitiesA03, lValueOf, strA0k, strA0r, strA0k2, strA0k3, strA0n2, str, listA0y, doubleValue2, doubleValue, jLongValue3, jLongValue4, timeValue2, jA07, jLongValue, jA072, jLongValue5, jLongValue2, booleanValue, false, z, false, z2);
                                                                } else {
                                                                    z2 = true;
                                                                    if (treeJNIA0L.getBooleanValue(-1635218214) != A0Q) {
                                                                    }
                                                                    c271918dA00.get();
                                                                    NotePresentation notePresentation2 = null;
                                                                    if (c31508Eno.A0h(fmu, 1780989799) == FMU.MOODS_NOTE) {
                                                                        ht4A0J5 = C18N.A0J(c31508Eno, C31507Enn.class, 696975130, 1630783335);
                                                                        if (ht4A0J5 != null) {
                                                                        }
                                                                        note = new Note(gIFMetadata, null, noteTypeEnum, notePresentation2, basicEmoji, capabilitiesA03, lValueOf, strA0k, strA0r, strA0k2, strA0k3, strA0n2, str, listA0y, doubleValue2, doubleValue, jLongValue3, jLongValue4, timeValue2, jA07, jLongValue, jA072, jLongValue5, jLongValue2, booleanValue, false, z, false, z2);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            jLongValue2 = lA0g4.longValue();
                                                        }
                                                        z = true;
                                                        if (ht4A0O2.getBooleanValue(1630845353) != A0Q) {
                                                        }
                                                        ht4A0J3 = C18N.A0J(c31508Eno, C31491EnX.class, -604069943, 1867333371);
                                                        if (ht4A0J3 == null) {
                                                        }
                                                        C1DG c1dg2 = Capabilities.A01;
                                                        long[] jArr2 = new long[A0Q];
                                                        jArr2[0] = ECF.A07(c31508Eno, -1487597642);
                                                        Capabilities capabilitiesA032 = c1dg2.A03(jArr2);
                                                        HT4 ht4A0J132 = C18N.A0J(c31508Eno, C31489EnU.class, 1780259146, -39328235);
                                                        if (ht4A0J132 == null) {
                                                            gIFMetadata = null;
                                                        }
                                                        ht4A0J4 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                                                        if (ht4A0J4 != null) {
                                                            z2 = false;
                                                            c271918dA00.get();
                                                            NotePresentation notePresentation22 = null;
                                                            if (c31508Eno.A0h(fmu, 1780989799) == FMU.MOODS_NOTE) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        jLongValue = lA0g6.longValue();
                                    }
                                    HT4 ht4A0N4 = ECF.A0N(ht4A0O2, C31496Enc.class, 1197956290);
                                    if (ht4A0N4 == null || (strA0k2 = ht4A0N4.A0k()) == null) {
                                    }
                                }
                                if (note != null) {
                                    break;
                                }
                                return null;
                            }
                        }
                        strA0o = null;
                        if (c31508Eno.A0k() != null) {
                            if (timeValue2 > ((InterfaceC17960lN) C272118f.A01(131160)).now()) {
                            }
                            if (note != null) {
                            }
                            return null;
                        }
                        break;
                    case 5:
                        noteTypeEnum = NoteTypeEnum.A03;
                        long timeValue3 = c31508Eno.getTimeValue(1932333101) * 1000;
                        long timeValue22 = c31508Eno.getTimeValue(767170141) * 1000;
                        ht4A0J2 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                        if (ht4A0J2 != null) {
                            ht4A0O2 = null;
                            strA0o = null;
                            if (c31508Eno.A0k() != null) {
                            }
                            break;
                        }
                        break;
                    case 6:
                        noteTypeEnum = NoteTypeEnum.A05;
                        long timeValue32 = c31508Eno.getTimeValue(1932333101) * 1000;
                        long timeValue222 = c31508Eno.getTimeValue(767170141) * 1000;
                        ht4A0J2 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                        if (ht4A0J2 != null) {
                        }
                        break;
                    case 7:
                        noteTypeEnum = NoteTypeEnum.A04;
                        long timeValue322 = c31508Eno.getTimeValue(1932333101) * 1000;
                        long timeValue2222 = c31508Eno.getTimeValue(767170141) * 1000;
                        ht4A0J2 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                        if (ht4A0J2 != null) {
                        }
                        break;
                    case 8:
                        noteTypeEnum = NoteTypeEnum.A06;
                        long timeValue3222 = c31508Eno.getTimeValue(1932333101) * 1000;
                        long timeValue22222 = c31508Eno.getTimeValue(767170141) * 1000;
                        ht4A0J2 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                        if (ht4A0J2 != null) {
                        }
                        break;
                    case 9:
                        noteTypeEnum = NoteTypeEnum.A07;
                        long timeValue32222 = c31508Eno.getTimeValue(1932333101) * 1000;
                        long timeValue222222 = c31508Eno.getTimeValue(767170141) * 1000;
                        ht4A0J2 = C18N.A0J(c31508Eno, C31500Eng.class, 384096265, -1494097825);
                        if (ht4A0J2 != null) {
                        }
                        break;
                }
            }
        }
    }
}
