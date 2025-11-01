package p000X;

import android.app.Activity;
import android.content.ContentResolver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.platform.common.action.PlatformAppCall;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FAT extends AbstractC46967MYm {
    public final HTL A00;

    public FAT() {
        super.A00 = FAW.class;
        this.A01 = "com.facebook.platform.action.request.MESSAGE_DIALOG";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = (HTL) AbstractC272018e.A05(720);
    }

    @Override // p000X.AbstractC46967MYm
    public /* bridge */ /* synthetic */ MPJ A00(Activity activity, FbUserSession fbUserSession, AbstractC48668NFv abstractC48668NFv) {
        FAW faw = (FAW) abstractC48668NFv;
        AbstractC272018e.A0F(this.A00);
        try {
            C51p c51p = (C51p) AbstractC272018e.A05(49243);
            C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
            PlatformAppCall platformAppCall = ((AbstractC48668NFv) faw).A01;
            C06I c06iA0q = AbstractC22359AkK.A0q();
            F2u f2u = new F2u();
            ((AbstractC46385LzD) f2u).A00 = 163;
            ((AbstractC46385LzD) f2u).A01 = activity;
            f2u.A04 = c51p;
            ((AbstractC46385LzD) f2u).A02 = c35291fi;
            ((AbstractC46385LzD) f2u).A03 = platformAppCall;
            f2u.A05 = c06iA0q;
            f2u.A06 = platformAppCall.A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            f2u.A01 = (N0A) C272118f.A01(101176);
            f2u.A02 = (C27687Czw) AbstractC272018e.A05(83124);
            f2u.A00 = (ContentResolver) C28231Dh.A01(activity, 131205);
            f2u.A03 = faw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return f2u;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.AbstractC46967MYm
    public /* bridge */ /* synthetic */ AbstractC48668NFv A01() {
        return new FAW();
    }
}
