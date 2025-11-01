package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135616Xm implements InterfaceC55676Rmd {
    public final C273418w A00;
    public final FbUserSession A01;
    public final C93814aK A02;
    public final C186188pa A03;

    public C135616Xm(View view, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273518x.A00(68440);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(65538);
        this.A03 = c186188pa;
        this.A02 = c186188pa.A00(view.getContext());
    }

    @Override // p000X.InterfaceC55676Rmd
    public void CKa(Integer num) {
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
            case 6:
                ((C8CD) C273418w.A0D(this.A00)).A04("AudioClipPlaybackCallback");
                this.A02.A02();
                break;
            case 1:
            case 2:
            case 3:
            case 5:
                this.A02.A05(-1);
                ((C8CD) C273418w.A0D(this.A00)).A02();
                break;
        }
    }
}
