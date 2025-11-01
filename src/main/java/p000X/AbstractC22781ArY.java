package p000X;

import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.orca.R$drawable.C01892;
import java.util.List;

/* renamed from: X.ArY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22781ArY {
    public static final InterfaceC162197iL A00 = new AnonymousClass540("Bloks model null URI");

    /* JADX WARN: Multi-variable type inference failed */
    public static final Uri A00(C118825ig c118825ig, HTZ htz) {
        C18O.A1K(c118825ig, 0, htz);
        String string = htz.getString(36);
        String string2 = htz.getString(41);
        if (string == null || !c118825ig.A05) {
            string = string2;
        }
        Uri uriA01 = null;
        uriA01 = null;
        if (string == null) {
            return null;
        }
        try {
            C44899LBa c44899LBa = C44899LBa.A01;
            uriA01 = AbstractC44900LBb.A01(AbstractC93734aB.A0F(string), false);
            return uriA01;
        } catch (SecurityException e) {
            AbstractC36971HgL.A00(c118825ig, "UriParser", AbstractC10760Rg.A0k("Parse uri \"", string, "\" failed."), e);
            return uriA01;
        } catch (Exception e2) {
            try {
                Object objA01 = HTZ.A01(htz, 36);
                Object objA012 = HTZ.A01(htz, 41);
                String string3 = objA01 != null ? objA01.toString() : uriA01;
                String string4 = uriA01;
                if (objA012 != null) {
                    string4 = objA012.toString();
                }
                AbstractC36971HgL.A00(c118825ig, "ImageNodeHelper", AbstractC10760Rg.A0x("Error getting urls - darkUrl: ", string3, ", url: ", string4), e2);
                throw e2;
            } catch (Exception unused) {
                throw e2;
            }
        }
    }

    public static final InterfaceC60151UAv A01(C118825ig c118825ig, HTZ htz) {
        S26 s26;
        C24750yX.A0G(c118825ig, 0);
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(44);
        C22988Auz c22988Auz = interfaceC44543KyPAnO != null ? new C22988Auz(c118825ig, htz, interfaceC44543KyPAnO) : null;
        if (AbstractC165607oQ.A1a(htz.AwH(133)) || (s26 = (S26) HYL.A06(htz, c118825ig)) == null) {
            return c22988Auz;
        }
        if (c22988Auz == null) {
            return s26;
        }
        S26 s262 = new S26();
        List list = s262.A00;
        list.add(c22988Auz);
        list.add(s26);
        return s262;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C53F A02(C118825ig c118825ig, HTZ htz) {
        int i;
        InterfaceC84623wX interfaceC84623wX;
        C27803D5d c27803D5d;
        Drawable drawable;
        int iA00;
        boolean zA0Q = C24750yX.A0Q(0, c118825ig, htz);
        boolean z = htz.getBoolean(66, false);
        HTZ htzB0l = htz.B0l(61);
        PointF pointF = htzB0l != null ? new PointF(htzB0l.Ap7(35, 0.5f), htzB0l.Ap7(36, 0.5f)) : null;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        String strA0F = htz.A0F();
        if (pointF != null) {
            interfaceC84623wX = InterfaceC84623wX.A0B;
        } else if (strA0F != null) {
            try {
                i = AbstractC22786Ard.A00[AbstractC22737Aql.A09(strA0F).ordinal()];
            } catch (C39712Ith e) {
                AbstractC36971HgL.A00(null, "ImageNodeHelper", AbstractC10760Rg.A0Z("Error parsing image scale type: ", strA0F), e);
            }
            if (i == zA0Q) {
                interfaceC84623wX = InterfaceC84623wX.A01;
            } else if (i == 2) {
                interfaceC84623wX = InterfaceC84623wX.A05;
            } else if (i == 3) {
                interfaceC84623wX = InterfaceC84623wX.A09;
            }
        }
        c53gA0E.A01(interfaceC84623wX);
        HTZ htzA08 = htz.A08();
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (htzA08 != null && (iA00 = AbstractC36660Hb9.A00(c118825ig, htzA08, 0)) != 0) {
            porterDuffColorFilter = new PorterDuffColorFilter(iA00, PorterDuff.Mode.SRC_ATOP);
        }
        c53gA0E.A05 = porterDuffColorFilter;
        if (htz.A0L(86)) {
            int i2 = htz.getInt(86, 0);
            c27803D5d = i2 == 0 ? new C27803D5d(-1, null, zA0Q) : new C27803D5d(i2, null, false);
        } else {
            c27803D5d = C27803D5d.A03;
        }
        ((HTF) c53gA0E).A02 = c27803D5d;
        c53gA0E.A0J = htz.getBoolean(83, zA0Q);
        c53gA0E.A0K = htz.getBoolean(84, zA0Q);
        ((HTF) c53gA0E).A0E = z;
        ((HTF) c53gA0E).A0D = z;
        c53gA0E.A0O = htz.getBoolean(69, false);
        HTZ htzB0l2 = htz.B0l(46);
        ((J4C) c53gA0E).A01 = (htzB0l2 == null || !htzB0l2.getBoolean(41, false)) ? EnumC49252Fb.DEFAULT : EnumC49252Fb.SMALL;
        ((HTF) c53gA0E).A00 = pointF;
        HTZ htzB0l3 = htz.B0l(65);
        if (htzB0l3 != null) {
            c53gA0E.A03(AbstractC36660Hb9.A00(c118825ig, htzB0l3, 0));
        }
        if (C24750yX.areEqual(htz.getString(67), "fade")) {
            c53gA0E.A01 = 100;
        }
        if (htz.getBoolean(76, false)) {
            ((HTF) c53gA0E).A08 = C49272Fd.A03;
        }
        if (htz.getBoolean(48, false) && (drawable = c118825ig.A00.getDrawable(C01892.spinner_large)) != null) {
            c53gA0E.A0C = new Hz7(drawable, 850);
        }
        return AbstractC22352AkD.A0G(c53gA0E);
    }
}
