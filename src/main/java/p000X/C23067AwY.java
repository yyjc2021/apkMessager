package p000X;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.TextView;

/* renamed from: X.AwY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23067AwY extends C4C1 {
    public static final String __redex_internal_original_name = "ErrorDialogFragment";
    public final C0K4 A00;
    public final C0K4 A01;

    public C23067AwY() {
        C29689Dwi c29689DwiA01 = C29689Dwi.A01(this, 7);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C29689Dwi.A00(num, c29689DwiA01, 9);
        C08O c08oA1G = AbstractC93734aB.A1G(C23105AxC.class);
        this.A00 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A00, 10), C29679DwY.A00(this, c0k4A00, 5), C29679DwY.A00(c0k4A00, null, 4), c08oA1G);
        C0K4 c0k4A002 = C29689Dwi.A00(num, C29689Dwi.A01(this, 8), 11);
        C08O c08oA1G2 = AbstractC93734aB.A1G(C23133Axk.class);
        this.A01 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A002, 12), C29679DwY.A00(this, c0k4A002, 7), C29679DwY.A00(c0k4A002, null, 6), c08oA1G2);
    }

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC23010AvO dialogC23010AvO = new DialogC23010AvO(requireContext(), (C23930BRh) C23133Axk.A00(this.A01).A00);
        AbstractC22353AkE.A0k(this.A00).A01(CDJ.A00);
        dialogC23010AvO.A03.setText(((C23929BRg) C23133Axk.A00(this.A01).A04).A03);
        dialogC23010AvO.A00.setText(((C23929BRg) C23133Axk.A00(this.A01).A04).A02);
        TextView textView = dialogC23010AvO.A01;
        textView.setText(((C23929BRg) C23133Axk.A00(this.A01).A04).A04);
        textView.setOnClickListener(new DFI(dialogC23010AvO, this, 71));
        TextView textView2 = dialogC23010AvO.A02;
        textView2.setText(((C23929BRg) C23133Axk.A00(this.A01).A04).A00);
        textView2.setTextColor(((C23929BRg) C23133Axk.A00(this.A01).A04).A01);
        textView2.setOnClickListener(new DFI(dialogC23010AvO, this, 72));
        return dialogC23010AvO;
    }
}
