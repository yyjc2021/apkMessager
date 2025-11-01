package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzi */
/* loaded from: classes6.dex */
public final class C25630Bzi extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;
    public C89744Gn A02;
    public C89744Gn A03;
    public C27556CxS A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30112E8y A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Object A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25630Bzi() {
        super("ContentSearchLoaderSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C25630Bzi) abstractC874845h).A04;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C25581Byv c25581Byv = (C25581Byv) abstractC64162vT;
        C25581Byv c25581Byv2 = (C25581Byv) abstractC64162vT2;
        c25581Byv2.A00 = c25581Byv.A00;
        c25581Byv2.A03 = c25581Byv.A03;
        c25581Byv2.A01 = c25581Byv.A01;
        c25581Byv2.A02 = c25581Byv.A02;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C25630Bzi) abstractC874845h2).A04 = ((C25630Bzi) abstractC874845h).A04;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Z(C44101wk c44101wk) {
        C27556CxS c27556CxS = this.A04;
        String str = this.A07;
        Object obj = this.A06;
        boolean z = this.A08;
        CWQ cwq = (CWQ) C28231Dh.A01(c44101wk.A0C, 82987);
        c27556CxS.A06.set(new C27527Cwj(c44101wk, obj, z));
        synchronized (c27556CxS) {
            if (c27556CxS.A09) {
                c27556CxS.A09 = false;
                c27556CxS.A05.set(obj);
                C27556CxS.A00(c27556CxS, obj);
            }
        }
        cwq.A00.put(str, AbstractC93734aB.A1C(c27556CxS));
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C25581Byv c25581Byv = (C25581Byv) super.A03;
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.INITIAL_STATE;
        EnumC36982HgW enumC36982HgW = EnumC36982HgW.UNSET;
        c25581Byv.A01 = enumC46569MFw;
        c25581Byv.A03 = null;
        c25581Byv.A00 = enumC36982HgW;
        c25581Byv.A02 = null;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        InterfaceC30112E8y interfaceC30112E8y = this.A05;
        boolean z = this.A08;
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(494));
        try {
            C27556CxS c27556CxS = new C27556CxS();
            c27556CxS.A01 = C271818c.A00(16398);
            c27556CxS.A03 = (AnonymousClass451) C272118f.A01(16411);
            c27556CxS.A04 = new AtomicBoolean(true);
            c27556CxS.A07 = new AtomicReference();
            c27556CxS.A06 = new AtomicReference();
            c27556CxS.A05 = new AtomicReference();
            c27556CxS.A09 = true;
            c27556CxS.A08 = true;
            c27556CxS.A02 = interfaceC30112E8y;
            c27556CxS.A00 = 200L;
            c27556CxS.A0A = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A04 = c27556CxS;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0e(C44101wk c44101wk) {
        C27556CxS c27556CxS = this.A04;
        String str = this.A07;
        CWQ cwq = (CWQ) C28231Dh.A01(c44101wk.A0C, 82987);
        c27556CxS.A06.set(null);
        cwq.A00.remove(str);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C25581Byv c25581Byv = (C25581Byv) super.A03;
        EnumC46569MFw enumC46569MFw = c25581Byv.A01;
        Throwable th = c25581Byv.A03;
        EnumC36982HgW enumC36982HgW = c25581Byv.A00;
        Object obj = c25581Byv.A02;
        Preconditions.checkNotNull(c44101wk.A0V() == null ? null : ((C25630Bzi) c44101wk.A0V()).A03, "Event handler is not properly set.");
        C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C25630Bzi) c44101wk.A0V()).A03;
        JTJ jtj = new JTJ();
        jtj.A03 = obj;
        jtj.A02 = null;
        jtj.A01 = enumC46569MFw;
        jtj.A04 = th;
        jtj.A00 = enumC36982HgW;
        return (C45141yZ) c89744Gn.A00(jtj);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25581Byv();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C25581Byv();
        }
        return abstractC874845hA0k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L52;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25630Bzi c25630Bzi = (C25630Bzi) abstractC874845h;
                InterfaceC30112E8y interfaceC30112E8y = this.A05;
                InterfaceC30112E8y interfaceC30112E8y2 = c25630Bzi.A05;
                if (interfaceC30112E8y == null) {
                    if (interfaceC30112E8y2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25630Bzi.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                Object obj = this.A06;
                Object obj2 = c25630Bzi.A06;
                if (obj != null) {
                    if (!obj.equals(obj2)) {
                        return false;
                    }
                } else if (obj2 != null) {
                    return false;
                }
                String str = this.A07;
                String str2 = c25630Bzi.A07;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (this.A08 != c25630Bzi.A08) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
