package p000X;

import android.content.Context;

/* renamed from: X.Jdf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41191Jdf {
    public static final C93784aG A00 = AbstractC22358AkJ.A0l();

    public static DialogInterfaceC37358Hog A00(Context context, C40929JYj c40929JYj, C40929JYj c40929JYj2, CharSequence charSequence, CharSequence charSequence2) {
        C23061AwO c23061AwOA04 = A00.A04(context);
        if (charSequence != null) {
            c23061AwOA04.A0P(charSequence);
        }
        if (charSequence2 != null) {
            c23061AwOA04.A0J(charSequence2);
        }
        if (c40929JYj != null) {
            c23061AwOA04.A0G(c40929JYj.A00, c40929JYj.A01);
        }
        c23061AwOA04.A0E(c40929JYj2.A00, c40929JYj2.A01);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new DDM(6, dialogInterfaceC37358HogA0L, c40929JYj2, c40929JYj));
        return dialogInterfaceC37358HogA0L;
    }
}
