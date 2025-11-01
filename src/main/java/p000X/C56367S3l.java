package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import java.util.ArrayList;

/* renamed from: X.S3l, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56367S3l extends FrameLayout {
    public ViewGroup A00;
    public boolean A01;

    public static void A00(View view, ArrayList arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            A00((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (!this.A01) {
            throw AnonymousClass001.A0P("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            ViewGroup viewGroup = this.A00;
            viewGroup.setTag(R.id._name_removed__res_0x7f0b095d, null);
            viewGroup.getOverlay().remove(this);
            this.A01 = false;
        }
    }
}
