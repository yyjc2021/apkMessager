package p000X;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QTs */
/* loaded from: classes10.dex */
public abstract class AbstractC53622QTs {
    public static final Comparator A00 = new C50913Ogt(0);

    /* JADX WARN: Code restructure failed: missing block: B:148:0x0199, code lost:
    
        r1 = new p000X.C52420Pn1();
        r1.A00 = r0;
        r1.A01 = r2;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01a5, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C52420Pn1 A00(Context context, QOA qoa) throws Throwable {
        C52630Pqc[] c52630PqcArr;
        int i;
        int i2;
        boolean z;
        PackageManager packageManager = context.getPackageManager();
        context.getResources();
        String str = qoa.A01;
        int i3 = 0;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(AbstractC10760Rg.A0Z(AbstractC36434HSp.A00(232), str));
        }
        String str2 = ((PackageItemInfo) providerInfoResolveContentProvider).packageName;
        String str3 = qoa.A02;
        if (!str2.equals(str3)) {
            throw new PackageManager.NameNotFoundException(AbstractC10760Rg.A0x("Found content provider ", str, ", but package was not ", str3));
        }
        Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Signature signature : signatureArr) {
            arrayListA0t.add(signature.toByteArray());
        }
        Comparator comparator = A00;
        Collections.sort(arrayListA0t, comparator);
        List listEmptyList = qoa.A04;
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        while (true) {
            if (i3 >= listEmptyList.size()) {
                c52630PqcArr = null;
                i = 1;
                break;
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v((Collection) listEmptyList.get(i3));
            Collections.sort(arrayListA0v, comparator);
            if (arrayListA0t.size() == arrayListA0v.size()) {
                while (i2 < arrayListA0t.size()) {
                    i2 = Arrays.equals((byte[]) arrayListA0t.get(i2), (byte[]) arrayListA0v.get(i2)) ? i2 + 1 : 0;
                }
                String str4 = providerInfoResolveContentProvider.authority;
                String strA00 = AbstractC76793hO.A00(16);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Uri uriBuild = new Uri.Builder().scheme("content").authority(str4).build();
                Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
                ContentProviderClient contentProviderClientA00 = C09J.A00(context.getContentResolver(), uriBuild, -1676707122);
                try {
                    String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", strA00};
                    String[] strArr2 = {qoa.A03};
                    if (contentProviderClientA00 != null) {
                        try {
                            Cursor cursorQuery = contentProviderClientA00.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                            if (cursorQuery != null) {
                                try {
                                    if (cursorQuery.getCount() > 0) {
                                        int columnIndex = cursorQuery.getColumnIndex(strA00);
                                        arrayListA0t2 = AnonymousClass001.A0t();
                                        int columnIndex2 = cursorQuery.getColumnIndex("_id");
                                        int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                                        int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                                        int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                                        int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                                        while (cursorQuery.moveToNext()) {
                                            int i4 = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                                            int i5 = columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0;
                                            Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3));
                                            int i6 = columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400;
                                            if (columnIndex6 != -1) {
                                                z = true;
                                                if (cursorQuery.getInt(columnIndex6) != 1) {
                                                    z = false;
                                                }
                                            }
                                            C52630Pqc c52630Pqc = new C52630Pqc();
                                            C06D.A02(uriWithAppendedId);
                                            c52630Pqc.A03 = uriWithAppendedId;
                                            c52630Pqc.A01 = i5;
                                            c52630Pqc.A02 = i6;
                                            c52630Pqc.A04 = z;
                                            c52630Pqc.A00 = i4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0t2.add(c52630Pqc);
                                        }
                                    }
                                    cursorQuery.close();
                                } catch (Throwable th) {
                                    th = th;
                                    cursorQuery.close();
                                    contentProviderClientA00.release();
                                    throw th;
                                }
                            }
                        } catch (RemoteException e) {
                            Log.w("FontsProvider", "Unable to query the content provider", e);
                        }
                        contentProviderClientA00.release();
                    }
                    c52630PqcArr = (C52630Pqc[]) arrayListA0t2.toArray(new C52630Pqc[0]);
                    i = 0;
                } catch (Throwable th2) {
                    th = th2;
                    if (contentProviderClientA00 == null) {
                        throw th;
                    }
                }
            }
            i3++;
        }
    }
}
