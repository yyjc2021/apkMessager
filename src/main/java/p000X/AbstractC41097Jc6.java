package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.graphql.calls.GraphQlCallInput;

/* renamed from: X.Jc6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41097Jc6 {
    public static C58472je A00(GraphQlCallInput graphQlCallInput, Integer num, String str, String str2, String str3) {
        graphQlCallInput.A0A(str, str2);
        C58472je c58472je = new C58472je(StringTreeSet.OFFSET_BASE_ENCODING);
        c58472je.A0A("prompt", str3);
        c58472je.A06(graphQlCallInput, "src_image");
        c58472je.A0A("surface", "MESSENGER");
        c58472je.A0A("type", A01(num));
        return c58472je;
    }

    public static final String A01(Integer num) {
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        if (iA0E == 0) {
            return "STYLIZATION";
        }
        if (iA0E == 1) {
            return "BACKDROP";
        }
        if (iA0E == 2) {
            return "SEMANTIC_SEGMENTATION";
        }
        if (iA0E == 3) {
            return "CUTOUT_STICKER_SEMANTIC_SEGMENTATION";
        }
        throw C18N.A16();
    }
}
