package p000X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HyS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37833HyS extends C36821iQ {

    /* renamed from: $t */
    public final int f2228$t;
    public final Object A00;

    public C37833HyS(Object obj, int i) {
        this.f2228$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        if (1 - this.f2228$t == 0) {
            C39195Iiq c39195Iiq = (C39195Iiq) this.A00;
            ImageWithTextView imageWithTextView = c39195Iiq.A05;
            if (imageWithTextView == null) {
                C24750yX.A0O("errorView");
                throw C0RU.createAndThrow();
            }
            imageWithTextView.setVisibility(0);
            C39195Iiq.A04(c39195Iiq, false);
            if (c39195Iiq.A0o) {
                return;
            }
            C273418w.A0C(((C205739pR) C273418w.A0D(c39195Iiq.A0G)).A00).markerEnd(5505171, (short) 4);
            c39195Iiq.A0o = true;
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        ImmutableList immutableListM410of;
        if (this.f2228$t == 0) {
            ImmutableList immutableList = (ImmutableList) obj2;
            if (immutableList == null || immutableList.isEmpty()) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                    C5VO c5vo = C5VO.A0I;
                    C5VO c5vo2 = mediaResourceA0q.A0R;
                    if (c5vo == c5vo2 || C5VO.A0G == c5vo2) {
                        builderA0x.add((Object) mediaResourceA0q);
                    }
                }
                immutableListM410of = builderA0x.build();
            }
            C24750yX.A0C(immutableListM410of);
            MediaResource mediaResource = immutableListM410of.isEmpty() ? null : (MediaResource) C18N.A0p(immutableListM410of);
            C40635JMd c40635JMd = ((J4G) this.A00).A02;
            if (mediaResource != null) {
                IZS izs = c40635JMd.A00;
                CallerContext callerContext = IZS.A09;
                ImageViewWithAspectRatio imageViewWithAspectRatio = izs.A03;
                if (imageViewWithAspectRatio != null) {
                    imageViewWithAspectRatio.setVisibility(0);
                    ImageViewWithAspectRatio imageViewWithAspectRatio2 = izs.A03;
                    if (imageViewWithAspectRatio2 != null) {
                        int iA08 = AbstractC36436HSr.A08(imageViewWithAspectRatio2.getResources());
                        C2CA c2ca = new C2CA();
                        c2ca.A0A = true;
                        c2ca.A07 = false;
                        C2C8 c2c8 = new C2C8(c2ca);
                        izs.A03.A00(1.0f);
                        InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T(mediaResource.A0G);
                        C53G c53gA0E = AbstractC165607oQ.A0E();
                        ((HTF) c53gA0E).A07 = new C78303kQ(iA08, iA08);
                        ((HTF) c53gA0E).A0E = true;
                        ((HTF) c53gA0E).A06 = c2c8;
                        AbstractC165607oQ.A1J(c53gA0E, 20.0f);
                        ((HTF) c53gA0E).A04 = new JZA(izs.A03.getResources().getDimension(C01882._name_removed__res_0x7f190008), 0.0f, -1, false);
                        c53gA0E.A01(InterfaceC84623wX.A01);
                        c53gA0E.A09(InterfaceC84623wX.A05, C01872._name_removed__res_0x7f1802a7);
                        AbstractC1286864n.A03(izs.A03, new AnonymousClass547(new HzD(izs, 2)), AbstractC22352AkD.A0G(c53gA0E), interfaceC162197iLA0T, IZS.A09);
                    }
                }
            }
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        String str;
        if (1 - this.f2228$t == 0) {
            ImmutableList immutableList = (ImmutableList) obj2;
            C24750yX.A0G(immutableList, 1);
            C39195Iiq c39195Iiq = (C39195Iiq) this.A00;
            View view = c39195Iiq.A00;
            if (view != null) {
                view.setVisibility(8);
                if (immutableList.isEmpty()) {
                    boolean z = false;
                    C39195Iiq.A04(c39195Iiq, false);
                    ImageWithTextView imageWithTextView = c39195Iiq.A06;
                    str = "noMediaView";
                    if (imageWithTextView != null) {
                        imageWithTextView.setVisibility(0);
                        C41709JmE c41709JmE = (C41709JmE) C273418w.A0D(c39195Iiq.A0F);
                        String[] strArr = c39195Iiq.A0p;
                        if (strArr != null) {
                            if (c41709JmE.A01() && !C41709JmE.A00(c41709JmE, strArr)) {
                                z = true;
                            }
                            LithoView lithoView = c39195Iiq.A0Q;
                            if (lithoView == null) {
                                str = "partialPermissionView";
                            } else {
                                lithoView.setVisibility(z ? 0 : 8);
                                if (((C34331dm) C273418w.A0D(c39195Iiq.A07)).A03(AbstractC36439HSu.A0H(c39195Iiq), 37)) {
                                    ImageWithTextView imageWithTextView2 = c39195Iiq.A06;
                                    if (imageWithTextView2 != null) {
                                        K09.A01(imageWithTextView2, c39195Iiq, 81);
                                    }
                                }
                                J6S j6s = c39195Iiq.A0W;
                                if (j6s != null) {
                                    j6s.A08.setVisibility(4);
                                    j6s.A09.setVisibility(4);
                                }
                            }
                        } else {
                            str = "storagePermissions";
                        }
                    }
                } else {
                    C37524HsJ c37524HsJ = c39195Iiq.A0a;
                    c37524HsJ.A0H = immutableList;
                    List list = c37524HsJ.A0K;
                    if (!list.isEmpty()) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj3 : list) {
                            if (!c37524HsJ.A0H.contains(obj3)) {
                                arrayListA0t.add(obj3);
                            }
                        }
                        list.removeAll(arrayListA0t);
                    }
                    c37524HsJ.A07();
                    C39195Iiq.A04(c39195Iiq, true);
                    JQ3 jq3 = c39195Iiq.A0V;
                    SwipeableMediaTrayContainerView.A01(jq3.A00, jq3.A01);
                }
                if (c39195Iiq.A0o) {
                    return;
                }
                C273418w.A0C(((C205739pR) C273418w.A0D(c39195Iiq.A0G)).A00).markerEnd(5505171, (short) 2);
                c39195Iiq.A0o = true;
                return;
            }
            str = "loadingView";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
