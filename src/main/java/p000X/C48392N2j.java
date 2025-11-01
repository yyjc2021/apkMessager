package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.fbavatar.FbAvatarEditorBaseActivity;
import com.facebook.orca.R;

/* renamed from: X.N2j */
/* loaded from: classes9.dex */
public final class C48392N2j {
    public Context A00;

    public static C0X0 A00(C48392N2j c48392N2j) {
        Context context = c48392N2j.A00;
        C24750yX.A0K(context, AbstractC165597oP.A00(40));
        return ((FragmentActivity) context).BH4();
    }

    public final void A01() {
        Context context = this.A00;
        C24750yX.A0K(context, "null cannot be cast to non-null type com.facebook.fbavatar.FbAvatarEditorBaseActivity");
        FbAvatarEditorBaseActivity fbAvatarEditorBaseActivity = (FbAvatarEditorBaseActivity) context;
        fbAvatarEditorBaseActivity.A3F();
        fbAvatarEditorBaseActivity.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(Fragment fragment, String str, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        C0X0 c0x0A00 = A00(this);
        if (c0x0A00 != null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0A00);
            if (AbstractC49292Ff.A00(this.A00)) {
                if (i != 1) {
                    if (i != 2) {
                    }
                    i2 = R.anim._name_removed__res_0x7f01008b;
                    i3 = R.anim._name_removed__res_0x7f01008f;
                    i4 = R.anim._name_removed__res_0x7f01008a;
                    i5 = R.anim._name_removed__res_0x7f010090;
                    c0a7A0F.A0F(i2, i3, i4, i5);
                }
                i2 = R.anim._name_removed__res_0x7f01008a;
                i3 = R.anim._name_removed__res_0x7f010090;
                i4 = R.anim._name_removed__res_0x7f01008b;
                i5 = R.anim._name_removed__res_0x7f01008f;
                c0a7A0F.A0F(i2, i3, i4, i5);
            } else if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        c0a7A0F.A06 = 4099;
                    }
                    i2 = R.anim._name_removed__res_0x7f01008a;
                    i3 = R.anim._name_removed__res_0x7f010090;
                    i4 = R.anim._name_removed__res_0x7f01008b;
                    i5 = R.anim._name_removed__res_0x7f01008f;
                    c0a7A0F.A0F(i2, i3, i4, i5);
                }
                i2 = R.anim._name_removed__res_0x7f01008b;
                i3 = R.anim._name_removed__res_0x7f01008f;
                i4 = R.anim._name_removed__res_0x7f01008a;
                i5 = R.anim._name_removed__res_0x7f010090;
                c0a7A0F.A0F(i2, i3, i4, i5);
            }
            c0a7A0F.A0T(fragment, str, R.id._name_removed__res_0x7f0b0811);
            if (z) {
                c0a7A0F.A0X(str);
            }
            c0a7A0F.A07();
        }
    }

    public final void A03(String str) {
        C0X0 c0x0A00 = A00(this);
        if (c0x0A00 != null) {
            if (!c0x0A00.A1S()) {
                int iA0T = c0x0A00.A0T();
                for (int i = 0; i < iA0T; i++) {
                    if (C24750yX.areEqual(((C0A7) c0x0A00.A0d(i)).A0A, str)) {
                        c0x0A00.A1O(str, 1);
                        return;
                    }
                }
            }
            A01();
        }
    }
}
