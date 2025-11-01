package p000X;

import android.view.View;
import android.widget.LinearLayout;
import com.facebook.litho.LithoView;
import com.facebook.rapidreporting.p101ui.reportconfirmation.ReportConfirmationPromptView;

/* renamed from: X.Hnr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC37330Hnr extends LinearLayout implements View.OnClickListener {
    public View A00;
    public View A01;
    public JL2 A02;
    public LithoView A03;
    public LithoView A04;
    public I87 A05;
    public C41800Jnn A06;
    public ReportConfirmationPromptView A07;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-518066746);
        Object tag = view.getTag();
        if (EnumC39743IuC.class.isInstance(tag)) {
            int iOrdinal = ((EnumC39743IuC) tag).ordinal();
            if (iOrdinal == 0) {
                this.A06.A04();
            } else if (iOrdinal == 1) {
                this.A06.A03();
            } else if (iOrdinal == 2) {
                this.A06.A06(EnumC39839Ivk.CONFIRMATION);
            }
            i = -1529306752;
        } else {
            i = 1931815632;
        }
        C0DX.A0B(i, iA05);
    }
}
