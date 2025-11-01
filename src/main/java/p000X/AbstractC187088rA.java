package p000X;

import android.content.Context;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* renamed from: X.8rA */
/* loaded from: classes5.dex */
public abstract class AbstractC187088rA implements InterfaceC164647mX {
    public final int A00;
    public final long A01;
    public final long A02;
    public final C5W1 A03;
    public final C2ZY A04;
    public final C5W0 A05;
    public final Long A06;
    public final Long A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final List A0B;
    public final List A0C;
    public final Map A0D;
    public final boolean A0E;
    public final boolean A0F;

    public AbstractC187088rA(AbstractC187598s8 abstractC187598s8) {
        C24750yX.A0G(abstractC187598s8, 1);
        String str = abstractC187598s8.A08;
        if (str == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.A08 = str;
        this.A0A = abstractC187598s8.A0A;
        C5W0 c5w0 = abstractC187598s8.A05;
        if (c5w0 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.A05 = c5w0;
        this.A0F = abstractC187598s8.A0G;
        this.A02 = abstractC187598s8.A02;
        this.A01 = abstractC187598s8.A01;
        this.A07 = abstractC187598s8.A07;
        this.A04 = abstractC187598s8.A04;
        this.A03 = abstractC187598s8.A03;
        List list = abstractC187598s8.A0C;
        if (list == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.A0C = list;
        Map map = abstractC187598s8.A0D;
        if (map == null && (map = abstractC187598s8.A0E) == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.A0D = map;
        this.A00 = abstractC187598s8.A00;
        this.A0E = abstractC187598s8.A0F;
        this.A09 = abstractC187598s8.A09;
        this.A0B = abstractC187598s8.A0B;
        this.A06 = abstractC187598s8.A06;
    }

    public static int A00(Context context, AbstractC187088rA abstractC187088rA) {
        C186228pe c186228pe = (C186228pe) abstractC187088rA.B09(C69H.A00);
        return c186228pe != null ? c186228pe.A00 : context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19011c);
    }

    public static int A01(AbstractC187088rA abstractC187088rA, C34421GQn c34421GQn, String str, String str2) {
        c34421GQn.A05(str, str2);
        C186228pe c186228pe = (C186228pe) abstractC187088rA.B09(C1295168c.A00);
        if (c186228pe != null) {
            return c186228pe.A00;
        }
        return 0;
    }

    @NeverInline
    public static long A02(Object obj) {
        return ((C6BT) ((C131016Ek) obj).A00).A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public static Photo A03(Object obj, int i) {
        return (Photo) ((C5WZ) obj).A01.get(i);
    }

    @NeverInline
    public static C130956Dz A04(AbstractC187088rA abstractC187088rA) {
        return (C130956Dz) abstractC187088rA.B09(C130946Dy.A00);
    }

    public AbstractC187598s8 A05() {
        if (this instanceof C198039Ww) {
            return new C9Ws(this);
        }
        if (this instanceof C198059Wy) {
            C198059Wy c198059Wy = (C198059Wy) this;
            C198019Wu c198019Wu = new C198019Wu(c198059Wy);
            c198019Wu.A01 = c198059Wy.A02;
            c198019Wu.A00 = c198059Wy.A00;
            return c198019Wu;
        }
        if (this instanceof C9Wz) {
            C9Wz c9Wz = (C9Wz) this;
            C198029Wv c198029Wv = new C198029Wv(c9Wz);
            c198029Wv.A00 = c9Wz.A00;
            c198029Wv.A01 = c9Wz.A01;
            c198029Wv.A02 = c9Wz.A02;
            c198029Wv.A03 = c9Wz.A03;
            return c198029Wv;
        }
        if (!(this instanceof C198049Wx)) {
            return new C81W();
        }
        C198049Wx c198049Wx = (C198049Wx) this;
        C198009Wt c198009Wt = new C198009Wt(c198049Wx);
        c198009Wt.A01 = c198049Wx.A02;
        c198009Wt.A00 = c198049Wx.A01;
        return c198009Wt;
    }

    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof AbstractC187088rA;
    }

    @Override // p000X.InterfaceC164647mX
    public final InterfaceC164647mX A6k(InterfaceC21907AcR interfaceC21907AcR, InterfaceC118405he interfaceC118405he) {
        C02M.A05("AbstractMessage.addMetadata", -733258416);
        try {
            AbstractC187598s8 abstractC187598s8A05 = A05();
            abstractC187598s8A05.A01(interfaceC21907AcR, interfaceC118405he);
            InterfaceC164647mX interfaceC164647mXA00 = abstractC187598s8A05.A00();
            C02M.A00(1096975393);
            return interfaceC164647mXA00;
        } catch (Throwable th) {
            C02M.A00(771107642);
            throw th;
        }
    }

    @Override // p000X.InterfaceC164647mX
    public final InterfaceC118405he B09(InterfaceC21907AcR interfaceC21907AcR) {
        C24750yX.A0G(interfaceC21907AcR, 0);
        Object obj = this.A0D.get(interfaceC21907AcR);
        if (obj instanceof InterfaceC118405he) {
            return (InterfaceC118405he) obj;
        }
        return null;
    }

    @Override // p000X.InterfaceC164647mX
    public final InterfaceC164647mX DIr(C5W1 c5w1) {
        C02M.A05("AbstractMessage.updateProcessingState", -76689652);
        try {
            AbstractC187598s8 abstractC187598s8A05 = A05();
            abstractC187598s8A05.A03 = c5w1;
            InterfaceC164647mX interfaceC164647mXA00 = abstractC187598s8A05.A00();
            C02M.A00(2073572703);
            return interfaceC164647mXA00;
        } catch (Throwable th) {
            C02M.A00(726201021);
            throw th;
        }
    }

    @Override // p000X.InterfaceC164647mX
    public final InterfaceC164647mX DJ7(C2ZY c2zy) {
        C02M.A05("AbstractMessage.updateSendState", 1474551540);
        try {
            AbstractC187598s8 abstractC187598s8A05 = A05();
            abstractC187598s8A05.A04 = c2zy;
            InterfaceC164647mX interfaceC164647mXA00 = abstractC187598s8A05.A00();
            C02M.A00(1271097738);
            return interfaceC164647mXA00;
        } catch (Throwable th) {
            C02M.A00(12607139);
            throw th;
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC187088rA) {
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) obj;
                if (abstractC187088rA.A06(this) && C24750yX.areEqual(this.A08, abstractC187088rA.A08) && C24750yX.areEqual(this.A0A, abstractC187088rA.A0A)) {
                    C5W0 c5w0 = this.A05;
                    String str = c5w0.A06;
                    C5W0 c5w02 = abstractC187088rA.A05;
                    if (!C24750yX.areEqual(str, c5w02.A06) || this.A04 != abstractC187088rA.A04 || !C24750yX.areEqual(this.A0C, abstractC187088rA.A0C) || !C24750yX.areEqual(c5w0.A07, c5w02.A07) || this.A02 != abstractC187088rA.A02 || this.A01 != abstractC187088rA.A01 || !C24750yX.areEqual(this.A07, abstractC187088rA.A07) || !C24750yX.areEqual(this.A0D, abstractC187088rA.A0D) || this.A0E != abstractC187088rA.A0E || this.A0F != abstractC187088rA.A0F || this.A00 != abstractC187088rA.A00 || !C24750yX.areEqual(this.A09, abstractC187088rA.A09) || !C24750yX.areEqual(this.A0B, abstractC187088rA.A0B) || !C24750yX.areEqual(this.A06, abstractC187088rA.A06)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.A08.hashCode();
        String str = this.A0A;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        C5W0 c5w0 = this.A05;
        int iHashCode2 = ((((iHashCode * 31) + c5w0.A06.hashCode()) * 31) + c5w0.A07.hashCode()) * 31;
        long j = this.A02;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.A01;
        int i2 = i + ((int) (j2 ^ (j2 >>> 32)));
        Long l = this.A07;
        if (l != null) {
            long jLongValue = l.longValue();
            i2 = (i2 * 31) + ((int) (jLongValue ^ (jLongValue >>> 32)));
        }
        int iHashCode3 = (((((((((((i2 * 31) + this.A0D.hashCode()) * 31) + this.A04.hashCode()) * 31) + this.A0C.hashCode()) * 31) + AbstractC56782gY.A02(this.A0E)) * 31) + AbstractC56782gY.A02(this.A0F)) * 31) + this.A00;
        String str2 = this.A09;
        if (str2 != null) {
            iHashCode3 = (iHashCode3 * 31) + str2.hashCode();
        }
        int iHashCode4 = (iHashCode3 * 31) + this.A0B.hashCode();
        Long l2 = this.A06;
        if (l2 == null) {
            return iHashCode4;
        }
        long jLongValue2 = l2.longValue();
        return (iHashCode4 * 31) + ((int) (jLongValue2 ^ (jLongValue2 >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[AbstractMessage id=");
        sbA0k.append(this.A08);
        sbA0k.append(", timeSent=");
        sbA0k.append(this.A02);
        sbA0k.append(", state=");
        sbA0k.append(this.A03);
        sbA0k.append(", hasAttachments=");
        sbA0k.append(this.A0E);
        return C18P.A0p(sbA0k);
    }
}
