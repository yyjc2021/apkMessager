package p000X;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DDJ implements DialogInterface.OnKeyListener {

    /* renamed from: $t */
    public final int f1161$t;
    public final Object A00;

    public DDJ(Object obj, int i) {
        this.f1161$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x00a6, code lost:
    
        if (r1 != null) goto L102;
     */
    @Override // android.content.DialogInterface.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        AbstractC882949k abstractC882949k;
        int iAbs;
        if (this.f1161$t == 0) {
            C24750yX.A0G(keyEvent, 2);
            return i == 4 && keyEvent.getAction() == 1 && ((AbstractC48312Ay) this.A00).Bqr();
        }
        if ((i != 25 && i != 24) || keyEvent.getAction() != 0) {
            return false;
        }
        MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A00;
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = msgrQuicksnapComposerFragment.A06;
        if (msgrQuicksnapAudienceList == null || !C24750yX.areEqual(msgrQuicksnapAudienceList.A02, AbstractC26484CeJ.A00(C0RG.A01))) {
            C23180AyY c23180AyY = msgrQuicksnapComposerFragment.A04;
            if (c23180AyY != null) {
                C22603AoM c22603AoM = new C22603AoM(msgrQuicksnapComposerFragment, 10);
                RecyclerView recyclerView = c23180AyY.A01;
                if (recyclerView != null && (abstractC882949k = recyclerView.A0K) != null) {
                    int width = recyclerView.getWidth() / 2;
                    int iA0V = abstractC882949k.A0V();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    for (int i3 = 0; i3 < iA0V; i3++) {
                        View viewA0g = abstractC882949k.A0g(i3);
                        if (viewA0g != null && (iAbs = Math.abs(((viewA0g.getLeft() + viewA0g.getRight()) / 2) - width)) < i2) {
                            view = viewA0g;
                            i2 = iAbs;
                        }
                    }
                    if (view != null) {
                        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b079f);
                        View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b0a2a);
                        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
                            viewFindViewById = viewFindViewById2;
                        }
                        C23180AyY.A00(viewFindViewById, c22603AoM);
                        return true;
                    }
                }
                c22603AoM.invoke();
                return true;
            }
            C51641Owo c51641Owo = msgrQuicksnapComposerFragment.A05;
            if (c51641Owo != null) {
                c51641Owo.A1X();
                return true;
            }
        } else {
            C23093Awz c23093AwzA0X = AbstractC22356AkH.A0X(msgrQuicksnapComposerFragment);
            C23977BVx c23977BVx = new C23977BVx();
            c23977BVx.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C0VW.A00(null, c23977BVx, (C0VW) c23093AwzA0X.A00);
        }
        return true;
    }
}
