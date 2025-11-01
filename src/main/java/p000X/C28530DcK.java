package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetostory.ShareToStoryHscrollButtonImplementation;

/* renamed from: X.DcK */
/* loaded from: classes6.dex */
public final class C28530DcK implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ShareToStoryHscrollButtonImplementation A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public C28530DcK(Context context, FbUserSession fbUserSession, ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation, String str, String str2, String str3, String str4, String str5) {
        this.A02 = shareToStoryHscrollButtonImplementation;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = str;
        this.A07 = str2;
        this.A03 = str3;
        this.A06 = str4;
        this.A05 = str5;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation = this.A02;
        G7i g7i = (G7i) C273418w.A0D(shareToStoryHscrollButtonImplementation.A01);
        FbUserSession fbUserSession = this.A01;
        g7i.A00(this.A00, fbUserSession, ((FbUserSessionImpl) fbUserSession).A00, this.A04, shareToStoryHscrollButtonImplementation.A04, this.A05, this.A07, this.A03, this.A06);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        String strA0t = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BBM.class, -847746627, -86961694)) == null) ? null : ht4A0J.A0t(-724044987);
        ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation = this.A02;
        G7i g7i = (G7i) C273418w.A0D(shareToStoryHscrollButtonImplementation.A01);
        FbUserSession fbUserSession = this.A01;
        g7i.A00(this.A00, fbUserSession, ((FbUserSessionImpl) fbUserSession).A00, this.A04, shareToStoryHscrollButtonImplementation.A04, strA0t, this.A07, this.A03, this.A06);
    }
}
