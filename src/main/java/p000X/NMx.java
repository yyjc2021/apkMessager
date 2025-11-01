package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.facebook.smartcapture.logging.CommonLoggingFields;
import com.facebook.smartcapture.logging.SmartCaptureLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NMx {
    public static boolean A00;
    public static final NMx A01 = new NMx();

    public NMx(int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x034f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x016b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws IOException {
        Context context;
        C273418w c273418w;
        Iterator it;
        String strA0t;
        int iHashCode;
        O0A o0a;
        String str;
        Object next;
        File fileA08;
        String path;
        String path2;
        NMx nMx = A01;
        C118825ig c118825ig = c36624HaZ.A03;
        Context context2 = c118825ig != null ? c118825ig.A00 : null;
        C24750yX.A0K(context2, AbstractC36434HSp.A00(6));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = c44871L9k.A00;
        Object obj = list.get(1);
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        Iterator it2 = AbstractC12100Xa.A0m(((Map) obj).values()).iterator();
        while (it2.hasNext()) {
            Uri uriA0F = AbstractC93734aB.A0F(AnonymousClass001.A0h(it2));
            C44899LBa c44899LBa = C44899LBa.A01;
            Uri uriA01 = AbstractC44900LBb.A01(uriA0F, true);
            if (uriA01.getScheme() == null) {
                uriA01 = Uri.fromFile(AnonymousClass001.A0G(uriA01.getPath()));
            }
            ContentResolver contentResolver = context2.getContentResolver();
            String type = C24750yX.areEqual(uriA01.getScheme(), "content") ? contentResolver.getType(uriA01) : AbstractC44811L6q.A0h(MimeTypeMap.getFileExtensionFromUrl(uriA01.toString()));
            if (!C24750yX.areEqual(uriA01.getScheme(), "file") || (path2 = uriA01.getPath()) == null || !path2.startsWith(AbstractC44811L6q.A0e(context2.getCacheDir()))) {
                String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                if (extensionFromMimeType != null) {
                    if (C24750yX.areEqual(uriA01.getScheme(), "file") && (path = uriA01.getPath()) != null) {
                        String path3 = context2.getFilesDir().getPath();
                        C24750yX.A0C(path3);
                        if (path.startsWith(path3)) {
                            fileA08 = AnonymousClass001.A0G(uriA01.getPath());
                        }
                        if (!fileA08.exists()) {
                            C0MD c0md = new C0MD();
                            String path4 = fileA08.getPath();
                            C24750yX.A0C(path4);
                            c0md.A0H(path4);
                            c0md.A0C(context2, "image/bmp", "image/gif", "image/heic", "image/png", "image/tiff", "image/webp", "image/jpeg", "video/mp4", "application/pdf", C18M.A00(159));
                            try {
                                c0md.A0A();
                                arrayListA0t.add(fileA08);
                            } catch (SecurityException e) {
                                Log.e("SecureFileBuilder", "Unable to build SecureFile", e);
                                InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 4);
                                Object objA0e = AbstractC44810L6p.A0e(c44871L9k, 0);
                                C24750yX.A0F(objA0e);
                                AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA00, objA0e, 0);
                                return null;
                            }
                        }
                    }
                    fileA08 = AbstractC44814L6t.A0F().A08(C0RG.A00, AbstractC10760Rg.A0W("scp_temp_", System.nanoTime()), extensionFromMimeType);
                    if (fileA08 != null) {
                        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriA01);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA08);
                                try {
                                    AbstractC267816n.A00(inputStreamOpenInputStream, fileOutputStreamA0b);
                                    fileOutputStreamA0b.close();
                                    inputStreamOpenInputStream.close();
                                } finally {
                                }
                            } finally {
                            }
                        }
                        if (!fileA08.exists()) {
                        }
                    }
                }
            }
            InterfaceC44543KyP interfaceC44543KyPA002 = LDQ.A00(c44871L9k, 4);
            Object objA0e2 = AbstractC44810L6p.A0e(c44871L9k, 0);
            C24750yX.A0F(objA0e2);
            AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA002, objA0e2, 0);
            return null;
        }
        if (c118825ig == null || (context = c118825ig.A00) == null) {
            return null;
        }
        Object objA05 = AbstractC272018e.A05(132493);
        C24750yX.A0K(objA05, "null cannot be cast to non-null type com.facebook.smartcapture.experimentation.UploaderExperimentConfig");
        C118825ig c118825ig2 = (C118825ig) list.get(0);
        Object obj2 = list.get(1);
        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        Map map = (Map) obj2;
        LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA12);
            Object key = entryA0z.getKey();
            C44899LBa c44899LBa2 = C44899LBa.A01;
            AbstractC93734aB.A1S(AbstractC44900LBb.A01(AbstractC93734aB.A0F(AnonymousClass001.A0i(entryA0z)), true), key, linkedHashMapA10);
        }
        Object obj3 = list.get(2);
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        Map map2 = (Map) obj3;
        InterfaceC44543KyP interfaceC44543KyPA003 = LDQ.A00(c44871L9k, 3);
        InterfaceC44543KyP interfaceC44543KyPA004 = LDQ.A00(c44871L9k, 4);
        String strA0i = AbstractC44811L6q.A0i(list, 5);
        HTZ htz = (HTZ) c44871L9k.A02(6);
        C24750yX.A0F(htz);
        C24750yX.A0G(htz, 0);
        String strA0G = htz.A0G();
        if (strA0G == null) {
            strA0G = "graph_api";
        }
        String strA0E = htz.A0E();
        long j = htz.getLong(38, 0L);
        Long lValueOf = Long.valueOf(j);
        Long l = null;
        if (j != 0) {
            l = lValueOf;
        }
        Context context3 = c118825ig2.A00;
        C24750yX.A0C(context3);
        SmartCaptureLogger smartCaptureLogger = (SmartCaptureLogger) AbstractC272018e.A07(context3, 132490);
        C49186Nit c49186Nit = (C49186Nit) AbstractC272018e.A07(context, 132422);
        boolean zEquals = strA0G.equals("graph_api");
        if (zEquals) {
            c273418w = c49186Nit.A01;
        } else {
            if (!strA0G.equals("upload_service")) {
                throw AnonymousClass001.A0P("Unknown uploader");
            }
            c273418w = c49186Nit.A02;
        }
        OT4 ot4 = (OT4) C273418w.A0D(c273418w);
        if (zEquals && ((strA0E == null || AbstractC18130li.A0Q(strA0E)) && l == null)) {
            AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA004, c118825ig2, 0);
            return null;
        }
        Set setKeySet = map2.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
            it = arrayListA0t.iterator();
            int i = 0;
            while (it.hasNext()) {
            }
            if (strA0i != null) {
                Parcelable.Creator creator = CommonLoggingFields.CREATOR;
                Pf7 pf7 = Pf7.A03;
                strA0t = AbstractC93754aD.A0t(AnonymousClass001.A0i((Map.Entry) AbstractC12100Xa.A0N(map2.entrySet())));
                iHashCode = strA0t.hashCode();
                if (iHashCode == -695293861) {
                }
                if (strA0t.equals(str)) {
                }
                smartCaptureLogger.setCommonFields(new CommonLoggingFields(pf7, str, strA0i, String.valueOf(l), null, String.valueOf(l)));
                synchronized (nMx) {
                }
            }
        } else {
            Iterator it3 = setKeySet.iterator();
            while (it3.hasNext()) {
                if (!linkedHashMapA10.keySet().contains(it3.next())) {
                    break;
                }
            }
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
            it = arrayListA0t.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next2 = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                Object objA0R = AbstractC12100Xa.A0R(linkedHashMapA10.values(), i2);
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (true) {
                    if (!itA10.hasNext()) {
                        next = null;
                        break;
                    }
                    next = itA10.next();
                    if (C24750yX.areEqual(((Map.Entry) next).getValue(), objA0R)) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                Object key2 = entry != null ? entry.getKey() : null;
                C24750yX.A0F(key2);
                Object obj4 = map2.get(key2);
                C24750yX.A0F(obj4);
                arrayListA1S2.add(new C0MK(key2, next2, obj4));
                i2 = i3;
            }
            if (strA0i != null && !AbstractC18130li.A0Q(strA0i)) {
                Parcelable.Creator creator2 = CommonLoggingFields.CREATOR;
                Pf7 pf72 = Pf7.A03;
                strA0t = AbstractC93754aD.A0t(AnonymousClass001.A0i((Map.Entry) AbstractC12100Xa.A0N(map2.entrySet())));
                iHashCode = strA0t.hashCode();
                if (iHashCode == -695293861) {
                    if (iHashCode == -289783115) {
                        String str2 = strA0t.equals("SELFIE_MINI_PHOTO_NATIVE") ? "v1_selfie" : "v2_id";
                        smartCaptureLogger.setCommonFields(new CommonLoggingFields(pf72, str2, strA0i, String.valueOf(l), null, String.valueOf(l)));
                        synchronized (nMx) {
                            A00 = false;
                        }
                        HashMap mapA0w = AnonymousClass001.A0w();
                        L72 l72 = new L72(objA05, 22);
                        L9C l9c = new L9C(context, 34);
                        Collection collectionValues = linkedHashMapA10.values();
                        C24750yX.A0G(collectionValues, 3);
                        if (AnonymousClass001.A1U(l72.invoke())) {
                            Collection collection = (Collection) l9c.invoke(collectionValues);
                            C24750yX.A0G(collection, 1);
                            O09 o09 = new O09();
                            o09.A01 = collection;
                            o09.A00 = smartCaptureLogger;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            o0a = o09;
                        } else {
                            o0a = new O0A();
                        }
                        O0A o0a2 = o0a;
                        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(46);
                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA1S2));
                        Iterator it4 = arrayListA1S2.iterator();
                        while (it4.hasNext()) {
                            C0MK c0mk = (C0MK) it4.next();
                            linkedHashMapA0s.put(c0mk.first, Long.valueOf(((File) c0mk.second).length()));
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        C23950we c23950we = new C23950we();
                        c23950we.element = -1.0f;
                        Iterator it5 = arrayListA1S2.iterator();
                        while (it5.hasNext()) {
                            C0MK c0mk2 = (C0MK) it5.next();
                            String str3 = (String) c0mk2.first;
                            File file = (File) c0mk2.second;
                            String str4 = (String) c0mk2.third;
                            int size = arrayListA0t.size();
                            C24750yX.A0G(nMx, 1);
                            C24750yX.A0G(str3, 3);
                            MZ6 mz6 = new MZ6();
                            mz6.A01 = nMx;
                            mz6.A05 = c36624HaZ;
                            mz6.A08 = str3;
                            mz6.A07 = interfaceC44543KyPA003;
                            mz6.A06 = interfaceC44543KyPA004;
                            mz6.A0A = mapA0w;
                            mz6.A00 = size;
                            mz6.A04 = c118825ig2;
                            mz6.A02 = smartCaptureLogger;
                            mz6.A09 = strA0G;
                            mz6.A03 = o0a2;
                            mz6.A0B = linkedHashMapA102;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            BSX bsx = new BSX(mz6, interfaceC44543KyPAnO == null ? null : new C27321Csb(c36624HaZ, interfaceC44543KyPAnO, str3, linkedHashMapA102, linkedHashMapA0s, c23950we), l, AbstractC44811L6q.A0e(file), str4, strA0i, strA0E);
                            smartCaptureLogger.logEvent("upload_started", C05A.A07(AbstractC93754aD.A1b("upload_infra", strA0G)));
                            ot4.DJj(bsx);
                        }
                        return null;
                    }
                    str = iHashCode == 1785912818 ? "SELFIE_VIDEO_NATIVE" : "SELFIE_PHOTO_NATIVE";
                    smartCaptureLogger.setCommonFields(new CommonLoggingFields(pf72, str2, strA0i, String.valueOf(l), null, String.valueOf(l)));
                    synchronized (nMx) {
                    }
                }
                if (strA0t.equals(str)) {
                }
                smartCaptureLogger.setCommonFields(new CommonLoggingFields(pf72, str2, strA0i, String.valueOf(l), null, String.valueOf(l)));
                synchronized (nMx) {
                }
            }
        }
        AbstractC44812L6r.A1S(c36624HaZ, AbstractC44810L6p.A0Y(), interfaceC44543KyPA004, c118825ig2, 0);
        return null;
    }

    public NMx() {
    }
}
