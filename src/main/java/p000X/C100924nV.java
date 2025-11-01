package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ArrayListMultimap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.4nV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100924nV {
    public static final String[] A04;
    public static final String[] A05;
    public static final String[] A06;
    public static final String[] A07;
    public final C186188pa A02 = (C186188pa) AbstractC272018e.A05(141);
    public final C186188pa A01 = (C186188pa) AbstractC272018e.A05(219);
    public final C186188pa A00 = (C186188pa) AbstractC272018e.A05(142);
    public final C100984nb A03 = (C100984nb) C272118f.A01(49391);

    static {
        String[] strArr = C100934nW.A04;
        int length = strArr.length;
        int i = length + 1;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, i);
        objArrCopyOf[length] = "timestamp_in_folder_ms";
        String[] strArr2 = (String[]) objArrCopyOf;
        A05 = strArr2;
        Object[] objArrCopyOf2 = Arrays.copyOf(strArr, i);
        objArrCopyOf2[length] = "timestamp_in_virtual_folder_ms";
        A07 = (String[]) objArrCopyOf2;
        String[] strArr3 = C100964nZ.A05;
        int length2 = strArr3.length;
        Object[] objArrCopyOf3 = Arrays.copyOf(strArr3, length2 + 1);
        objArrCopyOf3[length2] = "timestamp_in_folder_ms";
        A06 = (String[]) objArrCopyOf3;
        A04 = (String[]) C1AF.A02(strArr2, strArr3);
    }

    public static C35095GkV A00(Cursor cursor, FbUserSession fbUserSession) {
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(416));
        try {
            C35095GkV c35095GkV = new C35095GkV();
            c35095GkV.A09 = fbUserSession;
            c35095GkV.A08 = cursor;
            c35095GkV.A06 = cursor.getColumnIndexOrThrow("threads_thread_key");
            c35095GkV.A01 = cursor.getColumnIndexOrThrow("threads_folder");
            c35095GkV.A03 = cursor.getColumnIndexOrThrow("threads_name");
            c35095GkV.A04 = cursor.getColumnIndexOrThrow("threads_pic");
            c35095GkV.A00 = cursor.getColumnIndexOrThrow("can_reply_to");
            c35095GkV.A02 = cursor.getColumnIndexOrThrow("group_thread_subtype");
            c35095GkV.A05 = cursor.getColumnIndexOrThrow("threads_pic_hash");
            c35095GkV.A07 = cursor.getColumnIndexOrThrow("threads_timestamp_ms");
            c35095GkV.A0A = ((HTL) AbstractC272018e.A05(413)).A0Q(cursor, fbUserSession, "threads_thread_key");
            c35095GkV.A0B = new ArrayListMultimap();
            c35095GkV.A0D = false;
            c35095GkV.A0C = AbstractC93734aB.A0L(fbUserSession, 32933);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c35095GkV;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public InterfaceC36432HSm A01(FbUserSession fbUserSession, AbstractC187938sp abstractC187938sp, EnumC57382hd enumC57382hd, String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(enumC57382hd.dbName);
        Collections.addAll(arrayListA0t, abstractC187938sp.A02());
        SQLiteDatabase sQLiteDatabaseA06 = AbstractC93764aE.A06(fbUserSession);
        if (sQLiteDatabaseA06.isOpen()) {
            Cursor cursorA05 = ((C7E4) C1C7.A04(fbUserSession, 115501)).A05(sQLiteDatabaseA06, abstractC187938sp.A01(), str, A07, (String[]) arrayListA0t.toArray(new String[0]));
            if (cursorA05 != null) {
                return this.A02.A03(cursorA05, fbUserSession, "timestamp_in_virtual_folder_ms");
            }
        }
        return InterfaceC36432HSm.A00;
    }
}
