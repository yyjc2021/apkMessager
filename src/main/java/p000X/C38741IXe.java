package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.IXe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38741IXe extends AbstractC874845h {
    public C89744Gn A00;
    public J6T A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB8 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public C38741IXe() {
        super("AlbumDataServiceSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C38741IXe) abstractC874845h).A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C38732IWv c38732IWv = (C38732IWv) abstractC64162vT;
        C38732IWv c38732IWv2 = (C38732IWv) abstractC64162vT2;
        c38732IWv2.A02 = c38732IWv.A02;
        c38732IWv2.A00 = c38732IWv.A00;
        c38732IWv2.A01 = c38732IWv.A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C38741IXe) abstractC874845h2).A01 = ((C38741IXe) abstractC874845h).A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Z(C44101wk c44101wk) {
        boolean z;
        C40869JVv c40869JVv;
        J6T j6t = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, j6t);
        C40869JVv c40869JVv2 = new C40869JVv(c44101wk);
        synchronized (j6t) {
            j6t.A05 = c40869JVv2;
            ImmutableList immutableList = j6t.A07;
            if (immutableList != null) {
                c40869JVv2.A00(immutableList);
                j6t.A07 = null;
            }
        }
        synchronized (j6t) {
            z = !j6t.A09;
        }
        if (z) {
            AbstractC90174Ip.A0L(c44101wk, C0RG.A00, null, false);
            synchronized (j6t) {
                if (j6t.A09) {
                    return;
                }
                j6t.A09 = zA0Q;
                ListenableFuture listenableFutureSubmit = ECH.A0p(j6t.A03).submit(j6t.A04);
                C24750yX.A0C(listenableFutureSubmit);
                synchronized (j6t) {
                    c40869JVv = j6t.A05;
                }
                if (c40869JVv != null) {
                    C44101wk c44101wk2 = c40869JVv.A00;
                    EnumC46569MFw enumC46569MFw = EnumC46569MFw.DOWNLOADING_STATE;
                    if (c44101wk2.A0V() != null) {
                        c44101wk2.A0T(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, null, null}, 0), "updateState:AlbumDataServiceSection.updateState");
                    }
                    AbstractC90174Ip.A0L(c44101wk2, C0RG.A01, null, false);
                }
                C1E6.A0D(KJX.A01(j6t, 34), listenableFutureSubmit);
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C38732IWv) super.A03).A00 = EnumC46569MFw.INITIAL_STATE;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        EB8 eb8 = this.A02;
        String str = this.A03;
        AbstractC93764aE.A13(c44101wk, eb8, str);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(729);
        Context context = c44101wk.A0C;
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0G(context, 1);
            J6T j6t = new J6T();
            j6t.A00 = context;
            j6t.A06 = eb8;
            j6t.A08 = str;
            j6t.A03 = C273518x.A00(16433);
            j6t.A01 = context;
            j6t.A02 = C27791Ba.A00(context, 131205);
            j6t.A04 = new HG9(j6t);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A01 = j6t;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0e(C44101wk c44101wk) {
        J6T j6t = this.A01;
        C24750yX.A0G(j6t, 1);
        synchronized (j6t) {
            j6t.A05 = null;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C38732IWv c38732IWv = (C38732IWv) super.A03;
        EnumC46569MFw enumC46569MFw = c38732IWv.A00;
        ImmutableList immutableList = c38732IWv.A01;
        Throwable th = c38732IWv.A02;
        C24750yX.A0I(c44101wk, enumC46569MFw);
        if (enumC46569MFw == EnumC46569MFw.IDLE_STATE && immutableList == null) {
            throw AnonymousClass001.A0P(AbstractC22351AkC.A00(314));
        }
        if (enumC46569MFw == EnumC46569MFw.DOWNLOAD_ERROR && immutableList != null) {
            throw AnonymousClass001.A0P(AbstractC22351AkC.A00(313));
        }
        C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C38741IXe) c44101wk.A0V()).A00;
        JTJ jtj = new JTJ();
        jtj.A03 = immutableList;
        jtj.A02 = null;
        jtj.A01 = enumC46569MFw;
        jtj.A04 = th;
        jtj.A00 = null;
        C45141yZ c45141yZ = (C45141yZ) c89744Gn.A00(jtj);
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C38732IWv();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C38732IWv();
        }
        return abstractC874845hA0k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38741IXe c38741IXe = (C38741IXe) abstractC874845h;
                String str = this.A03;
                String str2 = c38741IXe.A03;
                if (str == null) {
                    if (str2 != null) {
                        return false;
                    }
                }
                EB8 eb8 = this.A02;
                EB8 eb82 = c38741IXe.A02;
                if (eb8 != null) {
                    if (!eb8.equals(eb82)) {
                        return false;
                    }
                } else if (eb82 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
