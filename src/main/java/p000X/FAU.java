package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.platform.common.action.PlatformAppCall;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FAU extends AbstractC46967MYm {
    public final HTL A00;
    public final C47P A01;

    public FAU() {
        super.A00 = FAV.class;
        super.A01 = "com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HTL htl = (HTL) AbstractC272018e.A05(721);
        C47P c47p = (C47P) C272118f.A01(98421);
        this.A00 = htl;
        this.A01 = c47p;
    }

    @Override // p000X.AbstractC46967MYm
    public /* bridge */ /* synthetic */ MPJ A00(Activity activity, FbUserSession fbUserSession, AbstractC48668NFv abstractC48668NFv) {
        FAV fav = (FAV) abstractC48668NFv;
        AbstractC272018e.A0F(this.A00);
        try {
            C51p c51p = (C51p) AbstractC272018e.A05(49243);
            C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
            PlatformAppCall platformAppCall = ((AbstractC48668NFv) fav).A01;
            C06I c06iA0q = AbstractC22359AkK.A0q();
            F2t f2t = new F2t();
            ((AbstractC46385LzD) f2t).A00 = 179;
            ((AbstractC46385LzD) f2t).A01 = activity;
            f2t.A04 = c51p;
            ((AbstractC46385LzD) f2t).A02 = c35291fi;
            f2t.A03 = platformAppCall;
            f2t.A05 = c06iA0q;
            f2t.A06 = platformAppCall.A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            f2t.A00 = fbUserSession;
            f2t.A01 = (C34058G2j) C272118f.A01(101040);
            f2t.A02 = fav;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return f2t;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.AbstractC46967MYm
    public /* bridge */ /* synthetic */ AbstractC48668NFv A01() {
        C47P c47p = this.A01;
        C24750yX.A0G(c47p, 1);
        FAV fav = new FAV();
        fav.A00 = c47p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fav;
    }
}
