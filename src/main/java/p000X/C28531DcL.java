package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.DcL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28531DcL implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ CXQ A05;
    public final /* synthetic */ ThreadThemeInfo A06;
    public final /* synthetic */ String A07;

    public C28531DcL(Context context, View view, FbUserSession fbUserSession, C273418w c273418w, C273418w c273418w2, CXQ cxq, ThreadThemeInfo threadThemeInfo, String str) {
        this.A02 = fbUserSession;
        this.A06 = threadThemeInfo;
        this.A07 = str;
        this.A00 = context;
        this.A04 = c273418w;
        this.A05 = cxq;
        this.A01 = view;
        this.A03 = c273418w2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String string;
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A02;
        Long lValueOf = Long.valueOf(this.A06.A0S);
        String str = this.A07;
        if (lValueOf == null || (string = lValueOf.toString()) == null) {
            string = ConstantsKt.CAMERA_ID_FRONT;
        }
        D0J.A00(fbUserSession, "branded_chat_theme_preview", "error", "theme", str, C18O.A0x("theme", string));
        String strA0t = C18N.A0t(this.A00, 2132017865);
        CXQ cxq = this.A05;
        C273418w.A07(cxq.A01).A06(new RunnableC28863Di0(this.A01, this.A03, cxq, strA0t));
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String string;
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A02;
        ThreadThemeInfo threadThemeInfo = this.A06;
        Long lValueOf = Long.valueOf(threadThemeInfo.A0S);
        String str = this.A07;
        if (lValueOf == null || (string = lValueOf.toString()) == null) {
            string = ConstantsKt.CAMERA_ID_FRONT;
        }
        D0J.A00(fbUserSession, "branded_chat_theme_preview", "submit", "theme", str, C18O.A0x("theme", string));
        String str2 = threadThemeInfo.A0f;
        C24750yX.A0C(str2);
        String strA14 = AbstractC165627oS.A14(this.A00, str2, 2132017866);
        CXQ cxq = this.A05;
        C273418w.A07(cxq.A01).A06(new RunnableC28863Di0(this.A01, this.A03, cxq, strA14));
    }
}
