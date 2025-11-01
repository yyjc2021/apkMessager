package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.ExifOrientation;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.media.folder.LoadFolderParams;
import com.facebook.messaging.media.folder.LocalMediaFolderResult;
import com.facebook.messaging.media.service.LocalMediaLoadResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gg5 */
/* loaded from: classes7.dex */
public final class C34830Gg5 implements C4G0 {
    public static final String[] A05 = {"_id", "_data", "_display_name", "mime_type", "datetaken", "orientation", "date_modified"};
    public static final String[] A06 = {"_id", "_data", "_display_name", "mime_type", "datetaken", TraceFieldType.Duration, "date_modified"};
    public ContentResolver A00;
    public Context A01;
    public InterfaceC76673fl A02;
    public C32887Fe1 A03;
    public C5VN A04;

    private C5VS A00(Cursor cursor) {
        String string;
        if (cursor.getString(2) == null || (string = cursor.getString(1)) == null) {
            return null;
        }
        long j = cursor.getLong(0);
        String string2 = cursor.getString(3);
        if (string2 == null || string2.startsWith("*/")) {
            C5VN c5vn = this.A04;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(string);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            Preconditions.checkNotNull(uriA04);
            string2 = c5vn.A0B(uriA04);
        }
        long j2 = cursor.getLong(4);
        long j3 = cursor.getLong(6);
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A03(Uri.fromFile(AnonymousClass001.A0G(string)));
        c5vsA00.A0x = string2;
        c5vsA00.A06 = j2;
        c5vsA00.A05 = j3;
        c5vsA00.A09 = j;
        return c5vsA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        LocalMediaFolderResult localMediaFolderResult;
        String str;
        String[] strArr;
        ArrayList arrayListA0t;
        String str2;
        String[] strArr2;
        ArrayList arrayListA0t2;
        String str3 = c1nl.A06;
        FbUserSession fbUserSession = c1nl.A01;
        if (C18M.A00(1479).equals(str3)) {
            Bundle bundle = c1nl.A00;
            boolean z = bundle.getBoolean("hideVideos");
            int i = bundle.getInt("mediaLimit");
            int i2 = bundle.getInt("mediaLimit");
            String string = bundle.getString("folderId");
            MediaResourceSendSource mediaResourceSendSource = (MediaResourceSendSource) bundle.getParcelable("mediaSendSource");
            ContentResolver contentResolver = this.A00;
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            String[] strArr3 = A05;
            if (string == null) {
                str = null;
                strArr = null;
            } else {
                str = "bucket_id = ? ";
                strArr = new String[]{string};
            }
            Cursor cursorA01 = C09J.A01(contentResolver, uri, str, AbstractC10760Rg.A0Z("date_modified DESC", i2 < Integer.MAX_VALUE ? StringFormatUtil.formatStrLocaleSafe(" LIMIT %d", Integer.valueOf(i2)) : ""), strArr3, strArr, 2039393884);
            try {
                try {
                    if (cursorA01 == null) {
                        arrayListA0t = AnonymousClass001.A0t();
                    } else {
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        while (cursorA01.moveToNext()) {
                            C5VS c5vsA00 = A00(cursorA01);
                            if (c5vsA00 != null) {
                                c5vsA00.A04(C0RE.A02(ExifOrientation.A04, cursorA01.getInt(5)));
                                c5vsA00.A02();
                                Preconditions.checkNotNull(mediaResourceSendSource);
                                c5vsA00.A09(mediaResourceSendSource);
                                arrayListA0t3.add(AbstractC93734aB.A0p(c5vsA00));
                            }
                        }
                        cursorA01.close();
                        arrayListA0t = arrayListA0t3;
                    }
                    if (!z) {
                        int i3 = bundle.getInt("mediaLimit");
                        String string2 = bundle.getString("folderId");
                        MediaResourceSendSource mediaResourceSendSource2 = (MediaResourceSendSource) bundle.getParcelable("mediaSendSource");
                        ContentResolver contentResolver2 = this.A00;
                        Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        String[] strArr4 = A06;
                        if (string2 == null) {
                            str2 = null;
                            strArr2 = null;
                        } else {
                            str2 = "bucket_id = ? ";
                            strArr2 = new String[]{string2};
                        }
                        Cursor cursorA012 = C09J.A01(contentResolver2, uri2, str2, AbstractC10760Rg.A0Z("date_modified DESC", i3 < Integer.MAX_VALUE ? StringFormatUtil.formatStrLocaleSafe(" LIMIT %d", Integer.valueOf(i3)) : ""), strArr4, strArr2, 424767882);
                        try {
                            if (cursorA012 == null) {
                                arrayListA0t2 = AnonymousClass001.A0t();
                            } else {
                                arrayListA0t2 = AnonymousClass001.A0t();
                                while (cursorA012.moveToNext()) {
                                    C5VS c5vsA002 = A00(cursorA012);
                                    if (c5vsA002 != null) {
                                        long j = cursorA012.getLong(5);
                                        c5vsA002.A07(C5VO.A0I);
                                        c5vsA002.A08 = j;
                                        Preconditions.checkNotNull(mediaResourceSendSource2);
                                        c5vsA002.A09(mediaResourceSendSource2);
                                        arrayListA0t2.add(AbstractC93734aB.A0p(c5vsA002));
                                    }
                                }
                                cursorA012.close();
                            }
                            arrayListA0t.addAll(arrayListA0t2);
                        } catch (Throwable th) {
                        }
                    }
                    Collections.sort(arrayListA0t, MediaResource.A1H);
                    Collection collectionSubList = arrayListA0t;
                    if (i > 0) {
                        int size = arrayListA0t.size();
                        collectionSubList = arrayListA0t;
                        if (size > i) {
                            collectionSubList = arrayListA0t.subList(0, i);
                        }
                    }
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(collectionSubList);
                    LocalMediaLoadResult localMediaLoadResult = new LocalMediaLoadResult();
                    localMediaLoadResult.A00 = ImmutableList.copyOf((Collection) immutableListCopyOf);
                    localMediaFolderResult = localMediaLoadResult;
                } finally {
                    if (cursorA01 != null) {
                        cursorA01.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(this, th2);
                throw this;
            }
        } else {
            if (!"load_local_folders".equals(str3)) {
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported operation type", str3));
            }
            Parcelable parcelable = c1nl.A00.getParcelable("load_folder_params_key");
            C32887Fe1 c32887Fe1 = this.A03;
            Preconditions.checkNotNull(parcelable);
            ImmutableList immutableListA00 = c32887Fe1.A00(fbUserSession, (LoadFolderParams) parcelable);
            LocalMediaFolderResult localMediaFolderResult2 = new LocalMediaFolderResult();
            localMediaFolderResult2.A00 = ImmutableList.copyOf((Collection) immutableListA00);
            localMediaFolderResult = localMediaFolderResult2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return OperationResult.A05(localMediaFolderResult);
    }
}
