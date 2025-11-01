package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hxz */
/* loaded from: classes8.dex */
public final class C37817Hxz extends C45I {
    public final FbUserSession A00;
    public final String A01;
    public final /* synthetic */ C39196Iiu A02;

    public C37817Hxz(FbUserSession fbUserSession, C39196Iiu c39196Iiu, String str) {
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = c39196Iiu;
        this.A00 = fbUserSession;
        this.A01 = str;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        FbUserSession fbUserSession;
        Integer num;
        BTP btp = (BTP) obj;
        C24750yX.A0G(btp, 0);
        ImmutableList immutableList = (ImmutableList) btp.A01;
        boolean zIsEmpty = immutableList.isEmpty();
        C39196Iiu c39196Iiu = this.A02;
        if (zIsEmpty) {
            fbUserSession = this.A00;
            c39196Iiu.A0M.A0Y();
            num = C0RG.A00;
        } else {
            StickerGridView stickerGridView = c39196Iiu.A0M;
            String string = c39196Iiu.getContext().getString(2132023162);
            String str = this.A01;
            C37489Hrk c37489Hrk = c39196Iiu.A0N.A05;
            if (c37489Hrk == null) {
                throw AnonymousClass001.A0O();
            }
            stickerGridView.A0i(immutableList, string, str, c37489Hrk.A0K);
            fbUserSession = this.A00;
            num = C0RG.A0C;
        }
        C39196Iiu.A03(fbUserSession, c39196Iiu, num);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C39196Iiu c39196Iiu = this.A02;
        FbUserSession fbUserSession = this.A00;
        c39196Iiu.A0M.A0Y();
        C39196Iiu.A03(fbUserSession, c39196Iiu, C0RG.A00);
    }
}
