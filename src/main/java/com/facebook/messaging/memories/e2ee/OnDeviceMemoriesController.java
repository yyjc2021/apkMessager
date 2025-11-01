package com.facebook.messaging.memories.e2ee;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.mantle.messenger.voltronmanager.MantleVoltronManager;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC061004r;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11090Sv;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC62092re;
import p000X.AbstractC90794Lp;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C03S;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C119675ka;
import p000X.C123945sU;
import p000X.C123965sZ;
import p000X.C183888l0;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22378Ake;
import p000X.C22380Akg;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C29004Dku;
import p000X.C40691qE;
import p000X.C42811uK;
import p000X.C48c;
import p000X.C4D0;
import p000X.C5L7;
import p000X.C6FA;
import p000X.D8K;
import p000X.DTJ;
import p000X.EnumC123975sa;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class OnDeviceMemoriesController {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C6FA A07;
    public AtomicBoolean A08;
    public C0K4 A09;
    public MessengerMantle A0A;

    @NeverInline
    public static final Object A00(FbUserSession fbUserSession, OnDeviceMemoriesController onDeviceMemoriesController, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22378Ake(c42811uKA0u, fbUserSession, onDeviceMemoriesController, (InterfaceC09350Kg) null, 20), (C4D0) onDeviceMemoriesController.A09.getValue(), 2);
        return c42811uKA0u.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01de A[Catch: Exception -> 0x02e5, TryCatch #2 {Exception -> 0x02e5, blocks: (B:217:0x01d7, B:218:0x01da, B:220:0x01de, B:222:0x01e1, B:224:0x01eb, B:226:0x01ef, B:228:0x01f5, B:229:0x01f9, B:230:0x01fd, B:232:0x0207, B:234:0x020b, B:236:0x0211, B:238:0x0215, B:239:0x021d, B:241:0x0223, B:243:0x022d, B:248:0x023b, B:250:0x0245, B:252:0x0249, B:254:0x024f, B:256:0x0253, B:257:0x025b, B:259:0x0261, B:261:0x026b, B:262:0x026f, B:266:0x027a, B:269:0x0288, B:270:0x0290, B:272:0x0296, B:273:0x02a6, B:275:0x02ac, B:277:0x02b2, B:278:0x02e2, B:244:0x0231, B:210:0x0179, B:212:0x01b3, B:213:0x01bc, B:214:0x01bd), top: B:288:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01e1 A[Catch: Exception -> 0x02e5, TryCatch #2 {Exception -> 0x02e5, blocks: (B:217:0x01d7, B:218:0x01da, B:220:0x01de, B:222:0x01e1, B:224:0x01eb, B:226:0x01ef, B:228:0x01f5, B:229:0x01f9, B:230:0x01fd, B:232:0x0207, B:234:0x020b, B:236:0x0211, B:238:0x0215, B:239:0x021d, B:241:0x0223, B:243:0x022d, B:248:0x023b, B:250:0x0245, B:252:0x0249, B:254:0x024f, B:256:0x0253, B:257:0x025b, B:259:0x0261, B:261:0x026b, B:262:0x026f, B:266:0x027a, B:269:0x0288, B:270:0x0290, B:272:0x0296, B:273:0x02a6, B:275:0x02ac, B:277:0x02b2, B:278:0x02e2, B:244:0x0231, B:210:0x0179, B:212:0x01b3, B:213:0x01bc, B:214:0x01bd), top: B:288:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0245 A[Catch: Exception -> 0x02e5, TryCatch #2 {Exception -> 0x02e5, blocks: (B:217:0x01d7, B:218:0x01da, B:220:0x01de, B:222:0x01e1, B:224:0x01eb, B:226:0x01ef, B:228:0x01f5, B:229:0x01f9, B:230:0x01fd, B:232:0x0207, B:234:0x020b, B:236:0x0211, B:238:0x0215, B:239:0x021d, B:241:0x0223, B:243:0x022d, B:248:0x023b, B:250:0x0245, B:252:0x0249, B:254:0x024f, B:256:0x0253, B:257:0x025b, B:259:0x0261, B:261:0x026b, B:262:0x026f, B:266:0x027a, B:269:0x0288, B:270:0x0290, B:272:0x0296, B:273:0x02a6, B:275:0x02ac, B:277:0x02b2, B:278:0x02e2, B:244:0x0231, B:210:0x0179, B:212:0x01b3, B:213:0x01bc, B:214:0x01bd), top: B:288:0x0025 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(OnDeviceMemoriesController onDeviceMemoriesController, MediaResource mediaResource, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        String path;
        Object objA0u;
        ArrayList arrayListA1R;
        Bitmap bitmapCreateBitmap;
        ImmutableMap immutableMap;
        Boolean boolValueOf;
        ArrayList arrayListA0t;
        MantleDataValue mantleDataValue;
        OnDeviceMemoriesController onDeviceMemoriesController2 = onDeviceMemoriesController;
        MediaResource mediaResource2 = mediaResource;
        if (C22712AqD.A02(16, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(onDeviceMemoriesController2, interfaceC09350Kg, 16);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        ArrayList arrayListA0t2 = null;
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            c22712AqD.A01 = onDeviceMemoriesController2;
            c22712AqD.A02 = mediaResource2;
            c22712AqD.A00 = 1;
            if (A03(onDeviceMemoriesController2, c22712AqD) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                path = (String) c22712AqD.A03;
                mediaResource2 = (MediaResource) c22712AqD.A02;
                onDeviceMemoriesController2 = (OnDeviceMemoriesController) c22712AqD.A01;
                C0AX.A01(objA00);
                immutableMap = (ImmutableMap) objA00;
                if (immutableMap != null) {
                    return C0Es.A00;
                }
                MantleDataValue mantleDataValue2 = (MantleDataValue) immutableMap.get("should-store");
                if (mantleDataValue2 != null) {
                    Object obj = mantleDataValue2.value;
                    boolValueOf = Boolean.valueOf((obj == null || mantleDataValue2.type != EnumC123975sa.A02) ? false : AnonymousClass001.A1U(obj));
                } else {
                    boolValueOf = null;
                }
                MantleDataValue mantleDataValue3 = (MantleDataValue) immutableMap.get("concept-id");
                if (mantleDataValue3 != null) {
                    Object objM410of = mantleDataValue3.value;
                    if (objM410of == null || mantleDataValue3.type != EnumC123975sa.A08) {
                        objM410of = ImmutableList.m410of();
                    }
                    List list = (List) objM410of;
                    if (list != null) {
                        arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String strValueOf = String.valueOf(it.next());
                            if (strValueOf != null) {
                                arrayListA0t.add(strValueOf);
                            }
                        }
                    }
                    mantleDataValue = (MantleDataValue) immutableMap.get("concept-score");
                    if (mantleDataValue != null) {
                    }
                    if (boolValueOf != null) {
                    }
                    return C0Es.A00;
                }
                arrayListA0t = null;
                mantleDataValue = (MantleDataValue) immutableMap.get("concept-score");
                if (mantleDataValue != null) {
                    Object objM410of2 = mantleDataValue.value;
                    if (objM410of2 == null || mantleDataValue.type != EnumC123975sa.A07) {
                        objM410of2 = ImmutableList.m410of();
                    }
                    List list2 = (List) objM410of2;
                    if (list2 != null) {
                        arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            String strValueOf2 = String.valueOf(it2.next());
                            if (strValueOf2 != null) {
                                arrayListA0t2.add(strValueOf2);
                            }
                        }
                    }
                }
                if (boolValueOf != null || arrayListA0t == null || arrayListA0t2 == null) {
                    return C0Es.A00;
                }
                int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayListA0t, 10));
                if (iA00 < 16) {
                    iA00 = 16;
                }
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
                Iterator it3 = arrayListA0t.iterator();
                while (it3.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it3);
                    linkedHashMapA0s.put(strA0h, arrayListA0t2.get(arrayListA0t.indexOf(strA0h)));
                }
                if (boolValueOf.booleanValue() && !linkedHashMapA0s.isEmpty()) {
                    C119675ka c119675ka = (C119675ka) AbstractC29061Hl.A06(onDeviceMemoriesController2.A00, 82000);
                    Integer numA0k = AbstractC22352AkD.A0k(mediaResource2.A00);
                    Integer numA0k2 = AbstractC22352AkD.A0k(mediaResource2.A04);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c119675ka.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DTJ(numA0k, numA0k2, c119675ka, linkedHashMapA0s, mailboxFutureImplA04, path, 1), false);
                }
                return C0Es.A00;
            }
            mediaResource2 = (MediaResource) c22712AqD.A02;
            onDeviceMemoriesController2 = (OnDeviceMemoriesController) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        if (onDeviceMemoriesController2.A0A != null) {
            Uri uri = mediaResource2.A0G;
            path = uri.getPath();
            try {
                objA0u = ((C183888l0) C273418w.A0D(onDeviceMemoriesController2.A04)).A04(uri);
            } catch (Throwable th) {
                objA0u = AbstractC22352AkD.A0u(th);
            }
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            byte[] bArr = (byte[]) objA0u;
            if (bArr != null) {
                try {
                    bitmapCreateBitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                } catch (Exception unused) {
                    bitmapCreateBitmap = null;
                }
                Bitmap bitmap = bitmapCreateBitmap;
                if (bitmapCreateBitmap == null) {
                    arrayListA1R = null;
                } else {
                    if (bitmapCreateBitmap.getWidth() != bitmapCreateBitmap.getHeight()) {
                        int height = bitmapCreateBitmap.getWidth() > bitmapCreateBitmap.getHeight() ? bitmapCreateBitmap.getHeight() : bitmapCreateBitmap.getWidth();
                        int width = (bitmapCreateBitmap.getWidth() - height) / 2;
                        int height2 = (bitmapCreateBitmap.getHeight() - height) / 2;
                        AbstractC11090Sv.A00(bitmapCreateBitmap);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, width, height2, height, height);
                        C24750yX.A0C(bitmapCreateBitmap);
                        bitmap.recycle();
                    }
                    Bitmap bitmap2 = bitmapCreateBitmap;
                    if (bitmapCreateBitmap.getWidth() != 224 || bitmapCreateBitmap.getHeight() != 224) {
                        Matrix matrix = new Matrix();
                        matrix.postScale(224.0f / bitmapCreateBitmap.getWidth(), 224.0f / bitmapCreateBitmap.getHeight());
                        int width2 = bitmapCreateBitmap.getWidth();
                        int height3 = bitmapCreateBitmap.getHeight();
                        AbstractC11090Sv.A00(bitmapCreateBitmap);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width2, height3, matrix, false);
                        C24750yX.A0C(bitmapCreateBitmap);
                        bitmap2.recycle();
                    }
                    int height4 = bitmapCreateBitmap.getHeight() * bitmapCreateBitmap.getWidth();
                    int[] iArr = new int[height4];
                    bitmapCreateBitmap.getPixels(iArr, 0, bitmapCreateBitmap.getWidth(), 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                    int i3 = height4 * 2;
                    int[] iArr2 = new int[height4 * 3];
                    for (int i4 = 0; i4 < height4; i4++) {
                        int i5 = iArr[i4];
                        iArr2[i4] = i5 & 255;
                        iArr2[height4 + i4] = (i5 >> 8) & 255;
                        iArr2[i3 + i4] = (i5 >> 16) & 255;
                    }
                    bitmapCreateBitmap.recycle();
                    List listA0B = AbstractC061004r.A0B(iArr2);
                    arrayListA1R = AnonymousClass177.A1R(listA0B);
                    Iterator it4 = listA0B.iterator();
                    while (it4.hasNext()) {
                        C18N.A1R(arrayListA1R, C18P.A08(it4));
                    }
                }
            } else {
                arrayListA1R = null;
            }
            if (path != null && arrayListA1R != null) {
                C123965sZ c123965sZ = MantleDataValue.Companion;
                LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("image", new MantleDataValue(EnumC123975sa.A08, arrayListA1R)));
                C273418w.A0G(onDeviceMemoriesController2.A05);
                String strA0k = AbstractC10760Rg.A0k(C18O.A0k(C1CO.A0B(onDeviceMemoriesController2.A00, 0), 36886935780787909L), "@", C18O.A0e());
                MessengerMantle messengerMantle = onDeviceMemoriesController2.A0A;
                if (messengerMantle == null) {
                    C24750yX.A0O("messengerMantle");
                    throw C0RU.createAndThrow();
                }
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapA07);
                C24750yX.A0C(immutableMapCopyOf);
                ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(strA0k, "{\"nodes\":{\"1\":{\"nodeType\":119,\"parents\":[2,3],\"staticParams\":{\"11\":{\"boolean_val\":true},\"53\":{\"float_val\":0.436596},\"54\":{\"float_val\":0.651544},\"58\":{\"float_val\":0.4}}},\"2\":{\"nodeType\":102,\"parents\":[],\"staticParams\":{\"1\":{\"str_val\":\"scenex_int8_et\"},\"2\":{\"str_val\":\"SceneX\"},\"3\":{\"int_val\":7},\"26\":{\"int_val\":0},\"34\":{\"int_val\":2}}},\"3\":{\"nodeType\":102,\"parents\":[],\"staticParams\":{\"1\":{\"str_val\":\"memories_gating_weight_and_thresholds\"},\"2\":{\"str_val\":\"MessengerMemoriesGatingModel\"},\"3\":{\"int_val\":2},\"26\":{\"int_val\":0},\"34\":{\"int_val\":7}}}}}", immutableMapCopyOf);
                C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
                C22712AqD.A00(onDeviceMemoriesController2, mediaResource2, path, c22712AqD, 2);
                objA00 = C5L7.A00(listenableFutureRunMantleWithConfigStr, c22712AqD);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                immutableMap = (ImmutableMap) objA00;
                if (immutableMap != null) {
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00a2 A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:88:0x009b, B:89:0x009e, B:91:0x00a2, B:93:0x00aa, B:95:0x00b4, B:97:0x00b8, B:99:0x00be, B:100:0x00c0, B:103:0x00cb, B:105:0x00d1, B:106:0x00ef, B:81:0x0077, B:83:0x007b, B:84:0x0084, B:85:0x0085), top: B:111:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00aa A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:88:0x009b, B:89:0x009e, B:91:0x00a2, B:93:0x00aa, B:95:0x00b4, B:97:0x00b8, B:99:0x00be, B:100:0x00c0, B:103:0x00cb, B:105:0x00d1, B:106:0x00ef, B:81:0x0077, B:83:0x007b, B:84:0x0084, B:85:0x0085), top: B:111:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(OnDeviceMemoriesController onDeviceMemoriesController, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        ImmutableMap immutableMap;
        if (C29004Dku.A02(2, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(onDeviceMemoriesController, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        String str = null;
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            onDeviceMemoriesController.A08.set(true);
            c29004DkuA00.A01 = onDeviceMemoriesController;
            c29004DkuA00.A00 = 1;
            if (A03(onDeviceMemoriesController, c29004DkuA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                onDeviceMemoriesController = (OnDeviceMemoriesController) c29004DkuA00.A01;
                C0AX.A01(objA00);
                immutableMap = (ImmutableMap) objA00;
                if (immutableMap != null) {
                    onDeviceMemoriesController.A08.set(false);
                    return C0Es.A00;
                }
                MantleDataValue mantleDataValue = (MantleDataValue) immutableMap.get("model_path");
                if (mantleDataValue != null) {
                    Object obj = mantleDataValue.value;
                    str = (obj == null || mantleDataValue.type != EnumC123975sa.A0A) ? "" : (String) obj;
                }
                onDeviceMemoriesController.A08.set(false);
                if (str == null || str.length() == 0) {
                    return C0Es.A00;
                }
                D8K d8k = (D8K) C273418w.A0D(onDeviceMemoriesController.A06);
                C28061Ce c28061Ce = D8K.A06;
                C48c c48cEdit = C273418w.A0B(d8k.A00).edit();
                c48cEdit.CkF(D8K.A01, str);
                c48cEdit.commit();
                return C0Es.A00;
            }
            onDeviceMemoriesController = (OnDeviceMemoriesController) c29004DkuA00.A01;
            C0AX.A01(objA00);
        }
        if (onDeviceMemoriesController.A0A == null) {
            onDeviceMemoriesController.A08.set(false);
            return C0Es.A00;
        }
        C273418w.A0G(onDeviceMemoriesController.A05);
        String strA0k = AbstractC10760Rg.A0k(C18O.A0k(C1CO.A0B(onDeviceMemoriesController.A00, 0), 36886935780001476L), "@", C18O.A0e());
        MessengerMantle messengerMantle = onDeviceMemoriesController.A0A;
        if (messengerMantle == null) {
            C24750yX.A0O("messengerMantle");
            throw C0RU.createAndThrow();
        }
        ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(strA0k, "{\"nodes\":{\"0\":{\"nodeType\":102,\"parents\":[],\"staticParams\":{\"1\":{\"str_val\":\"model\"},\"2\":{\"str_val\":\"messenger_memories_ml_model\"},\"3\":{\"int_val\":1},\"11\":{\"boolean_val\":true},\"26\":{\"int_val\":0},\"34\":{\"int_val\":2}}}}}", RegularImmutableMap.A03);
        C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
        c29004DkuA00.A01 = onDeviceMemoriesController;
        c29004DkuA00.A00 = 2;
        objA00 = C5L7.A00(listenableFutureRunMantleWithConfigStr, c29004DkuA00);
        if (objA00 == c0ay) {
            return c0ay;
        }
        immutableMap = (ImmutableMap) objA00;
        if (immutableMap != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(OnDeviceMemoriesController onDeviceMemoriesController, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        if (C29004Dku.A02(3, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(onDeviceMemoriesController, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (onDeviceMemoriesController.A0A == null) {
                C123945sU c123945sU = (C123945sU) AbstractC29061Hl.A06(onDeviceMemoriesController.A00, 131871);
                ((MantleVoltronManager) C273418w.A0D(onDeviceMemoriesController.A03)).fetchExecuTorchVoltronModule();
                ListenableFuture listenableFutureA00 = c123945sU.A00();
                c29004DkuA00.A01 = onDeviceMemoriesController;
                c29004DkuA00.A00 = 1;
                objA00 = C5L7.A00(listenableFutureA00, c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        onDeviceMemoriesController = (OnDeviceMemoriesController) c29004DkuA00.A01;
        C0AX.A01(objA00);
        MessengerMantle messengerMantle = (MessengerMantle) objA00;
        if (messengerMantle != null) {
            onDeviceMemoriesController.A0A = messengerMantle;
        }
        return C0Es.A00;
    }

    public static final boolean A04(FbUserSession fbUserSession, OnDeviceMemoriesController onDeviceMemoriesController) {
        C273418w.A0G(onDeviceMemoriesController.A05);
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 2342166995041277015L) && ((AbstractC90794Lp) C273418w.A0D(onDeviceMemoriesController.A01)).A0T()) {
            return true;
        }
        if (C18N.A1X(C273418w.A09(onDeviceMemoriesController.A05), 2342166995041408088L)) {
            return ((C40691qE) C273418w.A0D(onDeviceMemoriesController.A02)).A05(C18M.A00(92));
        }
        return false;
    }

    public void A05(Context context) {
        C24750yX.A0G(context, 0);
        if (this.A08.get()) {
            return;
        }
        D8K d8k = (D8K) C273418w.A0D(this.A06);
        FbUserSession fbUserSession = this.A00;
        C28061Ce c28061Ce = D8K.A06;
        String strBGH = C273418w.A0B(d8k.A00).BGH(D8K.A01);
        if ((strBGH == null || strBGH.length() == 0) && !A04(fbUserSession, this)) {
            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22380Akg(context, this, (InterfaceC09350Kg) null, 2), (C4D0) this.A09.getValue(), 2);
        }
    }
}
