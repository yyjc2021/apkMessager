package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8lG */
/* loaded from: classes5.dex */
public final class C184048lG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C177528Vl A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21989Adm A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A04;

    public C184048lG() {
        super("ReactionsPile");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) throws Resources.NotFoundException {
        C177528Vl c177528Vl = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c44301x5, 4);
        C24750yX.A0G(c177528Vl, 5);
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(2132344911);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
        int iMin = Math.min(c177528Vl.A01.Bms(), 3);
        int i3 = (iMin * dimensionPixelSize) + (dimensionPixelSize3 - dimensionPixelSize);
        c44301x5.A01 = i3;
        if (iMin > 1) {
            c44301x5.A01 = i3 + ((iMin - 1) * dimensionPixelSize2);
        }
        c44301x5.A00 = dimensionPixelSize3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.List] */
    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        int color;
        int i;
        C184098lL c184098lL = (C184098lL) obj;
        FbUserSession fbUserSession = this.A00;
        C177528Vl c177528Vl = this.A02;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c184098lL, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c177528Vl, 3);
        C24750yX.A0G(interfaceC187048r6, 4);
        AbstractC272018e.A05(67372);
        C135306Wa c135306Wa = (C135306Wa) AbstractC272018e.A05(68314);
        if (!((Boolean) ((C183708kg) C272118f.A01(100166)).A00.A00.get()).booleanValue()) {
            color = c41681s6.A0C.getColor(R.color.transparent);
            ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
            if (threadThemeInfoBIk != null && (i = threadThemeInfoBIk.A0L) != 0) {
                color = i;
            }
        } else {
            color = c135306Wa.A00(interfaceC187048r6).A04;
        }
        c184098lL.A04.setColor(color);
        List list = c184098lL.A06;
        list.clear();
        ArrayList arrayListB8i = c177528Vl.A01.B8i();
        int size = arrayListB8i.size();
        ArrayList<String> arrayList = arrayListB8i;
        if (size > 3) {
            ?? SubList = arrayListB8i.subList(0, 3);
            C24750yX.A0C(SubList);
            arrayList = SubList;
        }
        for (String str : arrayList) {
            C184108lM c184108lM = (C184108lM) c184098lL.A05.get();
            C24750yX.A0G(str, 1);
            Drawable drawableB8g = ((InterfaceC22346Ak7) C1C7.A02(null, fbUserSession, 66588)).B8g(c184108lM.A00, new Reaction(str, C0RG.A00));
            if (drawableB8g == null) {
                drawableB8g = ((C2IP) AbstractC165627oS.A0y(c184108lM.A01)).Alc(str, AbstractC143086mX.A01);
            }
            if (drawableB8g == null) {
                drawableB8g = new C37082HiF(str, c184098lL.A00);
            }
            int i2 = c184098lL.A00;
            drawableB8g.setBounds(0, 0, i2, i2);
            list.add(new Pair(str, drawableB8g));
        }
        c184098lL.invalidateSelf();
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L56;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C184048lG c184048lG = (C184048lG) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c184048lG.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                C181488gO c181488gO = this.A04;
                C181488gO c181488gO2 = c184048lG.A04;
                if (c181488gO != null) {
                    if (!c181488gO.equals(c181488gO2)) {
                        return false;
                    }
                } else if (c181488gO2 != null) {
                    return false;
                }
                C177528Vl c177528Vl = this.A02;
                C177528Vl c177528Vl2 = c184048lG.A02;
                if (c177528Vl != null) {
                    if (!c177528Vl.equals(c177528Vl2)) {
                        return false;
                    }
                } else if (c177528Vl2 != null) {
                    return false;
                }
                InterfaceC21989Adm interfaceC21989Adm = this.A03;
                InterfaceC21989Adm interfaceC21989Adm2 = c184048lG.A03;
                if (interfaceC21989Adm != null) {
                    if (!interfaceC21989Adm.equals(interfaceC21989Adm2)) {
                        return false;
                    }
                } else if (interfaceC21989Adm2 != null) {
                    return false;
                }
                InterfaceC187048r6 interfaceC187048r6 = this.A01;
                InterfaceC187048r6 interfaceC187048r62 = c184048lG.A01;
                if (interfaceC187048r6 != null) {
                    if (!interfaceC187048r6.equals(interfaceC187048r62)) {
                        return false;
                    }
                } else if (interfaceC187048r62 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(234);
        Context applicationContext = context.getApplicationContext();
        AbstractC272018e.A0F(c4mp);
        try {
            return new C184098lL(applicationContext);
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
