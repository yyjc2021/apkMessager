package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.browser.lite.chrome.container.BwPBrowserLiteChrome;
import com.facebook.browser.lite.chrome.widgets.progressbar.BondiProgressBar;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ngp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49118Ngp implements OZ4 {
    public ViewStub A00;
    public MW3 A01;
    public C47661Mm7 A02;
    public InterfaceC50561OYr A03;
    public BwPBrowserLiteChrome A04;

    @Override // p000X.OZ4
    public int ArS() {
        return 0;
    }

    @Override // p000X.OZ4
    public void BTl() {
        BondiProgressBar bondiProgressBar;
        BwPBrowserLiteChrome bwPBrowserLiteChrome = this.A04;
        if (bwPBrowserLiteChrome == null || (bondiProgressBar = bwPBrowserLiteChrome.A04) == null) {
            return;
        }
        bondiProgressBar.setProgress(0);
    }

    @Override // p000X.OZ4
    public void BmZ() {
    }

    @Override // p000X.OZ4
    public void CHZ(LVK lvk) {
    }

    @Override // p000X.OZ4
    public void CRI(String str) {
    }

    @Override // p000X.OZ4
    public void Ccp(String str) {
    }

    @Override // p000X.OZ4
    public void Clt() {
        BwPBrowserLiteChrome bwPBrowserLiteChrome;
        C48706NLt c48706NLt = C48706NLt.A08;
        if (c48706NLt == null || !c48706NLt.A03() || (bwPBrowserLiteChrome = this.A04) == null) {
            return;
        }
        MW3 mw3 = this.A01;
        C47659Mm5 c47659Mm5 = new C47659Mm5(this);
        ViewOnClickListenerC48806NbJ viewOnClickListenerC48806NbJ = new ViewOnClickListenerC48806NbJ(0, mw3.A0C, mw3, mw3.A03, mw3.A0A, mw3.A0B, c47659Mm5);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GlyphButton glyphButton = bwPBrowserLiteChrome.A06;
        if (glyphButton != null) {
            glyphButton.setContentDescription(C18N.A0t(AbstractC93734aB.A0B(glyphButton), R.string._name_removed__res_0x7f140021));
            glyphButton.setImageDrawable(AbstractC47016Maj.A00(AbstractC93734aB.A0B(glyphButton), C01892.fb_ic_dots_3_vertical_filled_24));
            glyphButton.setOnClickListener(viewOnClickListenerC48806NbJ);
        }
    }

    @Override // p000X.OZ4
    public void CwC(boolean z, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    @Override // p000X.OZ4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D3X(int i) {
        String str;
        ImageView imageView;
        String strBGq;
        View viewA04 = AbstractC44811L6q.A04(this.A00, i);
        C24750yX.A0K(viewA04, "null cannot be cast to non-null type com.facebook.browser.lite.chrome.container.BwPBrowserLiteChrome");
        BwPBrowserLiteChrome bwPBrowserLiteChrome = (BwPBrowserLiteChrome) viewA04;
        this.A04 = bwPBrowserLiteChrome;
        if (bwPBrowserLiteChrome != null) {
            bwPBrowserLiteChrome.A05 = this.A03;
            if (this.A02 == null) {
                C24750yX.A0O("browserMobileConfig");
                throw C0RU.createAndThrow();
            }
            Context context = bwPBrowserLiteChrome.getContext();
            View.inflate(context, C01932._name_removed__res_0x7f1e00ed, bwPBrowserLiteChrome);
            bwPBrowserLiteChrome.A04 = (BondiProgressBar) bwPBrowserLiteChrome.requireViewById(R.id._name_removed__res_0x7f0b0369);
            bwPBrowserLiteChrome.A00 = AbstractC36436HSr.A0Q(bwPBrowserLiteChrome, R.id._name_removed__res_0x7f0b0368);
            bwPBrowserLiteChrome.A06 = (GlyphButton) bwPBrowserLiteChrome.requireViewById(R.id._name_removed__res_0x7f0b036a);
            bwPBrowserLiteChrome.A02 = AbstractC165607oQ.A0B(bwPBrowserLiteChrome, R.id._name_removed__res_0x7f0b036d);
            bwPBrowserLiteChrome.A03 = AbstractC165607oQ.A0B(bwPBrowserLiteChrome, R.id._name_removed__res_0x7f0b036e);
            bwPBrowserLiteChrome.A01 = AbstractC36436HSr.A0Q(bwPBrowserLiteChrome, R.id._name_removed__res_0x7f0b036c);
            TextView textView = bwPBrowserLiteChrome.A03;
            if (textView != null) {
                NG3 ng3 = NG3.A07;
                if (ng3 == null || !ng3.A03()) {
                    C48706NLt c48706NLt = C48706NLt.A08;
                    if (c48706NLt == null) {
                        C18960nH.A0G("BwPBrowserLiteChrome", "BwPContext is null");
                    } else {
                        strBGq = c48706NLt.A05;
                    }
                } else {
                    strBGq = ng3.A01.BGq();
                }
                textView.setText(strBGq);
            }
            AbstractC165637oT.A12(context);
            String strA0k = AbstractC93744aC.A0k(bwPBrowserLiteChrome.getResources(), R.string._name_removed__res_0x7f14005a);
            NG3 ng32 = NG3.A07;
            if (ng32 == null || !ng32.A03()) {
                C48706NLt c48706NLt2 = C48706NLt.A08;
                if (c48706NLt2 == null) {
                    str = "BwPContext is null";
                } else {
                    C46118Lqn c46118Lqn = c48706NLt2.A03;
                    if (c46118Lqn.A00 == C0RG.A01) {
                        TextView textView2 = bwPBrowserLiteChrome.A02;
                        if (textView2 != null) {
                            textView2.setText(R.string._name_removed__res_0x7f140080);
                        }
                    } else if (c48706NLt2.A03()) {
                        String str2 = c46118Lqn.A04;
                        TextView textView3 = bwPBrowserLiteChrome.A02;
                        if (textView3 != null) {
                            if (str2 == null) {
                                str2 = strA0k;
                            }
                            textView3.setText(str2);
                        }
                    } else {
                        str = "Invalid BwP type";
                    }
                }
                C18960nH.A0G("BwPBrowserLiteChrome", str);
            }
            InterfaceC50561OYr interfaceC50561OYr = bwPBrowserLiteChrome.A05;
            if (interfaceC50561OYr != null) {
                C0X0 parentFragmentManager = interfaceC50561OYr.getParentFragmentManager();
                ImageView imageView2 = bwPBrowserLiteChrome.A01;
                if (imageView2 != null) {
                    ViewOnClickListenerC48818NbV.A01(imageView2, parentFragmentManager, 24);
                }
            }
            InterfaceC44638Kzx interfaceC44638Kzx = this.A01.A00;
            if (interfaceC44638Kzx != null && (imageView = bwPBrowserLiteChrome.A00) != null) {
                imageView.setContentDescription(interfaceC44638Kzx.AkF(AbstractC93734aB.A0B(imageView)));
                imageView.setImageDrawable(interfaceC44638Kzx.As5(AbstractC93734aB.A0B(imageView)));
                imageView.setOnClickListener(interfaceC44638Kzx.B3D());
            }
            bwPBrowserLiteChrome.bringToFront();
        }
    }

    @Override // p000X.OZ4
    public void D3d(int i) {
    }

    @Override // p000X.OZ4
    public void DJd(String str, Integer num) {
    }

    @Override // p000X.OZ4
    public void setProgress(int i) {
        BwPBrowserLiteChrome bwPBrowserLiteChrome = this.A04;
        if (bwPBrowserLiteChrome != null) {
            bwPBrowserLiteChrome.setProgress(i);
        }
    }
}
