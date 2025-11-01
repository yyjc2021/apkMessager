package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.recyclerview.BetterRecyclerView;

/* renamed from: X.H5f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35867H5f implements InterfaceC76003eL {
    public final /* synthetic */ View.OnClickListener A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34334GIq A02;
    public final /* synthetic */ boolean A03;

    public C35867H5f(View.OnClickListener onClickListener, FbUserSession fbUserSession, C34334GIq c34334GIq, boolean z) {
        this.A02 = c34334GIq;
        this.A01 = fbUserSession;
        this.A03 = z;
        this.A00 = onClickListener;
    }

    @Override // p000X.InterfaceC76003eL
    public /* bridge */ /* synthetic */ void C98(View view) throws Resources.NotFoundException {
        C34334GIq c34334GIq = this.A02;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext(), 0, false);
        BetterRecyclerView betterRecyclerView = (BetterRecyclerView) view.findViewById(R.id._name_removed__res_0x7f0b098d);
        c34334GIq.A02 = betterRecyclerView;
        betterRecyclerView.A19(c34334GIq.A01);
        c34334GIq.A02.A1G(linearLayoutManager);
        Context context = c34334GIq.A03;
        view.setElevation(context.getResources().getDimension(2132344832));
        if (this.A03) {
            View.OnClickListener onClickListener = this.A00;
            View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b05e8);
            c34334GIq.A00 = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
                c34334GIq.A00.setOnClickListener(onClickListener);
                c34334GIq.A02.A1E(new C37545Hse(c34334GIq, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e), context.getResources().getDimensionPixelSize(2132344832), 0));
            }
        }
    }
}
