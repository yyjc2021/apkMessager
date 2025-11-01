package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.OuY */
/* loaded from: classes10.dex */
public final class C51513OuY extends AbstractC53780Qb1 implements Iterable, C0SI {
    public C52824Pu3 A00;

    @Override // p000X.AbstractC53780Qb1
    public RKD A02(C52763Psy c52763Psy) {
        C52824Pu3 c52824Pu3 = this.A00;
        return c52824Pu3.A00(c52763Psy, super.A02(c52763Psy), c52824Pu3.A02, false);
    }

    @Override // p000X.AbstractC53780Qb1
    public void A03(Context context, AttributeSet attributeSet) {
        C18O.A1K(context, 0, attributeSet);
        super.A03(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, QDZ.A03);
        C24750yX.A0C(typedArrayObtainAttributes);
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        C52824Pu3 c52824Pu3 = this.A00;
        C51513OuY c51513OuY = c52824Pu3.A02;
        if (resourceId == c51513OuY.A03.A00) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Start destination ");
            sbA0k.append(resourceId);
            throw AnonymousClass002.A05(c51513OuY, " cannot use the same id as the graph ", sbA0k);
        }
        c52824Pu3.A00 = resourceId;
        c52824Pu3.A03 = null;
        C52360Ply c52360Ply = new C52360Ply();
        c52360Ply.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52824Pu3.A03 = AbstractC52907PvV.A00(c52360Ply, resourceId);
        typedArrayObtainAttributes.recycle();
    }

    public final RKD A04(C52763Psy c52763Psy, AbstractC53780Qb1 abstractC53780Qb1) {
        C24750yX.A0G(abstractC53780Qb1, 3);
        return this.A00.A00(c52763Psy, super.A02(c52763Psy), abstractC53780Qb1, true);
    }

    public final AbstractC53780Qb1 A05(int i) {
        C52824Pu3 c52824Pu3 = this.A00;
        return c52824Pu3.A01(c52824Pu3.A02, null, i, false);
    }

    public final void A06(AbstractC53780Qb1 abstractC53780Qb1) {
        C52824Pu3 c52824Pu3 = this.A00;
        C52677PrV c52677PrV = abstractC53780Qb1.A03;
        int i = c52677PrV.A00;
        String str = c52677PrV.A03;
        if (i == 0 && str == null) {
            throw AnonymousClass001.A0L("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        C51513OuY c51513OuY = c52824Pu3.A02;
        String str2 = c51513OuY.A03.A03;
        if (str2 != null && C24750yX.areEqual(str, str2)) {
            throw AnonymousClass002.A05(c51513OuY, " cannot have the same route as graph ", AbstractC36438HSt.A0y(abstractC53780Qb1, "Destination "));
        }
        if (i == c51513OuY.A03.A00) {
            throw AnonymousClass002.A05(c51513OuY, " cannot have the same id as graph ", AbstractC36438HSt.A0y(abstractC53780Qb1, "Destination "));
        }
        C0AF c0af = c52824Pu3.A01;
        AbstractC53780Qb1 abstractC53780Qb12 = (AbstractC53780Qb1) AbstractC07690Bw.A00(c0af, i);
        if (abstractC53780Qb12 != abstractC53780Qb1) {
            if (abstractC53780Qb1.A00 != null) {
                throw AnonymousClass001.A0P("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
            }
            if (abstractC53780Qb12 != null) {
                abstractC53780Qb12.A00 = null;
            }
            abstractC53780Qb1.A00 = c51513OuY;
            c0af.A08(c52677PrV.A00, abstractC53780Qb1);
        }
    }

    @Override // p000X.AbstractC53780Qb1
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C51513OuY) && super.equals(obj)) {
                C52824Pu3 c52824Pu3 = this.A00;
                C0AF c0af = c52824Pu3.A01;
                int iA00 = c0af.A00();
                C52824Pu3 c52824Pu32 = ((C51513OuY) obj).A00;
                C0AF c0af2 = c52824Pu32.A01;
                if (iA00 == c0af2.A00() && c52824Pu3.A00 == c52824Pu32.A00) {
                    Iterator it = C0K9.A0C(new C24530xz(c0af)).iterator();
                    while (it.hasNext()) {
                        AbstractC53780Qb1 abstractC53780Qb1 = (AbstractC53780Qb1) it.next();
                        if (!abstractC53780Qb1.equals(AbstractC07690Bw.A00(c0af2, abstractC53780Qb1.A03.A00))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC53780Qb1
    public int hashCode() {
        C52824Pu3 c52824Pu3 = this.A00;
        int iA07 = c52824Pu3.A00;
        C0AF c0af = c52824Pu3.A01;
        int iA00 = c0af.A00();
        for (int i = 0; i < iA00; i++) {
            iA07 = C18N.A07(c0af.A05(i), ((iA07 * 31) + c0af.A02(i)) * 31);
        }
        return iA07;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new RXV(this.A00);
    }

    @Override // p000X.AbstractC53780Qb1
    public String toString() {
        String strA0Z;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        C52824Pu3 c52824Pu3 = this.A00;
        AbstractC53780Qb1 abstractC53780Qb1A01 = c52824Pu3.A01(c52824Pu3.A02, null, c52824Pu3.A00, false);
        sbA0k.append(" startDestination=");
        if (abstractC53780Qb1A01 == null) {
            C52824Pu3 c52824Pu32 = this.A00;
            strA0Z = c52824Pu32.A03;
            if (strA0Z == null) {
                strA0Z = AbstractC10760Rg.A0Z("0x", Integer.toHexString(c52824Pu32.A00));
            }
        } else {
            sbA0k.append("{");
            AnonymousClass001.A1H(sbA0k, abstractC53780Qb1A01);
            strA0Z = "}";
        }
        String strA0e = AnonymousClass001.A0e(strA0Z, sbA0k);
        C24750yX.A0C(strA0e);
        return strA0e;
    }
}
