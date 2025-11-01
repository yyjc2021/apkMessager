package com.facebook.messaging.audio.composer;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C133736Py;
import p000X.C137926d9;
import p000X.C139016fC;
import p000X.C183888l0;
import p000X.C186188pa;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C40371pX;
import p000X.C43961wV;
import p000X.C59268TlC;
import p000X.C82503sC;
import p000X.C93814aK;
import p000X.JEQ;
import p000X.KHW;
import p000X.L77;
import p000X.TAR;
import p000X.TEW;
import p000X.TtF;

/* loaded from: classes11.dex */
public final class VoiceClipKeyboardView extends CustomFrameLayout {
    public Handler A00;
    public FbUserSession A01;
    public C40371pX A02;
    public C93814aK A03;
    public C133736Py A04;
    public AudioComposerContentView A05;
    public C82503sC A06;
    public TAR A07;
    public ThreadKey A08;
    public ThreadKey A09;
    public JEQ A0A;
    public L77 A0B;
    public C183888l0 A0C;
    public C43961wV A0D;
    public C139016fC A0E;
    public final Runnable A0F;
    public final C137926d9 A0G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceClipKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0F = new TtF(this);
        this.A0G = new C137926d9(false);
        A00();
    }

    private final void A00() {
        String str;
        A0T(C01932._name_removed__res_0x7f1e0551);
        Context context = getContext();
        this.A01 = AbstractC165637oT.A0G(context);
        this.A0A = (JEQ) AbstractC272018e.A05(114837);
        this.A02 = (C40371pX) C272118f.A01(131187);
        this.A0E = (C139016fC) AbstractC272018e.A07(context, 148421);
        this.A06 = (C82503sC) C272118f.A01(148438);
        this.A0C = (C183888l0) C272118f.A01(66715);
        this.A0B = (L77) C272118f.A01(65777);
        this.A00 = (Handler) AbstractC272018e.A05(16396);
        this.A04 = (C133736Py) AbstractC272018e.A05(69252);
        this.A03 = ((C186188pa) AbstractC272018e.A05(65538)).A00(context);
        setFocusableInTouchMode(true);
        this.A05 = (AudioComposerContentView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b016e);
        C43961wV c43961wVA00 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b016f));
        this.A0D = c43961wVA00;
        c43961wVA00.A02 = new KHW(this, 0);
        AudioComposerContentView audioComposerContentView = this.A05;
        if (audioComposerContentView == null) {
            str = "audioComposerContentView";
        } else {
            audioComposerContentView.A0G = new TEW(this);
            C139016fC c139016fC = this.A0E;
            str = "audioRecorderAsync";
            if (c139016fC != null) {
                c139016fC.A00 = new C59268TlC(this);
                Integer num = this.A0G.A09 ? C0RG.A01 : C0RG.A00;
                C24750yX.A0G(num, 0);
                c139016fC.A01 = num;
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        String str;
        int iA06 = C0DX.A06(275528324);
        super.onDetachedFromWindow();
        C139016fC c139016fC = this.A0E;
        if (c139016fC == null) {
            str = "audioRecorderAsync";
        } else {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                c139016fC.A07(fbUserSession);
                C0DX.A0C(402522490, iA06);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        String str;
        C24750yX.A0G(keyEvent, 1);
        C139016fC c139016fC = this.A0E;
        if (c139016fC == null) {
            str = "audioRecorderAsync";
        } else {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                c139016fC.A07(fbUserSession);
                return super.onKeyDown(i, keyEvent);
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        String str;
        int iA06 = C0DX.A06(-708146571);
        super.onWindowFocusChanged(z);
        if (!z) {
            C139016fC c139016fC = this.A0E;
            if (c139016fC == null) {
                str = "audioRecorderAsync";
            } else {
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    c139016fC.A07(fbUserSession);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C0DX.A0C(116432207, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceClipKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0F = new TtF(this);
        this.A0G = new C137926d9(false);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceClipKeyboardView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0F = new TtF(this);
        this.A0G = new C137926d9(false);
        A00();
    }
}
