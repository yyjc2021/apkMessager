package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.java2js.JSContext;
import com.facebook.java2js.JSExecutionScope;
import com.facebook.java2js.LocalJSRef;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.LinkedList;

/* renamed from: X.Jqa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41855Jqa {
    public boolean A01 = false;
    public final LinkedList A04 = C18N.A11();
    public String A00 = null;
    public boolean A02 = false;
    public final InterfaceC44255Ktc A03 = new K9Y(this);

    public static LocalJSRef A00(JSContext jSContext, JSExecutionScope jSExecutionScope, String str) {
        LocalJSRef globalObject = jSContext.getGlobalObject(jSExecutionScope);
        LocalJSRef localJSRefMakeJavaScriptString = LocalJSRef.makeJavaScriptString(jSExecutionScope, str);
        return new LocalJSRef(LocalJSRef.getPropertyByName(jSExecutionScope.jsContext.mNativeCtx, globalObject.mEncoded, localJSRefMakeJavaScriptString.mEncoded));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(FbUserSession fbUserSession, C41855Jqa c41855Jqa, String str, String str2) {
        boolean z;
        if (c41855Jqa.A02) {
            String str3 = c41855Jqa.A00;
            if (str3 != null) {
                z = str3.equals(ConstantsKt.CAMERA_ID_FRONT) ? false : true;
            }
            Handler handler = C42033JuD.A00;
            C0CO.A06(z, "User must be logged in to perform console.log()");
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "message");
            C06T.A00(c06tA0Q, str, "type");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, c41855Jqa.A00, "actor_id");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C38034I5b.class, "FBNativeTemplateStateEvalJSV2Mutation", null, "input", "fbandroid", -323684781, 384, 485554304L, 485554304L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA02, 700740894025229L);
            c1obA02.A04(c99824lLA02);
        }
    }
}
