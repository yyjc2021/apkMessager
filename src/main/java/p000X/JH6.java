package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.creation.model.EntrypointContextParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;

/* loaded from: classes8.dex */
public abstract class JH6 {
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C99824lL A00(EntrypointContextParams entrypointContextParams, ImageAspectRatio imageAspectRatio, ImagineSource imagineSource, String str, String str2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws Exception {
        C58472je c58472jeA0U;
        String str3;
        String str4;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, TIM.A01(imagineSource), "surface");
        C06T.A00(c06tA0Q, str, "surface_string_override");
        C09H c09hA1O = AbstractC16950jO.A1O();
        c09hA1O.add("ICEBREAKER");
        if (z5) {
            c09hA1O.add("IMAGINE_SPOTLIGHT");
        }
        if (z) {
            c09hA1O.add("MEMU_SPOTLIGHT_NOT_ONBOARDED");
            c09hA1O.add("MEMU_SPOTLIGHT_ONBOARDED");
        }
        if (z4) {
            c09hA1O.add("MEMU_SPOTLIGHT_NON_EDITABLE");
        }
        if (z6) {
            c09hA1O.add("IMAGINE_USER_UPLOADED_IMAGE");
        }
        C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
        if (entrypointContextParams != null) {
            Integer num = entrypointContextParams.A00;
            if (num == null || (str4 = entrypointContextParams.A01) == null) {
                c58472jeA0U = null;
                C42457K8h c42457K8hA00 = JH0.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = c42457K8hA00.A01;
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet, "surface");
                graphQlQueryParamSet.A07("supported_unit_types", C18N.A0d(c09hA1P));
                graphQlQueryParamSet.A05("num_icebreakers", Integer.valueOf(i));
                graphQlQueryParamSet.A06("icebreaker_orientation", AbstractC42037JuK.A09(imageAspectRatio));
                graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
                graphQlQueryParamSet.A04("wa_user_is_memu_eligible", Boolean.valueOf(z));
                if (z3) {
                    if (z) {
                        if (!z2) {
                            str3 = "MEMU";
                        }
                    }
                    graphQlQueryParamSet.A06("icebreaker_intent_filter", str3);
                } else {
                    str3 = z ? "MEMU_STICKERS" : "IMAGINE";
                    graphQlQueryParamSet.A06("icebreaker_intent_filter", str3);
                }
                C99824lL c99824lLA00 = C42457K8h.A00(c42457K8hA00);
                c99824lLA00.setMaxToleratedCacheAgeMs(0L);
                c99824lLA00.setNetworkTimeoutSeconds(i2);
                return c99824lLA00;
            }
            c58472jeA0U = AbstractC36436HSr.A0U();
            c58472jeA0U.A0A("entrypoint_context_type", num.intValue() == 0 ? "FB_POST" : null);
            c58472jeA0U.A0A("entrypoint_context_id", str4);
            c58472jeA0U.A0A("feedback_target_id_encoded", entrypointContextParams.A02);
        } else {
            c58472jeA0U = AbstractC36436HSr.A0U();
        }
        c58472jeA0U.A0A("surface_session_id", str2);
        c58472jeA0U.A0A("surface", "INTENTS");
        C42457K8h c42457K8hA002 = JH0.A00();
        GraphQlQueryParamSet graphQlQueryParamSet2 = c42457K8hA002.A01;
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSet2, "surface");
        graphQlQueryParamSet2.A07("supported_unit_types", C18N.A0d(c09hA1P));
        graphQlQueryParamSet2.A05("num_icebreakers", Integer.valueOf(i));
        graphQlQueryParamSet2.A06("icebreaker_orientation", AbstractC42037JuK.A09(imageAspectRatio));
        graphQlQueryParamSet2.A01(c58472jeA0U, "entrypoint_params");
        graphQlQueryParamSet2.A04("wa_user_is_memu_eligible", Boolean.valueOf(z));
        if (z3) {
        }
        C99824lL c99824lLA002 = C42457K8h.A00(c42457K8hA002);
        c99824lLA002.setMaxToleratedCacheAgeMs(0L);
        c99824lLA002.setNetworkTimeoutSeconds(i2);
        return c99824lLA002;
    }
}
