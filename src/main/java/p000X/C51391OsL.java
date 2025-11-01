package p000X;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.OsL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51391OsL extends LinearLayout {
    public View.OnClickListener A00;
    public List A01;

    public static View A00(C51391OsL c51391OsL) {
        View view = new View(c51391OsL.getContext());
        Resources resources = c51391OsL.getResources();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f));
        layoutParams.setMargins(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014), 0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014), 0);
        view.setLayoutParams(layoutParams);
        view.setBackgroundDrawable(new ColorDrawable(419430400));
        return view;
    }
}
