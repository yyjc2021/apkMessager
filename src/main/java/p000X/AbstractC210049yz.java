package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.attachments.model.ImageAttachmentDataList;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.model.Photos;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.9yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC210049yz {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
    public static final List A00(Context context, Parcelable parcelable) {
        ?? A1S;
        Uri uriBJV;
        Uri uri;
        if (parcelable instanceof Photos) {
            ImmutableList immutableList = ((Photos) parcelable).A00;
            A1S = AnonymousClass177.A1S(immutableList);
            Iterator it = immutableList.iterator();
            while (it.hasNext()) {
                A1S.add(AbstractC203169kJ.A00(context, ((Photo) it.next()).A0H));
            }
        } else {
            if (parcelable instanceof VideoAttachment) {
                uriBJV = ((VideoAttachment) parcelable).A0C;
            } else if (parcelable instanceof ImageAttachmentDataList) {
                List<ImageAttachmentData> list = ((ImageAttachmentDataList) parcelable).A00;
                A1S = AnonymousClass177.A1S(list);
                for (ImageAttachmentData imageAttachmentData : list) {
                    MediaResource mediaResource = imageAttachmentData.A09;
                    if (mediaResource == null || (uri = mediaResource.A0F) == null) {
                        uri = imageAttachmentData.A06.A02;
                        C24750yX.A0B(uri);
                    }
                    A1S.add(uri);
                }
            } else if (parcelable instanceof MediaResourceList) {
                List list2 = ((MediaResourceList) parcelable).A00;
                A1S = AnonymousClass177.A1S(list2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    A1S.add(AbstractC93734aB.A0q(it2).A0G);
                }
            } else if (parcelable instanceof ImageAttachmentData) {
                ImageAttachmentData imageAttachmentData2 = (ImageAttachmentData) parcelable;
                MediaResource mediaResource2 = imageAttachmentData2.A09;
                if (mediaResource2 == null || (uriBJV = mediaResource2.A0F) == null) {
                    uriBJV = imageAttachmentData2.A06.A02;
                    C24750yX.A0B(uriBJV);
                }
            } else if (parcelable instanceof VideoAttachmentData) {
                uriBJV = ((VideoAttachmentData) parcelable).A0F;
            } else if (parcelable instanceof MediaMessageItem) {
                uriBJV = ((MediaMessageItem) parcelable).BJV();
            } else {
                A1S = C17700kr.A00;
            }
            A1S = C24750yX.A07(uriBJV);
        }
        return AbstractC12100Xa.A0j(A1S);
    }

    public static final Map A01(Parcelable parcelable) {
        String strAyR;
        Uri uriAsZ;
        Uri uri;
        String string;
        LinkedHashMap linkedHashMap;
        if (!(parcelable instanceof Photos)) {
            if (parcelable instanceof VideoAttachment) {
                VideoAttachment videoAttachment = (VideoAttachment) parcelable;
                strAyR = videoAttachment.A0G;
                uri = videoAttachment.A0C;
            } else {
                if (!(parcelable instanceof ImageAttachmentDataList)) {
                    if (parcelable instanceof ImageAttachmentData) {
                        ImageAttachmentData imageAttachmentData = (ImageAttachmentData) parcelable;
                        strAyR = imageAttachmentData.A0C;
                        if (!AbstractC29281Ij.A0A(strAyR)) {
                            if (strAyR == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            uriAsZ = imageAttachmentData.A06.A02;
                            string = uriAsZ.toString();
                        }
                        return C05A.A0E();
                    }
                    if (parcelable instanceof VideoAttachmentData) {
                        VideoAttachmentData videoAttachmentData = (VideoAttachmentData) parcelable;
                        if (videoAttachmentData.BWY()) {
                            strAyR = videoAttachmentData.A0K;
                            if (strAyR == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            uri = videoAttachmentData.A0D;
                        }
                    } else {
                        if (!(parcelable instanceof MediaMessageItem)) {
                            return null;
                        }
                        MediaMessageItem mediaMessageItem = (MediaMessageItem) parcelable;
                        strAyR = mediaMessageItem.AyR();
                        if (strAyR != null) {
                            uriAsZ = mediaMessageItem.AsZ();
                            string = uriAsZ.toString();
                        }
                    }
                    return C05A.A0E();
                    Map mapSingletonMap = Collections.singletonMap(strAyR, string);
                    C24750yX.A0C(mapSingletonMap);
                    return mapSingletonMap;
                }
                List list = ((ImageAttachmentDataList) parcelable).A00;
                ArrayList<ImageAttachmentData> arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    if (!AbstractC29281Ij.A0A(((ImageAttachmentData) obj).A0C)) {
                        arrayListA0t.add(obj);
                    }
                }
                linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(arrayListA0t));
                for (ImageAttachmentData imageAttachmentData2 : arrayListA0t) {
                    String str = imageAttachmentData2.A0C;
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    linkedHashMap.put(str, imageAttachmentData2.A06.A02.toString());
                }
            }
            string = String.valueOf(uri);
            Map mapSingletonMap2 = Collections.singletonMap(strAyR, string);
            C24750yX.A0C(mapSingletonMap2);
            return mapSingletonMap2;
        }
        ImmutableList immutableList = ((Photos) parcelable).A00;
        linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(immutableList));
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Photo photo = (Photo) it.next();
            linkedHashMap.put(photo.A0D, photo.A0H);
        }
        return linkedHashMap;
    }
}
