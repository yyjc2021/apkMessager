package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ANw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21468ANw implements EA0 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ImmutableList A02;
    public final /* synthetic */ boolean A03;

    public C21468ANw(FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, boolean z) {
        this.A01 = threadKey;
        this.A00 = fbUserSession;
        this.A02 = immutableList;
        this.A03 = z;
    }

    @Override // p000X.EA0
    public void BsJ(View view, String str, int i) {
        Long lA0g;
        C24750yX.A0G(view, 1);
        ThreadKey threadKey = this.A01;
        boolean zA1C = threadKey.A1C();
        C125125um c125125um = (C125125um) AbstractC272018e.A05(66084);
        if (i != 16 && i != 25) {
            throw AnonymousClass001.A0q("JoinCallTitlebarButtonListener can only handle join call actions");
        }
        Context context = view.getContext();
        FbUserSession fbUserSession = this.A00;
        if (zA1C) {
            c125125um.A04(context, fbUserSession, threadKey, this.A02, null, true, this.A03);
        } else {
            String str2 = (String) AbstractC12100Xa.A0V(this.A02);
            c125125um.A05(context, fbUserSession, threadKey, "multiway_join_ongoing_one_to_one_call", (str2 == null || (lA0g = AbstractC18180ln.A0g(str2)) == null) ? 0L : lA0g.longValue(), this.A03);
        }
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
    }
}
