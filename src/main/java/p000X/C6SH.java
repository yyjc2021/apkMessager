package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.6SH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6SH {
    public static final C6SH A00 = new C6SH();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5 A[PHI: r0
      0x00e5: PHI (r0v35 X.AcT) = (r0v27 X.AcT), (r0v39 X.AcT) binds: [B:93:0x01a0, B:155:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C186288pk A00(C6DJ c6dj, String str, List list, boolean z) throws NoSuchMethodException, SecurityException {
        C7AH c7ahA0D;
        String strA0A;
        String strA0A2;
        Uri uriA00;
        EnumC198339Yo enumC198339Yo;
        InterfaceC21909AcT c149956yZ;
        EnumC25996CMq enumC25996CMq;
        AbstractC187648sH abstractC187648sH;
        C7GM c7gmA0D;
        AbstractC187648sH abstractC187648sH2;
        C130906Du c130906Du;
        AbstractC187648sH abstractC187648sHA02;
        C188558ug c188558ug;
        EnumC188568uh enumC188568uhA0D;
        Uri uriA04;
        Uri uriA042;
        InterfaceC165277nf interfaceC165277nfA0H;
        C24750yX.A0G(list, 1);
        int i = 0;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        ArrayList arrayList = null;
        if (interfaceC114275YqBPU != 0 && interfaceC114275YqBPU.AgD() != null) {
            C139056fG c139056fGAgD = interfaceC114275YqBPU.AgD();
            ArrayList arrayList2 = new ArrayList();
            if (c139056fGAgD != null) {
                if (c139056fGAgD.A0D() != null) {
                    C7GM c7gmA0D2 = c139056fGAgD.A0D();
                    if (c7gmA0D2 != null) {
                        ImmutableList immutableListA07 = c7gmA0D2.A07("list", C7GL.class);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA07);
                        Iterator<E> it = immutableListA07.iterator();
                        while (it.hasNext()) {
                            AbstractC187648sH abstractC187648sH3 = (AbstractC187648sH) it.next();
                            arrayListA1R.add(abstractC187648sH3 != null ? new C139066fH(abstractC187648sH3.A00) : null);
                        }
                        arrayList2.addAll(arrayListA1R);
                        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (it2.next() != null) {
                                    arrayList = arrayList2;
                                    break;
                                }
                            }
                        }
                    }
                } else if (c139056fGAgD.A0E() != null) {
                    C139066fH c139066fHA0E = c139056fGAgD.A0E();
                    if (c139066fHA0E != null && c139066fHA0E.A0H() != null) {
                        arrayList2.add(c139056fGAgD.A0E());
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList = arrayList2;
                        break;
                    }
                    arrayList = arrayList2;
                    break;
                }
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (interfaceC114275YqBPU != 0) {
                EnumC138776ej enumC138776ej = (EnumC138776ej) ((AbstractC187648sH) interfaceC114275YqBPU).A09("layout_type", EnumC138776ej.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                C139056fG c139056fGAgD2 = interfaceC114275YqBPU.AgD();
                if (c139056fGAgD2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        C139066fH c139066fH = (C139066fH) next;
                        if (c139066fH == null || (interfaceC165277nfA0H = c139066fH.A0H()) == null) {
                            if (enumC138776ej != null) {
                                int iOrdinal = enumC138776ej.ordinal();
                                if (iOrdinal == 5) {
                                    C7GM c7gmA0D3 = c139056fGAgD2.A0D();
                                    if (c7gmA0D3 == null || (abstractC187648sH = (AbstractC187648sH) c7gmA0D3.A07("list", C7GL.class).get(i)) == null) {
                                        c7ahA0D = null;
                                    } else {
                                        c7ahA0D = new C139066fH(abstractC187648sH.A00).A0D();
                                        if (c7ahA0D == null || (strA0A = c7ahA0D.A0A("title")) == null) {
                                        }
                                        strA0A2 = c7ahA0D == null ? c7ahA0D.A0A("subtitle") : null;
                                        if (strA0A.length() == 0 || (strA0A2 != null && strA0A2.length() != 0)) {
                                            uriA00 = C6S9.A00(c7ahA0D);
                                            if (c7ahA0D != null || (enumC25996CMq = (EnumC25996CMq) c7ahA0D.A09("favicon_style", EnumC25996CMq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null) {
                                                enumC198339Yo = EnumC198339Yo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                c149956yZ = new C149956yZ(uriA00 != null ? new BTI(uriA00, enumC198339Yo) : null, EnumC198289Yj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, strA0A, strA0A2);
                                                if (c149956yZ == null) {
                                                }
                                            } else {
                                                int iOrdinal2 = enumC25996CMq.ordinal();
                                                if (iOrdinal2 == 1) {
                                                    enumC198339Yo = EnumC198339Yo.SQUARE;
                                                } else if (iOrdinal2 == 2) {
                                                    enumC198339Yo = EnumC198339Yo.CIRCLE;
                                                }
                                                c149956yZ = new C149956yZ(uriA00 != null ? new BTI(uriA00, enumC198339Yo) : null, EnumC198289Yj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, strA0A, strA0A2);
                                                if (c149956yZ == null) {
                                                }
                                            }
                                        }
                                    }
                                    strA0A = "";
                                    if (c7ahA0D == null) {
                                    }
                                    if (strA0A.length() == 0) {
                                    }
                                    uriA00 = C6S9.A00(c7ahA0D);
                                    if (c7ahA0D != null) {
                                        enumC198339Yo = EnumC198339Yo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                        c149956yZ = new C149956yZ(uriA00 != null ? new BTI(uriA00, enumC198339Yo) : null, EnumC198289Yj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, strA0A, strA0A2);
                                        if (c149956yZ == null) {
                                        }
                                    }
                                } else if (iOrdinal == 2 && (c7gmA0D = c139056fGAgD2.A0D()) != null && (abstractC187648sH2 = (AbstractC187648sH) c7gmA0D.A07("list", C7GL.class).get(i)) != null) {
                                    c149956yZ = C6S9.A01.A06(new C139066fH(abstractC187648sH2.A00));
                                    if (c149956yZ == null) {
                                        if (z) {
                                            c130906Du = null;
                                        } else {
                                            if (c139066fH == null || (abstractC187648sHA02 = c139066fH.A02(C139196fU.class, "default_cta")) == null || (enumC188568uhA0D = (c188558ug = new C188558ug(abstractC187648sHA02.A00)).A0D()) == null) {
                                                c130906Du = null;
                                            } else {
                                                String strA0A3 = c188558ug.A0A("target_id");
                                                EnumC125845w6 enumC125845w6A00 = C6DK.A00(c188558ug);
                                                String strA0A4 = c188558ug.A0A("action_url");
                                                String strA0A5 = c188558ug.A0A("native_url");
                                                String string = enumC188568uhA0D.toString();
                                                C24750yX.A0C(string);
                                                Locale locale = Locale.ROOT;
                                                C24750yX.A0D(locale);
                                                String lowerCase = string.toLowerCase(locale);
                                                C24750yX.A0C(lowerCase);
                                                Long lA0c = strA0A3 != null ? C18O.A0c(strA0A3) : null;
                                                if (strA0A4 == null || strA0A4.length() == 0) {
                                                    uriA04 = null;
                                                } else {
                                                    try {
                                                        uriA04 = C0C4.A04(strA0A4);
                                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                                        uriA04 = null;
                                                    }
                                                }
                                                if (strA0A5 == null || strA0A5.length() == 0) {
                                                    uriA042 = null;
                                                } else {
                                                    try {
                                                        uriA042 = C0C4.A04(strA0A5);
                                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                                        uriA042 = null;
                                                    }
                                                }
                                                c130906Du = new C130906Du(uriA04, uriA042, enumC125845w6A00, null, lA0c, lowerCase);
                                            }
                                        }
                                        arrayList3.add(new C186318pn(c130906Du, c149956yZ));
                                    }
                                }
                            }
                            C18960nH.A0E(str, "Failed to adapt custom template data");
                        } else {
                            Iterator it4 = list.iterator();
                            while (it4.hasNext()) {
                                c149956yZ = ((InterfaceC163187k2) it4.next()).A4m(interfaceC165277nfA0H);
                                if (c149956yZ != null) {
                                    break;
                                }
                            }
                            if (enumC138776ej != null) {
                            }
                            C18960nH.A0E(str, "Failed to adapt custom template data");
                        }
                        i = i2;
                    }
                    if (!arrayList3.isEmpty()) {
                        return new C186288pk(arrayList3, 5);
                    }
                }
            }
            throw AnonymousClass001.A0O();
        }
        return null;
    }
}
