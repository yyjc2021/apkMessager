package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.stickers.p111ui.StickerDraweeView;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8tD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tD extends AbstractC63432tz {
    public static final InterfaceC84623wX A07 = InterfaceC84623wX.A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C82W A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C7ZR A06;

    public C8tD() {
        super("HotLikePreviewComponent");
        this.A03 = A07;
        this.A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QJ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C9QJ c9qj = (C9QJ) C1GB.A01(c41681s6).A00();
        View view = (View) obj;
        C7ZR c7zr = this.A06;
        AtomicReference atomicReference = c9qj.A00;
        C18P.A1J(view, atomicReference);
        if (c7zr == null) {
            atomicReference.set(null);
            return;
        }
        C8tC c8tC = new C8tC(C18N.A0F(c41681s6.A0C), view);
        C1GB c1gb = c41681s6.A02;
        c8tC.A00 = new C8tE(c1gb == null ? null : ((C8tD) c1gb).A04);
        atomicReference.set(c8tC);
        C209179ww c209179ww = c7zr.A00;
        if (c209179ww != null) {
            c8tC.A00(c209179ww);
            c209179ww.A04 = c8tC;
        } else {
            View view2 = c8tC.A01;
            view2.setRotation(0.0f);
            view2.requestLayout();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws Resources.NotFoundException, NumberFormatException {
        StickerDraweeView stickerDraweeView = (StickerDraweeView) obj;
        FbUserSession fbUserSession = this.A02;
        Drawable drawable = this.A01;
        C82W c82w = this.A05;
        int i = this.A00;
        InterfaceC84623wX interfaceC84623wX = this.A03;
        C18P.A1I(stickerDraweeView, fbUserSession);
        if (drawable != null) {
            stickerDraweeView.A03(drawable);
        } else {
            if (c82w == null) {
                throw C18N.A0k();
            }
            stickerDraweeView.A04(fbUserSession, c82w);
            stickerDraweeView.setAlpha(c82w.A00);
        }
        stickerDraweeView.setColorFilter(i);
        stickerDraweeView.A01.A01(interfaceC84623wX);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AtomicReference atomicReference = ((C9QJ) C1GB.A01(c41681s6).A00()).A00;
        C24750yX.A0G(atomicReference, 3);
        C8tC c8tC = (C8tC) atomicReference.get();
        if (c8tC != null) {
            c8tC.A00 = null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        StickerDraweeView stickerDraweeView = (StickerDraweeView) obj;
        C24750yX.A0G(stickerDraweeView, 1);
        stickerDraweeView.A02();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QJ) abstractC64162vT).A00 = new AtomicReference(null);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C8tD c8tD = (C8tD) c1gb;
                Drawable drawable = this.A01;
                Drawable drawable2 = c8tD.A01;
                if (drawable == null) {
                    if (drawable2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c8tD.A02;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C7ZR c7zr = this.A06;
                C7ZR c7zr2 = c8tD.A06;
                if (c7zr != null) {
                    if (!c7zr.equals(c7zr2)) {
                        return false;
                    }
                } else if (c7zr2 != null) {
                    return false;
                }
                C82W c82w = this.A05;
                C82W c82w2 = c8tD.A05;
                if (c82w != null) {
                    if (!c82w.equals(c82w2)) {
                        return false;
                    }
                } else if (c82w2 != null) {
                    return false;
                }
                InterfaceC84623wX interfaceC84623wX = this.A03;
                InterfaceC84623wX interfaceC84623wX2 = c8tD.A03;
                if (interfaceC84623wX != null) {
                    if (!interfaceC84623wX.equals(interfaceC84623wX2)) {
                        return false;
                    }
                } else if (interfaceC84623wX2 != null) {
                    return false;
                }
                if (this.A00 != c8tD.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new StickerDraweeView(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C8tD c8tD = (C8tD) c1gb;
        C8tD c8tD2 = (C8tD) c1gb2;
        Drawable drawable = c8tD == null ? null : c8tD.A01;
        Drawable drawable2 = c8tD2 == null ? null : c8tD2.A01;
        C82W c82w = c8tD == null ? null : c8tD.A05;
        C82W c82w2 = c8tD2 == null ? null : c8tD2.A05;
        Integer numValueOf = c8tD == null ? null : Integer.valueOf(c8tD.A00);
        Integer numValueOf2 = c8tD2 == null ? null : Integer.valueOf(c8tD2.A00);
        InterfaceC84623wX interfaceC84623wX = c8tD == null ? null : c8tD.A03;
        InterfaceC84623wX interfaceC84623wX2 = c8tD2 != null ? c8tD2.A03 : null;
        if (drawable == drawable2 && C24750yX.areEqual(numValueOf, numValueOf2) && interfaceC84623wX == interfaceC84623wX2) {
            return (c82w == null || c82w2 == null) ? !C24750yX.areEqual(c82w, c82w2) : (C24750yX.areEqual(c82w.A06, c82w2.A06) && C24750yX.areEqual(c82w.A04, c82w2.A04)) ? false : true;
        }
        return true;
    }
}
