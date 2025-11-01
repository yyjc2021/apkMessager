package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.K4m */
/* loaded from: classes8.dex */
public final class C42358K4m implements C4G2 {

    /* renamed from: $t */
    public final int f2362$t;
    public final Object A00;

    public C42358K4m(Object obj, int i) {
        this.f2362$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        switch (this.f2362$t) {
            case 1:
                C52458Pni c52458Pni = (C52458Pni) obj2;
                C24750yX.A0G(c52458Pni, 1);
                ImmutableList immutableList = c52458Pni.A00;
                C24750yX.A0B(immutableList);
                List listA0s = AbstractC12100Xa.A0s(AbstractC12100Xa.A0m(AbstractC12100Xa.A0w(immutableList)), new C50913Ogt(13));
                C37507Hs2 c37507Hs2 = ((C39196Iiu) this.A00).A0K;
                c37507Hs2.A03 = C18N.A0d(listA0s);
                c37507Hs2.A07();
                break;
            case 2:
                J2M j2m = (J2M) obj2;
                C24750yX.A0G(j2m, 1);
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) j2m.A00);
                C39057IfT c39057IfT = (C39057IfT) this.A00;
                c39057IfT.A07 = immutableListCopyOf;
                StickerGridView stickerGridView = c39057IfT.A05;
                if (stickerGridView != null) {
                    C24750yX.A0F(immutableListCopyOf);
                    stickerGridView.A0i(immutableListCopyOf, null, null, ((AbstractC57340Slf) c39057IfT).A00);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        if (this.f2362$t == 0) {
            ImmutableList immutableList = (ImmutableList) obj2;
            C24750yX.A0G(immutableList, 1);
            C46423Lzt c46423Lzt = (C46423Lzt) this.A00;
            CallerContext callerContext = C46423Lzt.A0J;
            ArrayList arrayListA0r = C18O.A0r(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                String strA06 = ((User) it.next()).A06();
                if (strA06 != null) {
                    Uri uriA0F = AbstractC93734aB.A0F(strA06);
                    JRM jrm = new JRM();
                    jrm.A02 = uriA0F;
                    jrm.A00 = 255;
                    arrayListA0r.add(jrm);
                }
            }
            FacepileView facepileView = c46423Lzt.A01;
            if (facepileView != null) {
                facepileView.A08(arrayListA0r);
                FacepileView facepileView2 = c46423Lzt.A01;
                if (facepileView2 != null) {
                    facepileView2.setVisibility(0);
                    FacepileView facepileView3 = c46423Lzt.A01;
                    if (facepileView3 != null) {
                        facepileView3.postInvalidate();
                        return;
                    }
                }
            }
            C24750yX.A0O("facepileView");
            throw C0RU.createAndThrow();
        }
    }
}
