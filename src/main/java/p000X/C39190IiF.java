package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.common.p034ui.widgets.text.RowReceiptTextView;
import com.facebook.widget.CustomFrameLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.IiF */
/* loaded from: classes8.dex */
public final class C39190IiF extends CustomFrameLayout {
    public int A00;
    public ViewGroup A01;
    public FbUserSession A02;
    public C273418w A03;
    public RowReceiptTextView A04;
    public C6T7 A05;
    public InterfaceC162357ib A06;
    public C8WW A07;
    public C8WP A08;
    public C2VJ A09;

    public static final void A00(C39190IiF c39190IiF, String str, int i) {
        boolean zA0D = AbstractC29281Ij.A0D(str);
        RowReceiptTextView rowReceiptTextView = c39190IiF.A04;
        String string = zA0D ? c39190IiF.getResources().getString(i) : AbstractC93744aC.A0l(c39190IiF.getResources(), str, i);
        J53 j53 = new J53();
        j53.A01 = string;
        j53.A00 = null;
        j53.A02 = null;
        j53.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rowReceiptTextView.A09(j53);
        rowReceiptTextView.setVisibility(0);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1461320187);
        super.onAttachedToWindow();
        this.A05.A00();
        C0DX.A0C(372025402, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1448732126);
        super.onDetachedFromWindow();
        this.A05.A01();
        C0DX.A0C(-544424999, iA06);
    }
}
