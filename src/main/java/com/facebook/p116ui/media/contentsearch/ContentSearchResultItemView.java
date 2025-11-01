package com.facebook.p116ui.media.contentsearch;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC41561Jjd;
import p000X.AbstractC43441vY;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C39040IfC;
import p000X.C40735JQe;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.C43961wV;
import p000X.C865641e;
import p000X.ECF;
import p000X.EnumC105054wK;
import p000X.EnumC41571rt;
import p000X.JK5;
import p000X.K0A;
import p000X.K0P;
import p000X.ViewOnTouchListenerC42255K0m;

/* loaded from: classes8.dex */
public class ContentSearchResultItemView extends CustomFrameLayout implements CallerContextable {
    public static final CallerContext A0F = CallerContext.A06(ContentSearchResultItemView.class);
    public static final C865641e A0G = new C865641e(1000.0d, 50.0d);
    public static final C865641e A0H = new C865641e(120.0d, 10.0d);
    public View A00;
    public ImageView A01;
    public ImageViewWithAspectRatio A02;
    public LithoView A03;
    public C40735JQe A04;
    public RichVideoPlayer A05;
    public C43961wV A06;
    public boolean A07;
    public int A08;
    public ViewStub A09;
    public ImageView A0A;
    public C113475Ty A0B;
    public C113465Tw A0C;
    public C43961wV A0D;
    public final C0M4 A0E;

    public ContentSearchResultItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0E = C271918d.A00(115403);
        ImmutableList immutableList = JK5.A00;
        this.A08 = 0;
        this.A07 = true;
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        ViewStub viewStub;
        this.A0C = (C113465Tw) AbstractC272018e.A05(49282);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0L);
            ImmutableList immutableList = JK5.A00;
            this.A08 = typedArrayObtainStyledAttributes.getInt(1, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i = this.A08;
        int i2 = C01932._name_removed__res_0x7f1e0150;
        if (i == 1) {
            i2 = C01932._name_removed__res_0x7f1e0250;
        }
        A0T(i2);
        this.A02 = (ImageViewWithAspectRatio) requireViewById(R.id._name_removed__res_0x7f0b0594);
        this.A05 = (RichVideoPlayer) requireViewById(R.id._name_removed__res_0x7f0b1320);
        this.A03 = (LithoView) requireViewById(R.id._name_removed__res_0x7f0b058f);
        this.A09 = (ViewStub) requireViewById(R.id._name_removed__res_0x7f0b0d0a);
        C0M4 c0m4 = this.A0E;
        c0m4.get();
        c0m4.get();
        ViewStub viewStub2 = this.A09;
        C24750yX.A0G(viewStub2, 0);
        viewStub2.setLayoutResource(C01932._name_removed__res_0x7f1e03a7);
        View viewInflate = viewStub2.inflate();
        C24750yX.A0C(viewInflate);
        ImageView imageView = (ImageView) viewInflate;
        this.A01 = imageView;
        Preconditions.checkNotNull(imageView);
        imageView.setVisibility(8);
        this.A00 = requireViewById(R.id._name_removed__res_0x7f0b16f1);
        this.A06 = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b0597);
        this.A0A = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0595);
        C113465Tw c113465Tw = this.A0C;
        Preconditions.checkNotNull(c113465Tw);
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(A0G);
        c113475Ty.A0A(new C39040IfC(this));
        this.A0B = c113475Ty;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        setOnClickListener(new K0A(fbUserSessionA0N, this, 79));
        setOnLongClickListener(new K0P(fbUserSessionA0N, this, 3));
        setOnTouchListener(new ViewOnTouchListenerC42255K0m(this, 14));
        if (this.A08 == 1 && C18N.A1X(C1CO.A03(), 72343097697117752L) && (viewStub = (ViewStub) findViewById(R.id._name_removed__res_0x7f0b0593)) != null) {
            C43961wV c43961wV = new C43961wV();
            c43961wV.A01 = viewStub;
            this.A0D = c43961wV;
        }
    }

    public void A0U(MediaResource mediaResource) {
        C43961wV c43961wV = this.A0D;
        String strA00 = mediaResource == null ? null : AbstractC41561Jjd.A00(mediaResource.A0G);
        if (c43961wV != null) {
            if (strA00 == null || !AbstractC16250gj.A1H("Giphy", "Tenor", "Klipy").contains(strA00)) {
                c43961wV.A03();
                return;
            }
            c43961wV.A04();
            View viewA09 = AbstractC93744aC.A09(c43961wV);
            TextView textViewA0D = ECF.A0D(viewA09, R.id._name_removed__res_0x7f0b066d);
            View viewFindViewById = viewA09.findViewById(R.id._name_removed__res_0x7f0b066e);
            Context context = viewA09.getContext();
            EnumC41571rt enumC41571rt = EnumC41571rt.A0L;
            C41611rx c41611rx = C41601rw.A02;
            AbstractC165617oR.A11(viewFindViewById, c41611rx.A03(context, enumC41571rt));
            if (textViewA0D != null) {
                textViewA0D.setText(strA00);
                AbstractC36436HSr.A10(context, textViewA0D, EnumC41571rt.A1Z, c41611rx);
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        RichVideoPlayer richVideoPlayer;
        int iA06 = C0DX.A06(221567757);
        if (i == 0 && (richVideoPlayer = this.A05) != null && richVideoPlayer.getVisibility() == 0) {
            RichVideoPlayer richVideoPlayer2 = this.A05;
            if (richVideoPlayer2.A08 != null) {
                richVideoPlayer2.ChJ(EnumC105054wK.A09);
            }
        }
        C0DX.A0C(1751075049, iA06);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        double d;
        super.setPressed(z);
        if (this.A07) {
            C113475Ty c113475Ty = this.A0B;
            if (z) {
                c113475Ty.A09(A0G);
                d = 1.0d;
            } else {
                c113475Ty.A09(A0H);
                d = 0.0d;
            }
            c113475Ty.A07(d);
        }
    }

    public ContentSearchResultItemView(Context context) {
        super(context);
        this.A0E = C271918d.A00(115403);
        ImmutableList immutableList = JK5.A00;
        this.A08 = 0;
        this.A07 = true;
        A00(context, null);
    }

    public ContentSearchResultItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0E = C271918d.A00(115403);
        ImmutableList immutableList = JK5.A00;
        this.A08 = 0;
        this.A07 = true;
        A00(context, attributeSet);
    }
}
