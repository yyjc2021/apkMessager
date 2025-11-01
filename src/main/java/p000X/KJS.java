package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class KJS implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ EnumC49252Fb A03;
    public final /* synthetic */ C53962ak A04;
    public final /* synthetic */ UserKey A05;
    public final /* synthetic */ C36491HVk A06;

    public KJS(Uri uri, FbUserSession fbUserSession, EnumC49252Fb enumC49252Fb, C53962ak c53962ak, UserKey userKey, C36491HVk c36491HVk, int i) {
        this.A03 = enumC49252Fb;
        this.A02 = fbUserSession;
        this.A06 = c36491HVk;
        this.A00 = i;
        this.A04 = c53962ak;
        this.A05 = userKey;
        this.A01 = uri;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C18960nH.A0H("ThreadTileDrawableComponentSpec", "Failed to fetch image ", th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Uri uri = (Uri) obj;
        if (uri == null) {
            C18960nH.A0E("ThreadTileDrawableComponentSpec", "Failed to fetch URI");
            return;
        }
        C2F8 c2f8A01 = C2F8.A01(uri);
        c2f8A01.A0A = this.A03;
        C2CD c2cdA04 = c2f8A01.A04();
        FbUserSession fbUserSession = this.A02;
        C36491HVk c36491HVk = this.A06;
        int i = this.A00;
        C53962ak c53962ak = this.A04;
        UserKey userKey = this.A05;
        CallerContext callerContext = C2KA.A05;
        C4AG c4agA00 = c53962ak.A00(fbUserSession, callerContext, c2cdA04, userKey);
        Uri uri2 = this.A01;
        C37850Hyp c37850Hyp = (C37850Hyp) C37850Hyp.A09.A3k();
        if (c37850Hyp == null) {
            c37850Hyp = (C37850Hyp) AbstractC272018e.A05(114921);
        }
        Preconditions.checkNotNull(c4agA00);
        c37850Hyp.A04 = c4agA00;
        c37850Hyp.A00 = i;
        Preconditions.checkNotNull(c36491HVk);
        c37850Hyp.A05 = c36491HVk;
        c37850Hyp.A02 = uri2;
        c37850Hyp.A01 = 255;
        Preconditions.checkNotNull(callerContext);
        c37850Hyp.A03 = callerContext;
        c4agA00.DDv(c37850Hyp, C18N.A14(c37850Hyp.A06));
        c36491HVk.A07(c37850Hyp, i);
    }
}
