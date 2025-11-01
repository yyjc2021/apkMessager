package p000X;

import android.content.Context;

/* renamed from: X.FDk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC32374FDk extends AbstractC39022Ieu {
    public static final String __redex_internal_original_name = "SelfieTimeoutFragment";
    public HME A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof HME) {
            this.A00 = (HME) context;
        }
    }

    @Override // p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(1857113316);
        super.onDetach();
        this.A00 = null;
        C0DX.A08(-1092598528, iA02);
    }
}
