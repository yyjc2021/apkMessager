package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.DEw */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27923DEw implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1182$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public ViewOnClickListenerC27923DEw(Object obj, Object obj2, String str, int i, boolean z) {
        this.f1182$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = z;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00ec  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        int i;
        String string;
        String str;
        IllegalStateException illegalStateExceptionA0P;
        int i2;
        C62112rg c62112rgA0A;
        switch (this.f1182$t) {
            case 0:
                iA05 = C0DX.A05(-1709644670);
                if (this.A03) {
                    AbstractC272018e.A05(69529);
                    FbUserSession fbUserSession = ((ThemePreviewFragment) this.A01).A00;
                    if (fbUserSession == null) {
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) this.A00;
                    Long lValueOf = threadThemeInfo != null ? Long.valueOf(threadThemeInfo.A0S) : null;
                    String str2 = this.A02;
                    if (lValueOf == null || (string = lValueOf.toString()) == null) {
                        string = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    D0J.A00(fbUserSession, "branded_chat_theme_preview", "click", "cancel_button", str2, C18O.A0x("theme", string));
                }
                AbstractC22352AkD.A1S(this.A01);
                i = 796371900;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(1659088959);
                boolean z = this.A03;
                str = "fbUserSession";
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A01;
                if (!z) {
                    GeneratedThemeCreationFragment.A0L(generatedThemeCreationFragment);
                    C27431Cuy c27431Cuy = (C27431Cuy) C273418w.A0D(generatedThemeCreationFragment.A0k);
                    if (generatedThemeCreationFragment.A03 != null) {
                        ThreadKey threadKey = generatedThemeCreationFragment.A0C;
                        if (threadKey == null) {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i2 = -1375539770;
                            C0DX.A0B(i2, iA05);
                            throw illegalStateExceptionA0P;
                        }
                        String str3 = this.A02;
                        c62112rgA0A = C18O.A0A(C273418w.A03(c27431Cuy.A00), "messenger_customthreads_submit_prompt");
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                            AbstractC22354AkF.A19(c62112rgA0A);
                            AbstractC22363AkO.A1F(c62112rgA0A, threadKey, "create_with_ai");
                            c62112rgA0A.A5q(EnumC26012CNm.AI_GENERATED_THEME, "theme_type");
                            c62112rgA0A.A7f("prompt_content", str3);
                            c62112rgA0A.Beo();
                        }
                        if (C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36323045229481779L)) {
                        }
                        GeneratedThemeCreationFragment.A0M(generatedThemeCreationFragment, this.A02);
                        i = 1631949561;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36323045229416242L)) {
                    C113475Ty c113475Ty = generatedThemeCreationFragment.A0I;
                    if (c113475Ty != null) {
                        c113475Ty.A01();
                    }
                    C113475Ty c113475Ty2 = new C113475Ty((C113465Tw) C273418w.A0D(generatedThemeCreationFragment.A0o));
                    c113475Ty2.A09(C865641e.A02(8.0d, 8.0d));
                    c113475Ty2.A05 = false;
                    c113475Ty2.A0A(new EGG(this.A00, 2));
                    generatedThemeCreationFragment.A0I = c113475Ty2;
                    c113475Ty2.A06(0.0d);
                    c113475Ty2.A07(180.0d);
                }
                C27431Cuy c27431Cuy2 = (C27431Cuy) C273418w.A0D(generatedThemeCreationFragment.A0k);
                if (generatedThemeCreationFragment.A03 != null) {
                    ThreadKey threadKey2 = generatedThemeCreationFragment.A0C;
                    if (threadKey2 == null) {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i2 = 792779146;
                        C0DX.A0B(i2, iA05);
                        throw illegalStateExceptionA0P;
                    }
                    c62112rgA0A = C18O.A0A(C273418w.A03(c27431Cuy2.A00), C18M.A00(1698));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC22361AkM.A18(c62112rgA0A, threadKey2);
                        AbstractC22354AkF.A19(c62112rgA0A);
                        AbstractC22363AkO.A1F(c62112rgA0A, threadKey2, "create_with_ai");
                        c62112rgA0A.A5q(EnumC26012CNm.AI_GENERATED_THEME, "theme_type");
                        c62112rgA0A.Beo();
                    }
                    if (C18N.A1X(AbstractC22355AkG.A0Y(generatedThemeCreationFragment), 36323045229481779L)) {
                        ((View) this.A00).performHapticFeedback(1);
                    }
                    GeneratedThemeCreationFragment.A0M(generatedThemeCreationFragment, this.A02);
                    i = 1631949561;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
                C0DX.A0B(i, iA05);
                return;
            default:
                C41681s6 c41681s6 = (C41681s6) this.A01;
                boolean z2 = this.A03;
                String str4 = this.A02;
                boolean z3 = !z2;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(Boolean.valueOf(z3)), "updateState:ExpandedTextComponent.updateTextExpanded");
                }
                ((C22724AqU) AbstractC272018e.A05(83048)).A03(new CommunityMessagingLoggerModel(null, null, str4, null, null, null, "community_description", "community_settings", z3 ? "expand_community_description" : "collapse_community_description", "messenger", null, null));
                return;
        }
    }
}
