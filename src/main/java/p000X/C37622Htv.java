package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Htv */
/* loaded from: classes8.dex */
public final class C37622Htv extends C0X5 {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C42570KCq A04;
    public JNW A05;
    public List A06;

    private final int A00() {
        int i = this.A00;
        if (i >= 0) {
            return i;
        }
        Context context = this.A01;
        int iMin = Math.min(C18O.A08(context).widthPixels / AbstractC36436HSr.A08(context.getResources()), 7);
        this.A00 = iMin;
        return iMin;
    }

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return this.A01.getResources().getString(2132022038);
    }

    @Override // p000X.C0X5
    public int A0D() {
        List list = this.A06;
        int i = 0;
        if (list == null) {
            return 0;
        }
        int size = list.size() / Math.max(1, A00());
        if (A00() > 0 && AbstractC22359AkK.A05(this.A06) % A00() > 0) {
            i = 1;
        }
        return size + i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (this.A06 != null) {
            int iA00 = i * A00();
            int iMin = Math.min(A00() + iA00, AbstractC22359AkK.A05(this.A06));
            List list = this.A06;
            C24750yX.A0K(list, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.messaging.montage.composer.doodle.EmojiViewModel>");
            builder.addAll(list.subList(iA00, iMin));
        }
        Context context = viewGroup.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0124, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        AbstractC36436HSr.A13(context.getResources(), viewGroup2, 2132022038);
        viewGroup.addView(viewGroup2);
        C273418w.A0G(this.A03);
        Context contextA0B = AbstractC93734aB.A0B(viewGroup2);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA0B, 114812);
        FbUserSession fbUserSession = this.A02;
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0K(immutableListBuild, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.messaging.montage.composer.doodle.EmojiViewModel>");
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, immutableListBuild);
        int size = immutableListBuild.size();
        if (viewGroup2.getChildCount() != size) {
            while (viewGroup2.getChildCount() > size) {
                viewGroup2.removeViewAt(0);
            }
            while (viewGroup2.getChildCount() < size) {
                View viewInflate2 = LayoutInflater.from(contextA0B).inflate(C01932._name_removed__res_0x7f1e01c3, viewGroup2, false);
                C24750yX.A0K(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
                c271918dA0J.get();
                Map map = C41633Jko.A09;
                C24750yX.A0G(viewInflate2, 2);
                C41633Jko c41633Jko = new C41633Jko();
                c41633Jko.A03 = fbUserSession;
                c41633Jko.A05 = new C42569KCp(c41633Jko);
                View viewFindViewById = viewInflate2.findViewById(R.id._name_removed__res_0x7f0b078c);
                C24750yX.A0K(viewFindViewById, ECE.A00(0));
                c41633Jko.A02 = (ImageView) viewFindViewById;
                c41633Jko.A00 = AbstractC22353AkE.A0G(viewInflate2, R.id._name_removed__res_0x7f0b01e2);
                c41633Jko.A01 = viewInflate2;
                c41633Jko.A04 = AbstractC22354AkF.A0D();
                viewInflate2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC42192JzB(c41633Jko));
                viewInflate2.setOnClickListener(new ViewOnClickListenerC42213JzW(c41633Jko));
                viewInflate2.setOnTouchListener(new K0W(c41633Jko));
                c41633Jko.A08 = zA0Q;
                c41633Jko.A07 = zA0Q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                viewInflate2.setTag(c41633Jko);
                viewGroup2.addView(viewInflate2);
            }
        }
        int size2 = immutableListBuild.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Object tag = viewGroup2.getChildAt(i2).getTag();
            if (tag == null) {
                throw AnonymousClass001.A0O();
            }
            C41633Jko c41633Jko2 = (C41633Jko) tag;
            C40809JTk c40809JTk = (C40809JTk) immutableListBuild.get(i2);
            C40809JTk c40809JTk2 = c41633Jko2.A06;
            if (c40809JTk2 != null) {
                C42569KCp c42569KCp = c41633Jko2.A05;
                C24750yX.A0G(c42569KCp, 0);
                c40809JTk2.A03.remove(c42569KCp);
                c41633Jko2.A06 = null;
            }
            c41633Jko2.A06 = c40809JTk;
            if (c40809JTk != null) {
                C42569KCp c42569KCp2 = c41633Jko2.A05;
                C24750yX.A0G(c42569KCp2, 0);
                c40809JTk.A03.add(c42569KCp2);
            }
            C41633Jko.A00(c41633Jko2, false);
            ImageView imageView = c41633Jko2.A02;
            if (imageView.getContext() != null) {
                C40809JTk c40809JTk3 = c41633Jko2.A06;
                if (c40809JTk3 != null && c40809JTk3.A02 != null) {
                    Emoji emoji = c40809JTk3.A02;
                    imageView.setContentDescription(emoji != null ? emoji.A00() : null);
                    AbstractC36435HSq.A1S(c41633Jko2.A02);
                }
            }
        }
        return viewGroup2;
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, view, obj);
        if (view == obj) {
            return zA0Q;
        }
        return false;
    }
}
