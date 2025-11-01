package p000X;

import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5WG */
/* loaded from: classes4.dex */
public final class C5WG {
    public final Map A00;

    public C5WG() {
        InterfaceC163897lF interfaceC163897lF = new InterfaceC163897lF() { // from class: X.5WH
            public final C5WI A00 = C5WI.A00;

            @Override // p000X.InterfaceC163897lF
            public void A6l(EES ees, InterfaceC118405he interfaceC118405he) throws JSONException {
                C24750yX.A0I(ees, interfaceC118405he);
                List list = (List) ((C186288pk) interfaceC118405he).A00;
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AnonymousClass001.A1J(arrayListA1S, ((C7JL) it.next()).A00);
                }
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it2 = arrayListA1S.iterator();
                    while (it2.hasNext()) {
                        jSONArray.put(C18P.A08(it2));
                    }
                    jSONObjectA15.put("magic_word_lengths", jSONArray);
                } catch (JSONException unused) {
                }
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    AnonymousClass001.A1J(arrayListA1S2, ((C7JL) it3.next()).A01);
                }
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it4 = arrayListA1S2.iterator();
                    while (it4.hasNext()) {
                        jSONArray2.put(C18P.A08(it4));
                    }
                    jSONObjectA15.put("magic_word_offsets", jSONArray2);
                } catch (JSONException unused2) {
                }
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(list);
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    arrayListA1S3.add(((C7JL) it5.next()).A02);
                }
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it6 = arrayListA1S3.iterator();
                    while (it6.hasNext()) {
                        jSONArray3.put(it6.next());
                    }
                    jSONObjectA15.put("magic_word_emojis", jSONArray3);
                } catch (JSONException unused3) {
                }
                try {
                    AbstractC93734aB.A1O(ees, jSONObjectA15, "word_effects");
                } catch (JSONException unused4) {
                }
            }

            @Override // p000X.InterfaceC163897lF
            public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
                return this.A00;
            }
        };
        InterfaceC163897lF interfaceC163897lF2 = new InterfaceC163897lF() { // from class: X.5WJ
            public final C5WK A00 = C5WK.A00;

            @Override // p000X.InterfaceC163897lF
            public void A6l(EES ees, InterfaceC118405he interfaceC118405he) throws JSONException {
                PhI phI;
                C24750yX.A0I(ees, interfaceC118405he);
                EnumC113145Sj enumC113145Sj = ((C131036Em) interfaceC118405he).A01;
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                C24750yX.A0G(enumC113145Sj, 0);
                AbstractC156427Vc abstractC156427Vc = AbstractC156427Vc.$redex_init_class;
                switch (enumC113145Sj.ordinal()) {
                    case 1:
                        phI = PhI.LOVE;
                        break;
                    case 2:
                        phI = PhI.GIFTWRAP;
                        break;
                    case 3:
                        phI = PhI.CELEBRATION;
                        break;
                    case 4:
                        phI = PhI.FIRE;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    default:
                        phI = PhI.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        break;
                    case 9:
                        phI = PhI.AVATAR_LOVE;
                        break;
                    case 10:
                        phI = PhI.AVATAR_ANGRY;
                        break;
                    case 11:
                        phI = PhI.AVATAR_LAUGH;
                        break;
                    case 12:
                        phI = PhI.AVATAR_CRY;
                        break;
                }
                try {
                    jSONObjectA15.put("power_up_style", phI.toString());
                } catch (JSONException unused) {
                }
                try {
                    AbstractC93734aB.A1O(ees, jSONObjectA15, "power_up");
                } catch (JSONException unused2) {
                }
            }

            @Override // p000X.InterfaceC163897lF
            public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
                return this.A00;
            }
        };
        C5WL c5wl = new C5WL();
        C5WN c5wn = new C5WN();
        C5WP c5wp = new C5WP();
        C5WR c5wr = C5WR.A00;
        C03R c03r = new C03R(C5W2.class, AbstractC16250gj.A1H(interfaceC163897lF, interfaceC163897lF2, c5wl, c5wn, c5wp, c5wr, new InterfaceC163897lF() { // from class: X.5WT
            public final C5WU A00 = C5WU.A00;

            @Override // p000X.InterfaceC163897lF
            public void A6l(EES ees, InterfaceC118405he interfaceC118405he) {
                C24750yX.A0I(ees, interfaceC118405he);
                StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC118405he;
                String str = stickerPackMetadata.A04;
                String str2 = stickerPackMetadata.A05;
                EZR ezr = new EZR();
                C24750yX.A0G(str2, 0);
                try {
                    AbstractC93734aB.A1O(ezr, str2, "sticker_pack_id");
                } catch (JSONException unused) {
                }
                ezr.A08("sticker_id", str);
                try {
                    AbstractC93734aB.A1O(ees, ezr.A00, "sticker");
                } catch (JSONException unused2) {
                }
            }

            @Override // p000X.InterfaceC163897lF
            public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
                return this.A00;
            }
        }, new C5WV(), new C5WX()));
        C03R c03r2 = new C03R(C5WZ.class, AbstractC16250gj.A1H(new InterfaceC163897lF() { // from class: X.5WJ
            public final C5WK A00 = C5WK.A00;

            @Override // p000X.InterfaceC163897lF
            public void A6l(EES ees, InterfaceC118405he interfaceC118405he) throws JSONException {
                PhI phI;
                C24750yX.A0I(ees, interfaceC118405he);
                EnumC113145Sj enumC113145Sj = ((C131036Em) interfaceC118405he).A01;
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                C24750yX.A0G(enumC113145Sj, 0);
                AbstractC156427Vc abstractC156427Vc = AbstractC156427Vc.$redex_init_class;
                switch (enumC113145Sj.ordinal()) {
                    case 1:
                        phI = PhI.LOVE;
                        break;
                    case 2:
                        phI = PhI.GIFTWRAP;
                        break;
                    case 3:
                        phI = PhI.CELEBRATION;
                        break;
                    case 4:
                        phI = PhI.FIRE;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    default:
                        phI = PhI.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        break;
                    case 9:
                        phI = PhI.AVATAR_LOVE;
                        break;
                    case 10:
                        phI = PhI.AVATAR_ANGRY;
                        break;
                    case 11:
                        phI = PhI.AVATAR_LAUGH;
                        break;
                    case 12:
                        phI = PhI.AVATAR_CRY;
                        break;
                }
                try {
                    jSONObjectA15.put("power_up_style", phI.toString());
                } catch (JSONException unused) {
                }
                try {
                    AbstractC93734aB.A1O(ees, jSONObjectA15, "power_up");
                } catch (JSONException unused2) {
                }
            }

            @Override // p000X.InterfaceC163897lF
            public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
                return this.A00;
            }
        }, new C5WL(), new InterfaceC163897lF() { // from class: X.5WT
            public final C5WU A00 = C5WU.A00;

            @Override // p000X.InterfaceC163897lF
            public void A6l(EES ees, InterfaceC118405he interfaceC118405he) {
                C24750yX.A0I(ees, interfaceC118405he);
                StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC118405he;
                String str = stickerPackMetadata.A04;
                String str2 = stickerPackMetadata.A05;
                EZR ezr = new EZR();
                C24750yX.A0G(str2, 0);
                try {
                    AbstractC93734aB.A1O(ezr, str2, "sticker_pack_id");
                } catch (JSONException unused) {
                }
                ezr.A08("sticker_id", str);
                try {
                    AbstractC93734aB.A1O(ees, ezr.A00, "sticker");
                } catch (JSONException unused2) {
                }
            }

            @Override // p000X.InterfaceC163897lF
            public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
                return this.A00;
            }
        }, new C5WX(), new C5WN(), c5wr, new InterfaceC163897lF() { // from class: X.5Wa
            public final C113925Wb A00 = C113925Wb.A00;

            @Override // p000X.InterfaceC163897lF
            public void A6l(EES ees, InterfaceC118405he interfaceC118405he) throws JSONException {
                C24750yX.A0I(ees, interfaceC118405he);
                Object obj = ((C186288pk) interfaceC118405he).A00;
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                String string = obj.toString();
                try {
                    if (string == null) {
                        AbstractC93734aB.A1Z("alt_text", jSONObjectA15);
                    } else {
                        jSONObjectA15.put("alt_text", string);
                    }
                } catch (JSONException unused) {
                }
                try {
                    AbstractC93734aB.A1O(ees, jSONObjectA15, "media_accessibility_metadata");
                } catch (JSONException unused2) {
                }
            }

            @Override // p000X.InterfaceC163897lF
            public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
                return this.A00;
            }
        }));
        List listSingletonList = Collections.singletonList(new C5WN());
        C24750yX.A0C(listSingletonList);
        C03R c03r3 = new C03R(C113935Wc.class, listSingletonList);
        List listSingletonList2 = Collections.singletonList(new C5WN());
        C24750yX.A0C(listSingletonList2);
        C03R c03r4 = new C03R(C5Wd.class, listSingletonList2);
        C03R c03r5 = new C03R(C113945We.class, AbstractC16250gj.A1H(new C5WX(), new C5WL()));
        List listSingletonList3 = Collections.singletonList(new C5WN());
        C24750yX.A0C(listSingletonList3);
        this.A00 = C05A.A0D(c03r, c03r2, c03r3, c03r4, c03r5, new C03R(C113955Wf.class, listSingletonList3));
    }

    public final C113765Vi A00(InterfaceC164647mX interfaceC164647mX) {
        List<InterfaceC163897lF> list = (List) this.A00.get(interfaceC164647mX.getClass());
        if (list != null) {
            EES ees = null;
            for (InterfaceC163897lF interfaceC163897lF : list) {
                InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(interfaceC163897lF.Auz());
                if (interfaceC118405heB09 != null) {
                    if (ees == null) {
                        ees = new EES();
                    }
                    interfaceC163897lF.A6l(ees, interfaceC118405heB09);
                }
            }
            if (ees != null) {
                return new C113765Vi(ees.A00);
            }
        }
        return null;
    }

    public final String A01(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        C113765Vi c113765ViA00 = A00(interfaceC164647mX);
        if (c113765ViA00 == null) {
            return null;
        }
        return c113765ViA00.A01.toString();
    }
}
