package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GRM {
    public final C273418w A01 = C273518x.A00(100981);
    public final C273418w A00 = C273518x.A00(100185);

    public static final C58472je A00(Message message) {
        C58472je c58472jeA0H;
        ImmutableMap immutableMap = message.A1B;
        if (C24750yX.areEqual(immutableMap.get("entry_point"), "gen_ai_imagine")) {
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "", "prompt");
            C06T.A00(c06tA0Q, "IMAGINE", "product_type");
            C06T.A00(c06tA0Q, null, "result_id");
            c58472jeA0H = AbstractC22352AkD.A0H(52);
            c58472jeA0H.A0A("attribution_type", "AI_IMAGINE");
            AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "ai_imagine_metadata");
        } else {
            if (!C24750yX.areEqual(immutableMap.get("entry_point"), "ai_ready_made_content")) {
                return null;
            }
            c58472jeA0H = AbstractC22352AkD.A0H(52);
            c58472jeA0H.A0A("attribution_type", "AI_READY_MADE_CONTENT");
        }
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(53);
        c58472jeA0H2.A0B("media_attribution_elements", C24750yX.A07(c58472jeA0H));
        return c58472jeA0H2;
    }

    public static String A01(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(str);
        if (abstractC38141kxA0G != null) {
            return abstractC38141kxA0G.A0L();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A02(Message message, GRM grm) {
        GraphQlCallInput graphQlCallInputA0H;
        C58472je c58472jeA0H;
        AbstractC38141kx abstractC38141kxA0G;
        AbstractC38141kx abstractC38141kxA0G2;
        AbstractC38141kx abstractC38141kxA0G3;
        AbstractC38141kx abstractC38141kxA0G4;
        AbstractC38141kx abstractC38141kxA0G5;
        AbstractC38141kx abstractC38141kxA0G6;
        AbstractC38141kx abstractC38141kxA0G7;
        AbstractC38141kx abstractC38141kxA0G8;
        String strA1A = AbstractC165607oQ.A1A(message.A1C, "montage_overlays");
        if (strA1A != null && strA1A.length() != 0) {
            C273418w.A0G(grm.A01);
            C77173i9<AbstractC38141kx> c77173i9 = null;
            try {
                AbstractC38141kx abstractC38141kxA0F = C37991kY.A00().A0F(strA1A);
                if (abstractC38141kxA0F instanceof C77173i9) {
                    c77173i9 = (C77173i9) abstractC38141kxA0F;
                }
            } catch (Exception unused) {
            }
            if (c77173i9 != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (AbstractC38141kx abstractC38141kx : c77173i9) {
                    C24750yX.A0K(abstractC38141kx, AbstractC93724aA.A00(46));
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(99);
                    String strA00 = AbstractC36434HSp.A00(54);
                    AbstractC38141kx abstractC38141kxA0G9 = abstractC38141kx.A0G(strA00);
                    if (abstractC38141kxA0G9 == null || (abstractC38141kxA0G8 = abstractC38141kxA0G9.A0G("voting_control_bounds")) == null) {
                        graphQlCallInputA0H = null;
                    } else {
                        C58472je c58472jeA00 = GF8.A00(abstractC38141kxA0G8);
                        AbstractC38141kx abstractC38141kxA0G10 = abstractC38141kxA0G9.A0G("question_text");
                        if (abstractC38141kxA0G10 != null) {
                            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(107);
                            c58472jeA0H3.A0A("text", ECG.A11(abstractC38141kxA0G10, "text"));
                            AbstractC38141kx abstractC38141kxA0G11 = abstractC38141kxA0G9.A0G("poll_options");
                            if ((abstractC38141kxA0G11 instanceof C77173i9) && abstractC38141kxA0G11 != null) {
                                graphQlCallInputA0H = AbstractC22352AkD.A0H(101);
                                graphQlCallInputA0H.A06(c58472jeA00, "voting_control_bounds");
                                graphQlCallInputA0H.A0A("background_color", A01(abstractC38141kxA0G9, "background_color"));
                                graphQlCallInputA0H.A06(c58472jeA0H3, "question_text");
                                AbstractC38141kx abstractC38141kxA0G12 = abstractC38141kxA0G9.A0G("style");
                                graphQlCallInputA0H.A0A("style", abstractC38141kxA0G12 != null ? abstractC38141kxA0G12.A0L() : null);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(abstractC38141kxA0G11);
                                Iterator it = abstractC38141kxA0G11.iterator();
                                while (it.hasNext()) {
                                    arrayListA1R.add(((AbstractC38141kx) it.next()).A0L());
                                }
                                graphQlCallInputA0H.A0B("poll_options", arrayListA1R);
                            }
                        }
                    }
                    c58472jeA0H2.A06(graphQlCallInputA0H, strA00);
                    AbstractC38141kx abstractC38141kxA0G13 = abstractC38141kx.A0G("link_sticker");
                    if (abstractC38141kxA0G13 == null || (abstractC38141kxA0G7 = abstractC38141kxA0G13.A0G("link_sticker_bounds")) == null) {
                        c58472jeA0H = null;
                    } else {
                        C58472je c58472jeA002 = GF8.A00(abstractC38141kxA0G7);
                        c58472jeA0H = AbstractC22352AkD.A0H(100);
                        c58472jeA0H.A06(c58472jeA002, "link_sticker_bounds");
                        c58472jeA0H.A0A("link_sticker_url", A01(abstractC38141kxA0G13, "link_sticker_url"));
                        AbstractC38141kx abstractC38141kxA0G14 = abstractC38141kxA0G13.A0G("link_sticker_style");
                        c58472jeA0H.A0A("link_sticker_style", abstractC38141kxA0G14 != null ? abstractC38141kxA0G14.A0L() : null);
                    }
                    c58472jeA0H2.A06(c58472jeA0H, "link_sticker");
                    AbstractC38141kx abstractC38141kxA0G15 = abstractC38141kx.A0G("tag_sticker");
                    if (abstractC38141kxA0G15 != null && (abstractC38141kxA0G6 = abstractC38141kxA0G15.A0G("bounds")) != null) {
                        C06T c06tA0H = ECI.A0H(GraphQlCallInput.A02, GF8.A00(abstractC38141kxA0G6), "bounds");
                        C06T.A00(c06tA0H, A01(abstractC38141kxA0G15, "tag_id"), "tag_id");
                        AbstractC38141kx abstractC38141kxA0G16 = abstractC38141kxA0G15.A0G("type");
                        C06T.A00(c06tA0H, abstractC38141kxA0G16 != null ? abstractC38141kxA0G16.A0L() : null, "type");
                        AbstractC22354AkF.A1B(c06tA0H, c58472jeA0H2, "tag_sticker");
                    }
                    AbstractC38141kx abstractC38141kxA0G17 = abstractC38141kx.A0G("reshared_content");
                    if (abstractC38141kxA0G17 != null && (abstractC38141kxA0G5 = abstractC38141kxA0G17.A0G("bounds")) != null) {
                        C06T c06tA0H2 = ECI.A0H(GraphQlCallInput.A02, GF8.A00(abstractC38141kxA0G5), "bounds");
                        C06T.A00(c06tA0H2, A01(abstractC38141kxA0G17, "content_id"), "content_id");
                        AbstractC38141kx abstractC38141kxA0G18 = abstractC38141kxA0G17.A0G("enable_reshare_attribution_link");
                        C06T.A00(c06tA0H2, abstractC38141kxA0G18 != null ? Boolean.valueOf(abstractC38141kxA0G18.A0R()) : null, "enable_reshare_attribution_link");
                        AbstractC22354AkF.A1B(c06tA0H2, c58472jeA0H2, "reshared_content");
                    }
                    AbstractC38141kx abstractC38141kxA0G19 = abstractC38141kx.A0G("slider_poll_sticker");
                    if (abstractC38141kxA0G19 != null && (abstractC38141kxA0G4 = abstractC38141kxA0G19.A0G("voting_control_bounds")) != null) {
                        C58472je c58472jeA003 = GF8.A00(abstractC38141kxA0G4);
                        AbstractC38141kx abstractC38141kxA0G20 = abstractC38141kxA0G19.A0G("question_text");
                        if (abstractC38141kxA0G20 != null) {
                            C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(107);
                            c58472jeA0H4.A0A("text", ECG.A11(abstractC38141kxA0G20, "text"));
                            C06T c06tA0H3 = ECI.A0H(GraphQlCallInput.A02, c58472jeA003, "voting_control_bounds");
                            C06T.A00(c06tA0H3, A01(abstractC38141kxA0G19, "background_color"), "background_color");
                            C06T.A00(c06tA0H3, A01(abstractC38141kxA0G19, "question_text_color"), "question_text_color");
                            C06T.A00(c06tA0H3, A01(abstractC38141kxA0G19, "slider_style"), "slider_style");
                            AbstractC38141kx abstractC38141kxA0G21 = abstractC38141kxA0G19.A0G("emoji");
                            C06T.A00(c06tA0H3, abstractC38141kxA0G21 != null ? abstractC38141kxA0G21.A0L() : null, "emoji");
                            c06tA0H3.A0I(c58472jeA0H4.A03(), "question_text");
                            AbstractC22354AkF.A1B(c06tA0H3, c58472jeA0H2, "slider_poll_sticker");
                        }
                    }
                    AbstractC38141kx abstractC38141kxA0G22 = abstractC38141kx.A0G("fundraiser_sticker");
                    if (abstractC38141kxA0G22 != null && (abstractC38141kxA0G3 = abstractC38141kxA0G22.A0G("bounds")) != null) {
                        C06T c06tA0H4 = ECI.A0H(GraphQlCallInput.A02, GF8.A00(abstractC38141kxA0G3), "bounds");
                        C06T.A00(c06tA0H4, A01(abstractC38141kxA0G22, "fundraiser_creation_source"), "fundraiser_creation_source");
                        C06T.A00(c06tA0H4, A01(abstractC38141kxA0G22, "fundraiser_sticker_style"), "fundraiser_sticker_style");
                        String strA002 = AbstractC50862Ofx.A00(85);
                        AbstractC38141kx abstractC38141kxA0G23 = abstractC38141kxA0G22.A0G(strA002);
                        C06T.A00(c06tA0H4, abstractC38141kxA0G23 != null ? Integer.valueOf(abstractC38141kxA0G23.A06()) : null, strA002);
                        AbstractC38141kx abstractC38141kxA0G24 = abstractC38141kxA0G22.A0G("fundraiser_id");
                        C06T.A00(c06tA0H4, abstractC38141kxA0G24 != null ? abstractC38141kxA0G24.A0L() : null, "fundraiser_id");
                        AbstractC22354AkF.A1B(c06tA0H4, c58472jeA0H2, "fundraiser_sticker");
                    }
                    AbstractC38141kx abstractC38141kxA0G25 = abstractC38141kx.A0G("music_sticker");
                    if (abstractC38141kxA0G25 != null && (abstractC38141kxA0G2 = abstractC38141kxA0G25.A0G("bounds")) != null) {
                        C06T c06tA0H5 = ECI.A0H(GraphQlCallInput.A02, GF8.A00(abstractC38141kxA0G2), "bounds");
                        AbstractC38141kx abstractC38141kxA0G26 = abstractC38141kxA0G25.A0G("style");
                        C06T.A00(c06tA0H5, abstractC38141kxA0G26 != null ? Integer.valueOf(abstractC38141kxA0G26.A06()) : null, "style");
                        C06T.A00(c06tA0H5, A01(abstractC38141kxA0G25, "cover_artwork"), "cover_artwork");
                        AbstractC38141kx abstractC38141kxA0G27 = abstractC38141kxA0G25.A0G("is_explicit");
                        C06T.A00(c06tA0H5, abstractC38141kxA0G27 != null ? Boolean.valueOf(abstractC38141kxA0G27.A0R()) : null, "is_explicit");
                        C06T.A00(c06tA0H5, A01(abstractC38141kxA0G25, "album_title"), "album_title");
                        C06T.A00(c06tA0H5, A01(abstractC38141kxA0G25, "song_title"), "song_title");
                        AbstractC38141kx abstractC38141kxA0G28 = abstractC38141kxA0G25.A0G("scale_factor");
                        C06T.A00(c06tA0H5, abstractC38141kxA0G28 != null ? Double.valueOf(abstractC38141kxA0G28.A03()) : null, "scale_factor");
                        AbstractC22354AkF.A1B(c06tA0H5, c58472jeA0H2, "music_sticker");
                    }
                    AbstractC38141kx abstractC38141kxA0G29 = abstractC38141kx.A0G("add_yours_sticker");
                    if (abstractC38141kxA0G29 != null && (abstractC38141kxA0G = abstractC38141kxA0G29.A0G("sticker_bounds")) != null) {
                        C58472je c58472jeA004 = GF8.A00(abstractC38141kxA0G);
                        AbstractC38141kx abstractC38141kxA0G30 = abstractC38141kxA0G29.A0G("sticker_prompt_info");
                        if (abstractC38141kxA0G30 != null) {
                            C58472je c58472jeA0H5 = AbstractC22352AkD.A0H(98);
                            AbstractC38141kx abstractC38141kxA0G31 = abstractC38141kxA0G30.A0G("hide_attribution");
                            c58472jeA0H5.A07("hide_attribution", abstractC38141kxA0G31 != null ? Boolean.valueOf(abstractC38141kxA0G31.A0R()) : null);
                            AbstractC38141kx abstractC38141kxA0G32 = abstractC38141kxA0G30.A0G("is_disabled");
                            c58472jeA0H5.A07("is_disabled", abstractC38141kxA0G32 != null ? Boolean.valueOf(abstractC38141kxA0G32.A0R()) : null);
                            c58472jeA0H5.A0A("prompt_id", A01(abstractC38141kxA0G30, "prompt_id"));
                            String strA003 = AbstractC50862Ofx.A00(103);
                            c58472jeA0H5.A0A(strA003, A01(abstractC38141kxA0G30, strA003));
                            AbstractC38141kx abstractC38141kxA0G33 = abstractC38141kxA0G30.A0G("text");
                            c58472jeA0H5.A0A("text", abstractC38141kxA0G33 != null ? abstractC38141kxA0G33.A0L() : null);
                            C06T c06tA0H6 = ECI.A0H(GraphQlCallInput.A02, c58472jeA004, "sticker_bounds");
                            c06tA0H6.A0I(c58472jeA0H5.A03(), "sticker_prompt_info");
                            AbstractC22354AkF.A1B(c06tA0H6, c58472jeA0H2, "add_yours_sticker");
                        }
                    }
                    arrayListA0t.add(c58472jeA0H2);
                }
                return arrayListA0t;
            }
        }
        return C17700kr.A00;
    }
}
