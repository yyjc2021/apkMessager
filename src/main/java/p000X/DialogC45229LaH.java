package p000X;

import android.os.Handler;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.LaH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class DialogC45229LaH extends DialogC39082Ift {
    public Handler A00;
    public ProgressBar A01;
    public FbUserSession A02;
    public DialogC37024HhJ A03;
    public GlyphView A04;
    public C0M4 A05;
    public DynamicDescriptorParams A06;
    public FbTextView A07;
    public String A08;
    public volatile boolean A09;
    public volatile boolean A0A;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.LaH) */
    public static final synchronized void A00(DialogC45229LaH dialogC45229LaH) {
        GlyphView glyphView;
        synchronized (dialogC45229LaH) {
            if (dialogC45229LaH.A0A && dialogC45229LaH.A09) {
                ProgressBar progressBar = dialogC45229LaH.A01;
                if (progressBar != null && (glyphView = dialogC45229LaH.A04) != null) {
                    progressBar.setVisibility(8);
                    glyphView.setVisibility(0);
                }
                dialogC45229LaH.A00.postDelayed(new O8W(dialogC45229LaH), 2000L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00af A[RETURN] */
    @Override // p000X.DialogC39082Ift, p000X.AbstractDialogC37018HhD, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void show() {
        String str;
        C48145Mue c48145Mue;
        Object c49675Ntk;
        ListenableFuture listenableFutureA04;
        int i;
        A0F(false, false);
        this.A0A = false;
        this.A00.postDelayed(new O8X(this), 4000L);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        String str2 = this.A08;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        switch (str2.hashCode()) {
            case -1945468359:
                if (str2.equals("p2p_send")) {
                    c48145Mue = (C48145Mue) this.A05.get();
                    DynamicDescriptorParams dynamicDescriptorParams = this.A06;
                    String str3 = dynamicDescriptorParams.A0E;
                    String str4 = dynamicDescriptorParams.A08;
                    String str5 = dynamicDescriptorParams.A00;
                    String str6 = dynamicDescriptorParams.A0D;
                    c49675Ntk = new C47790MoJ(this);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str3, "restricted_entity_id");
                    C06T.A00(c06tA0Q, str4, "credential_id");
                    C06T.A00(c06tA0Q, str5, "actor_id");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str6, "payment_type");
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45648Lhi.class, "AuthorizeDynamicDescriptorMutation", null, "input", "fbandroid", 1267760754, 96, 3956780601L, 3956780601L, false, true));
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    AbstractC93734aB.A1N(c99824lLA02, 412873616736935L);
                    listenableFutureA04 = c1obA02.A04(c99824lLA02);
                    i = 26;
                    C1E6.A0C(c48145Mue.A01, L9u.A00(c49675Ntk, c48145Mue, i), listenableFutureA04);
                    return;
                }
                return;
            case 3009503:
                str = "aymt";
                if (!str2.equals(str)) {
                    return;
                }
                c48145Mue = (C48145Mue) this.A05.get();
                DynamicDescriptorParams dynamicDescriptorParams2 = this.A06;
                String str7 = dynamicDescriptorParams2.A01;
                String str8 = dynamicDescriptorParams2.A08;
                String str9 = this.A08;
                c49675Ntk = new C49675Ntk(this);
                C45413LdW c45413LdW = new C45413LdW();
                C24750yX.A0G(str7, 0);
                c45413LdW.A08("legacy_account_id", str7);
                C24750yX.A0G(str8, 0);
                c45413LdW.A08("credential_id", str8);
                c45413LdW.A08("entrypoint", AbstractC47302Mfp.A00(str9));
                C99824lL c99824lL = new C99824lL(c45413LdW);
                C1OB c1obA022 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lL, 412873616736935L);
                listenableFutureA04 = c1obA022.A04(c99824lL);
                i = 25;
                C1E6.A0C(c48145Mue.A01, L9u.A00(c49675Ntk, c48145Mue, i), listenableFutureA04);
                return;
            case 130106941:
                if (!str2.equals("boost_screen_load")) {
                    return;
                }
                c48145Mue = (C48145Mue) this.A05.get();
                DynamicDescriptorParams dynamicDescriptorParams22 = this.A06;
                String str72 = dynamicDescriptorParams22.A01;
                String str82 = dynamicDescriptorParams22.A08;
                String str92 = this.A08;
                c49675Ntk = new C49675Ntk(this);
                C45413LdW c45413LdW2 = new C45413LdW();
                C24750yX.A0G(str72, 0);
                c45413LdW2.A08("legacy_account_id", str72);
                C24750yX.A0G(str82, 0);
                c45413LdW2.A08("credential_id", str82);
                c45413LdW2.A08("entrypoint", AbstractC47302Mfp.A00(str92));
                C99824lL c99824lL2 = new C99824lL(c45413LdW2);
                C1OB c1obA0222 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lL2, 412873616736935L);
                listenableFutureA04 = c1obA0222.A04(c99824lL2);
                i = 25;
                C1E6.A0C(c48145Mue.A01, L9u.A00(c49675Ntk, c48145Mue, i), listenableFutureA04);
                return;
            case 1731733506:
                str = "boost_load";
                if (!str2.equals(str)) {
                }
                c48145Mue = (C48145Mue) this.A05.get();
                DynamicDescriptorParams dynamicDescriptorParams222 = this.A06;
                String str722 = dynamicDescriptorParams222.A01;
                String str822 = dynamicDescriptorParams222.A08;
                String str922 = this.A08;
                c49675Ntk = new C49675Ntk(this);
                C45413LdW c45413LdW22 = new C45413LdW();
                C24750yX.A0G(str722, 0);
                c45413LdW22.A08("legacy_account_id", str722);
                C24750yX.A0G(str822, 0);
                c45413LdW22.A08("credential_id", str822);
                c45413LdW22.A08("entrypoint", AbstractC47302Mfp.A00(str922));
                C99824lL c99824lL22 = new C99824lL(c45413LdW22);
                C1OB c1obA02222 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lL22, 412873616736935L);
                listenableFutureA04 = c1obA02222.A04(c99824lL22);
                i = 25;
                C1E6.A0C(c48145Mue.A01, L9u.A00(c49675Ntk, c48145Mue, i), listenableFutureA04);
                return;
            case 1788783896:
                str = "boost_create";
                if (!str2.equals(str)) {
                }
                c48145Mue = (C48145Mue) this.A05.get();
                DynamicDescriptorParams dynamicDescriptorParams2222 = this.A06;
                String str7222 = dynamicDescriptorParams2222.A01;
                String str8222 = dynamicDescriptorParams2222.A08;
                String str9222 = this.A08;
                c49675Ntk = new C49675Ntk(this);
                C45413LdW c45413LdW222 = new C45413LdW();
                C24750yX.A0G(str7222, 0);
                c45413LdW222.A08("legacy_account_id", str7222);
                C24750yX.A0G(str8222, 0);
                c45413LdW222.A08("credential_id", str8222);
                c45413LdW222.A08("entrypoint", AbstractC47302Mfp.A00(str9222));
                C99824lL c99824lL222 = new C99824lL(c45413LdW222);
                C1OB c1obA022222 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lL222, 412873616736935L);
                listenableFutureA04 = c1obA022222.A04(c99824lL222);
                i = 25;
                C1E6.A0C(c48145Mue.A01, L9u.A00(c49675Ntk, c48145Mue, i), listenableFutureA04);
                return;
            default:
                return;
        }
    }
}
