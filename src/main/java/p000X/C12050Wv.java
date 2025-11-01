package p000X;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* renamed from: X.0Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12050Wv implements C0M8 {
    public final int A00;
    public final int A01;
    public final String A02;
    public final /* synthetic */ C0X0 A03;

    public C12050Wv(C0X0 c0x0, String str, int i, int i2) {
        this.A03 = c0x0;
        this.A02 = str;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.C0M8
    public boolean AVj(ArrayList arrayList, ArrayList arrayList2) {
        C0X0 c0x0 = this.A03;
        Fragment fragment = c0x0.A02;
        if (fragment == null || this.A01 >= 0 || this.A02 != null || !fragment.getChildFragmentManager().A1T()) {
            return c0x0.A1b(this.A02, arrayList, arrayList2, this.A01, this.A00);
        }
        return false;
    }
}
