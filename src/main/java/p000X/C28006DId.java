package p000X;

import android.widget.TextView;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import java.util.List;

/* renamed from: X.DId, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28006DId implements E7A {
    public final /* synthetic */ GamingLoginNativeToSFragment A00;

    public C28006DId(GamingLoginNativeToSFragment gamingLoginNativeToSFragment) {
        this.A00 = gamingLoginNativeToSFragment;
    }

    @Override // p000X.E7A
    public void DJM(String str, String str2, String str3, List list) {
        GamingLoginNativeToSFragment gamingLoginNativeToSFragment = this.A00;
        C27614Cyd c27614Cyd = gamingLoginNativeToSFragment.A08;
        String str4 = "gamingLoginNativeToSContextController";
        if (c27614Cyd != null) {
            EnumC46568MFv enumC46568MFv = EnumC46568MFv.A04;
            c27614Cyd.A09 = list;
            c27614Cyd.A02 = str2;
            c27614Cyd.A06 = AbstractC27657CzS.A01(str);
            c27614Cyd.A01 = enumC46568MFv;
            TextView textView = gamingLoginNativeToSFragment.A03;
            if (textView == null) {
                str4 = "permissionDescriptionView";
            } else {
                C27614Cyd c27614Cyd2 = gamingLoginNativeToSFragment.A08;
                if (c27614Cyd2 != null) {
                    CharSequence charSequence = c27614Cyd2.A02;
                    if (charSequence != null) {
                        textView.setText(charSequence);
                        return;
                    }
                    str4 = "permissionDescription";
                }
            }
        }
        C24750yX.A0O(str4);
        throw C0RU.createAndThrow();
    }
}
