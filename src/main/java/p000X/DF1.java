package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class DF1 implements View.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ I02 A01;
    public final /* synthetic */ C27230Cqz A02;
    public final /* synthetic */ E7X A03;
    public final /* synthetic */ E9O A04;
    public final /* synthetic */ Emoji A05;
    public final /* synthetic */ Emoji A06;
    public final /* synthetic */ C201289gp A07;
    public final /* synthetic */ boolean A08;

    public DF1(FbUserSession fbUserSession, I02 i02, C27230Cqz c27230Cqz, E7X e7x, E9O e9o, Emoji emoji, Emoji emoji2, C201289gp c201289gp, boolean z) {
        this.A06 = emoji;
        this.A05 = emoji2;
        this.A04 = e9o;
        this.A08 = z;
        this.A03 = e7x;
        this.A07 = c201289gp;
        this.A00 = fbUserSession;
        this.A02 = c27230Cqz;
        this.A01 = i02;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-1586822726);
        C56642gE c56642gE = Emoji.A02;
        Emoji emoji = this.A06;
        String strA07 = c56642gE.A07(emoji);
        Emoji emoji2 = this.A05;
        String strA072 = c56642gE.A07(emoji2);
        E9O e9o = this.A04;
        if (e9o != null) {
            String strA00 = emoji2.A00();
            if (strA072 == null) {
                strA072 = "none";
            }
            if (strA07 == null) {
                strA07 = "none";
            }
            e9o.CSy(strA00, strA072, strA07, this.A08);
        }
        this.A03.C2l(CL1.A03, emoji, null, this.A08);
        this.A07.A01(AbstractC165627oS.A0y(this.A02.A01).BEL(emoji));
        this.A01.A07();
        C0DX.A0B(1843458196, iA05);
    }
}
