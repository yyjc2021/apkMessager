package p000X;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.io.IOException;

/* renamed from: X.AnH */
/* loaded from: classes6.dex */
public final class C22537AnH extends AbstractC63432tz {
    public static final Object A08 = new Object();

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Animator.AnimatorListener A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC878547h A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C22537AnH() {
        super("FbKeyframesImage");
        this.A00 = 1.0f;
    }

    public static C24070BZr A05(C41681s6 c41681s6) {
        C22537AnH c22537AnH = new C22537AnH();
        C24070BZr c24070BZr = new C24070BZr(c22537AnH, c41681s6, 0, 0);
        c24070BZr.A00 = c22537AnH;
        c24070BZr.A01 = c41681s6;
        return c24070BZr;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25562Byc();
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C25562Byc c25562Byc = (C25562Byc) C1GB.A01(c41681s6).A00();
        ImageView imageView = (ImageView) obj;
        boolean z = this.A07;
        Boolean bool = c25562Byc.A01;
        if (z || !(imageView.getDrawable() instanceof InterfaceC76573fZ) || bool.booleanValue()) {
            return;
        }
        ((InterfaceC76573fZ) imageView.getDrawable()).ChI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C25562Byc c25562Byc = (C25562Byc) C1GB.A01(c41681s6).A00();
        ImageView imageView = (ImageView) obj;
        ImageView.ScaleType scaleType = this.A03;
        Animator.AnimatorListener animatorListener = this.A02;
        float f = this.A00;
        InterfaceC76573fZ interfaceC76573fZ = c25562Byc.A00;
        Boolean bool = c25562Byc.A02;
        if (interfaceC76573fZ != 0) {
            interfaceC76573fZ.DLu(0.0f, f);
        }
        if (animatorListener != null && interfaceC76573fZ != 0) {
            interfaceC76573fZ.A6E(animatorListener);
        }
        if (bool.booleanValue()) {
            imageView.setVisibility(0);
        }
        imageView.setLayerType(0, null);
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        imageView.setScaleType(scaleType);
        imageView.setImageDrawable((Drawable) interfaceC76573fZ);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C25562Byc c25562Byc = (C25562Byc) C1GB.A01(c41681s6).A00();
        ImageView imageView = (ImageView) obj;
        boolean z = this.A07;
        Boolean bool = c25562Byc.A01;
        if (z || !(imageView.getDrawable() instanceof InterfaceC76573fZ) || bool.booleanValue()) {
            return;
        }
        ((InterfaceC76573fZ) imageView.getDrawable()).pause();
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C25562Byc c25562Byc = (C25562Byc) C1GB.A01(c41681s6).A00();
        ImageView imageView = (ImageView) obj;
        Boolean bool = c25562Byc.A02;
        InterfaceC76573fZ interfaceC76573fZ = c25562Byc.A00;
        Animator.AnimatorListener animatorListener = this.A02;
        if (animatorListener != null && interfaceC76573fZ != null) {
            interfaceC76573fZ.Coq(animatorListener);
        }
        if (bool.booleanValue()) {
            imageView.setVisibility(4);
        }
        imageView.setImageDrawable(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00ae  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Boolean boolA0K;
        InterfaceC76573fZ interfaceC76573fZ;
        C25562Byc c25562Byc = (C25562Byc) abstractC64162vT;
        InterfaceC76573fZ interfaceC76573fZA07 = null;
        String str = this.A06;
        int i = this.A01;
        String str2 = this.A05;
        InterfaceC878547h interfaceC878547h = this.A04;
        JYK jyk = (JYK) AbstractC272018e.A05(115206);
        String resourceTypeName = i != 0 ? AbstractC165607oQ.A09(c41681s6).getResourceTypeName(i) : null;
        synchronized (A08) {
            if (resourceTypeName != null) {
                if (resourceTypeName.startsWith("raw") && str2 != null) {
                    boolA0K = false;
                    FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c41681s6.A0C);
                    jyk.A03 = str;
                    if (i != 0) {
                        jyk.A01 = str2;
                        jyk.A01(i);
                        C55J c55jA00 = jyk.A00();
                        try {
                            C55P c55pA08 = c55jA00.A08(fbUserSessionA0N);
                            if (interfaceC878547h != null) {
                                interfaceC878547h.CFZ(c55pA08);
                            }
                            interfaceC76573fZA07 = c55jA00.A07();
                            interfaceC76573fZA07.A6E(new C23006AvK(c41681s6, 0));
                            if (interfaceC878547h != null) {
                                interfaceC878547h.Bp1(interfaceC76573fZA07);
                            }
                        } catch (C79373mT | IOException e) {
                            if (interfaceC878547h != null) {
                                interfaceC878547h.onFailure(e);
                            }
                            interfaceC76573fZA07 = null;
                        }
                    } else {
                        if (interfaceC878547h != null) {
                            interfaceC878547h.onFailure(AnonymousClass001.A0L("Required arguments not found"));
                        }
                        interfaceC76573fZA07 = null;
                    }
                } else if (resourceTypeName.startsWith("drawable")) {
                    boolA0K = AnonymousClass001.A0K();
                    try {
                        Context context = c41681s6.A0C;
                        C24750yX.A0G(context, 0);
                        Drawable drawableA01 = AbstractC125515vV.A01(context.getDrawable(i));
                        if (drawableA01 instanceof C55F) {
                            if (interfaceC878547h == null) {
                                interfaceC76573fZ = (AbstractC57882iW) drawableA01;
                            } else {
                                AbstractC57882iW abstractC57882iW = (AbstractC57882iW) drawableA01.mutate();
                                abstractC57882iW.A0B(interfaceC878547h);
                                interfaceC76573fZ = abstractC57882iW;
                            }
                            interfaceC76573fZA07 = interfaceC76573fZ;
                        }
                    } catch (Resources.NotFoundException e2) {
                        if (interfaceC878547h == null) {
                            throw e2;
                        }
                        interfaceC878547h.onFailure(e2);
                    }
                } else {
                    boolA0K = false;
                    if (interfaceC878547h != null) {
                        interfaceC878547h.onFailure(AnonymousClass001.A0L("Required arguments not found"));
                    }
                    interfaceC76573fZA07 = null;
                }
            }
        }
        c25562Byc.A00 = interfaceC76573fZA07;
        c25562Byc.A01 = false;
        c25562Byc.A02 = boolA0K;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C22537AnH c22537AnH = (C22537AnH) c1gb;
                InterfaceC878547h interfaceC878547h = this.A04;
                InterfaceC878547h interfaceC878547h2 = c22537AnH.A04;
                if (interfaceC878547h != null) {
                    if (interfaceC878547h.equals(interfaceC878547h2)) {
                    }
                } else if (interfaceC878547h2 != null) {
                    return false;
                }
                Animator.AnimatorListener animatorListener = this.A02;
                Animator.AnimatorListener animatorListener2 = c22537AnH.A02;
                if (animatorListener != null) {
                    if (!animatorListener.equals(animatorListener2)) {
                        return false;
                    }
                } else if (animatorListener2 != null) {
                    return false;
                }
                String str = this.A05;
                String str2 = c22537AnH.A05;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (this.A01 == c22537AnH.A01 && this.A07 == c22537AnH.A07 && Float.compare(this.A00, c22537AnH.A00) == 0) {
                    String str3 = this.A06;
                    String str4 = c22537AnH.A06;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
                    ImageView.ScaleType scaleType = this.A03;
                    ImageView.ScaleType scaleType2 = c22537AnH.A03;
                    if (scaleType != null) {
                        if (!scaleType.equals(scaleType2)) {
                            return false;
                        }
                    } else if (scaleType2 != null) {
                        return false;
                    }
                    if (Float.compare(0.0f, 0.0f) != 0) {
                        return false;
                    }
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
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new ImageView(context);
    }
}
