package com.facebook.messaging.sharedalbum.repository;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.msys.mci.Attachment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC1291566q;
import p000X.AbstractC16250gj;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BTP;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C112715Pz;
import p000X.C123075qq;
import p000X.C183888l0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1RM;
import p000X.C22388Ako;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28994Dkk;
import p000X.C29005Dkv;
import p000X.C2CD;
import p000X.C41739Jmk;
import p000X.C48313Mz7;
import p000X.C5VO;
import p000X.C5VS;
import p000X.C66I;
import p000X.DW8;
import p000X.InterfaceC09350Kg;
import p000X.QNI;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class RepositoryHelperKt {
    public static final Uri A00(Uri uri, C123075qq c123075qq) {
        Integer num;
        if (uri != null) {
            long jA00 = C66I.A00(uri);
            List<String> pathSegments = uri.getPathSegments();
            String str = pathSegments.size() >= 2 ? pathSegments.get(1) : null;
            String queryParameter = uri.getQueryParameter(TraceFieldType.ContentType);
            Integer numValueOf = queryParameter != null ? Integer.valueOf(Integer.parseInt(queryParameter)) : null;
            Integer[] numArrA00 = C0RG.A00(6);
            int length = numArrA00.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    num = null;
                    break;
                }
                num = numArrA00[i];
                int iA00 = AbstractC1291566q.A00(num);
                if (numValueOf != null && iA00 == numValueOf.intValue()) {
                    break;
                }
                i++;
            }
            if (str != null) {
                return c123075qq.A01(num, str, null, jA00);
            }
        }
        return null;
    }

    public static final Attachment A01(Uri uri, C183888l0 c183888l0, Long l, String str, String str2, String str3, byte[] bArr, int i, int i2, int i3, long j, long j2) {
        byte[] bArrA04 = bArr;
        AbstractC93744aC.A1L(uri, 2, c183888l0);
        Attachment attachment = Attachment.$redex_init_class;
        Long lA0l = C18N.A0l(i3);
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j2);
        String string = uri.toString();
        String string2 = uri.toString();
        Long lA0l2 = C18N.A0l(i);
        Long lA0l3 = C18N.A0l(i2);
        if (bArr == null) {
            try {
                bArrA04 = c183888l0.A04(uri);
            } catch (IOException e) {
                C18960nH.A0J("SharedAlbumRepositoryHelper", "Failed to get bytes from uri", e);
                bArrA04 = null;
            }
        }
        Attachment attachment2 = new Attachment();
        C1RM.A00(str3);
        C1RM.A00(str3);
        C1RM.A00(lA0l);
        C1RM.A00(lValueOf2);
        attachment2.mNativeHolder = Attachment.initNativeHolder(str3, str3, lA0l, str, lValueOf, null, lValueOf2, true, false, string, str2, l, string2, str2, null, lA0l2, lA0l3, null, null, null, null, null, null, null, null, null, null, null, null, null, bArrA04, null, null, null, null, null, null, null, null, false, null, null, null, null, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return attachment2;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C183888l0 c183888l0, C123075qq c123075qq, C41739Jmk c41739Jmk, Photo photo, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29005Dkv c29005Dkv;
        Uri uriA00;
        Photo photo2 = photo;
        C183888l0 c183888l02 = c183888l0;
        int i2 = i;
        if (C29005Dkv.A01(3, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i3 = c29005Dkv.A01;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i3 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(interfaceC09350Kg);
            }
        }
        Object objA03 = c29005Dkv.A05;
        C0AY c0ay = C0AY.A02;
        int i4 = c29005Dkv.A01;
        if (i4 == 0) {
            C0AX.A01(objA03);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(photo2.A0G);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            uriA00 = A00(uriA04, c123075qq);
            if (uriA00 == null) {
                return null;
            }
            String strA03 = C24750yX.A03(uriA00);
            c29005Dkv.A02 = photo2;
            c29005Dkv.A03 = c183888l0;
            c29005Dkv.A04 = uriA00;
            c29005Dkv.A00 = i2;
            c29005Dkv.A01 = 1;
            objA03 = A03(c41739Jmk, strA03, c29005Dkv);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i4 != 1) {
                throw AnonymousClass001.A0N();
            }
            i2 = c29005Dkv.A00;
            uriA00 = (Uri) c29005Dkv.A04;
            c183888l02 = (C183888l0) c29005Dkv.A03;
            photo2 = (Photo) c29005Dkv.A02;
            C0AX.A01(objA03);
        }
        C272118f.A01(32774);
        return A01(uriA00, c183888l02, AbstractC22352AkD.A0l(0L), null, photo2.A0F, AbstractC93744aC.A0j(), (byte[]) objA03, photo2.A02, photo2.A01, 2, 0L, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(C41739Jmk c41739Jmk, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28994Dkk c28994Dkk;
        Bitmap bitmap;
        if (C28994Dkk.A00(1, interfaceC09350Kg)) {
            c28994Dkk = (C28994Dkk) interfaceC09350Kg;
            int i = c28994Dkk.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28994Dkk.A00 = i - Integer.MIN_VALUE;
            } else {
                c28994Dkk = new C28994Dkk(1, interfaceC09350Kg);
            }
        }
        Object objA01 = c28994Dkk.A01;
        Object obj = C0AY.A02;
        int i2 = c28994Dkk.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c28994Dkk.A00 = 1;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                objA01 = null;
            } else {
                C2CD c2cdA0J = AbstractC22364AkP.A0J(uriA04);
                C24750yX.A0F(c2cdA0J);
                objA01 = c41739Jmk.A01(c2cdA0J, c28994Dkk);
            }
            if (objA01 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        BTP btp = (BTP) objA01;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (btp != null && (bitmap = (Bitmap) btp.A00) != null) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0C(byteArray);
        return byteArray;
    }

    public static final List A04(MediaResourceList mediaResourceList, C183888l0 c183888l0, byte[] bArr) {
        boolean zA0Q = C24750yX.A0Q(0, mediaResourceList, c183888l0);
        C271818c c271818cA00 = C271818c.A00(32774);
        List list = mediaResourceList.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            MediaResource mediaResource = (MediaResource) obj;
            String str = mediaResource.A0s;
            long j = mediaResource.A07;
            Uri uri = mediaResource.A0G;
            String str2 = mediaResource.A0y;
            int i3 = mediaResource.A04;
            int i4 = mediaResource.A00;
            Long lValueOf = Long.valueOf(mediaResource.A08);
            C5VO c5vo = mediaResource.A0R;
            C24750yX.A0G(c5vo, 0);
            int iOrdinal = c5vo.ordinal();
            int i5 = 2;
            if (iOrdinal != 0) {
                i5 = 4;
                if (iOrdinal != zA0Q) {
                    i5 = 0;
                }
            }
            c271818cA00.get();
            arrayListA0t.add(A01(uri, c183888l0, lValueOf, str, str2, AbstractC93744aC.A0j(), bArr, i3, i4, i5, j, i));
            i = i2;
        }
        return arrayListA0t;
    }

    public static final void A05(FbUserSession fbUserSession, C48313Mz7 c48313Mz7, C183888l0 c183888l0, MediaResource mediaResource, QNI qni, C123075qq c123075qq, Function1 function1) {
        File fileA00;
        C18Q.A0J(0, fbUserSession, c123075qq, c183888l0, c48313Mz7);
        C24750yX.A0G(qni, 5);
        Uri uriA00 = A00(mediaResource.A0G, c123075qq);
        if (uriA00 == null || (fileA00 = c48313Mz7.A00(uriA00, C0RG.A00, AbstractC36434HSp.A00(99), "video/mp4", ".tmp")) == null) {
            return;
        }
        qni.A00(uriA00, new DW8(c183888l0, mediaResource, fileA00, function1), fileA00);
    }

    public static final void A06(FbUserSession fbUserSession, C48313Mz7 c48313Mz7, C183888l0 c183888l0, QNI qni, C123075qq c123075qq, VideoAttachment videoAttachment, Function1 function1) {
        Uri uri;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22363AkO.A1U(videoAttachment, c123075qq, c183888l0, c48313Mz7);
        C24750yX.A0G(qni, 5);
        MediaResource mediaResource = videoAttachment.A0E;
        if (mediaResource == null || (uri = mediaResource.A0G) == null) {
            return;
        }
        C5VS c5vs = new C5VS();
        c5vs.A0G = uri;
        c5vs.A08 = videoAttachment.A07;
        c5vs.A00 = videoAttachment.A03;
        c5vs.A04 = videoAttachment.A06;
        c5vs.A0x = "video/mp4";
        c5vs.A07(C5VO.A0I);
        A05(fbUserSession, c48313Mz7, c183888l0, AbstractC93734aB.A0p(c5vs), qni, c123075qq, function1);
    }

    public static final void A07(ThreadKey threadKey, C112715Pz c112715Pz, Function1 function1) {
        C24750yX.A0I(threadKey, c112715Pz);
        if (threadKey.A1T()) {
            function1.invoke(AbstractC22356AkH.A0k(threadKey));
        } else {
            C24750yX.A0F(c112715Pz.A01(new C22388Ako(function1, 118), threadKey.A01));
        }
    }
}
