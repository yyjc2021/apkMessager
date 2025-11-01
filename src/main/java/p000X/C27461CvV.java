package p000X;

import com.facebook.messaging.nativepagereply.privatereply.commentview.activity.PrivateReplyCommentViewActivity;
import redex.C$StoreFenceHelper;

/* renamed from: X.CvV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27461CvV {
    public final /* synthetic */ PrivateReplyCommentViewActivity A00;

    public C27461CvV(PrivateReplyCommentViewActivity privateReplyCommentViewActivity) {
        this.A00 = privateReplyCommentViewActivity;
    }

    public void A00(boolean z) {
        C23672BHh c23672BHhA0w;
        String strA0m;
        BOZ boz = this.A00.A04;
        if (boz == null) {
            C24750yX.A0O("commItemPart");
            throw C0RU.createAndThrow();
        }
        BOY boyA0w = boz.A0w();
        if (boyA0w == null || (c23672BHhA0w = boyA0w.A0w()) == null || (strA0m = c23672BHhA0w.A0m()) == null) {
            return;
        }
        C476427v c476427v = (C476427v) C272118f.A01(67668);
        DID did = new DID();
        did.A00 = strA0m;
        did.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v.A03(did);
    }
}
