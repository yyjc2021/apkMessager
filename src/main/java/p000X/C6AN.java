package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.6AN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AN implements InterfaceC163187k2 {
    public FbUserSession A00;
    public C6AO A01;

    public static final C194969Hl A00(FbUserSession fbUserSession, C153587Fx c153587Fx) throws NoSuchMethodException, SecurityException {
        Integer num;
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1X(C1CO.A08(), 2342167471782254170L)) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator<E> it = c153587Fx.A07("code_blocks", C153577Fw.class).iterator();
        while (it.hasNext()) {
            sbA0k.append(AbstractC93734aB.A19("content", AbstractC93744aC.A11(it)));
        }
        String strA03 = C24750yX.A03(sbA0k);
        String strA0B = c153587Fx.A0B("language");
        ImmutableList immutableListA07 = c153587Fx.A07("code_blocks", C153577Fw.class);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA07);
        Iterator<E> it2 = immutableListA07.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObjectA11 = AbstractC93744aC.A11(it2);
            String strA19 = AbstractC93734aB.A19("content", jSONObjectA11);
            switch (((EnumC40008IyX) AbstractC93754aD.A0j(EnumC40008IyX.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "type", jSONObjectA11)).ordinal()) {
                case 1:
                    num = C0RG.A01;
                    break;
                case 2:
                    num = C0RG.A0Y;
                    break;
                case 3:
                    num = C0RG.A0C;
                    break;
                case 4:
                    num = C0RG.A0j;
                    break;
                case 5:
                    num = C0RG.A0N;
                    break;
                default:
                    num = C0RG.A00;
                    break;
            }
            C24750yX.A0G(num, 2);
            C40939JYt c40939JYt = new C40939JYt();
            c40939JYt.A01 = strA19;
            c40939JYt.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c40939JYt);
        }
        KOQ koq = new KOQ();
        koq.A00 = strA03;
        koq.A01 = strA0B;
        koq.A02 = arrayListA1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C194969Hl(koq, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C194969Hl A01(C7GK c7gk) throws NoSuchMethodException, SecurityException {
        C7GH c7gh;
        AbstractC187648sH abstractC187648sHA02;
        String strA0W;
        Uri uriA04;
        C7A7 c7a7;
        String strA0W2;
        AbstractC187648sH abstractC187648sH;
        String strOptString;
        String strA0W3;
        ImmutableList immutableListA07 = c7gk.A07("items", C7GJ.class);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListA07.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) it.next();
            if (AbstractC93754aD.A01(abstractC187648sH2) == 1938864212 && (abstractC187648sHA02 = (c7gh = new C7GH(abstractC187648sH2.A00)).A02(C7GF.class, "preview_image")) != null && (strA0W = AbstractC93764aE.A0W(new C7A9(abstractC187648sHA02.A00))) != null) {
                try {
                    Uri uriA042 = C0C4.A04(strA0W);
                    if (uriA042 != null) {
                        AbstractC187648sH abstractC187648sHA022 = c7gh.A02(C7GE.class, "full_image");
                        C7A9 c7a9 = abstractC187648sHA022 != null ? new C7A9(abstractC187648sHA022.A00) : null;
                        Uri uriA043 = null;
                        if (c7a9 != null && (strA0W3 = AbstractC93764aE.A0W(c7a9)) != null) {
                            try {
                                uriA043 = C0C4.A04(strA0W3);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                uriA043 = null;
                            }
                        }
                        AbstractC187648sH abstractC187648sHA023 = c7gh.A02(C7GG.class, Property.SYMBOL_Z_ORDER_SOURCE);
                        if (abstractC187648sHA023 != null) {
                            JSONObject jSONObject = abstractC187648sHA023.A00;
                            if (jSONObject.isNull("source_url") || (strOptString = jSONObject.optString("source_url")) == null) {
                                uriA04 = null;
                            } else {
                                uriA04 = null;
                                try {
                                    uriA04 = C0C4.A04(strOptString);
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                }
                            }
                            AbstractC187648sH abstractC187648sHA024 = c7gh.A02(C7GG.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            if (abstractC187648sHA024 != null) {
                                JSONObject jSONObjectOptJSONObject = abstractC187648sHA024.A00.optJSONObject("favicon");
                                if (jSONObjectOptJSONObject != null) {
                                    try {
                                        abstractC187648sH = (AbstractC187648sH) C7GI.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                                    } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                                        AbstractC187648sH.A02 = e;
                                    }
                                    c7a7 = abstractC187648sH != null ? new C7A7(abstractC187648sH.A00) : null;
                                }
                            } else {
                                c7a7 = null;
                            }
                            Uri uriA044 = null;
                            if (c7a7 != null && (strA0W2 = AbstractC93764aE.A0W(c7a7)) != null) {
                                try {
                                    uriA044 = C0C4.A04(strA0W2);
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                    uriA044 = null;
                                }
                            }
                            AbstractC187648sH abstractC187648sHA025 = c7gh.A02(C7GF.class, "preview_image");
                            Integer numA0X = abstractC187648sHA025 != null ? AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_WIDTH, new C7A9(abstractC187648sHA025.A00).A00) : null;
                            AbstractC187648sH abstractC187648sHA026 = c7gh.A02(C7GF.class, "preview_image");
                            Integer numA0X2 = abstractC187648sHA026 != null ? AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_HEIGHT, new C7A9(abstractC187648sHA026.A00).A00) : null;
                            AbstractC187648sH abstractC187648sHA027 = c7gh.A02(C7GG.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            String strA0c = abstractC187648sHA027 != null ? AbstractC93764aE.A0c("source_display_name", abstractC187648sHA027.A00) : null;
                            AbstractC187648sH abstractC187648sHA028 = c7gh.A02(C7GG.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            String strA0c2 = abstractC187648sHA028 != null ? AbstractC93764aE.A0c("source_subtitle", abstractC187648sHA028.A00) : null;
                            Long lA0Z = AbstractC93744aC.A0Z("attachment_fbid", c7gh.A00);
                            C23907BQk c23907BQk = new C23907BQk();
                            c23907BQk.A03 = uriA042;
                            c23907BQk.A05 = numA0X;
                            c23907BQk.A04 = numA0X2;
                            c23907BQk.A00 = uriA043;
                            c23907BQk.A08 = strA0c;
                            c23907BQk.A07 = strA0c2;
                            c23907BQk.A02 = uriA04;
                            c23907BQk.A01 = uriA044;
                            c23907BQk.A06 = lA0Z;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c23907BQk);
                        }
                    }
                } catch (SecurityException | UnsupportedOperationException unused4) {
                }
            }
        }
        if (arrayListA0t.isEmpty()) {
            return null;
        }
        return new C194969Hl(arrayListA0t, 3);
    }

    public static final C194969Hl A02(C7GR c7gr) throws NoSuchMethodException, SecurityException {
        InterfaceC21909AcT interfaceC21909AcTA00;
        C130906Du c130906Du;
        C188558ug c188558ug;
        EnumC188568uh enumC188568uhA0D;
        Uri uriA04;
        Uri uriA042;
        ImmutableList immutableListA07 = c7gr.A07("items", C7GQ.class);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListA07.iterator();
        while (it.hasNext()) {
            C7GU c7gu = new C7GU(AbstractC93744aC.A11(it));
            C7GS c7gs = (C7GS) c7gu.A02(C7GS.class, "data");
            C130906Du c130906Du2 = null;
            c130906Du2 = null;
            AbstractC187648sH abstractC187648sHA02 = c7gu.A02(C7GT.class, "default_cta");
            if (abstractC187648sHA02 != null && (enumC188568uhA0D = (c188558ug = new C188558ug(abstractC187648sHA02.A00)).A0D()) != null) {
                String strA0A = c188558ug.A0A("target_id");
                EnumC125845w6 enumC125845w6A00 = C6DK.A00(c188558ug);
                String strA0A2 = c188558ug.A0A("action_url");
                String strA0A3 = c188558ug.A0A("native_url");
                String strA0u = AbstractC93754aD.A0u(Locale.ROOT, C24750yX.A03(enumC188568uhA0D));
                Long lA0c = strA0A != null ? C18O.A0c(strA0A) : null;
                if (strA0A2 == null || strA0A2.length() == 0) {
                    uriA04 = null;
                } else {
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0A2);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                if (strA0A3 == null || strA0A3.length() == 0) {
                    uriA042 = null;
                } else {
                    uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(strA0A3);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
                c130906Du2 = new C130906Du(uriA04, uriA042, enumC125845w6A00, null, lA0c, strA0u);
            }
            if (c7gs != null) {
                if (AbstractC93754aD.A01(c7gs) == -1409607813) {
                    C139186fT c139186fTA00 = C6AJ.A00(new C7A3(c7gs.A00));
                    if (c139186fTA00 != null) {
                        List<C186418px> list = c139186fTA00.A08;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                        for (C186418px c186418px : list) {
                            InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) c186418px.A00;
                            if ((interfaceC1519178w instanceof C130906Du) && (c130906Du = (C130906Du) interfaceC1519178w) != null) {
                                C130906Du c130906Du3 = new C130906Du(c130906Du.A00, c130906Du.A01, c130906Du.A02, c130906Du.A04, c130906Du.A05, AbstractC93754aD.A0u(Locale.ROOT, c130906Du.A06));
                                String str = c186418px.A02;
                                EnumC78663l7 enumC78663l7 = (EnumC78663l7) c186418px.A01;
                                C24750yX.A0G(str, 0);
                                c186418px = new C186418px(enumC78663l7, c130906Du3, str);
                            }
                            arrayListA1R.add(c186418px);
                        }
                        C139816gW c139816gW = c139186fTA00.A04;
                        InterfaceC22064Af0 interfaceC22064Af0 = c139186fTA00.A05;
                        String str2 = c139186fTA00.A07;
                        int i = c139186fTA00.A01;
                        String str3 = c139186fTA00.A06;
                        int i2 = c139186fTA00.A00;
                        C186328po c186328po = c139186fTA00.A03;
                        Uri uri = c139186fTA00.A02;
                        boolean z = c139186fTA00.A09;
                        C18O.A1M(str2, 2, str3);
                        interfaceC21909AcTA00 = new C139186fT(uri, c186328po, c139816gW, interfaceC22064Af0, str2, str3, arrayListA1R, i, i2, z);
                        arrayListA0t.add(new C186318pn(c130906Du2, interfaceC21909AcTA00));
                    }
                } else if (AbstractC93754aD.A01(c7gs) == -204032965) {
                    interfaceC21909AcTA00 = C6AI.A01.A00(new C153557Fu(c7gs.A00));
                    arrayListA0t.add(new C186318pn(c130906Du2, interfaceC21909AcTA00));
                }
            }
        }
        return new C194969Hl(arrayListA0t, 2);
    }

    public static final C194969Hl A03(C7GW c7gw) throws NoSuchMethodException, SecurityException {
        C188558ug c188558ug;
        EnumC188568uh enumC188568uhA0D;
        Uri uriA04;
        Uri uriA042;
        C130906Du c130906Du;
        ImmutableList immutableListA07 = c7gw.A07("items", C7GV.class);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListA07.iterator();
        while (it.hasNext()) {
            C7GU c7gu = new C7GU(AbstractC93744aC.A11(it));
            C7GS c7gs = (C7GS) c7gu.A02(C7GS.class, "data");
            InterfaceC21909AcT interfaceC21909AcTA00 = null;
            if (c7gs != null) {
                C7A3 c7a3 = AbstractC93754aD.A01(c7gs) != -1409607813 ? null : new C7A3(c7gs.A00);
                C153557Fu c153557Fu = AbstractC93754aD.A01(c7gs) != -204032965 ? null : new C153557Fu(c7gs.A00);
                if (c7a3 != null) {
                    C139186fT c139186fTA00 = C6AJ.A00(c7a3);
                    if (c139186fTA00 != null) {
                        List<C186418px> list = c139186fTA00.A08;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                        for (C186418px c186418px : list) {
                            InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) c186418px.A00;
                            if ((interfaceC1519178w instanceof C130906Du) && (c130906Du = (C130906Du) interfaceC1519178w) != null) {
                                C130906Du c130906Du2 = new C130906Du(c130906Du.A00, c130906Du.A01, c130906Du.A02, c130906Du.A04, c130906Du.A05, AbstractC93754aD.A0u(Locale.ROOT, c130906Du.A06));
                                String str = c186418px.A02;
                                EnumC78663l7 enumC78663l7 = (EnumC78663l7) c186418px.A01;
                                C24750yX.A0G(str, 0);
                                c186418px = new C186418px(enumC78663l7, c130906Du2, str);
                            }
                            arrayListA1R.add(c186418px);
                        }
                        C139816gW c139816gW = c139186fTA00.A04;
                        InterfaceC22064Af0 interfaceC22064Af0 = c139186fTA00.A05;
                        String str2 = c139186fTA00.A07;
                        int i = c139186fTA00.A01;
                        String str3 = c139186fTA00.A06;
                        int i2 = c139186fTA00.A00;
                        C186328po c186328po = c139186fTA00.A03;
                        Uri uri = c139186fTA00.A02;
                        boolean z = c139186fTA00.A09;
                        C18O.A1M(str2, 2, str3);
                        interfaceC21909AcTA00 = new C139186fT(uri, c186328po, c139816gW, interfaceC22064Af0, str2, str3, arrayListA1R, i, i2, z);
                    }
                } else if (c153557Fu != null) {
                    interfaceC21909AcTA00 = C6AI.A01.A00(c153557Fu);
                }
                interfaceC21909AcTA00 = interfaceC21909AcTA00;
            }
            C130906Du c130906Du3 = null;
            c130906Du3 = null;
            AbstractC187648sH abstractC187648sHA02 = c7gu.A02(C7GT.class, "default_cta");
            if (abstractC187648sHA02 != null && (enumC188568uhA0D = (c188558ug = new C188558ug(abstractC187648sHA02.A00)).A0D()) != null) {
                String strA0A = c188558ug.A0A("target_id");
                EnumC125845w6 enumC125845w6A00 = C6DK.A00(c188558ug);
                String strA0A2 = c188558ug.A0A("action_url");
                String strA0A3 = c188558ug.A0A("native_url");
                String strA0u = AbstractC93754aD.A0u(Locale.ROOT, C24750yX.A03(enumC188568uhA0D));
                Long lA0c = strA0A != null ? C18O.A0c(strA0A) : null;
                if (strA0A2 == null || strA0A2.length() == 0) {
                    uriA04 = null;
                } else {
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0A2);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                if (strA0A3 == null || strA0A3.length() == 0) {
                    uriA042 = null;
                } else {
                    uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(strA0A3);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
                c130906Du3 = new C130906Du(uriA04, uriA042, enumC125845w6A00, null, lA0c, strA0u);
            }
            if (interfaceC21909AcTA00 != null) {
                arrayListA0t.add(new C186318pn(c130906Du3, interfaceC21909AcTA00));
            }
        }
        return new C194969Hl(arrayListA0t, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final C194969Hl A04(C153627Gb c153627Gb) throws NoSuchMethodException, SecurityException {
        ?? A0t;
        String strA0W;
        ImmutableList immutableListA06 = c153627Gb.A06("inline_latex", C7GZ.class);
        if (immutableListA06 != null) {
            A0t = AnonymousClass001.A0t();
            Iterator it = immutableListA06.iterator();
            while (it.hasNext()) {
                C7GC c7gc = new C7GC(AbstractC93744aC.A11(it));
                String strA0B = c7gc.A0B("latex_expression");
                AbstractC187648sH abstractC187648sHA02 = c7gc.A02(C7GB.class, "latex_image");
                C7A9 c7a9 = abstractC187648sHA02 != null ? new C7A9(abstractC187648sHA02.A00) : null;
                Uri uriA04 = null;
                if (c7a9 != null && (strA0W = AbstractC93764aE.A0W(c7a9)) != null) {
                    try {
                        uriA04 = C0C4.A04(strA0W);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                AbstractC187648sH abstractC187648sHA022 = c7gc.A02(C7GB.class, "latex_image");
                C7A9 c7a92 = abstractC187648sHA022 != null ? new C7A9(abstractC187648sHA022.A00) : null;
                Integer numA0X = null;
                Integer numA0X2 = c7a92 != null ? AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_HEIGHT, c7a92.A00) : null;
                AbstractC187648sH abstractC187648sHA023 = c7gc.A02(C7GB.class, "latex_image");
                if (abstractC187648sHA023 != null) {
                    numA0X = AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_WIDTH, new C7A9(abstractC187648sHA023.A00).A00);
                }
                JSONObject jSONObject = c7gc.A00;
                Long lA0Z = AbstractC93744aC.A0Z("attachment_fbid", jSONObject);
                Float fA0U = AbstractC93744aC.A0U("font_height", jSONObject);
                Float fA0U2 = AbstractC93744aC.A0U("padding", jSONObject);
                C40344JAn c40344JAn = new C40344JAn();
                c40344JAn.A06 = "MsgrRichResponseRichTextComponent";
                c40344JAn.A07 = strA0B;
                c40344JAn.A00 = uriA04;
                c40344JAn.A03 = numA0X2;
                c40344JAn.A04 = numA0X;
                c40344JAn.A05 = lA0Z;
                c40344JAn.A01 = fA0U;
                c40344JAn.A02 = fA0U2;
                C155057Ma c155057Ma = new C155057Ma();
                c155057Ma.A00 = c40344JAn;
                c155057Ma.A01 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A0t.add(c155057Ma);
            }
        } else {
            A0t = C17700kr.A00;
        }
        return new C194969Hl(new C40937JYr(c153627Gb.A0B("text"), A0t), 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // p000X.InterfaceC163187k2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) throws NoSuchMethodException, SecurityException {
        Object objA04;
        ArrayList arrayListA07;
        C194969Hl c194969HlA04;
        C24750yX.A0G(interfaceC165277nf, 0);
        C9DZ c9dzAAJ = interfaceC165277nf.AAJ();
        if (c9dzAAJ == null) {
            return null;
        }
        C7G9 c7g9 = (C7G9) c9dzAAJ.A02(C7G9.class, "streaming_action");
        if (c7g9 != null) {
            if (AbstractC93754aD.A01(c7g9) == -151368484) {
                JSONObject jSONObject = c7g9.A00;
                new C7G0(jSONObject);
                if (AbstractC93754aD.A01(c7g9) == -151368484) {
                    Iterator it = new C7G0(jSONObject).A07("insertions", C153607Fz.class).iterator();
                    while (it.hasNext()) {
                        C7G7 c7g7 = new C7G7(AbstractC93744aC.A11(it));
                        AbstractC187648sH abstractC187648sHA02 = c7g7.A02(C7G6.class, "template_data");
                        Preconditions.checkNotNull(abstractC187648sHA02);
                        C24750yX.A0C(abstractC187648sHA02);
                        if (AbstractC93744aC.A01(abstractC187648sHA02) == 549834224) {
                            c194969HlA04 = A04(new C153627Gb(abstractC187648sHA02.A00));
                        } else if (AbstractC93744aC.A01(abstractC187648sHA02) == -991897443) {
                            c194969HlA04 = A1a.A00.A00(this.A00, new C7GA(abstractC187648sHA02.A00));
                        } else if (AbstractC93744aC.A01(abstractC187648sHA02) == -623294970) {
                            c194969HlA04 = A00(this.A00, new C153587Fx(abstractC187648sHA02.A00));
                        } else if (AbstractC93744aC.A01(abstractC187648sHA02) == 1575959083) {
                            c194969HlA04 = A01(new C7GK(abstractC187648sHA02.A00));
                        } else if (AbstractC93744aC.A01(abstractC187648sHA02) == 11223231) {
                            c194969HlA04 = A02(new C7GR(abstractC187648sHA02.A00));
                        } else if (AbstractC93744aC.A01(abstractC187648sHA02) == -1868496628) {
                            c194969HlA04 = C157937as.A00.A00(new C153517Fq(abstractC187648sHA02.A00));
                        } else if (AbstractC93744aC.A01(abstractC187648sHA02) == 1556997072) {
                            c194969HlA04 = A03(new C7GW(abstractC187648sHA02.A00));
                        }
                        if (c194969HlA04 != null) {
                            C6AO c6ao = this.A01;
                            String strA0B = c7g7.A0B("response_id");
                            String strA0B2 = c7g7.A0B("section_id");
                            int iA08 = C18N.A08(C273418w.A09(c6ao.A01), 36606826602635257L);
                            List list = c6ao.A03;
                            if (list.size() >= iA08 && iA08 != 0) {
                                Object obj = list.get(0);
                                C24750yX.A0G(obj, 0);
                                c6ao.A02.remove(obj);
                                list.remove(obj);
                            }
                            HashMap map = c6ao.A02;
                            if (!map.containsKey(strA0B)) {
                                map.put(strA0B, C18N.A10());
                                list.add(strA0B);
                            }
                            Map map2 = (Map) map.get(strA0B);
                            if (map2 != null) {
                                map2.put(strA0B2, c194969HlA04);
                            }
                        }
                    }
                }
            } else if (AbstractC93744aC.A01(c7g9) == -1643519823) {
                JSONObject jSONObject2 = c7g9.A00;
                new C153597Fy(jSONObject2);
                if (AbstractC93744aC.A01(c7g9) == -1643519823) {
                    String strA0B3 = new C153597Fy(jSONObject2).A0B("response_id");
                    C6AO c6ao2 = this.A01;
                    c6ao2.A02.remove(strA0B3);
                    c6ao2.A03.remove(strA0B3);
                }
            }
        }
        C9DC c9dcA0D = c9dzAAJ.A0D();
        if (c9dcA0D != null) {
            arrayListA07 = C24750yX.A07(new C194969Hl(c9dcA0D));
        } else {
            ImmutableList immutableListA07 = c9dzAAJ.A07("sections", C7G8.class);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = immutableListA07.iterator();
            while (it2.hasNext()) {
                C7G5 c7g5 = (C7G5) C1519278x.A00(it2);
                if (c7g5 != null) {
                    if (AbstractC93744aC.A01(c7g5) != -1731473031) {
                        if (AbstractC93754aD.A01(c7g5) == 549834224) {
                            objA04 = A04(new C153627Gb(c7g5.A00));
                        } else if (AbstractC93744aC.A01(c7g5) == -991897443) {
                            objA04 = A1a.A00.A00(this.A00, new C7GA(c7g5.A00));
                        } else if (AbstractC93744aC.A01(c7g5) == 1575959083) {
                            objA04 = A01(new C7GK(c7g5.A00));
                        } else if (AbstractC93744aC.A01(c7g5) == -623294970) {
                            objA04 = A00(this.A00, new C153587Fx(c7g5.A00));
                        } else if (AbstractC93744aC.A01(c7g5) == 11223231) {
                            objA04 = A02(new C7GR(c7g5.A00));
                        } else if (AbstractC93744aC.A01(c7g5) == -1868496628) {
                            objA04 = C157937as.A00.A00(new C153517Fq(c7g5.A00));
                        } else if (AbstractC93744aC.A01(c7g5) == 1556997072) {
                            objA04 = A03(new C7GW(c7g5.A00));
                        }
                        if (objA04 == null) {
                            arrayListA0t.add(objA04);
                        }
                    } else {
                        C7G4 c7g4 = new C7G4(c7g5.A00);
                        C6AO c6ao3 = this.A01;
                        String strA0B4 = c7g4.A0B("response_id");
                        String strA0B5 = c7g4.A0B("section_id");
                        Map map3 = (Map) c6ao3.A02.get(strA0B4);
                        if (map3 != null) {
                            objA04 = map3.get(strA0B5);
                            if (objA04 == null) {
                            }
                        }
                    }
                }
            }
            boolean zIsEmpty = arrayListA0t.isEmpty();
            arrayListA07 = arrayListA0t;
            if (zIsEmpty) {
                return null;
            }
        }
        return new C142726lw(arrayListA07);
    }
}
