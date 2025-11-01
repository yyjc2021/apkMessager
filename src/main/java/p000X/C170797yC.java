package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7yC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170797yC extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22184AhD A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "reaction")
    public List A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A05;

    public C170797yC() {
        super("ReactionsPile");
        this.A04 = Collections.emptyList();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) throws Resources.NotFoundException {
        List list = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c44301x5, 4);
        C24750yX.A0G(list, 5);
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(2132344911);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
        int iMin = Math.min(list.size(), 3);
        int i3 = (iMin * dimensionPixelSize) + (dimensionPixelSize3 - dimensionPixelSize);
        c44301x5.A01 = i3;
        if (iMin > 1) {
            c44301x5.A01 = i3 + ((iMin - 1) * dimensionPixelSize2);
        }
        c44301x5.A00 = dimensionPixelSize3;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C170817yE c170817yE = (C170817yE) obj;
        FbUserSession fbUserSession = this.A01;
        int i = this.A00;
        List list = this.A04;
        InterfaceC22184AhD interfaceC22184AhD = this.A02;
        Function1 function1 = this.A05;
        String str = this.A03;
        C24750yX.A0G(c170817yE, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(list, 4);
        C24750yX.A0G(interfaceC22184AhD, 5);
        List<Reaction> listA0p = AbstractC12100Xa.A0p(list, 3);
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0p, 10));
        for (Reaction reaction : listA0p) {
            Drawable drawableB8Z = interfaceC22184AhD.B8Z(c170817yE.A04, fbUserSession, reaction);
            if (drawableB8Z == null) {
                drawableB8Z = new C37089HiM(reaction.A01, c170817yE.A03);
            }
            int i2 = c170817yE.A03;
            drawableB8Z.setBounds(0, 0, i2, i2);
            arrayList.add(new C03R(reaction, drawableB8Z));
        }
        c170817yE.A01 = arrayList;
        c170817yE.invalidateSelf();
        c170817yE.A05.setColor(i);
        c170817yE.A02 = function1;
        c170817yE.A00 = str;
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C170817yE c170817yE = (C170817yE) obj;
        C24750yX.A0G(c170817yE, 1);
        c170817yE.A02 = null;
        c170817yE.A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C170797yC c170797yC = (C170797yC) c1gb;
                InterfaceC22184AhD interfaceC22184AhD = this.A02;
                InterfaceC22184AhD interfaceC22184AhD2 = c170797yC.A02;
                if (interfaceC22184AhD != null) {
                    if (interfaceC22184AhD.equals(interfaceC22184AhD2)) {
                    }
                } else if (interfaceC22184AhD2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c170797yC.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                String str = this.A03;
                String str2 = c170797yC.A03;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                Function1 function1 = this.A05;
                Function1 function12 = c170797yC.A05;
                if (function1 != null) {
                    if (!function1.equals(function12)) {
                        return false;
                    }
                } else if (function12 != null) {
                    return false;
                }
                if (this.A00 == c170797yC.A00) {
                    List list = this.A04;
                    List list2 = c170797yC.A04;
                    if (list != null) {
                        if (!list.equals(list2)) {
                            return false;
                        }
                    } else if (list2 != null) {
                        return false;
                    }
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
        return new C170817yE(context);
    }
}
