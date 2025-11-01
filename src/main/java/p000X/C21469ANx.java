package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ANx */
/* loaded from: classes5.dex */
public final class C21469ANx implements EA0 {
    public final ImmutableList A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C209869yh A03;
    public final /* synthetic */ MigColorScheme A04;
    public final /* synthetic */ ImmutableList A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;

    public C21469ANx(FbUserSession fbUserSession, ThreadKey threadKey, C209869yh c209869yh, MigColorScheme migColorScheme, ImmutableList immutableList, String str, boolean z) {
        this.A05 = immutableList;
        this.A01 = fbUserSession;
        this.A07 = z;
        this.A04 = migColorScheme;
        this.A03 = c209869yh;
        this.A02 = threadKey;
        this.A06 = str;
        this.A00 = C6S7.A00(immutableList);
    }

    @Override // p000X.EA0
    public void BsJ(View view, String str, int i) {
        C24750yX.A0G(view, 1);
        C209869yh c209869yh = this.A03;
        FbUserSession fbUserSession = this.A01;
        new G5L(view, fbUserSession, new C21233ADo(view, fbUserSession, this.A02, this, c209869yh, this.A05), this.A04, this.A07).A00.A01();
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
    }
}
