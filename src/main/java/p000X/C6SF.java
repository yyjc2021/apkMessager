package p000X;

import android.net.Uri;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.location.platform.api.Location;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.6SF */
/* loaded from: classes4.dex */
public final class C6SF {
    public static final C6SG A00 = new C6SG();

    private final C40344JAn A00(Uri uri, C153127Ed c153127Ed, String str, double d, double d2) {
        Integer numA0X;
        int iHashCode;
        String strA0X = AnonymousClass001.A0X(this);
        C24750yX.A0C(strA0X);
        Integer numA0X2 = null;
        if (c153127Ed != null) {
            JSONObject jSONObject = c153127Ed.A00;
            numA0X = AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_HEIGHT, jSONObject);
            numA0X2 = AbstractC93744aC.A0X(Property.ICON_TEXT_FIT_WIDTH, jSONObject);
            iHashCode = c153127Ed.hashCode();
        } else {
            numA0X = null;
            iHashCode = 0;
        }
        Long lA0l = C18N.A0l(iHashCode);
        Float fValueOf = Float.valueOf((float) d);
        Float fValueOf2 = Float.valueOf((float) d2);
        C40344JAn c40344JAn = new C40344JAn();
        c40344JAn.A06 = strA0X;
        c40344JAn.A07 = str;
        c40344JAn.A00 = uri;
        c40344JAn.A03 = numA0X;
        c40344JAn.A04 = numA0X2;
        c40344JAn.A05 = lA0l;
        c40344JAn.A01 = fValueOf;
        c40344JAn.A02 = fValueOf2;
        return c40344JAn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.7Mb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.7MY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.7Ma, java.lang.Object] */
    private final C42860KOi A01(C153117Ec c153117Ec) throws NoSuchMethodException, SecurityException {
        ?? A0t;
        C7MZ c7mz;
        ImmutableList immutableListA06 = c153117Ec.A06("inline_entities", C153107Eb.class);
        if (immutableListA06 != null) {
            A0t = AnonymousClass001.A0t();
            Iterator it = immutableListA06.iterator();
            while (it.hasNext()) {
                C7FE c7fe = new C7FE(AbstractC93744aC.A11(it));
                String strA0B = c7fe.A0B("key");
                AbstractC187648sH abstractC187648sHA02 = c7fe.A02(C7FD.class, "metadata");
                Preconditions.checkNotNull(abstractC187648sHA02);
                C24750yX.A0C(abstractC187648sHA02);
                if (AbstractC93744aC.A01(abstractC187648sHA02) != -1885771699) {
                    AbstractC187648sH abstractC187648sHA022 = c7fe.A02(C7FD.class, "metadata");
                    if (AbstractC93764aE.A02(abstractC187648sHA022) != 1254643162) {
                        AbstractC187648sH abstractC187648sHA023 = c7fe.A02(C7FD.class, "metadata");
                        if (AbstractC93764aE.A02(abstractC187648sHA023) != 2062462045) {
                            AbstractC187648sH abstractC187648sHA024 = c7fe.A02(C7FD.class, "metadata");
                            if (AbstractC93764aE.A02(abstractC187648sHA024) == -1508145519) {
                                new C7EJ(abstractC187648sHA024.A00);
                                AbstractC187648sH abstractC187648sHA025 = c7fe.A02(C7FD.class, "metadata");
                                if (AbstractC93764aE.A02(abstractC187648sHA025) == -1508145519) {
                                    String strA0A = new C7EJ(abstractC187648sHA025.A00).A0A("android_deeplink_url");
                                    if (strA0A == null) {
                                        strA0A = "";
                                    }
                                    String strA0B2 = c7fe.A0B("key");
                                    C7MZ c7mz2 = new C7MZ();
                                    c7mz2.A00 = strA0A;
                                    c7mz2.A01 = strA0B2;
                                    c7mz = c7mz2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    A0t.add(c7mz);
                                }
                            }
                        } else {
                            new C7FG(abstractC187648sHA023.A00);
                            AbstractC187648sH abstractC187648sHA026 = c7fe.A02(C7FD.class, "metadata");
                            if (AbstractC93764aE.A02(abstractC187648sHA026) == 2062462045) {
                                C7FG c7fg = new C7FG(abstractC187648sHA026.A00);
                                String strA0B3 = c7fg.A0B("entity");
                                ImmutableList immutableListA07 = c7fg.A07("prompts", C7FF.class);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                Iterator it2 = immutableListA07.iterator();
                                while (it2.hasNext()) {
                                    JSONObject jSONObjectA11 = AbstractC93744aC.A11(it2);
                                    String strA19 = AbstractC93734aB.A19("prompt_id", jSONObjectA11);
                                    String strA192 = AbstractC93734aB.A19("prompt", jSONObjectA11);
                                    C7TP c7tp = new C7TP();
                                    c7tp.A00 = strA19;
                                    c7tp.A01 = strA192;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0t.add(c7tp);
                                }
                                String strA0s = AbstractC93754aD.A0s(c7fg.A09("entity_type", PhF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
                                C7TQ c7tq = new C7TQ();
                                c7tq.A00 = strA0B3;
                                c7tq.A02 = arrayListA0t;
                                c7tq.A01 = strA0s;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                ?? c155067Mb = new C155067Mb();
                                c155067Mb.A00 = c7tq;
                                c155067Mb.A01 = strA0B;
                                c7mz = c155067Mb;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                A0t.add(c7mz);
                            }
                        }
                    } else {
                        new C153327Ex(abstractC187648sHA022.A00);
                        AbstractC187648sH abstractC187648sHA027 = c7fe.A02(C7FD.class, "metadata");
                        if (AbstractC93764aE.A02(abstractC187648sHA027) == 1254643162) {
                            C153327Ex c153327Ex = new C153327Ex(abstractC187648sHA027.A00);
                            int iOptInt = c153327Ex.A00.optInt("reference_id");
                            String strA0B4 = c153327Ex.A0B("reference_title");
                            String strA0B5 = c153327Ex.A0B("reference_url");
                            String strA0A2 = c153327Ex.A0A("reference_display_name");
                            AbstractC187648sH abstractC187648sHA028 = c153327Ex.A02(C153317Ew.class, "reference_favicon");
                            C41767JnC c41767JnCA03 = A03(abstractC187648sHA028 != null ? new C153127Ed(abstractC187648sHA028.A00) : null);
                            JAT jat = new JAT();
                            jat.A00 = iOptInt;
                            jat.A03 = strA0B4;
                            jat.A04 = strA0B5;
                            jat.A02 = strA0A2;
                            jat.A01 = c41767JnCA03;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ?? c7my = new C7MY();
                            c7my.A00 = jat;
                            c7my.A01 = strA0B;
                            c7mz = c7my;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A0t.add(c7mz);
                        }
                    }
                } else {
                    new C7ET(abstractC187648sHA02.A00);
                    AbstractC187648sH abstractC187648sHA029 = c7fe.A02(C7FD.class, "metadata");
                    if (AbstractC93764aE.A02(abstractC187648sHA029) == -1885771699) {
                        C7ET c7et = new C7ET(abstractC187648sHA029.A00);
                        AbstractC187648sH abstractC187648sHA0210 = c7et.A02(C7ES.class, "latex_image");
                        Uri uriA00 = abstractC187648sHA0210 != null ? C6SG.A00(new C153127Ed(abstractC187648sHA0210.A00)) : null;
                        String strA0B6 = c7et.A0B("latex_expression");
                        AbstractC187648sH abstractC187648sHA0211 = c7et.A02(C7ES.class, "latex_image");
                        C153127Ed c153127Ed = abstractC187648sHA0211 != null ? new C153127Ed(abstractC187648sHA0211.A00) : null;
                        JSONObject jSONObject = c7et.A00;
                        C40344JAn c40344JAnA00 = A00(uriA00, c153127Ed, strA0B6, jSONObject.optDouble("font_height"), jSONObject.optDouble("padding"));
                        ?? c155057Ma = new C155057Ma();
                        c155057Ma.A00 = c40344JAnA00;
                        c155057Ma.A01 = strA0B;
                        c7mz = c155057Ma;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A0t.add(c7mz);
                    }
                }
            }
        } else {
            A0t = C17700kr.A00;
        }
        return new C42860KOi(new C40937JYr(c153117Ec.A0B("text"), A0t));
    }

    public static C41767JnC A02(AbstractC187648sH abstractC187648sH, String str) {
        return new C41767JnC(str, abstractC187648sH.A0A("url_fallback"), abstractC187648sH.A0A("mime_type"), r1.optInt(Property.ICON_TEXT_FIT_WIDTH), r1.optInt(Property.ICON_TEXT_FIT_HEIGHT), abstractC187648sH.A00.optLong("expiration_timestamp_ms"));
    }

    public static final C41767JnC A03(C153127Ed c153127Ed) {
        String strA0A;
        if (c153127Ed == null || (strA0A = c153127Ed.A0A("url")) == null) {
            return null;
        }
        return A02(c153127Ed, strA0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C42864KOm A04(C7ER c7er) {
        Integer num;
        boolean z;
        AbstractC187648sH abstractC187648sHA02;
        Enum enumA09 = c7er.A09("asset_query_status", EnumC39990IyF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (enumA09 != null) {
            String strA03 = C24750yX.A03(enumA09);
            if (strA03.equals("FETCHING")) {
                num = C0RG.A00;
            } else if (strA03.equals("FETCHED")) {
                num = C0RG.A01;
            } else {
                if (!strA03.equals("FAILED")) {
                    throw AnonymousClass001.A0L(strA03);
                }
                num = C0RG.A0C;
            }
        } else {
            num = null;
        }
        if (num != C0RG.A00) {
            z = num == C0RG.A0C;
        }
        AbstractC187648sH abstractC187648sHA022 = c7er.A02(C7EP.class, "preview_image");
        if (abstractC187648sHA022 != null) {
            C153127Ed c153127Ed = new C153127Ed(abstractC187648sHA022.A00);
            C41767JnC c41767JnCA02 = z ? A02(c153127Ed, c153127Ed.A0A("url")) : A03(c153127Ed);
            if (c41767JnCA02 != null && (abstractC187648sHA02 = c7er.A02(C7EO.class, "full_image")) != null) {
                C153127Ed c153127Ed2 = new C153127Ed(abstractC187648sHA02.A00);
                C41767JnC c41767JnCA022 = z ? A02(c153127Ed2, c153127Ed2.A0A("url")) : A03(c153127Ed2);
                if (c41767JnCA022 != null) {
                    AbstractC187648sH abstractC187648sHA023 = c7er.A02(C7EQ.class, Property.SYMBOL_Z_ORDER_SOURCE);
                    return new C42864KOm(c41767JnCA02, c41767JnCA022, abstractC187648sHA023 != null ? A05(new C7FB(abstractC187648sHA023.A00)) : null, num);
                }
            }
        }
        return null;
    }

    private final JZI A05(C7FB c7fb) {
        String strA0A = c7fb.A0A("source_display_name");
        String strA0A2 = c7fb.A0A("source_subtitle");
        String strA0A3 = c7fb.A0A("source_url");
        Uri uriA04 = null;
        if (strA0A3 != null) {
            try {
                uriA04 = C0C4.A04(strA0A3);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        AbstractC187648sH abstractC187648sHA02 = c7fb.A02(C7FA.class, "favicon");
        return new JZI(uriA04, A03(abstractC187648sHA02 != null ? new C153127Ed(abstractC187648sHA02.A00) : null), strA0A, strA0A2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:402:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0436 A[PHI: r0
      0x0436: PHI (r0v137 java.lang.String) = (r0v126 java.lang.String), (r0v139 java.lang.String) binds: [B:495:0x0434, B:493:0x0431] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0445 A[PHI: r0
      0x0445: PHI (r0v127 java.lang.String) = (r0v126 java.lang.String), (r0v137 java.lang.String), (r0v137 java.lang.String) binds: [B:495:0x0434, B:497:0x043d, B:499:0x0443] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0448 A[PHI: r0 r1
      0x0448: PHI (r0v136 java.lang.String) = (r0v127 java.lang.String), (r0v137 java.lang.String) binds: [B:501:0x0446, B:499:0x0443] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r1v40 java.lang.String) = (r1v37 java.lang.String), (r1v42 java.lang.String) binds: [B:501:0x0446, B:499:0x0443] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:604:0x07d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C41901JrM A06(C7FH c7fh, String str, List list) throws NoSuchMethodException, SecurityException {
        C42857KOf c42857KOf;
        Integer num;
        String strA0A;
        C7EW c7ewA0D;
        boolean z;
        String strOptString;
        Integer num2;
        Integer num3;
        Integer num4;
        int iOrdinal;
        Integer num5;
        int iOrdinal2;
        InterfaceC44494Kxb interfaceC44494KxbA01;
        JSONObject jSONObject = null;
        C7ED c7ed = AbstractC93744aC.A01(c7fh) != -1802682238 ? null : new C7ED(c7fh.A00);
        int iA01 = AbstractC93744aC.A01(c7fh);
        if (c7ed != null) {
            if (iA01 == -1802682238) {
                interfaceC44494KxbA01 = new C42859KOh(new C7ED(c7fh.A00).A0B("text"));
                return new C41901JrM(interfaceC44494KxbA01);
            }
            return null;
        }
        if (iA01 == -1467746608) {
            JSONObject jSONObject2 = c7fh.A00;
            new C153117Ec(jSONObject2);
            if (AbstractC93744aC.A01(c7fh) == -1467746608) {
                interfaceC44494KxbA01 = A01(new C153117Ec(jSONObject2));
                return new C41901JrM(interfaceC44494KxbA01);
            }
            return null;
        }
        if (AbstractC93744aC.A01(c7fh) == -160222681) {
            JSONObject jSONObject3 = c7fh.A00;
            new C7FN(jSONObject3);
            if (AbstractC93744aC.A01(c7fh) == -160222681) {
                ImmutableList immutableListA07 = new C7FN(jSONObject3).A07("rows", C7FM.class);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableListA07.iterator();
                while (it.hasNext()) {
                    C7FC c7fc = new C7FC(AbstractC93744aC.A11(it));
                    arrayListA0t.add(new C40936JYq(c7fc.A05("cells"), c7fc.A0C("is_header")));
                }
                KOZ koz = new KOZ();
                koz.A00 = arrayListA0t;
                c42857KOf = koz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
            return null;
        }
        if (AbstractC93744aC.A01(c7fh) == -1046266113) {
            JSONObject jSONObject4 = c7fh.A00;
            new C7EI(jSONObject4);
            if (AbstractC93744aC.A01(c7fh) == -1046266113) {
                C7EI c7ei = new C7EI(jSONObject4);
                String strA0B = c7ei.A0B("language");
                ImmutableList immutableListA072 = c7ei.A07("code_blocks", C7EH.class);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableListA072.iterator();
                while (it2.hasNext()) {
                    C7EG c7eg = new C7EG(AbstractC93744aC.A11(it2));
                    arrayListA0t2.add(new C40935JYp(c7eg.A0B("content"), C24750yX.A03(c7eg.A08("type", EnumC40007IyW.UNSET_OR_UNRECOGNIZED_ENUM_VALUE))));
                }
                KOa kOa = new KOa();
                kOa.A00 = strA0B;
                kOa.A01 = arrayListA0t2;
                c42857KOf = kOa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
            return null;
        }
        if (AbstractC93744aC.A01(c7fh) == -1373544662) {
            JSONObject jSONObject5 = c7fh.A00;
            new C7EV(jSONObject5);
            if (AbstractC93744aC.A01(c7fh) == -1373544662) {
                C7EV c7ev = new C7EV(jSONObject5);
                AbstractC187648sH abstractC187648sHA02 = c7ev.A02(C7EU.class, "latex_image");
                Uri uriA00 = abstractC187648sHA02 != null ? C6SG.A00(new C153127Ed(abstractC187648sHA02.A00)) : null;
                String strA0B2 = c7ev.A0B("latex_expression");
                AbstractC187648sH abstractC187648sHA022 = c7ev.A02(C7EU.class, "latex_image");
                C153127Ed c153127Ed = abstractC187648sHA022 != null ? new C153127Ed(abstractC187648sHA022.A00) : null;
                JSONObject jSONObject6 = c7ev.A00;
                C40344JAn c40344JAnA00 = A00(uriA00, c153127Ed, strA0B2, jSONObject6.optDouble("font_height"), jSONObject6.optDouble("padding"));
                J94 j94 = new J94();
                j94.A00 = c40344JAnA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                KOV kov = new KOV();
                kov.A00 = j94;
                c42857KOf = kov;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
            return null;
        }
        if (AbstractC93744aC.A01(c7fh) == 863148057) {
            JSONObject jSONObject7 = c7fh.A00;
            new C9D7(jSONObject7);
            if (AbstractC93744aC.A01(c7fh) == 863148057) {
                C9D7 c9d7 = new C9D7(jSONObject7);
                String strA0B3 = c9d7.A0B("title");
                String strA0A2 = c9d7.A0A("subtitle");
                String strA0A3 = c9d7.A0A(ECE.A00(84));
                AbstractC187648sH abstractC187648sHA023 = c9d7.A02(C9D6.class, "image");
                interfaceC44494KxbA01 = new C42865KOn(abstractC187648sHA023 != null ? C6SG.A00(new C153127Ed(abstractC187648sHA023.A00)) : null, strA0B3, strA0A2, strA0A3);
            }
            return null;
        }
        if (AbstractC93744aC.A01(c7fh) == 1506934596) {
            new C7ER(c7fh.A00);
        } else if (AbstractC93744aC.A01(c7fh) == -1015686283) {
            JSONObject jSONObject8 = c7fh.A00;
            new C153277Es(jSONObject8);
            if (AbstractC93744aC.A01(c7fh) == -1015686283) {
                C153277Es c153277Es = new C153277Es(jSONObject8);
                interfaceC44494KxbA01 = new C42863KOl(c153277Es.A0B("reels_url"), c153277Es.A0B("thumbnail_url"), c153277Es.A0B("creator"), c153277Es.A0B(AbstractC22351AkC.A00(129)));
            }
        } else if (AbstractC93744aC.A01(c7fh) == -97676369) {
            JSONObject jSONObject9 = c7fh.A00;
            new C153267Er(jSONObject9);
            if (AbstractC93744aC.A01(c7fh) == -97676369) {
                C153267Er c153267Er = new C153267Er(jSONObject9);
                String strA0B4 = c153267Er.A0B("post_url");
                String strA0B5 = c153267Er.A0B("thumbnail_url");
                String strA0B6 = c153267Er.A0B(C18M.A00(52));
                String strA0B7 = c153267Er.A0B("username");
                String strA0A4 = c153267Er.A0A("post_caption");
                C42857KOf c42857KOf2 = new C42857KOf();
                c42857KOf2.A01 = strA0B4;
                c42857KOf2.A03 = strA0B5;
                c42857KOf2.A02 = strA0B6;
                c42857KOf2.A04 = strA0B7;
                c42857KOf2.A00 = strA0A4;
                c42857KOf = c42857KOf2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
        } else if (AbstractC93744aC.A01(c7fh) == 55625226) {
            JSONObject jSONObject10 = c7fh.A00;
            new C7F8(jSONObject10);
            if (AbstractC93744aC.A01(c7fh) == 55625226) {
                C7F8 c7f8 = new C7F8(jSONObject10);
                ArrayList arrayListA0t3 = null;
                if (!c7f8.A07("sources", C7F7.class).isEmpty()) {
                    String strA0A5 = c7f8.A0A("query_url");
                    AbstractC187648sH abstractC187648sHA024 = c7f8.A02(C7F6.class, "query_favicon");
                    C41767JnC c41767JnCA03 = A03(abstractC187648sHA024 != null ? new C153127Ed(abstractC187648sHA024.A00) : null);
                    ImmutableList immutableListA073 = c7f8.A07("sources", C7F7.class);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA073);
                    Iterator<E> it3 = immutableListA073.iterator();
                    while (it3.hasNext()) {
                        arrayListA1R.add(A05(new C7FB(AbstractC93744aC.A11(it3))));
                    }
                    String strName = ((EnumC56815SWx) c7f8.A08(AbstractC22351AkC.A00(85), EnumC56815SWx.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).name();
                    ImmutableList immutableListA06 = c7f8.A06("facepile_favicons", C7F5.class);
                    if (immutableListA06 != null) {
                        arrayListA0t3 = AnonymousClass001.A0t();
                        Iterator<E> it4 = immutableListA06.iterator();
                        while (it4.hasNext()) {
                            C41767JnC c41767JnCA032 = A03(new C153127Ed(AbstractC93744aC.A11(it4)));
                            if (c41767JnCA032 != null) {
                                arrayListA0t3.add(c41767JnCA032);
                            }
                        }
                    }
                    interfaceC44494KxbA01 = new C42866KOo(c41767JnCA03, strA0A5, strName, arrayListA1R, arrayListA0t3);
                }
            }
        } else if (AbstractC93744aC.A01(c7fh) == -68488605) {
            JSONObject jSONObject11 = c7fh.A00;
            new C153097Ea(jSONObject11);
            if (AbstractC93744aC.A01(c7fh) == -68488605) {
                C153097Ea c153097Ea = new C153097Ea(jSONObject11);
                Enum enumA09 = c153097Ea.A09("map_query_status", EnumC39991IyG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumA09 != null) {
                    String strA03 = C24750yX.A03(enumA09);
                    if (strA03.equals("FETCHING")) {
                        num = C0RG.A00;
                    } else if (strA03.equals("FETCHED")) {
                        num = C0RG.A01;
                    } else {
                        if (!strA03.equals("FAILED")) {
                            throw AnonymousClass001.A0L(strA03);
                        }
                        num = C0RG.A0C;
                    }
                } else {
                    num = null;
                }
                AbstractC187648sH abstractC187648sHA025 = c153097Ea.A02(C7EZ.class, "static_map");
                if (abstractC187648sHA025 != null && (strA0A = new C7EX(abstractC187648sHA025.A00).A0A("default_url")) != null) {
                    AbstractC187648sH abstractC187648sHA026 = c153097Ea.A02(C7EZ.class, "static_map");
                    String strA0A6 = abstractC187648sHA026 != null ? new C7EX(abstractC187648sHA026.A00).A0A("dark_theme_url") : null;
                    ImmutableList immutableListA074 = c153097Ea.A07("items", C7EY.class);
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    Iterator<E> it5 = immutableListA074.iterator();
                    int i = 0;
                    while (it5.hasNext()) {
                        Object next = it5.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        C153747Gn c153747Gn = new C153747Gn(((AbstractC187648sH) next).A00);
                        C7EW c7ewA0D2 = c153747Gn.A0D();
                        if (c7ewA0D2 != null && AbstractC93744aC.A0U(Location.LATITUDE, c7ewA0D2.A00) != null && (c7ewA0D = c153747Gn.A0D()) != null && AbstractC93744aC.A0U("longitude", c7ewA0D.A00) != null) {
                            AbstractC187648sH abstractC187648sHA027 = c153747Gn.A02(C153247Ep.class, "address");
                            if (abstractC187648sHA027 != null) {
                                jSONObject = abstractC187648sHA027.A00;
                                z = true;
                            } else {
                                z = false;
                            }
                            String strA0B8 = c153747Gn.A0B("name");
                            String strA0B9 = c153747Gn.A0B("description");
                            String strA0c = z ? AbstractC93764aE.A0c(AbstractC44809L6o.A00(159), jSONObject) : null;
                            String str2 = "";
                            if (strA0c == null) {
                                strA0c = "";
                            }
                            if (!z || jSONObject.isNull(ServerW3CShippingAddressConstants.REGION) || (strOptString = jSONObject.optString(ServerW3CShippingAddressConstants.REGION)) == null) {
                                String strOptString2 = "";
                                if (z) {
                                    if (jSONObject.isNull("country") || (strOptString = jSONObject.optString("country")) == null) {
                                        String strOptString3 = "";
                                        if (z) {
                                            if (!jSONObject.isNull("postal_code") && (strOptString = jSONObject.optString("postal_code")) != null) {
                                                str2 = strOptString;
                                            }
                                        }
                                        JZH jzh = new JZH();
                                        jzh.A03 = strA0c;
                                        jzh.A02 = strOptString2;
                                        jzh.A00 = strOptString3;
                                        jzh.A01 = str2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C7EW c7ewA0D3 = c153747Gn.A0D();
                                        Float fA0U = c7ewA0D3 != null ? AbstractC93744aC.A0U(Location.LATITUDE, c7ewA0D3.A00) : null;
                                        C7EW c7ewA0D4 = c153747Gn.A0D();
                                        Float fA0U2 = c7ewA0D4 != null ? AbstractC93744aC.A0U("longitude", c7ewA0D4.A00) : null;
                                        C40332JAb c40332JAb = new C40332JAb();
                                        c40332JAb.A05 = strA0B8;
                                        c40332JAb.A04 = strA0B9;
                                        c40332JAb.A01 = jzh;
                                        c40332JAb.A02 = fA0U;
                                        c40332JAb.A03 = fA0U2;
                                        c40332JAb.A00 = i + 1;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0t4.add(c40332JAb);
                                    }
                                }
                            }
                        }
                        i = i2;
                    }
                    KOS kos = new KOS();
                    kos.A02 = strA0A;
                    kos.A01 = strA0A6;
                    kos.A03 = arrayListA0t4;
                    kos.A00 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    KOW kow = new KOW();
                    kow.A00 = kos;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44494KxbA01 = kow;
                }
            }
        } else if (AbstractC93744aC.A01(c7fh) == -2127476802) {
            JSONObject jSONObject12 = c7fh.A00;
            new C7EL(jSONObject12);
            if (AbstractC93744aC.A01(c7fh) == -2127476802) {
                C7EL c7el = new C7EL(jSONObject12);
                String strA0B10 = c7el.A0B("cta_text");
                Integer[] numArrA00 = C0RG.A00(1);
                int length = numArrA00.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        num2 = null;
                        break;
                    }
                    num2 = numArrA00[i3];
                    if ("OPEN_FULL_VIEW".equals(c7el.A08(AbstractC165597oP.A00(179), FMI.UNSET_OR_UNRECOGNIZED_ENUM_VALUE).toString())) {
                        break;
                    }
                    i3++;
                }
                C159967ef c159967ef = new C159967ef();
                c159967ef.A01 = strA0B10;
                c159967ef.A00 = num2;
                c159967ef.A02 = list;
                boolean z2 = false;
                if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                    Iterator it6 = list.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            break;
                        }
                        if (((C40977Ja7) it6.next()).A00()) {
                            z2 = true;
                            break;
                        }
                    }
                }
                c159967ef.A03 = z2;
                c42857KOf = c159967ef;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
        } else if (AbstractC93744aC.A01(c7fh) == 37243506) {
            JSONObject jSONObject13 = c7fh.A00;
            if (AbstractC93744aC.A01(c7fh) == 37243506) {
                String strA0c2 = AbstractC93764aE.A0c("placeholder", jSONObject13);
                C159947ed c159947ed = new C159947ed();
                c159947ed.A00 = strA0c2;
                c42857KOf = c159947ed;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
        } else if (AbstractC93744aC.A01(c7fh) == 295117147) {
            JSONObject jSONObject14 = c7fh.A00;
            new C153207El(jSONObject14);
            if (AbstractC93744aC.A01(c7fh) == 295117147) {
                C153207El c153207El = new C153207El(jSONObject14);
                ImmutableList immutableListA075 = c153207El.A07("signals", C153197Ek.class);
                ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA075);
                Iterator<E> it7 = immutableListA075.iterator();
                while (it7.hasNext()) {
                    C153237Eo c153237Eo = new C153237Eo(AbstractC93744aC.A11(it7));
                    String strA0B11 = c153237Eo.A0B("signal_type");
                    ImmutableList immutableListA076 = c153237Eo.A07("signals", C153227En.class);
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA076);
                    Iterator<E> it8 = immutableListA076.iterator();
                    while (it8.hasNext()) {
                        C153217Em c153217Em = new C153217Em(AbstractC93744aC.A11(it8));
                        String strA0B12 = c153217Em.A0B("value");
                        String strA0A7 = c153217Em.A0A("id");
                        J9Y j9y = new J9Y();
                        j9y.A01 = strA0B12;
                        j9y.A00 = strA0A7;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1S2.add(j9y);
                    }
                    boolean zEqualsIgnoreCase = c153237Eo.A0B("signal_type").equalsIgnoreCase("memory");
                    C40322J9r c40322J9r = new C40322J9r();
                    c40322J9r.A00 = strA0B11;
                    c40322J9r.A01 = arrayListA1S2;
                    c40322J9r.A02 = zEqualsIgnoreCase;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1S.add(c40322J9r);
                }
                String strA0A8 = c153207El.A0A("annotation");
                if (strA0A8 == null) {
                    strA0A8 = "";
                }
                KOb kOb = new KOb();
                kOb.A00 = strA0A8;
                kOb.A02 = arrayListA1S;
                kOb.A01 = str;
                c42857KOf = kOb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
        } else if (AbstractC93744aC.A01(c7fh) == 1913990470) {
            JSONObject jSONObject15 = c7fh.A00;
            new C7EK(jSONObject15);
            if (AbstractC93744aC.A01(c7fh) == 1913990470) {
                String strA032 = C24750yX.A03(new C7EK(jSONObject15).A08("type", EnumC39980Iy1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
                if (strA032.equals(AbstractC36434HSp.A00(212))) {
                    num3 = C0RG.A00;
                } else {
                    if (!strA032.equals("DOT")) {
                        throw AnonymousClass001.A0L(strA032);
                    }
                    num3 = C0RG.A01;
                }
                C24750yX.A0G(num3, 1);
                KOU kou = new KOU();
                kou.A00 = num3;
                c42857KOf = kou;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
        } else if (AbstractC93744aC.A01(c7fh) == 1759841458) {
            JSONObject jSONObject16 = c7fh.A00;
            new C7F4(jSONObject16);
            if (AbstractC93744aC.A01(c7fh) == 1759841458) {
                ImmutableList immutableListA077 = new C7F4(jSONObject16).A07("steps", C7F3.class);
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(immutableListA077);
                Iterator<E> it9 = immutableListA077.iterator();
                while (it9.hasNext()) {
                    C7F1 c7f1 = new C7F1(AbstractC93744aC.A11(it9));
                    String strA0A9 = c7f1.A0A("header");
                    ImmutableList immutableListA078 = c7f1.A07("instructions", C7F0.class);
                    ArrayList arrayListA1S4 = AnonymousClass177.A1S(immutableListA078);
                    Iterator<E> it10 = immutableListA078.iterator();
                    while (it10.hasNext()) {
                        C153347Ez c153347Ez = new C153347Ez(AbstractC93744aC.A11(it10));
                        String strA0A10 = c153347Ez.A0A("title");
                        ImmutableList immutableListA079 = c153347Ez.A07("sources", C153337Ey.class);
                        ArrayList arrayListA1S5 = AnonymousClass177.A1S(immutableListA079);
                        Iterator<E> it11 = immutableListA079.iterator();
                        while (it11.hasNext()) {
                            arrayListA1S5.add(A05(new C7FB(AbstractC93744aC.A11(it11))));
                        }
                        arrayListA1S4.add(new C40934JYo(strA0A10, arrayListA1S5));
                    }
                    EnumC39999IyO enumC39999IyO = (EnumC39999IyO) c7f1.A09("status", EnumC39999IyO.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC39999IyO == null || (iOrdinal = enumC39999IyO.ordinal()) == 1) {
                        num4 = C0RG.A00;
                    } else if (iOrdinal == 2) {
                        num4 = C0RG.A01;
                    } else if (iOrdinal == 3) {
                        num4 = C0RG.A0C;
                    } else if (iOrdinal == 4) {
                        num4 = C0RG.A0N;
                    }
                    arrayListA1S3.add(new JZ3(num4, strA0A9, arrayListA1S4));
                }
                KOT kot = new KOT();
                kot.A00 = arrayListA1S3;
                c42857KOf = kot;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
        } else if (AbstractC93744aC.A01(c7fh) == 590006504) {
            JSONObject jSONObject17 = c7fh.A00;
            new C7F2(jSONObject17);
            if (AbstractC93744aC.A01(c7fh) == 590006504) {
                C7F2 c7f2 = new C7F2(jSONObject17);
                String strA0A11 = c7f2.A0A("header");
                JSONObject jSONObject18 = c7f2.A00;
                Integer numA0X = AbstractC93744aC.A0X("current_step", jSONObject18);
                Integer numA0X2 = AbstractC93744aC.A0X("total_steps", jSONObject18);
                EnumC39999IyO enumC39999IyO2 = (EnumC39999IyO) c7f2.A09("status", EnumC39999IyO.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC39999IyO2 == null || (iOrdinal2 = enumC39999IyO2.ordinal()) == 1) {
                    num5 = C0RG.A00;
                    C24750yX.A0G(num5, 4);
                    C42856KOe c42856KOe = new C42856KOe();
                    c42856KOe.A03 = strA0A11;
                    c42856KOe.A00 = numA0X;
                    c42856KOe.A02 = numA0X2;
                    c42856KOe.A01 = num5;
                    c42857KOf = c42856KOe;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44494KxbA01 = c42857KOf;
                } else {
                    if (iOrdinal2 == 2) {
                        num5 = C0RG.A01;
                    } else if (iOrdinal2 == 3) {
                        num5 = C0RG.A0C;
                    } else if (iOrdinal2 == 4) {
                        num5 = C0RG.A0N;
                    }
                    C24750yX.A0G(num5, 4);
                    C42856KOe c42856KOe2 = new C42856KOe();
                    c42856KOe2.A03 = strA0A11;
                    c42856KOe2.A00 = numA0X;
                    c42856KOe2.A02 = numA0X2;
                    c42856KOe2.A01 = num5;
                    c42857KOf = c42856KOe2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44494KxbA01 = c42857KOf;
                }
            }
        } else if (AbstractC93744aC.A01(c7fh) == 415909587) {
            JSONObject jSONObject19 = c7fh.A00;
            new C153137Ee(jSONObject19);
            if (AbstractC93744aC.A01(c7fh) == 415909587) {
                String strA0B13 = new C153137Ee(jSONObject19).A0B("text");
                KOY koy = new KOY();
                koy.A00 = strA0B13;
                c42857KOf = koy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44494KxbA01 = c42857KOf;
            }
        } else if (AbstractC93744aC.A01(c7fh) == -2079590493 && AbstractC93744aC.A01(c7fh) == -2079590493) {
            interfaceC44494KxbA01 = new C42858KOg();
        }
        return null;
        return new C41901JrM(interfaceC44494KxbA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:253:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x01e6 A[EDGE_INSN: B:334:0x01e6->B:264:0x01e6 BREAK  A[LOOP:2: B:266:0x01ee->B:336:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C41901JrM A07(C9DX c9dx, String str, List list) throws NoSuchMethodException, SecurityException {
        InterfaceC44494Kxb c42861KOj;
        InterfaceC44494Kxb interfaceC44494Kxb;
        C7F9 c7f9;
        int iOptInt;
        String strA0A;
        Long lA0Z;
        String strA0A2;
        String strA0A3;
        String strA0A4;
        String strA0A5;
        Iterator it;
        C42864KOm c42864KOmA04;
        Integer num;
        Integer num2;
        Integer num3;
        C153777Gq c153777GqA0D;
        C9DW c9dwA0D = c9dx.A0D();
        if (c9dwA0D != null && (c153777GqA0D = c9dwA0D.A0D()) != null) {
            return A06(new C7FH(c153777GqA0D.A00), str, list);
        }
        if (AbstractC93744aC.A01(c9dx) == 670023900) {
            ImmutableList immutableListA07 = new C7EN(c9dx.A00).A07("primitives", C7EM.class);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it2 = immutableListA07.iterator();
            while (it2.hasNext()) {
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) it2.next();
                if (AbstractC93744aC.A01(abstractC187648sH) == 1506934596) {
                    arrayListA0t.add(new C7ER(abstractC187648sH.A00));
                }
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it3 = arrayListA0t.iterator();
            while (it3.hasNext()) {
                C42864KOm c42864KOmA042 = A04((C7ER) it3.next());
                if (c42864KOmA042 != null) {
                    arrayListA0t2.add(c42864KOmA042);
                }
            }
            if (!arrayListA0t2.isEmpty()) {
                KOX kox = new KOX();
                kox.A00 = arrayListA0t2;
                interfaceC44494Kxb = kox;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42861KOj = interfaceC44494Kxb;
            }
            return null;
        }
        if (AbstractC93744aC.A01(c9dx) == 1027657437) {
            ImmutableList immutableListA072 = new C9D9(c9dx.A00).A07("primitives", C9D8.class);
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator<E> it4 = immutableListA072.iterator();
            while (it4.hasNext()) {
                C41901JrM c41901JrMA06 = A06(new C7FH(AbstractC93744aC.A11(it4)), str, null);
                if (c41901JrMA06 != null) {
                    arrayListA0t3.add(c41901JrMA06);
                }
            }
            if (!arrayListA0t3.isEmpty()) {
                c42861KOj = new C42861KOj(arrayListA0t3);
            }
            return null;
        }
        if (AbstractC93744aC.A01(c9dx) != -883492624) {
            if (AbstractC93744aC.A01(c9dx) == 1696274001) {
                AbstractC187648sH abstractC187648sHA02 = new C153157Eg(c9dx.A00).A02(C153147Ef.class, "metadata");
                String strA0A6 = null;
                if (abstractC187648sHA02 != null) {
                    c7f9 = AbstractC93744aC.A01(abstractC187648sHA02) != -2072558230 ? null : new C7F9(abstractC187648sHA02.A00);
                    if (c7f9 != null) {
                        iOptInt = c7f9.A00.optInt("survey_id");
                        strA0A = c7f9.A0A("simon_session_fbid");
                    }
                    if (strA0A == null) {
                        strA0A = "";
                    }
                    if (c7f9 == null) {
                        strA0A6 = c7f9.A0A("response_otid");
                        lA0Z = AbstractC93744aC.A0Z("response_timestamp_ms", c7f9.A00);
                        strA0A2 = c7f9.A0A("thread_id");
                        strA0A3 = c7f9.A0A("bot_id");
                        strA0A4 = c7f9.A0A("tessa_session_fbid");
                        strA0A5 = c7f9.A0A("test_arm_name");
                        if (strA0A5 == null) {
                        }
                        C40958JZn c40958JZn = new C40958JZn(lA0Z, strA0A, str, strA0A6, strA0A2, strA0A3, strA0A4, strA0A5, iOptInt);
                        KOc kOc = new KOc();
                        kOc.A01 = list;
                        kOc.A00 = c40958JZn;
                        boolean z = false;
                        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (((C40977Ja7) it.next()).A00()) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        kOc.A02 = z;
                        interfaceC44494Kxb = kOc;
                    } else {
                        lA0Z = null;
                        strA0A2 = null;
                        strA0A3 = null;
                        strA0A4 = null;
                    }
                    strA0A5 = "";
                    C40958JZn c40958JZn2 = new C40958JZn(lA0Z, strA0A, str, strA0A6, strA0A2, strA0A3, strA0A4, strA0A5, iOptInt);
                    KOc kOc2 = new KOc();
                    kOc2.A01 = list;
                    kOc2.A00 = c40958JZn2;
                    boolean z2 = false;
                    if (list != null) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                            }
                        }
                    }
                    kOc2.A02 = z2;
                    interfaceC44494Kxb = kOc2;
                } else {
                    c7f9 = null;
                }
                iOptInt = -1;
                strA0A = null;
                if (strA0A == null) {
                }
                if (c7f9 == null) {
                }
                strA0A5 = "";
                C40958JZn c40958JZn22 = new C40958JZn(lA0Z, strA0A, str, strA0A6, strA0A2, strA0A3, strA0A4, strA0A5, iOptInt);
                KOc kOc22 = new KOc();
                kOc22.A01 = list;
                kOc22.A00 = c40958JZn22;
                boolean z22 = false;
                if (list != null) {
                }
                kOc22.A02 = z22;
                interfaceC44494Kxb = kOc22;
            } else if (AbstractC93744aC.A01(c9dx) == -1480182923) {
                C153307Ev c153307Ev = new C153307Ev(c9dx.A00);
                AbstractC187648sH abstractC187648sHA022 = c153307Ev.A02(C153297Eu.class, AbstractC50862Ofx.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
                C153117Ec c153117Ec = abstractC187648sHA022 != null ? new C153117Ec(abstractC187648sHA022.A00) : null;
                if (c153117Ec == null) {
                    return null;
                }
                C42860KOi c42860KOiA01 = A01(c153117Ec);
                AbstractC187648sH abstractC187648sHA023 = c153307Ev.A02(C153287Et.class, "media_content");
                if (AbstractC93764aE.A02(abstractC187648sHA023) != 1506934596 || (c42864KOmA04 = A04(new C7ER(abstractC187648sHA023.A00))) == null) {
                    return null;
                }
                String strA03 = C24750yX.A03(c153307Ev.A08("media_horizontal_alignment", Iy2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
                if (strA03.equals("START")) {
                    num = C0RG.A00;
                } else {
                    if (!strA03.equals("END")) {
                        throw AnonymousClass001.A0L(strA03);
                    }
                    num = C0RG.A01;
                }
                String strA032 = C24750yX.A03(c153307Ev.A08("media_vertical_alignment", Iy3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
                if (strA032.equals("TOP")) {
                    num2 = C0RG.A00;
                } else {
                    if (!strA032.equals("CENTER")) {
                        throw AnonymousClass001.A0L(strA032);
                    }
                    num2 = C0RG.A01;
                }
                String strA033 = C24750yX.A03(c153307Ev.A08("media_shape", EnumC39992IyH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
                if (strA033.equals("CIRCLE")) {
                    num3 = C0RG.A00;
                } else if (strA033.equals("SQUARE")) {
                    num3 = C0RG.A01;
                } else {
                    if (!strA033.equals("VERTICAL")) {
                        throw AnonymousClass001.A0L(strA033);
                    }
                    num3 = C0RG.A0C;
                }
                C24750yX.A0G(num, 3);
                C18P.A1K(num2, num3);
                C159977eg c159977eg = new C159977eg();
                c159977eg.A00 = c42860KOiA01;
                c159977eg.A01 = c42864KOmA04;
                c159977eg.A02 = num;
                c159977eg.A04 = num2;
                c159977eg.A03 = num3;
                c159977eg.A05 = true;
                interfaceC44494Kxb = c159977eg;
            } else if (AbstractC93744aC.A01(c9dx) == -746415474) {
                ImmutableList immutableListA073 = new C7EF(c9dx.A00).A07("primitives", C7EE.class);
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                Iterator<E> it5 = immutableListA073.iterator();
                while (it5.hasNext()) {
                    C41901JrM c41901JrMA062 = A06(new C7FH(AbstractC93744aC.A11(it5)), str, null);
                    if (c41901JrMA062 != null) {
                        arrayListA0t4.add(c41901JrMA062);
                    }
                }
                if (!arrayListA0t4.isEmpty()) {
                    C159957ee c159957ee = new C159957ee();
                    c159957ee.A00 = arrayListA0t4;
                    boolean z3 = false;
                    if (!(arrayListA0t4 instanceof Collection) || !arrayListA0t4.isEmpty()) {
                        Iterator it6 = arrayListA0t4.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                break;
                            }
                            if (((C41901JrM) it6.next()).A00.Ar2()) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    c159957ee.A01 = z3;
                    interfaceC44494Kxb = c159957ee;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42861KOj = interfaceC44494Kxb;
        } else {
            ImmutableList immutableListA074 = new C7FL(c9dx.A00).A07("primitives", C7FK.class);
            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
            Iterator<E> it7 = immutableListA074.iterator();
            while (it7.hasNext()) {
                C41901JrM c41901JrMA063 = A06(new C7FH(AbstractC93744aC.A11(it7)), str, null);
                if (c41901JrMA063 != null) {
                    arrayListA0t5.add(c41901JrMA063);
                }
            }
            if (!arrayListA0t5.isEmpty()) {
                c42861KOj = new C42862KOk(arrayListA0t5);
            }
        }
        return null;
        return new C41901JrM(c42861KOj);
    }

    public static void A08(C6SF c6sf, String str, AbstractCollection abstractCollection, Iterator it, List list) throws NoSuchMethodException, SecurityException {
        C41901JrM c41901JrMA07 = c6sf.A07(new C9DY(((AbstractC187648sH) it.next()).A00).A0D(), str, list);
        if (c41901JrMA07 != null) {
            abstractCollection.add(c41901JrMA07);
        }
    }

    public final C40977Ja7 A09(C9DC c9dc) throws NoSuchMethodException, SecurityException {
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2;
        String strA0B = c9dc.A0B("response_id");
        ImmutableList immutableListA06 = c9dc.A06("nested_responses", C7FJ.class);
        ArrayList arrayList = null;
        if (immutableListA06 != null) {
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator<E> it = immutableListA06.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA11 = AbstractC93744aC.A11(it);
                ImmutableList immutableListA07 = new C153187Ej(jSONObjectA11).A07("sections", C153177Ei.class);
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableListA07.iterator();
                while (it2.hasNext()) {
                    A08(this, strA0B, arrayListA0t4, it2, null);
                }
                ImmutableList immutableListA062 = new C153187Ej(jSONObjectA11).A06("footer_sections", C153167Eh.class);
                if (immutableListA062 != null) {
                    arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator<E> it3 = immutableListA062.iterator();
                    while (it3.hasNext()) {
                        A08(this, strA0B, arrayListA0t2, it3, null);
                    }
                } else {
                    arrayListA0t2 = null;
                }
                if (!arrayListA0t4.isEmpty() || (arrayListA0t2 != null && !arrayListA0t2.isEmpty())) {
                    arrayListA0t3.add(new C40977Ja7(new C153187Ej(jSONObjectA11).A0B("response_id"), arrayListA0t4, arrayListA0t2, null));
                }
            }
            if (!arrayListA0t3.isEmpty()) {
                arrayList = arrayListA0t3;
            }
        }
        ImmutableList immutableListA072 = c9dc.A07("sections", C9DB.class);
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        Iterator<E> it4 = immutableListA072.iterator();
        while (it4.hasNext()) {
            A08(this, strA0B, arrayListA0t5, it4, arrayList);
        }
        ImmutableList immutableListA063 = c9dc.A06("footer_sections", C7FI.class);
        if (immutableListA063 != null) {
            arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it5 = immutableListA063.iterator();
            while (it5.hasNext()) {
                A08(this, strA0B, arrayListA0t, it5, arrayList);
            }
        } else {
            arrayListA0t = null;
        }
        return new C40977Ja7(strA0B, arrayListA0t5, arrayListA0t, arrayList);
    }
}
