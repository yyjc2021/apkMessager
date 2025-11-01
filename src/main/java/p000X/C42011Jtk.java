package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* renamed from: X.Jtk */
/* loaded from: classes8.dex */
public final class C42011Jtk {
    public int A00;
    public FbUserSession A01;
    public C58462jc A02;
    public C38017I4k A03;
    public C41615JkV A04;
    public K4S A05;
    public ArrayList A06;
    public List A07;
    public Random A08;
    public boolean A09;

    private int A00(C38017I4k c38017I4k) {
        AbstractC40188J4c abstractC40188J4c;
        ArrayList arrayList = this.A06;
        String strA0t = c38017I4k.A0t(-1838152457);
        C28051Cd c28051Cd = C41615JkV.A05;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                abstractC40188J4c = null;
                break;
            }
            C4GG c4ggA0p = AbstractC36437HSs.A0p(((KH3) it.next()).A01);
            while (c4ggA0p.hasNext()) {
                abstractC40188J4c = (AbstractC40188J4c) c4ggA0p.next();
                if (strA0t.equals(abstractC40188J4c.A00.A0t(964289556))) {
                    break loop0;
                }
            }
        }
        int intValue = c38017I4k.getIntValue(-2006323811);
        if (abstractC40188J4c == null) {
            return intValue;
        }
        if (abstractC40188J4c instanceof C39070Ifg) {
            JS4 js4A03 = ((C39070Ifg) abstractC40188J4c).A03();
            if (js4A03 == null) {
                return intValue;
            }
            C4GG c4ggA0T = AbstractC36440HSv.A0T(c38017I4k, C58462jc.class, 1474273272, 1709400571);
            while (c4ggA0T.hasNext()) {
                TreeJNI treeJNI = (TreeJNI) c4ggA0T.next();
                if (treeJNI.getIntValue(-138107725) == js4A03.A00) {
                    intValue = treeJNI.getIntValue(1620412194);
                }
            }
            return intValue;
        }
        if (abstractC40188J4c instanceof C39068Ife) {
            C39068Ife c39068Ife = (C39068Ife) abstractC40188J4c;
            int intValue2 = c38017I4k.getIntValue(-313486004);
            if (intValue2 < ImmutableList.copyOf((Collection) c39068Ife.A00).size()) {
                boolean zContains = c39068Ife.A07().contains(ImmutableList.copyOf((Collection) c39068Ife.A00).get(intValue2));
                C4GG c4ggA0T2 = AbstractC36440HSv.A0T(c38017I4k, C58462jc.class, 1474273272, 1709400571);
                while (c4ggA0T2.hasNext()) {
                    TreeJNI treeJNI2 = (TreeJNI) c4ggA0T2.next();
                    if (treeJNI2.getIntValue(-138107725) == zContains) {
                        intValue = treeJNI2.getIntValue(1620412194);
                    }
                }
                return intValue;
            }
        } else if (abstractC40188J4c instanceof C39071Ifh) {
            C39071Ifh c39071Ifh = (C39071Ifh) abstractC40188J4c;
            int intValue3 = c38017I4k.getIntValue(-313486004);
            if (intValue3 < c39071Ifh.A04().size()) {
                C4GG it2 = c39071Ifh.A05().iterator();
                JS4 js4 = null;
                while (it2.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it2);
                    if (((JS4) entryA13.getKey()).A00 == intValue3) {
                        js4 = (JS4) entryA13.getValue();
                    }
                }
                C4GG c4ggA0T3 = AbstractC36440HSv.A0T(c38017I4k, C58462jc.class, 1474273272, 1709400571);
                while (c4ggA0T3.hasNext()) {
                    TreeJNI treeJNI3 = (TreeJNI) c4ggA0T3.next();
                    if (js4 != null && treeJNI3.getIntValue(-138107725) == js4.A00) {
                        intValue = treeJNI3.getIntValue(1620412194);
                    }
                }
                return intValue;
            }
        }
        return -1;
    }

    private int A01(C38017I4k c38017I4k) {
        if (c38017I4k == null) {
            return -2;
        }
        int iIntValue = A05(c38017I4k).intValue();
        if (iIntValue == 0) {
            return c38017I4k.getIntValue(-394574136);
        }
        if (iIntValue == 1) {
            return A00(c38017I4k);
        }
        if (iIntValue == 2) {
            return A02(c38017I4k);
        }
        return -2;
    }

    private int A02(C38017I4k c38017I4k) {
        HashMap mapA0w = AnonymousClass001.A0w();
        ImmutableList immutableListA0Y = c38017I4k.A0Y(878811975);
        ImmutableList immutableListA0Y2 = c38017I4k.A0Y(165862555);
        int iA01 = 0;
        for (int i = 0; i < immutableListA0Y.size(); i++) {
            mapA0w.put(immutableListA0Y.get(i), immutableListA0Y2.get(i));
        }
        AnonymousClass279 anonymousClass279A01 = AnonymousClass272.A01(new KJ8(this, 1), mapA0w);
        TreeMap treeMap = new TreeMap();
        Iterator itA12 = AnonymousClass001.A12(anonymousClass279A01);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            treeMap.put(Integer.valueOf(iA01), entryA13.getKey());
            iA01 += AnonymousClass001.A01(entryA13.getValue());
        }
        int intValue = c38017I4k.getIntValue(562983372);
        if (treeMap.size() > c38017I4k.getIntValue(2074869834)) {
            return AnonymousClass001.A01(treeMap.get(treeMap.floorKey(Integer.valueOf(this.A08.nextInt(iA01)))));
        }
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            if (((KH3) it.next()).A00 == intValue) {
                return -1;
            }
        }
        return intValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011c A[PHI: r3
      0x011c: PHI (r3v2 X.I4k) = (r3v1 X.I4k), (r3v6 X.I4k) binds: [B:68:0x0031, B:75:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A03(C38017I4k c38017I4k, C42011Jtk c42011Jtk) {
        int iA01;
        int iA012;
        if (c38017I4k == null) {
            return -2;
        }
        int iIntValue = A05(c38017I4k).intValue();
        if (iIntValue == 0) {
            return c38017I4k.getIntValue(-394574136);
        }
        if (iIntValue == 1) {
            return c42011Jtk.A00(c38017I4k);
        }
        if (iIntValue == 2) {
            return c42011Jtk.A02(c38017I4k);
        }
        if (iIntValue != 3) {
            return -2;
        }
        C38017I4k c38017I4k2 = (C38017I4k) c38017I4k.A0L(145579612, C38017I4k.class, 1677279085);
        if ("composite".equals(c38017I4k2.A0t(465832791))) {
            C38017I4k c38017I4k3 = (C38017I4k) c38017I4k2.A0L(145579612, C38017I4k.class, -694919497);
            if ("composite".equals(c38017I4k3.A0t(465832791))) {
                int iA013 = c42011Jtk.A01((C38017I4k) c38017I4k3.A0L(145579612, C38017I4k.class, 1205072106));
                ImmutableList immutableListA0c = c38017I4k3.A0c(1255950777, C38017I4k.class, 1205072106);
                iA012 = iA013 >= immutableListA0c.size() ? -2 : c42011Jtk.A01((C38017I4k) immutableListA0c.get(iA013));
            } else {
                iA012 = c42011Jtk.A01(c38017I4k3);
            }
            c38017I4k2 = (C38017I4k) c38017I4k2.A0c(1255950777, C38017I4k.class, -789765332).get(iA012);
            if ("composite".equals(c38017I4k2.A0t(465832791))) {
                int iA014 = c42011Jtk.A01((C38017I4k) c38017I4k2.A0L(145579612, C38017I4k.class, 1205072106));
                ImmutableList immutableListA0c2 = c38017I4k2.A0c(1255950777, C38017I4k.class, 1205072106);
                iA01 = iA014 >= immutableListA0c2.size() ? -2 : c42011Jtk.A01((C38017I4k) immutableListA0c2.get(iA014));
            } else {
                iA01 = c42011Jtk.A01(c38017I4k2);
            }
        }
        ImmutableList immutableListA0c3 = c38017I4k.A0c(1255950777, C38017I4k.class, 1901096101);
        if (iA01 >= immutableListA0c3.size()) {
            return -2;
        }
        C38017I4k c38017I4k4 = (C38017I4k) immutableListA0c3.get(iA01);
        if (!"composite".equals(c38017I4k4.A0t(465832791))) {
            return c42011Jtk.A01(c38017I4k4);
        }
        int iA015 = c42011Jtk.A01((C38017I4k) c38017I4k4.A0L(145579612, C38017I4k.class, 1285188314));
        ImmutableList immutableListA0c4 = c38017I4k4.A0c(1255950777, C38017I4k.class, -815678900);
        if (iA015 >= immutableListA0c4.size()) {
            return -2;
        }
        C38017I4k c38017I4k5 = (C38017I4k) immutableListA0c4.get(iA015);
        if (!"composite".equals(c38017I4k5.A0t(465832791))) {
            return c42011Jtk.A01(c38017I4k5);
        }
        int iA016 = c42011Jtk.A01((C38017I4k) c38017I4k5.A0L(145579612, C38017I4k.class, 1205072106));
        ImmutableList immutableListA0c5 = c38017I4k5.A0c(1255950777, C38017I4k.class, 1205072106);
        if (iA016 < immutableListA0c5.size()) {
            return c42011Jtk.A01((C38017I4k) immutableListA0c5.get(iA016));
        }
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C58462jc A04(C42011Jtk c42011Jtk, int i) {
        ImmutableList immutableListA1K = c42011Jtk.A02.A1K(-687553526, 530867323);
        if (i >= immutableListA1K.size()) {
            return null;
        }
        return (C58462jc) immutableListA1K.get(i);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static Integer A05(C38017I4k c38017I4k) {
        String strA0t = c38017I4k.A0t(465832791);
        if (strA0t != null) {
            switch (strA0t.hashCode()) {
                case -1399754105:
                    if (strA0t.equals("composite")) {
                        return C0RG.A0N;
                    }
                    break;
                case -1381030494:
                    if (strA0t.equals("branch")) {
                        return C0RG.A01;
                    }
                    break;
                case -1331586071:
                    if (strA0t.equals("direct")) {
                        return C0RG.A00;
                    }
                    break;
                case -938285885:
                    if (strA0t.equals("random")) {
                        return C0RG.A0C;
                    }
                    break;
            }
        }
        return C0RG.A0Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x011c, code lost:
    
        r9 = r6.A02;
        r1 = r6.A00;
        r2 = new p000X.C39070Ifg(r11);
        r2.A00 = -1;
        r2.A03 = r11.getBooleanValue(1035910725);
        r2.A04 = r1;
        r2.A01 = r9;
        r12 = p000X.AbstractC93734aB.A0x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x013f, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0140, code lost:
    
        r1 = r11.A0c(-2066124640, p000X.C58462jc.class, -362467931);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0150, code lost:
    
        if (r9 >= r1.size()) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0152, code lost:
    
        r13 = (p000X.C58462jc) r1.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x015a, code lost:
    
        if (r2.A03 == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0161, code lost:
    
        if (r9 != (r1.size() - 1)) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0163, code lost:
    
        r1 = new p000X.C39073Ifj(r13);
        r1.A00 = "";
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x016c, code lost:
    
        r12.add((java.lang.Object) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0170, code lost:
    
        r1 = new p000X.JS4(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0176, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0177, code lost:
    
        p000X.C18960nH.A0M("Survey Remix:", "%s %s: Invalid Response Option for question %s", r13, "Survey Remix:", "Survey Remix:Content", r11.A0t(964289556));
        r2.A01.A00("remix_invalid_survey_content");
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0191, code lost:
    
        r2.A02 = r12.build();
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x019f, code lost:
    
        if (r1.equals(p000X.EnumC40023Iyn.TEXT) == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x01a1, code lost:
    
        r2 = new p000X.C39069Iff(r11);
        r2.A00 = "";
        r2.A01 = r11.getBooleanValue(-1003398435);
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x01bb, code lost:
    
        if (r1.equals(p000X.EnumC40023Iyn.CHECKBOX) == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x01bd, code lost:
    
        r2 = new p000X.C39068Ife(r6.A02, r11, r6.A00);
        r2.A01 = r11.getBooleanValue(1035910725);
        r12 = p000X.AbstractC93734aB.A0x();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x01d4, code lost:
    
        r1 = r11.A0c(-2066124640, p000X.C58462jc.class, -362467931);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x01e4, code lost:
    
        if (r9 >= r1.size()) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x01e6, code lost:
    
        r13 = (p000X.C58462jc) r1.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x01ee, code lost:
    
        if (r2.A01 == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01f5, code lost:
    
        if (r9 != (r1.size() - 1)) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x01f7, code lost:
    
        r1 = new p000X.C39073Ifj(r13);
        r1.A00 = "";
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0200, code lost:
    
        r12.add((java.lang.Object) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0204, code lost:
    
        r1 = new p000X.JS4(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x020a, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x020b, code lost:
    
        p000X.C18960nH.A0M("Survey Remix:", "%s %s: Invalid Response Option for question %s", r13, "Survey Remix:", "Survey Remix:Content", r11.A0t(964289556));
        r2.A00.A00("remix_invalid_survey_content");
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0225, code lost:
    
        r2.A00 = r12.build();
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0232, code lost:
    
        if (r1.equals(p000X.EnumC40023Iyn.RATINGMATRIX) == false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0234, code lost:
    
        r2 = new p000X.C39071Ifh(r6.A02, r11, r6.A00);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.Ifh] */
    /* JADX WARN: Type inference failed for: r2v11, types: [X.Ife, X.Ifh] */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.Iff, X.Ifi] */
    /* JADX WARN: Type inference failed for: r2v14, types: [X.Ifd, X.J4c, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public KH3 A06() {
        C58462jc c58462jcA04;
        C39070Ifg c39071Ifh;
        Object objA0p;
        if (!this.A09) {
            int iA03 = A03(this.A03, this);
            this.A00 = iA03;
            this.A03 = (C38017I4k) A04(this, iA03).A0L(-1623141468, C38017I4k.class, 1802722879);
            this.A09 = true;
        }
        int i = this.A00;
        if (i >= 0 && (c58462jcA04 = A04(this, i)) != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = c58462jcA04.A1K(225375177, 766162437).iterator();
            while (true) {
                if (it.hasNext()) {
                    ArrayList arrayListA02 = AbstractC29301Ir.A02(ECF.A0S(it).A1K(-417857396, 1067546151));
                    Collections.shuffle(arrayListA02, this.A08);
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A00(new C35921H7l(arrayListA0t, this, 4), arrayListA02));
                    if (immutableListCopyOf.isEmpty() || (objA0p = C18N.A0p(immutableListCopyOf)) == null) {
                        break;
                    }
                    arrayListA0t.add(objA0p);
                } else {
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t);
                    if (immutableListCopyOf2 != null) {
                        C41615JkV c41615JkV = this.A04;
                        int i2 = this.A00;
                        if (!immutableListCopyOf2.isEmpty()) {
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (int i3 = 0; i3 < immutableListCopyOf2.size(); i3++) {
                                C58462jc c58462jc = (C58462jc) immutableListCopyOf2.get(i3);
                                try {
                                    EnumC40023Iyn enumC40023IynA00 = EnumC40023Iyn.A00(c58462jc);
                                    EnumC40023Iyn[] enumC40023IynArr = C41615JkV.A04;
                                    int i4 = 0;
                                    while (true) {
                                        if (enumC40023IynArr[i4].compareTo(enumC40023IynA00) != 0) {
                                            i4++;
                                            if (i4 >= 8) {
                                                C18960nH.A0P("Survey Remix:", " %s %s: Unsupported Question Type %s", "Survey Remix:", C41615JkV.A03, enumC40023IynA00);
                                                c41615JkV.A02.A00("remix_invalid_survey_content");
                                                break;
                                            }
                                        } else {
                                            try {
                                                if (!enumC40023IynA00.equals(EnumC40023Iyn.MESSAGE)) {
                                                    EnumC40023Iyn[] enumC40023IynArr2 = {EnumC40023Iyn.RADIO, EnumC40023Iyn.LIKERT, EnumC40023Iyn.ICONSCALE, EnumC40023Iyn.DROPDOWN};
                                                    int i5 = 0;
                                                    while (true) {
                                                        if (enumC40023IynArr2[i5].compareTo(enumC40023IynA00) == 0) {
                                                            break;
                                                        }
                                                        i5++;
                                                        if (i5 >= 4) {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    ?? c39067Ifd = new C39067Ifd();
                                                    c39067Ifd.A01 = EnumC40023Iyn.A00(c58462jc);
                                                    c39067Ifd.A00 = c58462jc;
                                                    c39067Ifd.A02 = c58462jc.A0Z(1672361201);
                                                    c39067Ifd.A00 = (I8F) c58462jc.A0L(3029410, I8F.class, -1548508359);
                                                    c39067Ifd.A01 = (I8F) c58462jc.A0L(954925063, I8F.class, -1548508359);
                                                    c39071Ifh = c39067Ifd;
                                                }
                                                arrayListA0t2.add(c39071Ifh);
                                            } catch (J05 e) {
                                                C18960nH.A0M("Survey Remix:", " %s %s: Question %s Initialization failed", e, "Survey Remix:", C41615JkV.A03, c58462jc.A0t(964289556));
                                                c41615JkV.A02.A00("remix_data_model_violation");
                                            }
                                        }
                                    }
                                } catch (J05 e2) {
                                    C18960nH.A0M("Survey Remix:", " %s %s: Unrecognized Question Type %s", e2, "Survey Remix:", C41615JkV.A03, c58462jc.A0h(EnumC39966Ixn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1891286049));
                                    c41615JkV.A02.A00("remix_invalid_survey_content");
                                }
                            }
                            if (!arrayListA0t2.isEmpty()) {
                                KH3 kh3 = new KH3();
                                kh3.A00 = i2;
                                kh3.A01 = ImmutableList.copyOf((Collection) arrayListA0t2);
                                return kh3;
                            }
                        }
                    }
                }
            }
        }
        return null;
        int i6 = i6 + 1;
        int i7 = i7 + 1;
    }
}
