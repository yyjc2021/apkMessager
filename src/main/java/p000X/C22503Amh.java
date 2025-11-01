package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Amh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22503Amh extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C142496lY A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB8 A03;
    public InterfaceC30157EAr A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30157EAr A05;

    public C22503Amh() {
        super("GalleryDataServiceSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C22503Amh) abstractC874845h).A04;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C25573Byn c25573Byn = (C25573Byn) abstractC64162vT;
        C25573Byn c25573Byn2 = (C25573Byn) abstractC64162vT2;
        c25573Byn2.A01 = c25573Byn.A01;
        c25573Byn2.A00 = c25573Byn.A00;
        c25573Byn2.A02 = c25573Byn.A02;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C22503Amh) abstractC874845h2).A04 = ((C22503Amh) abstractC874845h).A04;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Z(C44101wk c44101wk) {
        InterfaceC30157EAr interfaceC30157EAr = this.A04;
        FbUserSession fbUserSession = this.A00;
        EB8 eb8 = this.A03;
        C142496lY c142496lY = this.A02;
        AbstractC93764aE.A0j(0, c44101wk, fbUserSession, eb8);
        if (interfaceC30157EAr != null) {
            interfaceC30157EAr.Cy1(eb8);
            interfaceC30157EAr.Cwu(new C22504Ami(c44101wk, c142496lY));
            if (interfaceC30157EAr.BYK()) {
                AbstractC90174Ip.A0L(c44101wk, C0RG.A00, null, false);
                interfaceC30157EAr.APA();
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C25573Byn c25573Byn = (C25573Byn) super.A03;
        c25573Byn.A01 = EnumC46569MFw.INITIAL_STATE;
        c25573Byn.A02 = null;
        c25573Byn.A00 = 100;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        InterfaceC30157EAr interfaceC30157EAr = this.A05;
        EB8 eb8 = this.A03;
        C18P.A1I(interfaceC30157EAr, eb8);
        interfaceC30157EAr.BTQ(eb8);
        this.A04 = interfaceC30157EAr;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0d(C44101wk c44101wk) {
        InterfaceC30157EAr interfaceC30157EAr = this.A04;
        if (interfaceC30157EAr != null) {
            interfaceC30157EAr.Clo();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0e(C44101wk c44101wk) {
        InterfaceC30157EAr interfaceC30157EAr = this.A04;
        if (interfaceC30157EAr != null) {
            interfaceC30157EAr.Cwu(null);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        int i6 = ((C25573Byn) super.A03).A00;
        C24750yX.A0G(c44101wk, 0);
        if (i2 >= i6 - 8) {
            int i7 = i6 + 100;
            if (c44101wk.A0V() != null) {
                c44101wk.A0S(AbstractC165627oS.A0W(Integer.valueOf(i7), 0), "updateState:GalleryDataServiceSection.updateLastIndexToRender");
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C89744Gn c89744Gn;
        C25573Byn c25573Byn = (C25573Byn) super.A03;
        EnumC46569MFw enumC46569MFw = c25573Byn.A01;
        ImmutableList immutableListSubList = c25573Byn.A02;
        int i = c25573Byn.A00;
        C24750yX.A0I(c44101wk, enumC46569MFw);
        if (enumC46569MFw == EnumC46569MFw.IDLE_STATE && immutableListSubList == null) {
            throw AnonymousClass001.A0P("Fetch state is IDLE but response model is not properly set.");
        }
        if (enumC46569MFw == EnumC46569MFw.DOWNLOAD_ERROR && immutableListSubList != null) {
            throw AnonymousClass001.A0P("Fetch state is DOWNLOAD_ERROR but response model is not properly set.");
        }
        if (c44101wk.A0V() == null || (c89744Gn = ((C22503Amh) c44101wk.A0V()).A01) == null) {
            throw AnonymousClass001.A0O();
        }
        if (immutableListSubList != null) {
            if (immutableListSubList.size() >= i) {
                immutableListSubList = immutableListSubList.subList(0, i);
            }
            JTJ jtj = new JTJ();
            jtj.A03 = immutableListSubList;
            jtj.A02 = null;
            jtj.A01 = enumC46569MFw;
            jtj.A04 = null;
            jtj.A00 = null;
            C45141yZ c45141yZ = (C45141yZ) c89744Gn.A00(jtj);
            C24750yX.A0C(c45141yZ);
            return c45141yZ;
        }
        immutableListSubList = ImmutableList.m410of();
        C24750yX.A0C(immutableListSubList);
        JTJ jtj2 = new JTJ();
        jtj2.A03 = immutableListSubList;
        jtj2.A02 = null;
        jtj2.A01 = enumC46569MFw;
        jtj2.A04 = null;
        jtj2.A00 = null;
        C45141yZ c45141yZ2 = (C45141yZ) c89744Gn.A00(jtj2);
        C24750yX.A0C(c45141yZ2);
        return c45141yZ2;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25573Byn();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C25573Byn();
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
                C22503Amh c22503Amh = (C22503Amh) abstractC874845h;
                EB8 eb8 = this.A03;
                EB8 eb82 = c22503Amh.A03;
                if (eb8 == null) {
                    if (eb82 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c22503Amh.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                InterfaceC30157EAr interfaceC30157EAr = this.A05;
                InterfaceC30157EAr interfaceC30157EAr2 = c22503Amh.A05;
                if (interfaceC30157EAr != null) {
                    if (!interfaceC30157EAr.equals(interfaceC30157EAr2)) {
                        return false;
                    }
                } else if (interfaceC30157EAr2 != null) {
                    return false;
                }
                C142496lY c142496lY = this.A02;
                C142496lY c142496lY2 = c22503Amh.A02;
                if (c142496lY != null) {
                    if (!c142496lY.equals(c142496lY2)) {
                        return false;
                    }
                } else if (c142496lY2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
