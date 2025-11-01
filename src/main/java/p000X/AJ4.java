package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJ4 implements InterfaceC164347m0 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC36410HRk A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C113775Vj A08;
    public final C148406vx A09;

    public AJ4(Context context, FbUserSession fbUserSession, C113775Vj c113775Vj, InterfaceC36410HRk interfaceC36410HRk) {
        C24750yX.A0G(c113775Vj, 3);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A08 = c113775Vj;
        this.A05 = interfaceC36410HRk;
        this.A02 = C273318u.A00(101085);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        this.A03 = C273318u.A00(69377);
        this.A00 = C273318u.A00(99412);
        this.A04 = C273518x.A00(32774);
        C273418w.A0G(this.A02);
        this.A09 = new C148406vx(context);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "TamImageMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C5WZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0108  */
    @Override // p000X.InterfaceC164347m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        long jA00;
        String path;
        Long lA0g;
        boolean zA0Q = C24750yX.A0Q(0, threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        C5WZ c5wz = (C5WZ) interfaceC164647mX;
        String str3 = c5wz.A09;
        if (str3 != null) {
            this.A08.A02(this.A06, threadKey, null, str3, false);
        }
        String str4 = c5wz.A0A;
        if (str4 == null || (lA0g = AbstractC18180ln.A0g(str4)) == null) {
            C273418w.A0G(this.A04);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g.longValue();
        }
        Context context = this.A06;
        ImmutableList immutableList = c5wz.A01;
        C0M4 c0m4 = this.A01.A00;
        C37781kC c37781kC = (C37781kC) c0m4.get();
        C24750yX.A0G(c37781kC, zA0Q ? 1 : 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C150016yf c150016yf = (C150016yf) C273418w.A0D(this.A03);
        C148406vx c148406vx = this.A09;
        EEN een = (EEN) C273418w.A0D(this.A00);
        C18O.A1M(immutableList, 2, c150016yf);
        AbstractC93754aD.A1M(c148406vx, een);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
        ArrayList arrayListA0t7 = AnonymousClass001.A0t();
        ArrayList arrayListA0t8 = AnonymousClass001.A0t();
        ArrayList arrayListA0t9 = AnonymousClass001.A0t();
        ArrayList arrayListA0t10 = AnonymousClass001.A0t();
        ArrayList arrayListA0t11 = AnonymousClass001.A0t();
        ArrayList arrayListA0t12 = AnonymousClass001.A0t();
        ArrayList arrayListA0t13 = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Photo photo = (Photo) it.next();
            C24750yX.A0F(photo);
            MediaResource mediaResourceA00 = c150016yf.A00(fbUserSession, photo, zA0Q);
            boolean z2 = photo.A0K;
            if (z2 || photo.A0E != null) {
                mediaResourceA00 = c148406vx.A02(mediaResourceA00, z2);
            }
            Uri uriA04 = mediaResourceA00.A0G;
            if (uriA04 == null) {
                try {
                    uriA04 = C0C4.A04(photo.A0G);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            try {
                C24750yX.A0G(uriA04, 0);
                arrayListA0t8.add(GM2.A02(uriA04, c37781kC));
                path = uriA04.getPath();
            } catch (IllegalStateException unused2) {
                een.A00(context, 2132023194);
            }
            if (path == null || !AnonymousClass001.A1V(path)) {
                een.A00(context, 2132023194);
            } else if (!z2) {
                int i = C24750yX.areEqual(photo.A0F, EnumC118355hZ.A02.value) ? 3 : 2;
                AnonymousClass001.A1J(arrayListA0t, i);
                String str5 = mediaResourceA00.A0y;
                if (str5 == null) {
                    str5 = photo.A0F;
                    C24750yX.A0C(str5);
                }
                if (AbstractC18130li.A0V(str5, "jpg", false) || str5 == null) {
                    str5 = "image/jpeg";
                }
                arrayListA0t3.add(str5);
                int i2 = mediaResourceA00.A00;
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 <= 0 || numValueOf == null) {
                    i2 = photo.A01;
                }
                AnonymousClass001.A1J(arrayListA0t4, i2);
                int i3 = mediaResourceA00.A04;
                Integer numValueOf2 = Integer.valueOf(i3);
                if (i3 <= 0 || numValueOf2 == null) {
                    i3 = photo.A02;
                }
                AnonymousClass001.A1J(arrayListA0t5, i3);
                String path2 = uriA04.getPath();
                if (path2 == null) {
                    path2 = "";
                }
                arrayListA0t2.add(path2);
                String str6 = mediaResourceA00.A0s;
                if (str6 == null) {
                    str6 = "";
                }
                arrayListA0t6.add(str6);
                arrayListA0t7.add(Long.valueOf(mediaResourceA00.A07));
                Uri uriA042 = mediaResourceA00.A0F;
                if (uriA042 == null || uriA042.equals(Uri.EMPTY)) {
                    String str7 = photo.A0H;
                    if (str7 == null || str7.length() == 0) {
                        uriA042 = uriA04;
                    } else {
                        try {
                            uriA042 = C0C4.A04(str7);
                        } catch (SecurityException | UnsupportedOperationException unused3) {
                        }
                        if (uriA042 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        i3 = photo.A04;
                        i2 = photo.A03;
                    }
                }
                AnonymousClass001.A1J(arrayListA0t10, i3);
                AnonymousClass001.A1J(arrayListA0t11, i2);
                C24750yX.A0G(uriA042, 0);
                String strA01 = GM2.A01(uriA042, c37781kC);
                if (strA01 != null) {
                    arrayListA0t9.add(strA01);
                }
                MediaResource mediaResource = photo.A06;
                int i4 = 0;
                int i5 = mediaResource != null ? (int) mediaResource.A08 : 0;
                if (z2 || C24750yX.areEqual(photo.A0F, EnumC118355hZ.A02.value)) {
                    i4 = i5;
                    if (i5 == 0) {
                        i4 = 1;
                    }
                }
                AnonymousClass001.A1J(arrayListA0t12, i4);
                AnonymousClass001.A1J(arrayListA0t13, 0);
            }
        }
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 14);
        C143026mR c143026mR = (C143026mR) c5wz.B09(C1296468p.A00);
        Integer num = c143026mR != null ? c143026mR.A00 : null;
        Integer numValueOf3 = null;
        if (num != null) {
            int iIntValue = num.intValue();
            int i6 = 1;
            if (iIntValue == zA0Q) {
                i6 = 0;
            } else if (iIntValue != 2) {
                if (iIntValue == 3) {
                    numValueOf3 = 2;
                }
            }
            numValueOf3 = Integer.valueOf(i6);
        }
        int iHashCode = String.valueOf(jA00).hashCode();
        InterfaceC36410HRk interfaceC36410HRk = this.A05;
        if (interfaceC36410HRk != null) {
            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iHashCode);
        }
        if (num == C0RG.A01) {
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36323023754776305L)) {
                int size = arrayListA0t8.size();
                arrayListA0t9 = AnonymousClass001.A0u(size);
                for (int i7 = 0; i7 < size; i7++) {
                    arrayListA0t9.add(null);
                }
            }
        }
        C37781kC c37781kC2 = (C37781kC) c0m4.get();
        long jA0x = threadKey.A0x();
        List listA07 = C24750yX.A07(null);
        List listA072 = C24750yX.A07(null);
        List listA073 = C24750yX.A07(null);
        List listA074 = C24750yX.A07(null);
        String strA012 = C6EQ.A01(interfaceC164647mX);
        c37781kC2.A0G(null, new C35632Gwh(iHashCode, 3, this), strA012 != null ? C18O.A0c(strA012) : null, Long.valueOf(jA00), numValueOf3, str3, str, str2, arrayListA0t, arrayListA0t3, arrayListA0t4, arrayListA0t5, arrayListA0t3, arrayListA0t11, arrayListA0t10, arrayListA0t6, arrayListA0t7, arrayListA0t12, listA07, arrayListA0t13, listA072, arrayListA0t9, arrayListA0t8, c17700kr, c17700kr, c17700kr, c17700kr, c17700kr, listA073, listA074, jA0x, false);
    }
}
