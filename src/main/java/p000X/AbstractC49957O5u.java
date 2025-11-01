package p000X;

import android.R;
import android.view.View;
import android.view.Window;

/* renamed from: X.O5u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49957O5u implements LED {
    @Override // p000X.LED
    public void BSU(Window window) {
        View viewFindViewById = window.findViewById(R.id.navigationBarBackground);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        }
    }

    @Override // p000X.LED
    public void BSZ(Window window) {
        View viewFindViewById = window.findViewById(R.id.statusBarBackground);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        }
    }

    @Override // p000X.LED
    public void DAN(Window window) {
        View viewFindViewById = window.findViewById(R.id.navigationBarBackground);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // p000X.LED
    public void DAb(Window window) {
        View viewFindViewById = window.findViewById(R.id.statusBarBackground);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }
}
