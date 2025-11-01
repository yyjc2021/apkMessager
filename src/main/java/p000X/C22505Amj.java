package p000X;

import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Amj */
/* loaded from: classes6.dex */
public final class C22505Amj extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22518Amw A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C142496lY A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB8 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30157EAr A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C22505Amj() {
        super("GalleryGroupSection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C45131yY c45131yYA0W;
        boolean z;
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        C27202CqX c27202CqX;
        switch (c89744Gn.A01) {
            case -1407701663:
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                C6Hx c6Hx = ((C25544ByK) super.A03).A00;
                C24750yX.A0H(motionEvent, 1, c6Hx);
                int action = motionEvent.getAction();
                if (action == 1 || action == 3 || action == 4) {
                    c6Hx.A03();
                }
                z = false;
                break;
            case -1182407184:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                GalleryMediaItem galleryMediaItem = (GalleryMediaItem) c2qo.A01;
                int i = c2qo.A00;
                FbUserSession fbUserSession = ((C22505Amj) c4aq).A00;
                C24750yX.A0G(c44101wk, 0);
                C18P.A1I(fbUserSession, galleryMediaItem);
                if (c44101wk.A0V() != null && (c89744Gn2 = ((C22505Amj) c44101wk.A0V()).A03) != null) {
                    C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36322083156150836L);
                    C2GO c2goA00 = C2GL.A00(c44101wk);
                    C27068CoL c27068CoL = new C27068CoL();
                    c27068CoL.A00 = galleryMediaItem;
                    c2goA00.A2P((C1GB) c89744Gn2.A00(c27068CoL));
                    c2goA00.A1a(AbstractC90174Ip.A0F(c44101wk, C22505Amj.class, "GalleryGroupSection", AnonymousClass001.A1a(galleryMediaItem, i), -283064607));
                    if (zA1X) {
                        c2goA00.A1g(AbstractC90174Ip.A0F(c44101wk, C22505Amj.class, "GalleryGroupSection", new Object[]{galleryMediaItem}, 1632923878));
                        c2goA00.A1i(AbstractC90174Ip.A0D(c44101wk, C22505Amj.class, "GalleryGroupSection", -1407701663));
                    }
                    break;
                } else {
                    break;
                }
                break;
            case -939748803:
                C1289465r c1289465r = (C1289465r) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf2.A00;
                Integer num = c1289465r.A00;
                boolean z2 = c1289465r.A02;
                Throwable th = c1289465r.A01;
                C89744Gn c89744Gn5 = ((C22505Amj) c4aq2).A02;
                C24750yX.A0H(c44101wk2, 0, num);
                AbstractC90174Ip.A0L(c44101wk2, num, th, z2);
                if (c89744Gn5 != null) {
                    C1289465r c1289465r2 = new C1289465r();
                    c1289465r2.A00 = num;
                    c1289465r2.A02 = z2;
                    c1289465r2.A01 = th;
                    c27202CqX = c1289465r2;
                    c89744Gn4 = c89744Gn5;
                    c89744Gn4.A00(c27202CqX);
                    break;
                }
                break;
            case -283064607:
                C44101wk c44101wk3 = (C44101wk) c89744Gn.A00.A00;
                Object[] objArr = c89744Gn.A03;
                GalleryMediaItem galleryMediaItem2 = (GalleryMediaItem) objArr[0];
                int iA01 = AnonymousClass001.A01(objArr[1]);
                C24750yX.A0G(c44101wk3, 0);
                C24750yX.A0G(galleryMediaItem2, 1);
                if (c44101wk3.A0V() != null && (c89744Gn3 = ((C22505Amj) c44101wk3.A0V()).A01) != null) {
                    C27202CqX c27202CqX2 = new C27202CqX();
                    c27202CqX2.A01 = galleryMediaItem2;
                    c27202CqX2.A00 = iA01;
                    c27202CqX = c27202CqX2;
                    c89744Gn4 = c89744Gn3;
                    c89744Gn4.A00(c27202CqX);
                    break;
                }
                break;
            case 54231758:
                C2QD c2qd = (C2QD) obj;
                GalleryMediaItem galleryMediaItem3 = (GalleryMediaItem) c2qd.A01;
                GalleryMediaItem galleryMediaItem4 = (GalleryMediaItem) c2qd.A00;
                z = true;
                if (galleryMediaItem3 != null ? galleryMediaItem4 == null || !C24750yX.areEqual(galleryMediaItem3.A06, galleryMediaItem4.A06) || galleryMediaItem3.A0B != galleryMediaItem4.A0B || galleryMediaItem3.Aul() != galleryMediaItem4.Aul() : galleryMediaItem4 != null) {
                    z = false;
                }
                break;
            case 1632923878:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                GalleryMediaItem galleryMediaItem5 = (GalleryMediaItem) c89744Gn.A03[0];
                C6Hx c6Hx2 = ((C25544ByK) super.A03).A00;
                boolean zA1a = AbstractC22361AkM.A1a(c41681s6, galleryMediaItem5, c6Hx2);
                C78303kQ c78303kQA01 = C8AF.A01(galleryMediaItem5.A02, galleryMediaItem5.A00);
                C2F8 c2f8A01 = C2F8.A01(galleryMediaItem5.A06);
                c2f8A01.A0I = zA1a;
                c2f8A01.A0J = zA1a;
                c2f8A01.A06 = c78303kQA01;
                C6Hx.A00(c41681s6.A0C, null, c2f8A01.A04(), c6Hx2);
                z = true;
                break;
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C44101wk c44101wk4 = (C44101wk) c1gf3.A00;
                ImmutableList immutableListM410of = (ImmutableList) jtj.A03;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                C22505Amj c22505Amj = (C22505Amj) c4aq3;
                boolean z3 = c22505Amj.A08;
                boolean z4 = c22505Amj.A09;
                C24750yX.A0G(c44101wk4, 0);
                if (enumC46569MFw == null || enumC46569MFw.ordinal() != 2) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                } else {
                    List listA1H = AbstractC16250gj.A1H(new BTN(C29611DvS.A00, z4), new BTN(C22536AnG.A00, z3));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listA1H) {
                        if (((BTN) obj2).A01) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((Function0) ((BTN) it.next()).A00).invoke());
                    }
                    if (!arrayList2.isEmpty()) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.addAll(arrayList2);
                        if (immutableListM410of != null) {
                            builder.addAll(immutableListM410of);
                        }
                        immutableListM410of = builder.build();
                    }
                    c45131yYA0W = new C45131yY();
                    C2Q1 c2q1A00 = C2Q0.A00(c44101wk4);
                    if (immutableListM410of == null) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                    c2q1A00.A06(immutableListM410of);
                    C1GE c1ge = C1GE.A02;
                    c2q1A00.A05(AbstractC90174Ip.A05(c1ge, c44101wk4, C22505Amj.class, "GalleryGroupSection", null, -1182407184));
                    c2q1A00.A04(AbstractC90174Ip.A05(c1ge, c44101wk4, C22505Amj.class, "GalleryGroupSection", null, 54231758));
                    c45131yYA0W.A01(c2q1A00.A01());
                }
                C45141yZ c45141yZ = c45131yYA0W.A00;
                C24750yX.A0C(c45141yZ);
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25544ByK) abstractC64162vT2).A00 = ((C25544ByK) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C25544ByK c25544ByK = (C25544ByK) super.A03;
        C24750yX.A0G(c44101wk, 0);
        C6Hx c6HxA1R = AbstractC22355AkG.A0H(145).A1R(AbstractC165607oQ.A09(c44101wk).getDimensionPixelSize(C01882._name_removed__res_0x7f1900d2));
        c6HxA1R.A01 = 0;
        c25544ByK.A00 = c6HxA1R;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        C22518Amw c22518Amw = this.A04;
        C24750yX.A0G(c22518Amw, 6);
        AbstractC22353AkE.A1V((Function1) c22518Amw.A00, i4);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        InterfaceC30157EAr interfaceC30157EAr = this.A07;
        EB8 eb8 = this.A06;
        C142496lY c142496lY = this.A05;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, interfaceC30157EAr, eb8);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C22503Amh c22503Amh = new C22503Amh();
        c22503Amh.A00 = fbUserSession;
        c22503Amh.A05 = interfaceC30157EAr;
        c22503Amh.A03 = eb8;
        c22503Amh.A01 = AbstractC90174Ip.A06(c44101wk, C22505Amj.class, "GalleryGroupSection");
        ((AbstractC874845h) c22503Amh).A01 = AbstractC90174Ip.A0E(c44101wk, C22505Amj.class, "GalleryGroupSection", -939748803);
        c22503Amh.A02 = c142496lY;
        return AbstractC22356AkH.A0O(c45131yYA0W, c22503Amh);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25544ByK();
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C22505Amj c22505Amj = (C22505Amj) abstractC874845h;
                C22518Amw c22518Amw = this.A04;
                C22518Amw c22518Amw2 = c22505Amj.A04;
                if (c22518Amw != null) {
                    if (c22518Amw.equals(c22518Amw2)) {
                    }
                } else if (c22518Amw2 != null) {
                    return false;
                }
                EB8 eb8 = this.A06;
                EB8 eb82 = c22505Amj.A06;
                if (eb8 != null) {
                    if (!eb8.equals(eb82)) {
                        return false;
                    }
                } else if (eb82 != null) {
                    return false;
                }
                if (this.A08 == c22505Amj.A08 && this.A09 == c22505Amj.A09) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c22505Amj.A00;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    InterfaceC30157EAr interfaceC30157EAr = this.A07;
                    InterfaceC30157EAr interfaceC30157EAr2 = c22505Amj.A07;
                    if (interfaceC30157EAr != null) {
                        if (!interfaceC30157EAr.equals(interfaceC30157EAr2)) {
                            return false;
                        }
                    } else if (interfaceC30157EAr2 != null) {
                        return false;
                    }
                    C89744Gn c89744Gn = this.A02;
                    C89744Gn c89744Gn2 = c22505Amj.A02;
                    if (c89744Gn != null) {
                        if (!c89744Gn.isEquivalentTo(c89744Gn2)) {
                            return false;
                        }
                    } else if (c89744Gn2 != null) {
                        return false;
                    }
                    C142496lY c142496lY = this.A05;
                    C142496lY c142496lY2 = c22505Amj.A05;
                    if (c142496lY != null) {
                        if (!c142496lY.equals(c142496lY2)) {
                            return false;
                        }
                    } else if (c142496lY2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
