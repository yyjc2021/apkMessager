package com.facebook.messaging.threadview.messagelist.item.video;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.attachment.video.VideoMessageContainer$VideoState;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C138126dU;
import p000X.C156957Xf;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C35559GuM;
import p000X.C6SR;
import p000X.EnumC105054wK;
import p000X.HBH;
import p000X.InterfaceC164857ms;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC42265K0w;

/* loaded from: classes4.dex */
public final class ThreadViewVideoDialogFragment extends AbstractC48312Ay {
    public VideoMessageContainer$VideoState A00;
    public C138126dU A01;
    public C156957Xf A02;
    public Message A03;
    public final InterfaceC164857ms A05 = new C35559GuM(this);
    public final ViewTreeObserver.OnGlobalLayoutListener A04 = new ViewTreeObserverOnGlobalLayoutListenerC42265K0w(this, 2);

    @NeverInline
    public ThreadViewVideoDialogFragment() {
    }

    private final void A06(Bundle bundle) {
        if (bundle.containsKey("messageKey")) {
            this.A03 = (Message) bundle.getParcelable("messageKey");
        }
        if (bundle.containsKey("videoStateKey")) {
            this.A00 = (VideoMessageContainer$VideoState) bundle.getParcelable("videoStateKey");
        }
    }

    public static final void A08(ThreadViewVideoDialogFragment threadViewVideoDialogFragment) {
        C156957Xf c156957Xf = threadViewVideoDialogFragment.A02;
        if (c156957Xf != null) {
            C6SR c6sr = c156957Xf.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            c6sr.A0x = null;
        }
        C138126dU c138126dU = threadViewVideoDialogFragment.A01;
        if (c138126dU != null) {
            c138126dU.getViewTreeObserver().removeOnGlobalLayoutListener(threadViewVideoDialogFragment.A04);
        }
        if (threadViewVideoDialogFragment.isAdded()) {
            threadViewVideoDialogFragment.A10();
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        A0q(2, C01942._name_removed__res_0x7f1f0501);
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.7bK
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return false;
            }
        });
        return dialogA0y;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        C138126dU c138126dU = this.A01;
        if (c138126dU != null) {
            c138126dU.A0Y(EnumC105054wK.A2g);
        }
        A08(this);
        return false;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(583944075);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle != null) {
            A06(bundle);
        } else if (bundle2 != null) {
            A06(bundle2);
        }
        C0DX.A08(-779274338, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1448609336);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        CallerContext callerContext = C138126dU.A1h;
        Context context = getContext();
        C24750yX.A0F(context);
        C138126dU c138126dU = new C138126dU(fbUserSessionA0K, context);
        this.A01 = c138126dU;
        c138126dU.A0X(this.A03);
        C138126dU c138126dU2 = this.A01;
        C24750yX.A0F(c138126dU2);
        c138126dU2.A0H = getChildFragmentManager();
        C138126dU c138126dU3 = this.A01;
        C24750yX.A0F(c138126dU3);
        c138126dU3.A0p = this.A05;
        C138126dU c138126dU4 = this.A01;
        C24750yX.A0F(c138126dU4);
        c138126dU4.A19 = true;
        C138126dU c138126dU5 = this.A01;
        C0DX.A08(-942708751, iA02);
        return c138126dU5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(157246394);
        super.onPause();
        C138126dU c138126dU = this.A01;
        if (c138126dU != null) {
            c138126dU.getViewTreeObserver().removeOnGlobalLayoutListener(this.A04);
            C138126dU c138126dU2 = this.A01;
            C24750yX.A0F(c138126dU2);
            this.A00 = c138126dU2.A0V();
        }
        C0DX.A08(-1440942107, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(760410660);
        super.onResume();
        C138126dU c138126dU = this.A01;
        if (c138126dU != null) {
            c138126dU.getViewTreeObserver().addOnGlobalLayoutListener(this.A04);
            C138126dU c138126dU2 = this.A01;
            C24750yX.A0F(c138126dU2);
            c138126dU2.post(new HBH(this));
        }
        C0DX.A08(-275385583, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("messageKey", this.A03);
        C138126dU c138126dU = this.A01;
        bundle.putParcelable("videoStateKey", c138126dU != null ? c138126dU.A0V() : null);
    }
}
