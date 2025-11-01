package com.facebook.messaging.media.ephemeralmedia.viewer;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.ephemeralmedia.viewer.gesture.EphemeralMediaViewerGestureContainer;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.screenshotdetection.ThreadScreenshotDetector;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p000X.AbstractC07540Bh;
import p000X.AbstractC105624xc;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC43371vR;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C056602h;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0X0;
import p000X.C125465vQ;
import p000X.C136646ar;
import p000X.C1738489v;
import p000X.C181278g2;
import p000X.C186188pa;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18Q;
import p000X.C1917791u;
import p000X.C1CO;
import p000X.C207119s4;
import p000X.C24750yX;
import p000X.C26918Clh;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27801Bb;
import p000X.C33804Fvz;
import p000X.C40221J5k;
import p000X.C40234J5x;
import p000X.C40627JLv;
import p000X.C40628JLw;
import p000X.C40629JLx;
import p000X.C41681s6;
import p000X.C41958JsT;
import p000X.C42584KDe;
import p000X.C42601KDv;
import p000X.C43961wV;
import p000X.C48332Ba;
import p000X.C4MP;
import p000X.C56571SId;
import p000X.C5TM;
import p000X.C5TN;
import p000X.C7Sn;
import p000X.C7TC;
import p000X.C84443wC;
import p000X.C866641o;
import p000X.C8sZ;
import p000X.C93814aK;
import p000X.DialogInterfaceOnKeyListenerC42107Jva;
import p000X.F09;
import p000X.GJJ;
import p000X.GK5;
import p000X.InterfaceC162457il;
import p000X.InterfaceC44297KuI;
import p000X.InterfaceC880348f;
import p000X.JW8;
import p000X.JZT;
import p000X.KDL;
import p000X.L77;
import p000X.L8T;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class EphemeralMediaViewerFragment extends AbstractC48312Ay implements InterfaceC880348f, CallerContextable {
    public static final CallerContext A09 = CallerContext.A06(EphemeralMediaViewerFragment.class);
    public C207119s4 A00;
    public C43961wV A01;
    public FbUserSession A02;
    public C93814aK A03;
    public C41958JsT A04;
    public final C0M4 A07 = C271918d.A00(690);
    public final C0M4 A08 = C271918d.A00(65538);
    public final C0M4 A05 = C271818c.A00(65725);
    public final C0M4 A06 = C271818c.A00(65777);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        A0q(2, C01942._name_removed__res_0x7f1f04de);
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setOnKeyListener(new DialogInterfaceOnKeyListenerC42107Jva(this, 0));
        return dialogA0y;
    }

    @Override // p000X.InterfaceC880348f
    public CustomKeyboardLayout AiH() {
        C43961wV c43961wVA0e = this.A01;
        if (c43961wVA0e == null) {
            c43961wVA0e = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b061c);
            this.A01 = c43961wVA0e;
        }
        return (CustomKeyboardLayout) c43961wVA0e.A01();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        GJJ gjj;
        C41958JsT c41958JsT = this.A04;
        if (c41958JsT == null || (gjj = c41958JsT.A0H) == null) {
            return false;
        }
        C136646ar c136646ar = gjj.A08;
        if (c136646ar != null && c136646ar.A1y()) {
            return true;
        }
        if (gjj.A00.getVisibility() != 0) {
            return false;
        }
        GJJ.A00(gjj);
        return true;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ImmutableList immutableListReverse;
        int iA02 = C0DX.A02(-1801317598);
        super.onCreate(bundle);
        this.A02 = C18O.A0C().A05(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Message message = (Message) bundle2.getParcelable("message_key");
            ThreadSummary threadSummary = (ThreadSummary) this.mArguments.getParcelable("thread_summary_key");
            if (message != null && threadSummary != null) {
                C4MP c4mp = (C4MP) this.A07.get();
                Context context = getContext();
                FbUserSession fbUserSession = this.A02;
                CallerContext callerContext = A09;
                C0X0 childFragmentManager = getChildFragmentManager();
                AbstractC272018e.A0F(c4mp);
                try {
                    C41958JsT c41958JsT = new C41958JsT();
                    c41958JsT.A0E = C271918d.A00(115361);
                    c41958JsT.A0F = C271818c.A00(68798);
                    c41958JsT.A07 = C271818c.A00(67989);
                    c41958JsT.A06 = C271818c.A00(67425);
                    c41958JsT.A05 = AbstractC93744aC.A0H();
                    c41958JsT.A0T = AbstractC93734aB.A0x();
                    c41958JsT.A0S = AbstractC93734aB.A0x();
                    c41958JsT.A0U = false;
                    c41958JsT.A0Q = new C42601KDv(c41958JsT);
                    c41958JsT.A0P = new KDL(c41958JsT);
                    c41958JsT.A00 = context;
                    c41958JsT.A0D = new C271918d(context, 69461);
                    c41958JsT.A0C = new C271918d(context, 66504);
                    c41958JsT.A0B = C271918d.A00(689);
                    c41958JsT.A0A = C271918d.A00(147832);
                    c41958JsT.A08 = C271918d.A00(687);
                    c41958JsT.A09 = C271918d.A00(688);
                    c41958JsT.A03 = fbUserSession;
                    c41958JsT.A0N = message;
                    c41958JsT.A04 = callerContext;
                    c41958JsT.A0O = threadSummary;
                    c41958JsT.A02 = childFragmentManager;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A04 = c41958JsT;
                    C4MP c4mp2 = (C4MP) c41958JsT.A0B.get();
                    FbUserSession fbUserSession2 = c41958JsT.A03;
                    Context context2 = c41958JsT.A00;
                    Message message2 = c41958JsT.A0N;
                    C40627JLv c40627JLv = new C40627JLv(c41958JsT);
                    AbstractC272018e.A0F(c4mp2);
                    C18Q.A0W(fbUserSession2, context2, message2);
                    C7TC c7tc = new C7TC();
                    c7tc.A02 = fbUserSession2;
                    c7tc.A01 = context2;
                    c7tc.A04 = message2;
                    c7tc.A03 = c40627JLv;
                    c7tc.A06 = new CopyOnWriteArraySet();
                    FbUserSession fbUserSession3 = c7tc.A02;
                    C1738489v c1738489v = (C1738489v) AbstractC29061Hl.A06(fbUserSession3, 66938);
                    c1738489v.mediaMessageListeners.add(new C42584KDe(c7tc));
                    ImmutableList immutableList = c1738489v.A02;
                    if (immutableList == null) {
                        immutableListReverse = ImmutableList.m410of();
                    } else {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            MediaMessageItem mediaMessageItem = (MediaMessageItem) it.next();
                            Message messageAzZ = mediaMessageItem.AzZ();
                            if (messageAzZ != null && !((C181278g2) AbstractC29061Hl.A06(fbUserSession3, 66539)).A00(messageAzZ)) {
                                long j = message2.A05;
                                C40221J5k c40221J5k = new C40221J5k();
                                c40221J5k.A04 = mediaMessageItem.AzM();
                                MediaResource mediaResourceAyd = mediaMessageItem.Ayd();
                                c40221J5k.A03 = mediaResourceAyd;
                                c40221J5k.A02 = mediaResourceAyd.A0R;
                                c40221J5k.A01 = j;
                                long j2 = mediaResourceAyd.A08;
                                if (j2 == 0) {
                                    j2 = 6000;
                                }
                                c40221J5k.A00 = j2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builderA0x.add((Object) c40221J5k);
                            }
                        }
                        immutableListReverse = builderA0x.build().reverse();
                    }
                    C24750yX.A0C(immutableListReverse);
                    c7tc.A05 = immutableListReverse;
                    c7tc.A00 = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c41958JsT.A0L = c7tc;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
        }
        C0DX.A08(-1760033021, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1378785125);
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.getWindow() != null) {
            Window window = this.mDialog.getWindow();
            C24750yX.A0G(window, 0);
            AbstractC43371vR.A00(window, 5381);
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01d8, viewGroup, false);
        C0DX.A08(628767624, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-437853813);
        C93814aK c93814aK = this.A03;
        if (c93814aK != null) {
            c93814aK.A05(-1);
        }
        super.onDestroy();
        C0DX.A08(-104747519, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C207119s4 c207119s4;
        ThreadKey threadKey;
        super.onDismiss(dialogInterface);
        Activity activityA1J = A1J();
        if ((activityA1J == null || !activityA1J.isChangingConfigurations()) && (c207119s4 = this.A00) != null) {
            c207119s4.A00.get();
        }
        C41958JsT c41958JsT = this.A04;
        if (c41958JsT == null || (threadKey = c41958JsT.A0N.A0V) == null) {
            return;
        }
        C0M4 c0m4 = c41958JsT.A0D;
        GK5 gk5 = (GK5) c0m4.get();
        FbUserSession fbUserSession = c41958JsT.A03;
        gk5.A00(fbUserSession, EphemeralMediaState.SEEN, threadKey, c41958JsT.A0T.build());
        ((GK5) c0m4.get()).A00(fbUserSession, EphemeralMediaState.EXPIRED, threadKey, c41958JsT.A0S.build());
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1942719518);
        super.onPause();
        C41958JsT c41958JsT = this.A04;
        if (c41958JsT != null) {
            ThreadScreenshotDetector threadScreenshotDetector = (ThreadScreenshotDetector) c41958JsT.A0F.get();
            InterfaceC162457il interfaceC162457il = c41958JsT.A0Q;
            C24750yX.A0G(interfaceC162457il, 0);
            threadScreenshotDetector.A00.remove(interfaceC162457il);
            C41958JsT.A01(c41958JsT);
        }
        C0DX.A08(169644140, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        int iA02 = C0DX.A02(-1114127101);
        super.onResume();
        C0M4 c0m4 = this.A05;
        if (AbstractC93754aD.A0B(c0m4) != null && (window = AbstractC93754aD.A0B(c0m4).getWindow()) != null) {
            if (((L77) this.A06.get()).A09(AbstractC105624xc.A00(getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}))) {
                window.clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
            } else {
                window.setFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
            }
        }
        C41958JsT c41958JsT = this.A04;
        if (c41958JsT != null) {
            C0M4 c0m42 = c41958JsT.A0F;
            ThreadScreenshotDetector threadScreenshotDetector = (ThreadScreenshotDetector) c0m42.get();
            InterfaceC162457il interfaceC162457il = c41958JsT.A0Q;
            C24750yX.A0G(interfaceC162457il, 0);
            threadScreenshotDetector.A00.add(interfaceC162457il);
            ((L8T) c0m42.get()).A06();
            ((L8T) c0m42.get()).A03();
            C41958JsT.A02(c41958JsT);
        }
        C0DX.A08(-433508475, iA02);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b A[PHI: r4
      0x010b: PHI (r4v2 X.5TN) = (r4v1 X.5TN), (r4v5 X.5TN) binds: [B:37:0x00a6, B:39:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String strA01;
        super.onViewCreated(view, bundle);
        C41958JsT c41958JsT = this.A04;
        if (c41958JsT != null) {
            ((L8T) c41958JsT.A0F.get()).init();
            c41958JsT.A0T = AbstractC93734aB.A0x();
            c41958JsT.A0S = AbstractC93734aB.A0x();
            C43961wV c43961wVA00 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b061c));
            c41958JsT.A0G = (LithoView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1693);
            c41958JsT.A0R = (FbTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b17c3);
            c41958JsT.A0A.get();
            FbUserSession fbUserSession = c41958JsT.A03;
            ThreadSummary threadSummary = c41958JsT.A0O;
            LithoView lithoView = c41958JsT.A0G;
            Context context = c41958JsT.A00;
            String string = context.getResources().getString(2132020104);
            C18Q.A0J(1, fbUserSession, threadSummary, lithoView, string);
            C7Sn c7Sn = new C7Sn();
            c7Sn.A01 = fbUserSession;
            Context contextA00 = C41681s6.A00(lithoView.A0A);
            c7Sn.A00 = contextA00;
            c7Sn.A04 = C273318u.A00(66391);
            c7Sn.A05 = C273518x.A00(82004);
            c7Sn.A03 = C273518x.A00(16710);
            c7Sn.A02 = C273318u.A01(contextA00, 66204);
            c7Sn.A08 = threadSummary;
            c7Sn.A06 = lithoView;
            c7Sn.A09 = string;
            FbUserSession fbUserSession2 = c7Sn.A01;
            C5TM c5tm = (C5TM) AbstractC29061Hl.A06(fbUserSession2, 65584);
            ThreadSummary threadSummary2 = c7Sn.A08;
            C5TN c5tnA04 = c5tm.A04(threadSummary2);
            if (c5tnA04 == null) {
                c5tnA04 = C5TM.A03(((C48332Ba) AbstractC29061Hl.A06(fbUserSession2, 65744)).A00(ThreadKey.A0R(threadSummary2.A0i)));
                if (c5tnA04 == null) {
                    strA01 = null;
                } else {
                    strA01 = ((C125465vQ) C273418w.A0D(c7Sn.A04)).A01(c5tnA04, -1);
                    C24750yX.A0K(strA01, C18M.A00(5));
                }
                c7Sn.A0A = strA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41958JsT.A0M = c7Sn;
                c7Sn.A07 = new C26918Clh(c41958JsT);
                String strA0l = strA01 != null ? AbstractC93744aC.A0l(c41958JsT.A00.getResources(), strA01, 2132022324) : context.getResources().getString(2132022325);
                C4MP c4mp = (C4MP) c41958JsT.A08.get();
                C0X0 c0x0 = c41958JsT.A02;
                FrameLayout frameLayout = (FrameLayout) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0de5);
                FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0540);
                AbstractC272018e.A0F(c4mp);
                try {
                    GJJ gjj = new GJJ();
                    C271918d c271918dA00 = C271918d.A00(32913);
                    gjj.A06 = c271918dA00;
                    gjj.A03 = C271818c.A00(68315);
                    gjj.A05 = C271918d.A00(98641);
                    gjj.A09 = new F09(gjj);
                    gjj.A0C = new C56571SId(gjj);
                    gjj.A07 = new C27801Bb(context, 49494);
                    gjj.A02 = fbUserSession;
                    gjj.A01 = c0x0;
                    gjj.A00 = frameLayout;
                    gjj.A0E = c43961wVA00;
                    gjj.A0D = fbTextView;
                    gjj.A0B = threadSummary;
                    gjj.A0F = strA0l;
                    gjj.A04 = new C056602h(new C8sZ(context, fbUserSession, 5));
                    ((C866641o) c271918dA00.get()).CxP(((C84443wC) gjj.A03.get()).A00());
                    boolean zA1X = C18N.A1X(C1CO.A08(), 2342157464507589077L);
                    FbTextView fbTextView2 = gjj.A0D;
                    if (zA1X) {
                        AbstractC93744aC.A18(fbTextView2, gjj, 5);
                    } else {
                        fbTextView2.setVisibility(8);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c41958JsT.A0H = gjj;
                    gjj.A0A = new C33804Fvz(c41958JsT);
                    c41958JsT.A0K = (EphemeralMediaViewerGestureContainer) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b07ca);
                    C4MP c4mp2 = (C4MP) c41958JsT.A09.get();
                    EphemeralMediaViewerGestureContainer ephemeralMediaViewerGestureContainer = c41958JsT.A0K;
                    CallerContext callerContext = c41958JsT.A04;
                    JW8 jw8 = new JW8(fbUserSession, c41958JsT);
                    AbstractC272018e.A0F(c4mp2);
                    C40234J5x c40234J5x = new C40234J5x();
                    c40234J5x.A02 = fbUserSession;
                    c40234J5x.A01 = ephemeralMediaViewerGestureContainer;
                    c40234J5x.A03 = callerContext;
                    c40234J5x.A00 = context;
                    c40234J5x.A04 = jw8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c41958JsT.A0J = c40234J5x;
                    c41958JsT.A01 = (FrameLayout) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b09dd);
                    c41958JsT.A0K.A02 = new C40628JLw(c41958JsT);
                    MontageProgressIndicatorView montageProgressIndicatorView = (MontageProgressIndicatorView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b122e);
                    JZT jzt = (JZT) c41958JsT.A0E.get();
                    InterfaceC44297KuI interfaceC44297KuI = c41958JsT.A0P;
                    jzt.A02 = montageProgressIndicatorView;
                    if (montageProgressIndicatorView != null) {
                        montageProgressIndicatorView.A04 = interfaceC44297KuI;
                    }
                    C41958JsT.A00(c41958JsT);
                    this.A04.A0I = new C40629JLx(this);
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
        }
        C43961wV c43961wVA002 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b061c));
        this.A01 = c43961wVA002;
        c43961wVA002.A02 = new C1917791u(this, 0);
        C93814aK c93814aKA00 = ((C186188pa) this.A08.get()).A00(getContext());
        this.A03 = c93814aKA00;
        c93814aKA00.A02();
    }
}
