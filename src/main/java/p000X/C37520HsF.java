package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.media.picker.MediaPickerPopupVideoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsF */
/* loaded from: classes8.dex */
public final class C37520HsF extends C4K7 {
    public Context A00;
    public Context A01;
    public LayoutInflater A02;
    public View A03;
    public DialogInterfaceC37358Hog A04;
    public FbUserSession A05;
    public HTL A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C40418JDn A0B;
    public InterfaceC44606KzQ A0C;
    public JMA A0D;
    public KC6 A0E;
    public C40296J8r A0F;
    public C6HV A0G;
    public ImmutableList A0H;
    public Boolean A0I;
    public Integer A0J;
    public List A0K;

    private boolean A00() {
        C40296J8r c40296J8r = this.A0F;
        return c40296J8r.A0D || c40296J8r.A05 || c40296J8r.A06;
    }

    @Override // p000X.C4K7
    public void A0F(C44C c44c) {
        MediaPickerPopupVideoView mediaPickerPopupVideoView;
        if (c44c instanceof HtT) {
            HtT htT = (HtT) c44c;
            K4Y k4y = htT.A06;
            k4y.A0I = null;
            k4y.A0P = null;
            AbstractC165617oR.A11(k4y.A07, 251658240);
            J6O j6o = htT.A04;
            if (j6o.A05 != C5VO.A0I || (mediaPickerPopupVideoView = j6o.A03) == null) {
                return;
            }
            C475727j c475727j = mediaPickerPopupVideoView.A00;
            if (c475727j != null) {
                c475727j.A00(true);
                mediaPickerPopupVideoView.A00 = null;
            }
            MediaPickerPopupVideoView.A00(AbstractC36439HSu.A0I(mediaPickerPopupVideoView), mediaPickerPopupVideoView, EnumC105054wK.A1k);
            mediaPickerPopupVideoView.A03 = null;
            j6o.A03.setVisibility(8);
        }
    }

