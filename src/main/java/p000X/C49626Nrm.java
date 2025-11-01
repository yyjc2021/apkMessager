package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nrm */
/* loaded from: classes9.dex */
public final class C49626Nrm implements EAL {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C46796MQh A01;
    public final /* synthetic */ Ls1 A02;
    public final /* synthetic */ MVj A03;
    public final /* synthetic */ C48036MsW A04;

    public C49626Nrm(FbUserSession fbUserSession, C46796MQh c46796MQh, Ls1 ls1, MVj mVj, C48036MsW c48036MsW) {
        this.A02 = ls1;
        this.A00 = fbUserSession;
        this.A03 = mVj;
        this.A04 = c48036MsW;
        this.A01 = c46796MQh;
    }

    @Override // p000X.EAL
    public void C19(View view) {
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        Ls1.A05(view, this.A01, this.A03, this.A04);
    }

    @Override // p000X.EAL
    public void CML(View view) {
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        Ls1.A06(view, this.A01, this.A03, this.A04);
    }

    @Override // p000X.EAL
    public void CSS(View view) {
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        MVj mVj = this.A03;
        C48036MsW c48036MsW = this.A04;
        C46796MQh c46796MQh = this.A01;
        if (c48036MsW != null) {
            c48036MsW.A01.A01(EnumC46617MHz.A04, c48036MsW.A02._promotionId);
        }
        NM5 nm5 = mVj.A01;
        if (nm5 != null) {
            nm5.A05(c46796MQh != null ? c46796MQh.A00 : null);
            View.OnClickListener onClickListener = mVj.A00;
            if (onClickListener == null || !AbstractC33474FqD.A00(nm5.A0B.secondaryAction)) {
                return;
            }
            onClickListener.onClick(view);
        }
    }
}
