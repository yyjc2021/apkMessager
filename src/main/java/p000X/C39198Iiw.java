package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Iiw */
/* loaded from: classes8.dex */
public final class C39198Iiw extends CustomFrameLayout implements CallerContextable {
    public static final String __redex_internal_original_name = "RecentEmojiView";
    public RecyclerView A00;
    public FbUserSession A01;
    public C475727j A02;
    public C36518HWv A03;
    public BlueServiceOperationFactory A04;
    public HTL A05;
    public C37518HsD A06;
    public C27568Cxm A07;
    public FbTextView A08;
    public C7z8 A09;
    public ExecutorService A0A;
    public boolean A0B;
    public MigColorScheme A0C;

    public static void A00(C39198Iiw c39198Iiw, ImmutableList immutableList) {
        View view;
        if (c39198Iiw.A06 == null) {
            C37518HsD c37518HsDA0T = c39198Iiw.A05.A0T(c39198Iiw.getContext(), c39198Iiw.A01, c39198Iiw.A03);
            c39198Iiw.A06 = c37518HsDA0T;
            c37518HsDA0T.A08 = c39198Iiw.A07;
            c39198Iiw.A00.A19(c37518HsDA0T);
        }
        C37518HsD c37518HsD = c39198Iiw.A06;
        c37518HsD.A0C = immutableList;
        c37518HsD.A07();
        c39198Iiw.A06.A0J(c39198Iiw.A0C);
        if (immutableList.isEmpty()) {
            c39198Iiw.A00.setVisibility(8);
            view = c39198Iiw.A08;
        } else {
            c39198Iiw.A08.setVisibility(8);
            view = c39198Iiw.A00;
        }
        view.setVisibility(0);
    }

    public void A0U(MigColorScheme migColorScheme) {
        if (Objects.equal(this.A0C, migColorScheme)) {
            return;
        }
        this.A0C = migColorScheme;
        this.A08.setTextColor(migColorScheme != null ? migColorScheme.BCT() : Integer.MIN_VALUE);
        C37518HsD c37518HsD = this.A06;
        if (c37518HsD != null) {
            c37518HsD.A0J(migColorScheme);
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(561603592);
        super.onDetachedFromWindow();
        C475727j c475727j = this.A02;
        if (c475727j != null) {
            c475727j.A00(true);
            this.A02 = null;
        }
        C0DX.A0C(-287521124, iA06);
    }
}
