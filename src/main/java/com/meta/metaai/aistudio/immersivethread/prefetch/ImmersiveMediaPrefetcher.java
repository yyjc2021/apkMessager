package com.meta.metaai.aistudio.immersivethread.prefetch;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AbstractC28831Gk;
import p000X.AbstractC36439HSu;
import p000X.AbstractC42501to;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C09370Kj;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0MD;
import p000X.C0P9;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C28997Dkn;
import p000X.C36497HVq;
import p000X.C40139J2d;
import p000X.C43334Kdb;
import p000X.C8RU;
import p000X.EnumC39746IuF;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ImmersiveMediaPrefetcher {
    public static final ImmersiveMediaPrefetcher A00 = new ImmersiveMediaPrefetcher();

    public static final C09370Kj A00(Context context, EnumC39746IuF enumC39746IuF, String str) {
        int i;
        int iOrdinal = enumC39746IuF.ordinal();
        if (iOrdinal == 0) {
            i = 186380969;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            i = 1416750885;
        }
        File fileAZT = AbstractC28831Gk.A00(context).AZT(null, i);
        if (!fileAZT.exists()) {
            fileAZT.mkdirs();
        }
        String strValueOf = String.valueOf(AbstractC93734aB.A0H(str).getLastPathSegment());
        if (AbstractC18130li.A0Q(strValueOf)) {
            return null;
        }
        if (AbstractC18130li.A0G(strValueOf, "").length() == 0) {
            strValueOf = AbstractC10760Rg.A0b(strValueOf, "mp4", '.');
        }
        C0MD c0md = new C0MD();
        C0MD.A07(C0P9.A02.A00(context), c0md, fileAZT, strValueOf);
        return c0md.A0A();
    }

    public static final C40139J2d A01(Context context, EnumC39746IuF enumC39746IuF, String str) {
        C09370Kj c09370KjA00 = A00(context, enumC39746IuF, str);
        if (c09370KjA00 == null || !c09370KjA00.exists()) {
            return null;
        }
        try {
            C40139J2d c40139J2d = new C40139J2d();
            c40139J2d.A00 = new FileInputStream(c09370KjA00);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40139J2d;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00bb A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Context context, EnumC39746IuF enumC39746IuF, ImmersiveMediaPrefetcher immersiveMediaPrefetcher, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        Object obj;
        Object obj2;
        InputStream inputStream;
        if (C28997Dkn.A00(25, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(immersiveMediaPrefetcher, interfaceC09350Kg, 25);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        try {
        } catch (Exception e) {
            C18960nH.A0H("ImmersiveMediaPrefetcher", "Failed to downloadMediaToCache", e);
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            C09370Kj c09370KjA00 = A00(context, enumC39746IuF, str);
            if (c09370KjA00 == null) {
                return C0Es.A00;
            }
            if (c09370KjA00.exists()) {
                long length = c09370KjA00.length();
                obj = c09370KjA00;
                if (length > 0) {
                    long jLastModified = c09370KjA00.lastModified();
                    obj = c09370KjA00;
                    if (System.currentTimeMillis() - jLastModified < 3600000) {
                        return C0Es.A00;
                    }
                }
            } else {
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C8RU c8ru = C8RU.A01;
                C43334Kdb c43334Kdb = new C43334Kdb(c09370KjA00, null, 14);
                AbstractC36439HSu.A1V(str, c09370KjA00, c28997Dkn, 1);
                obj = c09370KjA00;
                if (AbstractC42681u7.A00(c28997Dkn, c8ru, c43334Kdb) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                Object obj3 = c28997Dkn.A01;
                C0AX.A01(objA00);
                obj2 = obj3;
                inputStream = (InputStream) objA00;
                C24750yX.A0F(inputStream);
                c28997Dkn.A01 = objA00;
                c28997Dkn.A00 = 3;
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                if (AbstractC42681u7.A00(c28997Dkn, C8RU.A01, new C36497HVq(obj2, inputStream, (InterfaceC09350Kg) null, 31)) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            Object obj4 = c28997Dkn.A02;
            str = (String) c28997Dkn.A01;
            C0AX.A01(objA00);
            obj = obj4;
        }
        AbstractC63382tr abstractC63382tr3 = AbstractC42501to.A00;
        C8RU c8ru2 = C8RU.A01;
        ImmersiveMediaPrefetcher$downloadMediaToCache$3 immersiveMediaPrefetcher$downloadMediaToCache$3 = new ImmersiveMediaPrefetcher$downloadMediaToCache$3(str, null);
        AbstractC36439HSu.A1V(obj, null, c28997Dkn, 2);
        objA00 = AbstractC42681u7.A00(c28997Dkn, c8ru2, immersiveMediaPrefetcher$downloadMediaToCache$3);
        obj2 = obj;
        if (objA00 == c0ay) {
            return c0ay;
        }
        inputStream = (InputStream) objA00;
        C24750yX.A0F(inputStream);
        c28997Dkn.A01 = objA00;
        c28997Dkn.A00 = 3;
        AbstractC63382tr abstractC63382tr22 = AbstractC42501to.A00;
        if (AbstractC42681u7.A00(c28997Dkn, C8RU.A01, new C36497HVq(obj2, inputStream, (InterfaceC09350Kg) null, 31)) == c0ay) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(Context context, EnumC39746IuF enumC39746IuF, ImmersiveMediaPrefetcher immersiveMediaPrefetcher, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        Iterator it;
        if (C22712AqD.A02(35, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(immersiveMediaPrefetcher, interfaceC09350Kg, 35);
            }
        }
        Object obj = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            it = list.iterator();
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            it = (Iterator) c22712AqD.A03;
            enumC39746IuF = (EnumC39746IuF) c22712AqD.A02;
            context = (Context) c22712AqD.A01;
            C0AX.A01(obj);
        }
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            ImmersiveMediaPrefetcher immersiveMediaPrefetcher2 = A00;
            C22712AqD.A00(context, enumC39746IuF, it, c22712AqD, 1);
            if (A02(context, enumC39746IuF, immersiveMediaPrefetcher2, strA0h, c22712AqD) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}
