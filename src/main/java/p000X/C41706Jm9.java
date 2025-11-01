package p000X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.Jm9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41706Jm9 {
    public int A00;
    public Context A01;
    public View A02;
    public LinearLayout A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public LithoView A07;
    public C131626Ho A08;
    public JMD A09;
    public MigColorScheme A0A;
    public FbImageButton A0B;
    public FbImageButton A0C;
    public FbImageButton A0D;
    public BetterTextView A0E;
    public BetterTextView A0F;
    public CharSequence A0G;
    public Integer A0H;
    public String A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C41706Jm9 c41706Jm9) {
        JMD jmd = c41706Jm9.A09;
        if (jmd != null) {
            if (c41706Jm9.A0J) {
                boolean z = c41706Jm9.A0L;
                InterfaceC44607KzR interfaceC44607KzR = jmd.A00.A07;
                if (interfaceC44607KzR != null) {
                    interfaceC44607KzR.Cze(z);
                }
            }
        }
        A01(c41706Jm9);
    }

    public static final void A01(C41706Jm9 c41706Jm9) {
        FbImageButton fbImageButton = c41706Jm9.A0D;
        AbstractC36436HSr.A1F(fbImageButton, c41706Jm9.A0J ? EnumC34131dQ.A4G : EnumC34131dQ.A4I, AbstractC165617oR.A0D(c41706Jm9.A05));
        fbImageButton.setColorFilter(c41706Jm9.A0J ? c41706Jm9.A00 : c41706Jm9.A0A.Ask());
        fbImageButton.setVisibility(AbstractC165627oS.A01(c41706Jm9.A0L ? 1 : 0));
    }

    public final void A02(String str) {
        if (str != null) {
            this.A0I = str;
        } else {
            Context context = this.A01;
            if (context != null) {
                str = context.getResources().getString(2132033806);
                this.A0I = str;
            }
        }
        this.A0H = C0RG.A00;
        this.A0F.setText(this.A0I);
    }
}