    @Override // p000X.C4K7
    public void A0H(C44C c44c) {
        K4Y k4y;
        Queue queue;
        if (!(c44c instanceof HtT) || (queue = (k4y = ((HtT) c44c).A06).A0J) == null || queue.size() < 10) {
            return;
        }
        for (int size = queue.size() / 2; size > 0; size--) {
            Object objPoll = queue.poll();
            C41747Jms c41747Jms = (C41747Jms) k4y.A0K.get();
            Preconditions.checkNotNull(objPoll);
            C24750yX.A0G(objPoll, 0);
            ECH.A0d(c41747Jms.A02).A06(objPoll);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x019a  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(C44C c44c, List list, int i) throws Resources.NotFoundException {
        BetterTextView betterTextView;
        Context context;
        int i2;
        Uri uri;
        int i3 = i;
        if (A00()) {
            if (i == 0) {
                return;
            } else {
                i3 = i - 1;
            }
        }
        if (list == null || list.isEmpty()) {
            list = Collections.singletonList(C41613JkT.A03);
        }
        HtT htT = (HtT) c44c;
        for (C41613JkT c41613JkT : list) {
            MediaResource mediaResourceA0r = AbstractC93734aB.A0r(this.A0H, i3);
            if (c41613JkT.A00) {
                C5VO c5vo = mediaResourceA0r.A0R;
                C5VO c5vo2 = C5VO.A0G;
                if (c5vo != c5vo2) {
                    boolean z = c5vo == C5VO.A0I;
                    Preconditions.checkArgument(z);
                    htT.A09 = mediaResourceA0r;
                    K4Y k4y = htT.A06;
                    k4y.A0A = htT.A01;
                    MediaResource mediaResource = k4y.A0F;
                    if (mediaResource == null || mediaResource != mediaResourceA0r) {
                        if (c5vo != c5vo2) {
                            boolean z2 = c5vo == C5VO.A0I;
                            Preconditions.checkArgument(z2);
                            k4y.A0F = mediaResourceA0r;
                            String strA0l = AbstractC93744aC.A0l(k4y.A01.getResources(), k4y.A05.A0U(C0RG.A04, mediaResourceA0r.A06), c5vo == c5vo2 ? 2132025416 : 2132025417);
                            ImageViewWithAspectRatio imageViewWithAspectRatio = k4y.A07;
                            imageViewWithAspectRatio.setContentDescription(strA0l);
                            if (k4y.A09 == null) {
                                int dimensionPixelSize = k4y.A01.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
                                k4y.A09 = new C78303kQ(dimensionPixelSize, dimensionPixelSize);
                            }
                            k4y.A0I = null;
                            C2CA c2ca = new C2CA();
                            c2ca.A0A = true;
                            c2ca.A07 = false;
                            C2C8 c2c8 = new C2C8(c2ca);
                            Uri uri2 = mediaResourceA0r.A0G;
                            if (c5vo == C5VO.A0I && (uri = mediaResourceA0r.A0F) != null && C18N.A1X(AbstractC93734aB.A0o(k4y.A04, 0), 72343140643645032L)) {
                                uri2 = uri;
                            }
                            C0CO.A02(uri2);
                            IEH ieh = k4y.A0B;
                            C273418w.A0G(k4y.A0D.A05);
                            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri2, null);
                            C53G c53gA0E = AbstractC165607oQ.A0E();
                            c53gA0E.A01(k4y.A06);
                            ((HTF) c53gA0E).A0A = ieh;
                            ((HTF) c53gA0E).A07 = k4y.A09;
                            ((HTF) c53gA0E).A0E = true;
                            ((HTF) c53gA0E).A0B = true;
                            ((HTF) c53gA0E).A06 = c2c8;
                            C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
                            CallerContext callerContext = K4Y.A0Q;
                            C37863HzA c37863HzA = k4y.A0C;
                            AbstractC1286864n.A03(imageViewWithAspectRatio, c37863HzA != null ? new AnonymousClass547(c37863HzA) : null, c53fA0G, interfaceC162197iLA01, callerContext);
                            k4y.A03.setVisibility(AbstractC165627oS.A01(mediaResourceA0r.A03() ? 1 : 0));
                            imageViewWithAspectRatio.setVisibility(0);
                            k4y.A0G.A03();
                        }
                    }
                    J3G j3g = htT.A07;
                    TextView textView = j3g.A00;
                    Preconditions.checkNotNull(textView);
                    C5VO c5vo3 = C5VO.A0I;
                    if (c5vo != c5vo3) {
                        textView.setVisibility(8);
                    } else {
                        textView.setVisibility(0);
                        textView.setText(j3g.A01.A00(mediaResourceA0r.A08));
                    }
                    J6O j6o = htT.A04;
                    j6o.A05 = c5vo;
                    if (c5vo == c5vo3) {
                        MediaPickerPopupVideoView mediaPickerPopupVideoView = j6o.A03;
                        if (mediaPickerPopupVideoView == null) {
                            mediaPickerPopupVideoView = (MediaPickerPopupVideoView) j6o.A01.inflate();
                            j6o.A03 = mediaPickerPopupVideoView;
                        }
                        mediaPickerPopupVideoView.A02 = new JMB(j6o);
                        ValueAnimator valueAnimator = j6o.A00;
                        AbstractC36437HSs.A1B(valueAnimator);
                        C36458HTw.A03(valueAnimator, j6o, 15);
                        j6o.A06 = mediaResourceA0r;
                        j6o.A03.setVisibility(0);
                    }
                    htT.A08.A02 = mediaResourceA0r;
                }
            }
            if (c41613JkT.A01) {
                List list2 = this.A0K;
                int iIndexOf = list2.indexOf(mediaResourceA0r);
                boolean zContains = list2.contains(mediaResourceA0r);
                C40296J8r c40296J8r = htT.A03;
                if (c40296J8r != null && c40296J8r.A0B) {
                    K4Y k4y2 = htT.A06;
                    int iIntValue = k4y2.A0H.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue == 1 && k4y2.A0O != zContains && !k4y2.A0L) {
                            k4y2.A0O = zContains;
                            k4y2.A02.setVisibility(AbstractC165627oS.A01(zContains ? 1 : 0));
                        }
                    } else if (k4y2.A0O != zContains && !k4y2.A0L) {
                        k4y2.A0O = zContains;
                        ImageViewWithAspectRatio imageViewWithAspectRatio2 = k4y2.A07;
                        if (zContains) {
                            imageViewWithAspectRatio2.setColorFilter(k4y2.A01.getColor(C01872._name_removed__res_0x7f1801fc));
                        } else {
                            imageViewWithAspectRatio2.clearColorFilter();
                        }
                    }
                    J3F j3f = htT.A05;
                    BetterTextView betterTextView2 = j3f.A01;
                    if (zContains) {
                        betterTextView2.setText(String.valueOf(iIndexOf + 1));
                        betterTextView2.setVisibility(0);
                        i2 = 2132025407;
                    } else {
                        betterTextView2.setVisibility(8);
                        i2 = 2132025408;
                    }
                    AbstractC165607oQ.A1E(betterTextView2.getContext(), j3f.A00, i2);
                }
            }
            if (c41613JkT.A02) {
                C40296J8r c40296J8r2 = this.A0F;
                htT.A03 = c40296J8r2;
                K4Y k4y3 = htT.A06;
                k4y3.A0L = c40296J8r2.A03;
                k4y3.A0H = c40296J8r2.A00 != 2 ? C0RG.A00 : C0RG.A01;
                J3F j3f2 = htT.A05;
                if (c40296J8r2.A0B) {
                    boolean z3 = c40296J8r2.A0E ? false : true;
                    j3f2.A00.setVisibility(z3 ? 0 : 8);
                    if (htT.A03.A0E && (context = (betterTextView = j3f2.A01).getContext()) != null) {
                        Resources resources = context.getResources();
                        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190092);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) betterTextView.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.gravity = 17;
                            ((ViewGroup.LayoutParams) layoutParams).width = dimensionPixelSize2;
                            ((ViewGroup.LayoutParams) layoutParams).height = dimensionPixelSize2;
                            betterTextView.setLayoutParams(layoutParams);
                            betterTextView.setTextSize(0, resources.getDimension(C01882._name_removed__res_0x7f1900ab));
                        }
                    }
                }
            }
        }
        htT.A06.A00 = i3;
    }

    public void A0J(C40296J8r c40296J8r) {
        this.A0F = c40296J8r;
        A0B(0, getItemCount(), new C41613JkT(false, true, true));
    }

    public void A0K(ImmutableList immutableList) {
        boolean z;
        this.A0H = immutableList;
        List list = this.A0K;
        if (!C0DB.A01(list) && !immutableList.containsAll(list) && this.A0F.A0A) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (!immutableList.contains(obj)) {
                    arrayListA0t.add(obj);
                }
            }
            list.removeAll(arrayListA0t);
            boolean zA00 = C0DB.A00(list);
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (AbstractC93734aB.A0q(it).A0R == C5VO.A0I) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (this.A0C != null) {
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    this.A0C.CAa(AbstractC93734aB.A0q(it2), zA00, boolValueOf.booleanValue());
                }
            }
        }
        A07();
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        throw AnonymousClass001.A0P("Unexpected bind.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0056  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C44C Byn(ViewGroup viewGroup, int i) {
        ImageViewWithAspectRatio imageViewWithAspectRatio;
        float f;
        EnumC34131dQ enumC34131dQ;
        Context context;
        int i2;
        C37578HtC c37578HtC;
        FbUserSession fbUserSession = this.A05;
        J7G j7g = (J7G) C1C7.A04(fbUserSession, 101167);
        try {
            if (i == C5VO.values().length + 1) {
                if (this.A0F.A0D) {
                    C6HV c6hv = this.A0G;
                    if (j7g.A00(fbUserSession, c6hv) || C6HW.A04(c6hv)) {
                        View viewInflate = this.A02.inflate(C01932._name_removed__res_0x7f1e03db, viewGroup, false);
                        this.A03 = viewInflate;
                        AbstractC36436HSr.A13(AbstractC36437HSs.A0S(viewInflate), viewInflate, 2132027299);
                        C40296J8r c40296J8r = this.A0F;
                        Integer num = null;
                        if (c40296J8r.A06) {
                            num = C0RG.A01;
                        } else if (c40296J8r.A0D && j7g.A00(fbUserSession, this.A0G)) {
                            num = C0RG.A0C;
                        } else if (!C6HW.A04(this.A0G)) {
                            num = C0RG.A00;
                        }
                        C4MP c4mpA0W = AbstractC36436HSr.A0W(this.A07);
                        View view = this.A03;
                        Boolean boolValueOf = Boolean.valueOf(this.A0F.A04);
                        JM9 jm9 = new JM9(this);
                        AbstractC272018e.A0F(c4mpA0W);
                        C37578HtC c37578HtC2 = new C37578HtC(view);
                        ImageWithTextView imageWithTextView = (ImageWithTextView) view.requireViewById(R.id._name_removed__res_0x7f0b08c9);
                        c37578HtC2.A00 = jm9;
                        if (num == null) {
                            view.setVisibility(8);
                            c37578HtC = c37578HtC2;
                        } else {
                            if (num == C0RG.A01) {
                                enumC34131dQ = EnumC34131dQ.A3u;
                                context = view.getContext();
                                i2 = 2132025402;
                            } else {
                                Integer num2 = C0RG.A0C;
                                enumC34131dQ = num == num2 ? EnumC34131dQ.A1c : EnumC34131dQ.A5f;
                                context = view.getContext();
                                i2 = 2132025404;
                                if (num == num2) {
                                    i2 = 2132027298;
                                }
                            }
                            String string = context.getString(i2);
                            MigColorScheme migColorSchemeA0V = ECH.A0V(context);
                            imageWithTextView.setText(string);
                            AbstractC22355AkG.A16(imageWithTextView, migColorSchemeA0V);
                            AbstractC36437HSs.A1H(((C45761zk) C272118f.A01(16710)).A0A(enumC34131dQ, migColorSchemeA0V.B7S()), imageWithTextView);
                            if (boolValueOf.booleanValue()) {
                                ImageViewWithAspectRatio imageViewWithAspectRatio2 = (ImageViewWithAspectRatio) view.requireViewById(R.id._name_removed__res_0x7f0b16ef);
                                imageViewWithAspectRatio2.A00(0.5625f);
                                imageViewWithAspectRatio2.setVisibility(4);
                            }
                            AbstractC165617oR.A11(view, num == C0RG.A0C ? migColorSchemeA0V.Az7() : migColorSchemeA0V.AeB());
                            K0A.A02(c37578HtC2.A0I, num, c37578HtC2, 38);
                            c37578HtC = c37578HtC2;
                        }
                    } else {
                        View viewInflate2 = this.A02.inflate(C01932._name_removed__res_0x7f1e047d, viewGroup, false);
                        this.A03 = viewInflate2;
                        HTL htl = this.A06;
                        Context context2 = viewGroup.getContext();
                        KC6 kc6 = this.A0E;
                        AbstractC272018e.A0F(htl);
                        C37586HtK c37586HtK = new C37586HtK(viewInflate2);
                        c37586HtK.A00 = context2;
                        C32951Fft c32951Fft = (C32951Fft) AbstractC272018e.A07(context2, 101100);
                        c37586HtK.A01 = c32951Fft;
                        c32951Fft.A00(viewInflate2, fbUserSession, kc6, c6hv);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c37578HtC = c37586HtK;
                    }
                }
                return c37578HtC;
            }
            View viewInflate3 = this.A02.inflate(C01932._name_removed__res_0x7f1e03de, viewGroup, false);
            this.A03 = viewInflate3;
            C40296J8r c40296J8r2 = this.A0F;
            boolean z = c40296J8r2.A04;
            boolean z2 = c40296J8r2.A07;
            ThreadKey threadKey = c40296J8r2.A01;
            HtT htT = new HtT(viewInflate3);
            htT.A00 = fbUserSession;
            htT.A01 = new JQ1(fbUserSession, htT);
            AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(523));
            K4Y k4y = new K4Y();
            k4y.A0B = new IEH(k4y);
            k4y.A0C = new C37863HzA(k4y);
            k4y.A0D = (C81463qK) AbstractC272018e.A05(83179);
            k4y.A01 = FbInjector.A00();
            k4y.A05 = (C78543ks) C272118f.A01(82004);
            k4y.A08 = (C4KU) AbstractC36436HSr.A0p();
            InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
            k4y.A06 = interfaceC84623wX;
            k4y.A0J = C18N.A11();
            k4y.A0E = (C33170Fl7) C272118f.A01(101114);
            k4y.A04 = fbUserSession;
            k4y.A03 = AbstractC36436HSr.A0Q(viewInflate3, R.id._name_removed__res_0x7f0b095f);
            ImageViewWithAspectRatio imageViewWithAspectRatio3 = (ImageViewWithAspectRatio) viewInflate3.requireViewById(R.id._name_removed__res_0x7f0b16ef);
            k4y.A07 = imageViewWithAspectRatio3;
            k4y.A02 = viewInflate3.requireViewById(R.id._name_removed__res_0x7f0b16f1);
            k4y.A0M = z;
            if (z) {
                k4y.A06 = InterfaceC84623wX.A05;
                imageViewWithAspectRatio = k4y.A07;
                f = 0.5625f;
            } else {
                k4y.A06 = interfaceC84623wX;
                imageViewWithAspectRatio = k4y.A07;
                f = 1.0f;
            }
            imageViewWithAspectRatio.A00(f);
            k4y.A0N = z2;
            K09.A01(imageViewWithAspectRatio3, k4y, 76);
            imageViewWithAspectRatio3.setOnLongClickListener(new K0Q(k4y, 1));
            ViewOnTouchListenerC42255K0m.A00(imageViewWithAspectRatio3, k4y, 5);
            k4y.A0G = AbstractC22364AkP.A0a(viewInflate3, R.id._name_removed__res_0x7f0b07dc);
            Context context3 = viewInflate3.getContext();
            k4y.A0K = new C55039RYc(context3, k4y, 1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            htT.A06 = k4y;
            AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(524));
            J3G j3g = new J3G();
            j3g.A01 = (C36480HUx) C272118f.A01(101334);
            j3g.A00 = ECF.A0D(viewInflate3, R.id._name_removed__res_0x7f0b183e);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            htT.A07 = j3g;
            TextView textView = j3g.A00;
            Preconditions.checkNotNull(textView);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).gravity = 85;
            AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(522));
            J6O j6o = new J6O();
            j6o.A00 = ValueAnimator.ofFloat(1.0f, 0.98f).setDuration(100L);
            j6o.A02 = fbUserSession;
            j6o.A08 = z;
            j6o.A01 = (ViewStub) viewInflate3.requireViewById(R.id._name_removed__res_0x7f0b0d8b);
            j6o.A07 = AbstractC22364AkP.A0a(viewInflate3, R.id._name_removed__res_0x7f0b07dc);
            j6o.A04 = threadKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            htT.A04 = j6o;
            AbstractC272018e.A05(147836);
            C41631Jkm c41631Jkm = new C41631Jkm(context3);
            htT.A08 = c41631Jkm;
            c41631Jkm.A01 = new KCN(htT);
            J3F j3f = new J3F();
            j3f.A00 = AbstractC36436HSr.A0Q(viewInflate3, R.id._name_removed__res_0x7f0b1724);
            j3f.A01 = (BetterTextView) viewInflate3.requireViewById(R.id._name_removed__res_0x7f0b1723);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            htT.A05 = j3f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            htT.A02 = this.A0D;
            j3f.A00.setVisibility(AbstractC165627oS.A01(this.A0F.A02 ? 1 : 0));
            C40296J8r c40296J8r3 = this.A0F;
            htT.A03 = c40296J8r3;
            K4Y k4y2 = htT.A06;
            k4y2.A0L = c40296J8r3.A03;
            k4y2.A0H = c40296J8r3.A00 != 2 ? C0RG.A00 : C0RG.A01;
            return htT;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        boolean zA00 = A00();
        int size = this.A0H.size();
        return zA00 ? size + 1 : size;
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        if (A00()) {
            if (i == 0) {
                return 0L;
            }
            i--;
        }
        return AbstractC93734aB.A0r(this.A0H, i).A0G.hashCode();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        if (A00()) {
            if (i == 0) {
                return C5VO.values().length + 1;
            }
            i--;
        }
        return AbstractC93734aB.A0r(this.A0H, i).A0R.ordinal();
    }
}
