package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.Fgt */
/* loaded from: classes7.dex */
public final class C32994Fgt {
    public Context A00;
    public C0M4 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;

    /* JADX WARN: Removed duplicated region for block: B:129:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5VS A00(Uri uri, Uri uri2, String str) {
        int columnIndex;
        String string;
        String strA0B = str;
        C24750yX.A0G(uri, 1);
        if (!AnonymousClass001.A1Q(uri, "android.resource")) {
            strA0B = ((C5VN) C273418w.A0D(this.A06)).A0B(uri);
            if (strA0B == null) {
            }
        } else if (str == null) {
            strA0B = "";
        } else if (((GCP) C273418w.A0D(this.A05)).A00(strA0B) == null) {
            if (AbstractC34271GFu.A01(C0RG.A01, strA0B)) {
                strA0B = "image/*";
            } else if (AbstractC34271GFu.A01(C0RG.A00, strA0B)) {
                strA0B = AnonymousClass000.A00(83);
            } else if (AbstractC34271GFu.A01(C0RG.A0N, strA0B)) {
                strA0B = "audio/*";
            }
        }
        C5VO c5vo = C24750yX.A0W(AbstractC34271GFu.A00(C0RG.A01), 1, strA0B) ? C5VO.A0G : AbstractC34271GFu.A01(C0RG.A00, strA0B) ? C5VO.A0I : AbstractC34271GFu.A01(C0RG.A0N, strA0B) ? C5VO.A04 : (strA0B.equals(AbstractC34271GFu.A00(C0RG.A0j)) || AbstractC34271GFu.A01(C0RG.A0u, strA0B) || AbstractC34271GFu.A01(C0RG.A0C, strA0B)) ? C5VO.A0A : C5VO.A0F;
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A0R = c5vo;
        c5vsA00.A0G = uri;
        c5vsA00.A0x = strA0B;
        c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A0n, C5VZ.A07);
        c5vsA00.A0D = uri2;
        if (C24750yX.A0W("content://com.oculus.hzosgallery.fileprovider/sdcard_root/", 1, C24750yX.A03(uri))) {
            String strA03 = C24750yX.A03(uri);
            int length = strA03.length();
            int iA07 = AbstractC18130li.A07(strA03, "/", length - 1);
            if (iA07 != -1) {
                strA03 = C24750yX.A05(strA03, iA07 + "/".length(), length);
            }
            Context context = this.A00;
            C24750yX.A0G(context, 1);
            String[] strArr = {"_id"};
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri3 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Cursor cursorA01 = C09J.A01(contentResolver, uri3, "_data LIKE ?", null, new String[]{"_id"}, new String[]{AbstractC10760Rg.A0O(strA03, '%', '%')}, -125346294);
            int i = -1;
            if (cursorA01 != null) {
                try {
                    if (cursorA01.moveToFirst() && (columnIndex = cursorA01.getColumnIndex(strArr[0])) >= 0) {
                        Uri uri4 = Uri.parse(ECJ.A0g(cursorA01, uri3, columnIndex));
                        C24750yX.A0F(uri4);
                        C24750yX.A0G(uri4, 0);
                        cursorA01 = C09J.A01(context.getContentResolver(), uri4, null, null, AbstractC33556Fra.A00, null, -1425504025);
                        if (cursorA01 != null) {
                            try {
                                if (cursorA01.moveToFirst()) {
                                    int columnIndex2 = cursorA01.getColumnIndex(TraceFieldType.Duration);
                                    i = columnIndex2 >= 0 ? cursorA01.getInt(columnIndex2) : -1;
                                    int columnIndex3 = cursorA01.getColumnIndex(QplEventsProvider.TAG_IDENTIFIER);
                                    if (columnIndex3 >= 0 && (string = cursorA01.getString(columnIndex3)) != null) {
                                        try {
                                            JSONObject jSONObjectA18 = C18N.A18(string);
                                            if (jSONObjectA18.has(TraceFieldType.Duration)) {
                                                i = jSONObjectA18.getInt(TraceFieldType.Duration);
                                            }
                                        } catch (Exception unused) {
                                        }
                                    }
                                }
                                cursorA01.close();
                                i = i;
                            } finally {
                            }
                        }
                    }
                    cursorA01.close();
                } finally {
                }
            }
            c5vsA00.A08 = i;
        }
        return c5vsA00;
    }

    public final ListenableFuture A01(FbUserSession fbUserSession, C33928FyH c33928FyH, List list) {
        C24750yX.A0I(fbUserSession, list);
        return ECG.A0k(ECH.A0p(this.A04), new HGL(5, list, c33928FyH, this, fbUserSession));
    }
}
