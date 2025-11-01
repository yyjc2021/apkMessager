package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;

/* renamed from: X.AwX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23066AwX extends C4C1 {
    public static final String __redex_internal_original_name = "CancelDialogFragment";
    public final C0K4 A00;
    public final C0K4 A01;

    public C23066AwX() {
        C29689Dwi c29689DwiA01 = C29689Dwi.A01(this, 1);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C29689Dwi.A00(num, c29689DwiA01, 3);
        C08O c08oA1G = AbstractC93734aB.A1G(C23105AxC.class);
        this.A00 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A00, 4), C29679DwY.A00(this, c0k4A00, 1), C29679DwY.A00(c0k4A00, null, 0), c08oA1G);
        C0K4 c0k4A002 = C29689Dwi.A00(num, C29689Dwi.A01(this, 2), 5);
        C08O c08oA1G2 = AbstractC93734aB.A1G(C23133Axk.class);
        this.A01 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A002, 6), C29679DwY.A00(this, c0k4A002, 3), C29679DwY.A00(c0k4A002, null, 2), c08oA1G2);
    }

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A01;
        DialogC23010AvO dialogC23010AvO = new DialogC23010AvO(contextRequireContext, (C23930BRh) C23133Axk.A00(c0k4).A00);
        AbstractC22353AkE.A0k(this.A00).A01(CDH.A00);
        dialogC23010AvO.A03.setText(((P1K) C23133Axk.A00(c0k4).A02).A01);
        dialogC23010AvO.A00.setText(((P1K) C23133Axk.A00(c0k4).A02).A00);
        TextView textView = dialogC23010AvO.A01;
        textView.setText(((P1K) C23133Axk.A00(c0k4).A02).A02);
        textView.setOnClickListener(DFI.A01(dialogC23010AvO, this, 69));
        TextView textView2 = dialogC23010AvO.A02;
        textView2.setText(((P1K) C23133Axk.A00(c0k4).A02).A03);
        textView2.setOnClickListener(DFI.A01(dialogC23010AvO, this, 70));
        return dialogC23010AvO;
    }
}
